;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2026 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.java.runtime.process.git

;;Do not use this instead just skip target, build, Application paths.
(ns GitProcessHelper (:require-macros [JR]))

(JR/register 'GitProcessHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GitProcessHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :trackedStrings nil)
    (JR/fset this :trackedStrings (JR/scall 'TrackedStrings :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GitProcessHelper/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_THIS_IS_SLOW (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_THIS_IS_SLOW "This is slow consider path exclusion instead")
        (JR/invoke @l_logUtil :jm_putF_3 @l_THIS_IS_SLOW this (JR/fget @l_commonStrings :CONSTRUCTOR)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GitProcessHelper)] (jinit_0 o) o))

    
(defn jm_trackedFiles_2 [this p_rootAsString p_pathspec]
  (let [ l_rootAsString (volatile! p_rootAsString) l_pathspec (volatile! p_pathspec)]
        (JR/invoke this :jm_trackedFiles_3 @l_rootAsString @l_pathspec ".java")))
(JR/signature 'GitProcessHelper :jm_trackedFiles_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_trackedFiles_2)

    
(defn jm_trackedFiles_3 [this p_rootAsString p_pathspec p_suffix]
  (let [ l_rootAsString (volatile! p_rootAsString) l_pathspec (volatile! p_pathspec) l_suffix (volatile! p_suffix) l_process (volatile! nil) l_output (volatile! nil) l_exitCode (volatile! nil) l_files (volatile! nil) l_start (volatile! nil) l_relativePath (volatile! nil) l_index (volatile! nil)]
        (vreset! l_process (JR/invoke (JR/invoke (ProcessBuilder/jnew_7 (JR/fget (JR/fget this :trackedStrings) :GIT_COMMAND) (JR/fget (JR/fget this :trackedStrings) :CHANGE_DIRECTORY_OPTION) @l_rootAsString (JR/fget (JR/fget this :trackedStrings) :LIST_FILES_COMMAND) (JR/fget (JR/fget this :trackedStrings) :SEP_BY_NULL_CHAR_INSTEAD_OF_NEW_LINE) (JR/fget (JR/fget this :trackedStrings) :PATHSPEC_SEPARATOR) @l_pathspec) :jm_redirectError_1 (JR/fget (JR/sget 'ProcessBuilder "Redirect") :INHERIT)) :jm_start_0))
        (vreset! l_output (JR/invoke (JR/invoke @l_process :jm_getInputStream_0) :jm_readAllBytes_0))
        (vreset! l_exitCode (JR/invoke @l_process :jm_waitFor_0))
        (if (not (== @l_exitCode 0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.IllegalStateException (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "git ls-files failed for ") :jm_append_1 @l_rootAsString) :jm_append_1 " with exit code ") :jm_appendint_1 @l_exitCode))))))
        (vreset! l_files (JR/jvm-new java.util.ArrayList))
        (vreset! l_start 0)
        (vreset! l_relativePath nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_output)) (do (JR/vinc l_index 1 :int false))
            (if (== (JR/aget* @l_output @l_index) 0)
                (do
                (vreset! l_relativePath (JR/new-string @l_output @l_start (int (JR/unchecked-subtract @l_index @l_start)) java.nio.charset.StandardCharsets/UTF_8))
                (if (JR/invoke @l_relativePath :jm_endsWith_1 @l_suffix)
                    (do
                    (JR/invoke @l_files :jm_add_1 @l_relativePath)))
                (vreset! l_start (int (JR/unchecked-add @l_index 1)))))))
        @l_files))
(JR/signature 'GitProcessHelper :jm_trackedFiles_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_trackedFiles_3)

    
(defn jm_isTracked_1 [this p_file]
  (let [ l_file (volatile! p_file) l_nativeFile (volatile! nil) l_parentFile (volatile! nil) l_process (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_nativeFile (JR/scall 'AbFileNativeUtil :jm_get_1 @l_file))
            (vreset! l_parentFile (JR/invoke @l_nativeFile :jm_getParentFile_0))
            (vreset! l_process (JR/invoke (JR/invoke (ProcessBuilder/jnew_7 (JR/fget (JR/fget this :trackedStrings) :GIT_COMMAND) (JR/fget (JR/fget this :trackedStrings) :CHANGE_DIRECTORY_OPTION) (JR/invoke @l_parentFile :jm_getPath_0) (JR/fget (JR/fget this :trackedStrings) :LIST_FILES_COMMAND) (JR/fget (JR/fget this :trackedStrings) :ERROR_UNMATCH_OPTION) (JR/fget (JR/fget this :trackedStrings) :PATHSPEC_SEPARATOR) (JR/invoke @l_nativeFile :jm_getName_0)) :jm_redirectErrorStream_1 true) :jm_start_0))
            (JR/invoke (JR/invoke @l_process :jm_getInputStream_0) :jm_readAllBytes_0)
            (JR/jreturn (JR/eq (JR/invoke @l_process :jm_waitFor_0) 0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'GitProcessHelper :jm_isTracked_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_isTracked_1)



