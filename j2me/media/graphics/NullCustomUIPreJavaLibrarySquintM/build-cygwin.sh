#!/usr/bin/env bash

# Checks the Squint files the Squint converter (the Clojure converter output) generated, as one program of the
# runtime, the dependencies and this project:
# 1. squint compile (squint-cljs, run by node) of the runtime JR.cljs, the check driver jcheck.cljs and every project
#    file, flattened into one folder by namespace name (a converted class is the namespace X, module X.mjs; the JR macros
#    come from macros/JR.cljc through squint.edn). squint only reads the forms: a reader error fails it.
# 2. SquintChecker (Java, converter/squint/SquintChecker.java): every symbol of every project file resolves (a local, a
#    def of the namespace, a squint special form or core function, X/name of a declared namespace, JR/name of the
#    runtime, java.x.Y and java.x.Y/member of the runtime), binding vectors have pairs, calls of a defn have an argument
#    count it accepts. A namespace no file declares (a class of an optional dependency Maven does not add) is reported.
# 3. node jcheck.mjs run: loads every module (the dependencies' compiled modules come from their jars, META-INF/squint/mjs)
#    and runs every static initializer of this project; a runtime problem (a method the runtime does not have, a
#    JavaScript error that is not a Java exception) fails it. Tier 3: a Java exception a static initializer leaves is
#    reported ("Squint static initializer X left exception <class>", echoed to the Maven log, with any linkage problem
#    of it: "Squint static initializer X linkage problem: no static method ...") and reset, not an error;
#    the check fails when the count line "Squint static initializers run: N (K left an exception)" is missing.
# This project's sources are written to <output>/src and its compiled modules to <output>/mjs.
# Arguments: source_dir output_dir object_dir dependency_dir runtime_dir compiler "flags" artifactId fail_on_error
# The compiler is squint's node_cli.js (SQUINT_CLI in the environment overrides it); node runs it (SQUINT_NODE overrides node).

set -uo pipefail

export PATH="/usr/local/bin:/usr/bin:/bin:$PATH"

source_dir="$(cygpath -u "$1")"
output_dir="$(cygpath -u "$2")"
object_dir="$(cygpath -u "$3")"
dependency_dir="$(cygpath -u "$4")"
runtime_dir="$(cygpath -u "$5")"
compiler="${SQUINT_CLI:-$6}"
artifact="$8"
fail_on_error="${9:-true}"
node="${SQUINT_NODE:-node}"
build_dir="G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/planned_language_build/squint"
checker="G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/src/main/java/org/allbinary/converter/squint/SquintChecker.java"
core_url="file:///$(dirname "$(cygpath -m "$compiler")")/"

if [ ! -d "$source_dir" ]; then
    echo "No Squint sources: $source_dir"
    exit 0
fi

if [ ! -f "$(cygpath -u "$compiler")" ]; then
    echo "Squint not found: $compiler" >&2
    exit 1
fi

fail() {
    echo "Squint build failed: $artifact ($1)" >&2
    if [ "$fail_on_error" = "true" ]; then
        exit 1
    fi
    exit 0
}

rm -rf "$output_dir" "$object_dir"
mkdir -p "$output_dir/src" "$output_dir/mjs" "$object_dir"
cp -R "$source_dir/." "$output_dir/src/"
files="$(find "$source_dir" -type f -name '*.cljs' | wc -l)"
echo "Squint files: $files"

# A short temporary tree (deep project folders can pass the Windows 260 character path limit)
short_tree="$(mktemp -d /tmp/squintXXXXXX)"
# SQUINT_KEEP=1 keeps the tree (development)
trap '[ -z "${SQUINT_KEEP:-}" ] && rm -rf "$short_tree"' EXIT
[ -n "${SQUINT_KEEP:-}" ] && echo "Squint tree: $short_tree"
flat="$short_tree/flat"
mkdir -p "$short_tree/runtime" "$short_tree/dependencies" "$short_tree/project" "$flat"
cp -R "$runtime_dir/." "$short_tree/runtime/"
if [ -d "$dependency_dir/src" ]; then
    cp -R "$dependency_dir/src/." "$short_tree/dependencies/"
