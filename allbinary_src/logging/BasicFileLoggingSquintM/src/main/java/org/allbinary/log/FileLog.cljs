;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.log

(ns FileLog (:require-macros [JR]))

(JR/register 'FileLog nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_stringUtil (atom nil))
(def jsv_logLength (atom 0))
(def jsv_logPath (atom nil))
(def jsv_extension (atom nil))
(def jsv_fileName (atom nil))
(def jsv_backupFileName (atom nil))
(def jsv_ORG_ALLBINARY (atom nil))
(def jsv_firstTime (atom false))
(def jsv_logFile (atom nil))
(def jsv_logFileBak (atom nil))
(def jsv_fileOut (atom nil))
(def jsv_backupIndex (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_stringUtil [] (JR/ensure-init jclinit-state jclinit) @jsv_stringUtil)
(defn jstatic_set_stringUtil [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_stringUtil v))
(defn jstatic_logLength [] (JR/ensure-init jclinit-state jclinit) @jsv_logLength)
(defn jstatic_set_logLength [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_logLength v))
(defn jstatic_logPath [] (JR/ensure-init jclinit-state jclinit) @jsv_logPath)
(defn jstatic_set_logPath [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_logPath v))
(defn jstatic_extension [] (JR/ensure-init jclinit-state jclinit) @jsv_extension)
(defn jstatic_set_extension [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_extension v))
(defn jstatic_fileName [] (JR/ensure-init jclinit-state jclinit) @jsv_fileName)
(defn jstatic_set_fileName [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_fileName v))
(defn jstatic_backupFileName [] (JR/ensure-init jclinit-state jclinit) @jsv_backupFileName)
(defn jstatic_set_backupFileName [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_backupFileName v))
(defn jstatic_ORG_ALLBINARY [] (JR/ensure-init jclinit-state jclinit) @jsv_ORG_ALLBINARY)
(defn jstatic_set_ORG_ALLBINARY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORG_ALLBINARY v))
(defn jstatic_firstTime [] (JR/ensure-init jclinit-state jclinit) @jsv_firstTime)
(defn jstatic_set_firstTime [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_firstTime v))
(defn jstatic_logFile [] (JR/ensure-init jclinit-state jclinit) @jsv_logFile)
(defn jstatic_set_logFile [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_logFile v))
(defn jstatic_logFileBak [] (JR/ensure-init jclinit-state jclinit) @jsv_logFileBak)
(defn jstatic_set_logFileBak [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_logFileBak v))
(defn jstatic_fileOut [] (JR/ensure-init jclinit-state jclinit) @jsv_fileOut)
(defn jstatic_set_fileOut [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_fileOut v))
(defn jstatic_backupIndex [] (JR/ensure-init jclinit-state jclinit) @jsv_backupIndex)
(defn jstatic_set_backupIndex [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_backupIndex v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (JR/jvm-new java.lang.Object))
    (reset! jsv_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (reset! jsv_logLength 33000000)
    (reset! jsv_logPath "g:\\log\\")
    (reset! jsv_extension (JR/new-string "dat"))
    (reset! jsv_fileName (JR/new-string (str (JR/s "log.") (JR/s (FileLog/jstatic_extension)))))
    (reset! jsv_backupFileName (JR/invoke (FileLog/jstatic_fileName) :jm_concat_1 ".bak"))
    (reset! jsv_ORG_ALLBINARY "org.allbinary: ")
    (reset! jsv_firstTime true)
    (reset! jsv_logFile (JR/jvm-new java.io.File (FileLog/jstatic_logPath) (FileLog/jstatic_fileName)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FileLog)] (jinit_0 o) o))

    
(defn jm_createLogFile_0 []
  (let [this nil l_raFile (volatile! nil) l_canWrite (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (FileLog/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                (FileLog/jstatic_set_logFile (JR/jvm-new java.io.File (FileLog/jstatic_logPath) (FileLog/jstatic_fileName)))
                (if (not (FileLog/jstatic_firstTime))
                    (do
                    (FileLog/jstatic_set_fileOut (JR/jvm-new java.io.BufferedWriter (JR/jvm-new java.io.FileWriter (FileLog/jstatic_logFile)))))
                    (do
                    (FileLog/jstatic_set_firstTime false)
                    (vreset! l_raFile (JR/jvm-new java.io.RandomAccessFile (FileLog/jstatic_logFile) "rw"))
                    (JR/invoke @l_raFile :jm_seek_1 (JR/invoke @l_raFile :jm_length_0))
                    (FileLog/jstatic_set_fileOut (JR/jvm-new java.io.BufferedWriter (JR/jvm-new java.io.FileWriter (JR/invoke @l_raFile :jm_getFD_0))))))
                (vreset! l_canWrite (JR/invoke (FileLog/jstatic_logFile) :jm_canWrite_0))
                (JR/jreturn @l_canWrite))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/println* (str (JR/s "Error Creating Log: ") (JR/s @l_e)))
                (JR/jreturn false)) :else (throw jt)))))))))

    
