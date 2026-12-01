;; Generated Code Do Not Modify
;; package org.allbinary.logic.system.os.env

(ns RuntimeEnvironmentVariables (:require-macros [JR]))

(JR/register 'RuntimeEnvironmentVariables nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RuntimeEnvironmentVariables)] (jinit_0 o) o))

    
(defn jm_getTest1_0 [this]
  (let []
        (java.lang.System/getProperty "java.java.home")))

    
(defn jm_getVariable_1 [this p_var]
  (let [ l_var (volatile! p_var) l_environmentVariables (volatile! nil)]
        (vreset! l_environmentVariables (JR/invoke this :jm_get_0))
        (JR/invoke @l_environmentVariables :jm_getProperty_1 @l_var)))
(JR/signature 'RuntimeEnvironmentVariables :jm_getVariable_1 "Ljava/lang/String;" 'jm_getVariable_1)

    
(defn jm_get_0 [this]
  (let [ l_process (volatile! nil) l_environmentVariables (volatile! nil) l_operatingSystemInterface (volatile! nil) l_osName (volatile! nil) l_linuxCommand (volatile! nil) l_windowsCommand (volatile! nil) l_solarisCommand (volatile! nil) l_operatingSystems (volatile! nil) l_processInputStreamReader (volatile! nil) l_bufferedReader (volatile! nil) l_keyValuePair (volatile! nil) l_index (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_process nil)
            (vreset! l_environmentVariables (JR/jvm-new java.util.Properties))
            (vreset! l_operatingSystemInterface (JR/invoke (JR/scall 'OperatingSystemFactory :jm_getInstance_0) :jm_getOperatingSystemInstance_0))
            (vreset! l_osName (JR/invoke @l_operatingSystemInterface :jm_getName_0))
            (vreset! l_linuxCommand "env")
            (vreset! l_windowsCommand "cmd.exe /c set")
            (vreset! l_solarisCommand @l_linuxCommand)
            (vreset! l_operatingSystems (JR/scall 'OperatingSystems :jm_getInstance_0))
            (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :LINUX)) 0)
                (do
                (vreset! l_process (JR/invoke (java.lang.Runtime/getRuntime) :jm_exec_1 @l_linuxCommand)))
                (if (>= (JR/invoke @l_osName :jm_indexOf_1 (JR/fget @l_operatingSystems :WINDOWS)) 0)
                (do
                (vreset! l_process (JR/invoke (java.lang.Runtime/getRuntime) :jm_exec_1 @l_windowsCommand)))
                (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :SOLARIS)) 0)
                (do
                (vreset! l_process (JR/invoke (java.lang.Runtime/getRuntime) :jm_exec_1 @l_solarisCommand)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception))))))
            (vreset! l_processInputStreamReader (JR/jvm-new java.io.InputStreamReader (JR/invoke @l_process :jm_getInputStream_0)))
            (vreset! l_bufferedReader (JR/jvm-new java.io.BufferedReader @l_processInputStreamReader))
            (vreset! l_keyValuePair nil)
            (JR/jwhile false false (some? (vreset! l_keyValuePair (JR/invoke @l_bufferedReader :jm_readLine_0)))
                (vreset! l_index (JR/invoke @l_keyValuePair :jm_indexOf_1 \=))
                (vreset! l_key (JR/invoke @l_keyValuePair :jm_substring_2 0 @l_index))
                (vreset! l_value (JR/invoke @l_keyValuePair :jm_substring_1 (int (JR/unchecked-add @l_index 1))))
                (JR/invoke @l_environmentVariables :jm_put_2 @l_key @l_value))
            (JR/jreturn @l_environmentVariables))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "get()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getTempDir_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "java.io.tmpdir")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getTempDir()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getLibraryPath_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "java.library.path")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getLibraryPath()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getClassPath_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "java.class.path")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getClassPath()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_updateLibraryPath_1 [this p_libPath]
  (let [ l_libPath (volatile! p_libPath) l_existingPath (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_existingPath (JR/invoke this :jm_getLibraryPath_0))
            (java.lang.System/setProperty "java.library.path" (str (JR/s (str (JR/s @l_libPath) (JR/s ":"))) (JR/s @l_existingPath))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "updateLibraryPath()" @l_e)))) :else (throw jt)))))))
(JR/signature 'RuntimeEnvironmentVariables :jm_updateLibraryPath_1 "Ljava/lang/String;" 'jm_updateLibraryPath_1)

    
(defn jm_getUserHome_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "user.home")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getUserHome()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getUserDir_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "user.dir")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getUserDir()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_set_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            nil)
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "get()" @l_e)))) :else (throw jt)))))))

    
(defn jm_setVariable_2 [this p_var p_val]
  (let [ l_var (volatile! p_var) l_val (volatile! p_val) l_process (volatile! nil) l_operatingSystemInterface (volatile! nil) l_operatingSystems (volatile! nil) l_osName (volatile! nil) l_windowsCommand (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_process nil)
            (vreset! l_operatingSystemInterface (JR/invoke (JR/scall 'OperatingSystemFactory :jm_getInstance_0) :jm_getOperatingSystemInstance_0))
            (vreset! l_operatingSystems (JR/scall 'OperatingSystems :jm_getInstance_0))
            (vreset! l_osName (JR/invoke @l_operatingSystemInterface :jm_getName_0))
            (vreset! l_windowsCommand (str (JR/s (str (JR/s (str (JR/s "cmd.exe /c set") (JR/s @l_var))) (JR/s "="))) (JR/s @l_val)))
            (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :LINUX)) 0)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception)))
                (if (>= (JR/invoke @l_osName :jm_indexOf_1 (JR/fget @l_operatingSystems :WINDOWS)) 0)
                (do
                (vreset! l_process (JR/invoke (java.lang.Runtime/getRuntime) :jm_exec_1 @l_windowsCommand)))
                (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :SOLARIS)) 0)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception)))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :OSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setVariable()" @l_e)))) :else (throw jt)))))))
(JR/signature 'RuntimeEnvironmentVariables :jm_setVariable_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_setVariable_2)