fi
cp -R "$source_dir/." "$short_tree/project/"

cp "$runtime_dir/JR.cljs" "$flat/"
cp -R "$runtime_dir/macros" "$flat/"
cp "$(cygpath -u "$build_dir")/jcheck.cljs" "$flat/"
echo '{:paths ["macros"]}' > "$flat/squint.edn"
if [ -d "$dependency_dir/mjs" ]; then
    cp "$dependency_dir/mjs/." -R "$flat/" 2>/dev/null
fi

# Tier 3: a namespace that two different dependency files declare (classes with one simple name in two packages, such
# as org.allbinary.graphics.Rectangle and microemu's org.microemu.device.impl.Rectangle, both dependencies of
# AllBinaryLayer) is one module of both files' definitions, the org.allbinary file's last (its definitions win where both
# have one): Clojure and Jolt load both files into the one namespace and SquintChecker indexes both, while the jars'
# compiled modules share one file name (the last unpacked one replaced the other). The merged module is compiled here
# (it is not this project's: it is not put into the jar). Byte identical copies count once.
merged_namespaces=0
if [ -d "$short_tree/dependencies" ]; then
    (cd "$short_tree/dependencies" && find . -type f -name '*.cljs' | sort | xargs -r grep -m1 -H -o '^(ns [^ )]*') \
        | sed 's/:(ns /\t/' | awk -F'\t' '{ rank = (index($1, "/org/allbinary/") > 0) ? 1 : 0; print $2 "\t" rank "\t" $1 }' \
        | sort -t "$(printf '\t')" -k1,1 -k2,2n -k3,3 > "$short_tree/dependency_ns.txt"
    for ns in $(cut -f1 "$short_tree/dependency_ns.txt" | uniq -d); do
        ns_files="$(awk -F'\t' -v ns="$ns" '$1 == ns { print $3 }' "$short_tree/dependency_ns.txt")"
        distinct="$(cd "$short_tree/dependencies" && echo "$ns_files" | xargs md5sum | awk '!seen[$1]++ { f = $2; sub(/^[*]/, "", f); print f }')"
        [ "$(echo "$distinct" | wc -l)" -lt 2 ] && continue
        merged_namespaces=$((merged_namespaces + 1))
        rm -f "$flat/$ns.mjs"
        first=1
        : > "$flat/$ns.cljs"
        for f in $distinct; do
            if [ "$first" = "1" ]; then
                cat "$short_tree/dependencies/$f" >> "$flat/$ns.cljs"
                first=0
            else
                printf '\n;; merged from %s\n' "$f" >> "$flat/$ns.cljs"
                grep -v '^(ns ' "$short_tree/dependencies/$f" >> "$flat/$ns.cljs"
            fi
        done
    done
fi
[ "$merged_namespaces" != "0" ] && echo "Squint dependency namespaces merged: $merged_namespaces"

# Project files by namespace name (a project namespace replaces a dependency module of the same name)
: > "$short_tree/project.txt"
duplicates=0
while IFS= read -r f; do
    ns="$(grep -m1 -o '^(ns [^ )]*' "$f" | cut -c5-)"
    if [ -z "$ns" ]; then
        # A Java annotation has no Clojure form: the file is only comments
        if ! grep -v -E '^[[:space:]]*(;.*)?[[:space:]]*$' "$f" | grep -q .; then
            continue
        fi
        echo "jcheck error: $f: no ns form"
        duplicates=$((duplicates + 1))
        continue
    fi
    if grep -qx "$ns" "$short_tree/project.txt"; then
        echo "jcheck error: $f: namespace $ns is declared twice in the project"
        duplicates=$((duplicates + 1))
        continue
    fi
    echo "$ns" >> "$short_tree/project.txt"
    rm -f "$flat/$ns.mjs"
    cp "$f" "$flat/$ns.cljs"
