#!/usr/bin/env bash

# Checks the Squint files the Squint converter (the Clojure converter output) generated, as one program of the
# runtime, the dependencies and this project:
# 1. SquintDependencyTree.java (planned_language_build/squint, java source launcher) builds the program folder: ONE copy of
#    every dependency file (the Java class path order of this module's Java counterpart, see below), the chosen compiled
#    modules, the namespaces two dependency files declare merged, the project's files, a namespace whose name differs
#    from another only in case written as Name$ (one file on Windows otherwise).
# 2. squint compile (squint-cljs, run by node) of the runtime JR.cljs, the check driver jcheck.cljs, the merged namespaces
#    and every project file (a converted class is the namespace X, module X.mjs; the JR macros come from macros/JR.cljc
#    through squint.edn). squint only reads the forms: a reader error fails it.
# 3. SquintChecker (Java, converter/squint/SquintChecker.java): every symbol of every project file resolves (a local, a
#    def of the namespace, a squint special form or core function, X/name of a declared namespace, JR/name of the
#    runtime, java.x.Y and java.x.Y/member of the runtime), binding vectors have pairs, calls of a defn have an argument
#    count it accepts. A namespace no file declares (a class of an optional dependency Maven does not add) is reported.
# 4. node jcheck.mjs run: loads every module and runs every static initializer of this project; a runtime problem (a method
#    the runtime does not have, a JavaScript error that is not a Java exception) fails it. Tier 3: a Java exception a
#    static initializer leaves is reported ("Squint static initializer X left exception <class>", echoed to the Maven log,
#    with any linkage problem of it) and reset, not an error.
# Squint integration s1 (2026-12-27, the ClojureScript s1 template precedent): the check always fails the module on an
# error (fail_on_error is ignored). node gets a random key; the last four non-empty lines of its output must be exactly the
# count line "Squint static initializers run: N (K left an exception)", "jcheck init errors: 0", the coverage line
# "Squint coverage: T namespaces, T loaded, N static initializers, N run" (every project namespace loaded, every
# initializer run) and the key line "Squint static initializers key: <key>", with K = the reset lines and N = the project
# namespaces that have a static initializer (SquintDependencyTree counts their jclinit-state defs). The node run stops after
# SQUINT_RUN_TIMEOUT (default 1200 s): a timeout fails it.
# Units: every ns form of a file (a member class Outer_Inner is a second ns form in its outer file) is its own module.
# Dependencies: each dependency jar carries its files under META-INF/squint/modules/<artifactId>/ (X.cljs and the compiled
# module X.<ns>.mjs of each of its units; this script writes them). A file several modules have: the module first on the Java class path of this module's
# Java counterpart (java-classpath-order.txt in the module folder, written by LLMTools
# llmtools.squint.SquintJavaClasspathOrderWriter from the real mvn class path; Squint names match the Java names without the
# Squint / -for-polyglotSquint suffix, case-insensitive); a duplicate none of whose copies is on the Java class path
# (language-only), or a module marked "# no Java counterpart": the superset copy (not a No/Null/None variant, else more defn
# forms, else the larger file, else the first by name). A missing order file (with dependency files), a marked file that
# lists artifacts, a duplicate with an empty or unresolved Java class path, a dependency file without a module copy or a
# chosen file without its compiled module (old jar layout) fails the module ("Squint duplicate fallback: ...").
# This project's sources are written to <output>/src and again, with the compiled modules, to <output>/modules/<artifactId>.
# Arguments: source_dir output_dir object_dir dependency_dir runtime_dir compiler "flags" artifactId fail_on_error
# The compiler is squint's node_cli.js (SQUINT_CLI in the environment overrides it); node runs it (SQUINT_NODE overrides
# C:/node/node.exe); SQUINT_PLB overrides the folder of jcheck.cljs and SquintDependencyTree.java; SQUINT_CHECKER the
# SquintChecker.java (a staged copy). A java class the runtime lacks is listed ("SquintChecker missing Java classes: N name(uses)...").