(defn jm_createLogFileBackup_0 []
  (let [this nil l_stringMaker (volatile! nil) l_line (volatile! nil) l_tmpOut (volatile! nil) l_tmpIn (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (FileLog/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                (vreset! l_stringMaker (StringMaker/jnew_0))
                (FileLog/jstatic_set_logFileBak (JR/jvm-new java.io.File (FileLog/jstatic_logPath) (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (FileLog/jstatic_backupFileName)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :PERIOD)) :jm_appendint_1 (FileLog/jstatic_backupIndex)))))
                (JR/jwhile false false (JR/invoke (FileLog/jstatic_logFileBak) :jm_isFile_0)
                    (JR/ginc (fn [] (FileLog/jstatic_backupIndex)) (fn [v] (FileLog/jstatic_set_backupIndex v)) 1 :int false)
                    (JR/invoke @l_stringMaker :jm_delete_2 0 (JR/invoke @l_stringMaker :jm_length_0))
                    (FileLog/jstatic_set_logFileBak (JR/jvm-new java.io.File (FileLog/jstatic_logPath) (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (FileLog/jstatic_backupFileName)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :PERIOD)) :jm_appendint_1 (FileLog/jstatic_backupIndex))))))
                (vreset! l_line "")
                (vreset! l_tmpOut (JR/jvm-new java.io.BufferedWriter (JR/jvm-new java.io.FileWriter (FileLog/jstatic_logFileBak))))
                (vreset! l_tmpIn (JR/jvm-new java.io.BufferedReader (JR/jvm-new java.io.FileReader (FileLog/jstatic_logFile))))
                (JR/jwhile false false (JR/invoke @l_tmpIn :jm_ready_0)
                    (vreset! l_line (JR/invoke @l_tmpIn :jm_readLine_0))
                    (JR/invoke @l_tmpOut :jm_write_3 @l_line 0 (JR/slength @l_line))
                    (JR/invoke @l_tmpOut :jm_newLine_0))
                (JR/invoke @l_tmpOut :jm_flush_0)
                (JR/invoke @l_tmpOut :jm_close_0)
                (JR/invoke @l_tmpIn :jm_close_0)
                (JR/invoke (FileLog/jstatic_logFile) :jm_delete_0)
                (JR/jreturn true))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/println* (str (JR/s "Error Creating Backup: ") (JR/s @l_e)))
                (JR/jreturn false)) :else (throw jt)))))))))

    
(defn jm_put_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_ [p_specialMessage p_anyType p_functionName]
  (let [this nil l_specialMessage p_specialMessage l_anyType p_anyType l_functionName p_functionName](JR/method
        (JR/locking (FileLog/jstatic_CLASS_LOCK_OBJECT)
            (JR/jreturn (FileLog/jm_put_4 l_specialMessage l_anyType l_functionName nil))))))

(declare jm_put_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_ jm_put_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_)
(defn jm_put_3 [& jargs]
  (JR/overload "jm_put_3" [["Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;" jm_put_3_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_]["Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" jm_put_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_]] jargs jargs))

    