done < <(find "$short_tree/project" -type f -name '*.cljs' | sort)

# 1. squint compile (in batches under the Windows command line limit)
(cd "$flat" && ls *.cljs > "$short_tree/compile.txt")
compiled="$(cd "$flat" && xargs -r -a "$short_tree/compile.txt" -s 16000 "$node" "$(cygpath -w "$compiler")" compile 2>&1 < /dev/null)"
compile_status=$?
compile_errors="$(echo "$compiled" | grep -c -E 'Error while compiling|Error:' )"
[ "$compile_errors" = "0" ] && [ "$compile_status" != "0" ] && { echo "$compiled" | tail -5; compile_errors=1; }
echo "$compiled" | grep -E 'Error while compiling|Error:' | head -40 | sed 's/^/jcheck compile error: /'
(cd "$flat" && for f in *.mjs; do sed -i "s#from 'squint-cljs/#from '${core_url}#" "$f"; done)

# 2. the static check
(cd "$flat" && "$node" jcheck.mjs names > "$short_tree/names.txt" 2>&1 < /dev/null)
if ! grep -q '^JR ' "$short_tree/names.txt"; then
    head -20 "$short_tree/names.txt"
    fail "the runtime does not load"
fi
checked="$(java -Dfile.encoding=UTF-8 "$checker" "$(cygpath -w "$short_tree/names.txt")" "$(cygpath -w "$short_tree/runtime")" "$(cygpath -w "$short_tree/dependencies")" "$(cygpath -w "$short_tree/project")" 2>&1 < /dev/null)"
echo "$checked" | grep -E '^(jcheck|SquintChecker)' | sed "s#$(cygpath -w "$short_tree")##g" | head -200
checker_errors="$(echo "$checked" | grep -E '^SquintChecker errors: ' | tail -1 | sed 's/SquintChecker errors: //' | tr -d ' \r')"
[ -z "$checker_errors" ] && { echo "$checked" | head -20; checker_errors=1; }

# 3. load everything and run the project's static initializers
ran="$(cd "$flat" && "$node" jcheck.mjs run "$(cygpath -w "$short_tree/project.txt")" 2>&1 < /dev/null)"
echo "$ran" | grep -E '^jcheck' | head -200
run_errors="$(echo "$ran" | grep -E '^jcheck errors: ' | tail -1 | sed 's/jcheck errors: //' | tr -d ' \r')"
[ -z "$run_errors" ] && { echo "$ran" | tail -20; run_errors=1; }
# Tier 3: every exception a static initializer left (reported and reset, not an error) reaches the Maven log, then the
# count line; the check fails when the count line is missing
echo "$ran" | tr -d '\r' | grep -E '^Squint static initializer .* (left exception|linkage problem: )'
counted="$(echo "$ran" | tr -d '\r' | grep -E '^Squint static initializers run: [0-9]+ \([0-9]+ left an exception\)$' | tail -1)"
echo "${counted:-Squint static initializer count line missing}"
[ -z "$counted" ] && [ "$run_errors" = "0" ] && run_errors=1

# The project's compiled modules go into the jar for the projects that depend on it
while IFS= read -r ns; do
    [ -f "$flat/$ns.mjs" ] && cp "$flat/$ns.mjs" "$output_dir/mjs/"
done < "$short_tree/project.txt"

echo "Squint errors: compile $compile_errors, duplicate $duplicates, check $checker_errors, run $run_errors"
if [ "$compile_errors" = "0" ] && [ "$duplicates" = "0" ] && [ "$checker_errors" = "0" ] && [ "$run_errors" = "0" ]; then
    echo "Squint checked: $artifact ($files files)"
    exit 0
fi
fail "compile $compile_errors, duplicate $duplicates, check $checker_errors, run $run_errors"