set -uo pipefail

export PATH="/usr/local/bin:/usr/bin:/bin:$PATH"
export LC_ALL=C

source_dir="$(cygpath -u "$1")"
output_dir="$(cygpath -u "$2")"
object_dir="$(cygpath -u "$3")"
dependency_dir="$(cygpath -u "$4")"
runtime_dir="$(cygpath -u "$5")"
compiler="${SQUINT_CLI:-$6}"
artifact="$8"
node="${SQUINT_NODE:-$(cygpath -u 'C:/node/node.exe')}"
build_dir="${SQUINT_PLB:-G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/planned_language_build/squint}"
checker="${SQUINT_CHECKER:-G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/src/main/java/org/allbinary/converter/squint/SquintChecker.java}"
tree_tool="$build_dir/SquintDependencyTree.java"
run_timeout="${SQUINT_RUN_TIMEOUT:-1200}"
core_url="file:///$(dirname "$(cygpath -m "$compiler")")/"

if [ ! -d "$source_dir" ]; then
    echo "No Squint sources: $source_dir"
    exit 0
fi

failed() {
    echo "Squint build failures: $1"
    echo "Squint build failed: $artifact ($1)" >&2
    exit 1
}

[ -f "$(cygpath -u "$compiler")" ] || failed "Squint not found: $compiler"
[ -f "$(cygpath -u "$build_dir/jcheck.cljs")" ] || failed "jcheck.cljs not found: $build_dir"
[ -f "$(cygpath -u "$tree_tool")" ] || failed "SquintDependencyTree.java not found: $build_dir"

rm -rf "$output_dir" "$object_dir"
mkdir -p "$output_dir/src" "$output_dir/modules/$artifact" "$object_dir"
cp -R "$source_dir/." "$output_dir/src/"
files="$(find "$source_dir" -type f -name '*.cljs' | wc -l)"
echo "Squint files: $files"

# The order file of THIS module: <module folder>/java-classpath-order.txt, module folder = the parent of target
# (object_dir = <module>/target/squint-objects; the sources may live in a sibling folder)
module_dir="$(dirname "$(dirname "$object_dir")")"
order_file="$module_dir/java-classpath-order.txt"
echo "Squint order file: $( [ -f "$order_file" ] && echo own || echo missing ) $order_file"

# A short temporary tree (deep project folders can pass the Windows 260 character path limit)
short_tree="$(mktemp -d /tmp/squintXXXXXX)"
# SQUINT_KEEP=1 keeps the tree (development)
trap '[ -z "${SQUINT_KEEP:-}" ] && rm -rf "$short_tree"' EXIT
[ -n "${SQUINT_KEEP:-}" ] && echo "Squint tree: $short_tree"
flat="$short_tree/flat"
mkdir -p "$short_tree/runtime" "$short_tree/modules" "$short_tree/depsrc" "$short_tree/chosen" "$short_tree/units" "$short_tree/project" "$flat"
cp -R "$runtime_dir/." "$short_tree/runtime/"
[ -d "$dependency_dir/modules" ] && cp -R "$dependency_dir/modules/." "$short_tree/modules/"
# A dependency file outside modules/ that no module copy has is a jar from before the per-module layout: it fails
[ -d "$dependency_dir/src" ] && cp -R "$dependency_dir/src/." "$short_tree/depsrc/"
cp -R "$source_dir/." "$short_tree/project/"

# 1. the program folder
tree_out="$(java -Xmx512m "$(cygpath -w "$tree_tool")" "$(cygpath -w "$short_tree/modules")" "$(cygpath -w "$order_file")" \
    "$(cygpath -w "$short_tree/depsrc")" "$(cygpath -w "$short_tree/project")" "$(cygpath -w "$flat")" "$(cygpath -w "$short_tree/chosen")" "$(cygpath -w "$short_tree/units")" 2>&1 < /dev/null)"