(defn jm_put_4_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_Ljava_lang_Throwable_ [p_specialMessage p_anyType p_functionName p_exception]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_anyType p_anyType l_functionName (volatile! p_functionName) l_exception p_exception l_length (volatile! nil) l_className (volatile! nil) l_message (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (FileLog/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                (if (= (FileLog/jstatic_firstTime) true)
                    (do
                    (FileLog/jm_createLogFileBackup_0)
                    (if (= (FileLog/jm_createLogFile_0) false)
                        (do
                        (JR/jreturn (JR/new-string "Log File Creation Error"))))))
                (vreset! l_length (JR/invoke (FileLog/jstatic_logFile) :jm_length_0))
                (if (> @l_length (FileLog/jstatic_logLength))
                    (do
                    (if (or (not (FileLog/jm_createLogFileBackup_0)) (= (FileLog/jm_createLogFile_0) false))
                        (do
                        (JR/jreturn (JR/new-string "Couldn't Create a Backup file"))))))
                (vreset! l_className (JR/new-string (JR/fget (FileLog/jstatic_stringUtil) :NULL_STRING)))
                (if (nil? @l_functionName)
                    (do
                    (vreset! l_functionName (JR/new-string (JR/fget (FileLog/jstatic_stringUtil) :NULL_STRING)))))
                (if (nil? @l_specialMessage)
                    (do
                    (vreset! l_specialMessage (JR/new-string (JR/fget (FileLog/jstatic_stringUtil) :NULL_STRING)))))
                (if (some? (JR/class-name l_anyType))
                    (do
                    (vreset! l_className (JR/new-string (JR/class-name l_anyType)))))
                (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_get_4 @l_className @l_functionName @l_specialMessage l_exception))
                (JR/invoke (FileLog/jstatic_fileOut) :jm_write_3 @l_message 0 (JR/slength @l_message))
                (JR/invoke (FileLog/jstatic_fileOut) :jm_newLine_0)
                (JR/invoke (FileLog/jstatic_fileOut) :jm_flush_0)
                (JR/jreturn (JR/new-string (str (JR/s (FileLog/jstatic_ORG_ALLBINARY)) (JR/s @l_message)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/jreturn (JR/new-string (str (JR/s "Error: ") (JR/s @l_e))))) :else (throw jt)))))))))

(declare jm_put_4_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_Ljava_lang_Throwable_ jm_put_4_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_Ljava_lang_Exception_)
(defn jm_put_4 [& jargs]
  (JR/overload "jm_put_4" [["Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Throwable;" jm_put_4_oLjava_lang_String_Ljava_lang_Object_Ljava_lang_String_Ljava_lang_Throwable_]["Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;" jm_put_4_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_Ljava_lang_Exception_]] jargs jargs))

    
(defn jm_put_3_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_ [p_specialMessage p_className p_functionName]
  (let [this nil l_specialMessage p_specialMessage l_className p_className l_functionName p_functionName](JR/method
        (JR/locking (FileLog/jstatic_CLASS_LOCK_OBJECT)
            (JR/jreturn (FileLog/jm_put_4 l_specialMessage l_className l_functionName nil))))))

    
(defn jm_put_4_oLjava_lang_String_Ljava_lang_String_Ljava_lang_String_Ljava_lang_Exception_ [p_specialMessage p_className p_functionName p_exception]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_className p_className l_functionName (volatile! p_functionName) l_exception p_exception l_length (volatile! nil) l_message (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (FileLog/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                (if (= (FileLog/jstatic_firstTime) true)
                    (do
                    (FileLog/jm_createLogFileBackup_0)
                    (if (= (FileLog/jm_createLogFile_0) false)
                        (do
                        (JR/jreturn (JR/new-string "Log File Creation Error"))))))
                (vreset! l_length (JR/invoke (FileLog/jstatic_logFile) :jm_length_0))
                (if (> @l_length (FileLog/jstatic_logLength))
                    (do
                    (if (or (not (FileLog/jm_createLogFileBackup_0)) (= (FileLog/jm_createLogFile_0) false))
                        (do
                        (JR/jreturn (JR/new-string "Couldn't Create a Backup file"))))))
                (if (nil? @l_functionName)
                    (do
                    (vreset! l_functionName (JR/new-string (JR/fget (FileLog/jstatic_stringUtil) :NULL_STRING)))))
                (if (nil? @l_specialMessage)
                    (do
                    (vreset! l_specialMessage (JR/new-string (JR/fget (FileLog/jstatic_stringUtil) :NULL_STRING)))))
                (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_get_4 l_className @l_functionName @l_specialMessage l_exception))
                (JR/invoke (FileLog/jstatic_fileOut) :jm_write_3 @l_message 0 (JR/slength @l_message))
                (JR/invoke (FileLog/jstatic_fileOut) :jm_newLine_0)
                (JR/invoke (FileLog/jstatic_fileOut) :jm_flush_0)
                (JR/jreturn (JR/new-string (str (JR/s (FileLog/jstatic_ORG_ALLBINARY)) (JR/s @l_message)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/jreturn (JR/new-string (str (JR/s "Error: ") (JR/s @l_e))))) :else (throw jt)))))))))

    
(defn jm_getFilePath_0 []
  (let [this nil]
        (str (JR/s (FileLog/jstatic_logPath)) (JR/s (FileLog/jstatic_fileName)))))