tree_status=$?
tree_out="${tree_out//$'\r'/}"
echo "$tree_out" > "$object_dir/dependency-tree.txt"
echo "$tree_out" | grep -v '^Squint duplicate pick: ' | head -200
echo "Squint duplicate pick lines: $(echo "$tree_out" | grep -c '^Squint duplicate pick: ') (target/squint-objects/dependency-tree.txt)"
fallbacks="$(echo "$tree_out" | grep -c '^Squint duplicate fallback')"
duplicates="$(echo "$tree_out" | grep -c '^jcheck error: ')"
expected="$(echo "$tree_out" | grep -E '^jcheck expected static initializers: [0-9]+ of [0-9]+ namespaces$' | tail -1)"
[ -f "$flat/modules.txt" ] || failed "SquintDependencyTree wrote no modules.txt (exit $tree_status)"

cp "$runtime_dir/JR.cljs" "$flat/"
cp -R "$runtime_dir/macros" "$flat/"
cp "$(cygpath -u "$build_dir")/jcheck.cljs" "$flat/"
echo '{:paths ["macros"]}' > "$flat/squint.edn"
printf 'JR.cljs\njcheck.cljs\n' >> "$flat/compile.txt"

# 2. squint compile (in batches under the Windows command line limit)
compiled="$(cd "$flat" && xargs -r -a compile.txt -s 16000 "$node" "$(cygpath -w "$compiler")" compile 2>&1 < /dev/null)"
compile_status=$?
compile_errors="$(echo "$compiled" | grep -c -E 'Error while compiling|Error:' )"
[ "$compile_errors" = "0" ] && [ "$compile_status" != "0" ] && { echo "$compiled" | tail -5; compile_errors=1; }
echo "$compiled" | grep -E 'Error while compiling|Error:' | head -40 | sed 's/^/jcheck compile error: /'
(cd "$flat" && for f in *.mjs; do sed -i "s#from 'squint-cljs/#from '${core_url}#" "$f"; done)

# 3. the static check (over the chosen dependency units and the project units: one file per ns form)
(cd "$flat" && "$node" jcheck.mjs names > "$short_tree/names.txt" 2>&1 < /dev/null)
grep -q '^JR ' "$short_tree/names.txt" || { head -20 "$short_tree/names.txt"; failed "the runtime does not load"; }
checked="$(java -Dfile.encoding=UTF-8 "$checker" "$(cygpath -w "$short_tree/names.txt")" "$(cygpath -w "$short_tree/runtime")" "$(cygpath -w "$short_tree/chosen")" "$(cygpath -w "$short_tree/units")" 2>&1 < /dev/null)"
echo "$checked" | grep -E '^(jcheck|SquintChecker)' | sed "s#$(cygpath -w "$short_tree")##g" | head -200
checker_errors="$(echo "$checked" | grep -E '^SquintChecker errors: ' | tail -1 | sed 's/SquintChecker errors: //' | tr -d ' \r')"
[ -z "$checker_errors" ] && { echo "$checked" | head -20; checker_errors=1; }

# 4. load everything and run the project's static initializers
key="$(head -c 12 /dev/urandom | od -An -tx1 | tr -d ' \n')"
ran="$(cd "$flat" && timeout -k 10 "$run_timeout" "$node" jcheck.mjs run "$(cygpath -w "$flat/modules.txt")" "$(cygpath -w "$flat/project.txt")" "$key" 2>&1 < /dev/null)"
run_status=$?
ran="${ran//$'\r'/}"
echo "$ran" > "$object_dir/node.out"
echo "$ran" | grep -E '^jcheck' | grep -v -E '^jcheck (init errors|errors): ' | head -200
# Tier 3: every exception a static initializer left (reported and reset, not an error) reaches the Maven log
echo "$ran" | grep -E '^Squint static initializer [^ ]+ (left exception|linkage problem: )'

failures=()
[ "$fallbacks" != "0" ] && failures+=("$fallbacks duplicate fallbacks")
[ "$tree_status" != "0" ] && failures+=("SquintDependencyTree exit $tree_status")
[ "$duplicates" != "0" ] && failures+=("$duplicates project namespace errors")
[ "$compile_errors" != "0" ] && failures+=("$compile_errors compile errors")
[ "$checker_errors" != "0" ] && failures+=("$checker_errors SquintChecker errors")
{ [ "$run_status" = "124" ] || [ "$run_status" = "137" ]; } && failures+=("node timeout after $run_timeout s")
[ "$run_status" != "0" ] && failures+=("node exit $run_status")
summary="$(echo "$ran" | grep -E '^jcheck errors: ' | tail -1)"
[ "$summary" = "jcheck errors: 0" ] || failures+=("jcheck summary '${summary:-missing}'")
resets="$(echo "$ran" | grep -c -E '^Squint static initializer [^ ]+ left exception ')"
mapfile -t last_four < <(echo "$ran" | grep -v '^[[:space:]]*$' | tail -4)
coverage=""
initializers=""
left=""
if [ -z "$expected" ]; then
    failures+=("no expected initializer line")
elif [ "${#last_four[@]}" -ne 4 ] || [ "${last_four[3]}" != "Squint static initializers key: $key" ]; then
    failures+=("key line missing or not the last line")
elif [ "${last_four[1]}" != "jcheck init errors: 0" ]; then
    failures+=("init errors line '${last_four[1]}'")
elif ! [[ "${last_four[0]}" =~ ^Squint\ static\ initializers\ run:\ ([0-9]+)\ \(([0-9]+)\ left\ an\ exception\)$ ]]; then
    failures+=("count line missing or not the last but three line")
else
    initializers="${BASH_REMATCH[1]}"
    left="${BASH_REMATCH[2]}"
    [[ "$expected" =~ ^jcheck\ expected\ static\ initializers:\ ([0-9]+)\ of\ ([0-9]+)\ namespaces$ ]]
    want="${BASH_REMATCH[1]}"
    namespaces="${BASH_REMATCH[2]}"
    [ "$left" != "$resets" ] && failures+=("count line says $left left an exception, $resets reset lines")
    [ "$initializers" != "$want" ] && failures+=("count line says $initializers initializers, the project has $want")
    coverage="Squint coverage: $namespaces namespaces, $namespaces loaded, $want static initializers, $want run"
    [ "${last_four[2]}" = "$coverage" ] || failures+=("coverage line '${last_four[2]}' is not '$coverage'")
fi

# The project's sources and compiled modules (by relative path) go into the jar for the projects that depend on it
cp -R "$source_dir/." "$output_dir/modules/$artifact/"
project_count=0
while IFS=$'\t' read -r file ns kind jarname; do
    [ "$kind" = "project" ] || continue
    # Squint integration s2 (2026-12-27): a merged project namespace lists the jar names of all its units (a|b)
    IFS='|' read -r -a jarnames <<< "$jarname"
    for one in "${jarnames[@]}"; do
        project_count=$((project_count + 1))
        [ -f "$flat/$file.mjs" ] && cp "$flat/$file.mjs" "$output_dir/modules/$artifact/$one.mjs"
    done
done < "$flat/modules.txt"
jar_mjs="$(find "$output_dir/modules/$artifact" -type f -name '*.mjs' | wc -l)"
[ "$jar_mjs" != "$project_count" ] && failures+=("$jar_mjs compiled modules for the jar, $project_count project namespaces")

if [ "${#failures[@]}" -gt 0 ]; then
    echo "$ran" | grep -v -E '^(jcheck|Squint static initializer )' | tail -15 | while IFS= read -r l; do echo "node: $l"; done
    failed "$(IFS=';'; echo "${failures[*]}")"
fi
echo "$coverage"
echo "Squint static initializers key ok: $artifact"
echo "Squint checked: $artifact ($files files, $initializers static initializers, $left left an exception)"
exit 0
