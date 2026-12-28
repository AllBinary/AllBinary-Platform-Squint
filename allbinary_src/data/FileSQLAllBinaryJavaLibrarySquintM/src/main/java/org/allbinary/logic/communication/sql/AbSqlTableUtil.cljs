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
;; package org.allbinary.logic.communication.sql

(ns AbSqlTableUtil (:require-macros [JR]))

(JR/register 'AbSqlTableUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbSqlTableUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :EXTENSION nil)
  (JR/fdefault this :END nil)
  (JR/fdefault this :SAVING_BACKUP_PATH nil)
  (JR/fdefault this :FILE_LABEL nil)
  (JR/fdefault this :METHOD_RESTORE_TABLE nil)
  (JR/fdefault this :METHOD_BACKUP_TABLE nil)
  (JR/fdefault this :METHOD_BACKUP_FILE nil)
  (JR/fdefault this :METHOD_GET_OUTPUT_STREAM nil)
  (JR/fdefault this :TABLE_CREATION_SUCCESS nil)
  (JR/fdefault this :DROPPED_SUCCESS nil)
  (JR/fdefault this :SAVING nil)
  (JR/fdefault this :APPENDING nil)
  (JR/fdefault this :TABLE_LABEL nil)
  (JR/fdefault this :BACKUP_SUCCESS nil)
  (JR/fdefault this :ERROR_CREATING nil)
  (JR/fdefault this :TOTAL_LABEL nil)
  (JR/fdefault this :SECTION_LABEL nil)
  (JR/fdefault this :DASH nil)
  (JR/fdefault this :PORTION_RESTORED nil)
  (JR/fdefault this :specialCharArray nil)
  (JR/fdefault this :NEW_LINE nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :sqlStrings nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :EXTENSION ".adb")
    (JR/fset this :END "')\n")
    (JR/fset this :SAVING_BACKUP_PATH "Saving Backup: Path: ")
    (JR/fset this :FILE_LABEL " File: ")
    (JR/fset this :METHOD_RESTORE_TABLE "restoreTable()")
    (JR/fset this :METHOD_BACKUP_TABLE "backupTable()")
    (JR/fset this :METHOD_BACKUP_FILE "backupFile()")
    (JR/fset this :METHOD_GET_OUTPUT_STREAM "getOutputStream()")
    (JR/fset this :TABLE_CREATION_SUCCESS "Table Creation Successful: ")
    (JR/fset this :DROPPED_SUCCESS " Dropped Successfully")
    (JR/fset this :SAVING "Saving: ")
    (JR/fset this :APPENDING "Appending: ")
    (JR/fset this :TABLE_LABEL "Table: ")
    (JR/fset this :BACKUP_SUCCESS " Backup Success")
    (JR/fset this :ERROR_CREATING "Error Creating: ")
    (JR/fset this :TOTAL_LABEL " Total: ")
    (JR/fset this :SECTION_LABEL " Section: ")
    (JR/fset this :DASH " - ")
    (JR/fset this :PORTION_RESTORED " Portion Restored")
    (JR/fset this :specialCharArray (JR/afrom "CHAR" 1 [\newline \formfeed \return]))
    (JR/fset this :NEW_LINE "\\n")
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :sqlStrings (JR/scall 'SqlStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AbSqlTableUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbSqlTableUtil/jstatic_instance)))

    
(defn jm_getOutputStream_2 [this p_backupPath p_tableName]
  (let [ l_backupPath p_backupPath l_tableName p_tableName l_fileName (volatile! nil) l_backupFilePath (volatile! nil) l_backupFile (volatile! nil) l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_fileName (str (JR/s l_tableName) (JR/s (JR/fget this :EXTENSION))))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SAVING)) (JR/s l_tableName)) this (JR/fget this :METHOD_GET_OUTPUT_STREAM))))
                (vreset! l_backupFilePath (AbPath/jnew_2 l_backupPath @l_fileName))
                (vreset! l_backupFile (JR/scall 'AbFile :jm_createAbFile_1 @l_backupFilePath))
                (if (JR/invoke @l_backupFile :jm_exists_0)
                    (do
                    (AbSqlTableUtil/jm_backupFile_3 this @l_backupFilePath l_backupPath l_tableName)
                    (JR/invoke @l_backupFile :jm_delete_0)))
                (JR/invoke @l_backupFile :jm_createNewFile_0)
                (vreset! l_outputStream (AbFileOutputStream/jnew_1 @l_backupFile))
                (JR/jreturn @l_outputStream))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Create File" this (JR/fget this :METHOD_GET_OUTPUT_STREAM) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'AbSqlTableUtil :jm_getOutputStream_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getOutputStream_2)

    
(defn jm_backupFile_3 [this p_path p_backupPath p_tableName]
  (let [ l_path p_path l_backupPath p_backupPath l_tableName p_tableName l_calendar (volatile! nil) l_timeLong (volatile! nil) l_time (volatile! nil) l_stringBuffer (volatile! nil) l_fileName (volatile! nil) l_backupAbPath (volatile! nil) l_backupFileBak (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_calendar (java.util.Calendar/getInstance))
                (vreset! l_timeLong (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))
                (vreset! l_time (JR/to-string-of @l_timeLong))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (vreset! l_fileName (str (JR/s l_tableName) (JR/s (JR/fget this :EXTENSION))))
                (JR/invoke @l_stringBuffer :jm_append_1 l_backupPath)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_time)
                (vreset! l_backupAbPath (AbPath/jnew_1 (JR/to-string-of @l_stringBuffer)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SAVING_BACKUP_PATH))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_backupAbPath :jm_toFileSystemString_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :FILE_LABEL))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_BACKUP_FILE))))
                (JR/scall 'Directory :jm_create_1 @l_backupAbPath)
                (vreset! l_backupFileBak (JR/scall 'AbFile :jm_createAbFile_1 (JR/invoke @l_backupAbPath :jm_toFileSystemString_0)))
                (JR/invoke @l_backupFileBak :jm_createNewFile_0)
                (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_copy_2 l_path @l_backupAbPath)
                (JR/jreturn true))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :METHOD_BACKUP_FILE) @l_e)))
                (JR/jreturn false)) :else (throw jt)))))))))
(JR/signature 'AbSqlTableUtil :jm_backupFile_3 "Lorg/allbinary/logic/io/path/AbPath;Ljava/lang/String;Ljava/lang/String;" 'jm_backupFile_3)

    
(defn jm_convertNewLines_1 [this p_value]
  (let [ l_value p_value l_stringBuffer (volatile! nil) l_index (volatile! nil) l_lastIndex (volatile! nil) l_nextLine (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_index 0)
        (vreset! l_lastIndex 0)
        (JR/jwhile true false (< @l_index (JR/slength l_value))
            (vreset! l_index (JR/invoke l_value :jm_indexOf_2 (JR/aget* (JR/fget this :specialCharArray) 0) @l_lastIndex))
            (if (not (== @l_index (int (JR/unchecked-negate (JR/c2i 1)))))
                (do
                (vreset! l_nextLine (JR/invoke l_value :jm_substring_2 @l_lastIndex (int (JR/unchecked-subtract @l_index 1))))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_nextLine)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NEW_LINE))
                (vreset! l_lastIndex (int (JR/unchecked-add @l_index 1))))
                (do
                (JR/jbreak))))
        (if (< @l_lastIndex (JR/slength l_value))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke l_value :jm_substring_2 @l_lastIndex (JR/slength l_value)))))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'AbSqlTableUtil :jm_convertNewLines_1 "Ljava/lang/String;" 'jm_convertNewLines_1)

    
(defn jm_backupTable_1 [this p_abSqlTable]
  (let [ l_abSqlTable p_abSqlTable l_tableName (volatile! nil) l_count (volatile! nil) l_sqlStatement (volatile! nil) l_path (volatile! nil) l_rset (volatile! nil) l_rsmd (volatile! nil) l_colNum (volatile! nil) l_QUERY_START (volatile! nil) l_stringBuffer (volatile! nil) l_outputStream (volatile! nil) l_value (volatile! nil) l_i (volatile! nil) l_sqlStatementLine (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_tableName (JR/invoke l_abSqlTable :jm_getTableName_0))
            (try (do
                (vreset! l_count 0)
                (vreset! l_sqlStatement (str (JR/s (JR/fget (JR/fget this :sqlStrings) :SELECT_ALL_FROM)) (JR/s @l_tableName)))
                (vreset! l_path (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :BACKUP_PATH))))
                (if (not (JR/scall 'Directory :jm_create_1 (AbPath/jnew_1 @l_path)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :ERROR_CREATING)) (JR/s @l_path)) this (JR/fget this :METHOD_BACKUP_TABLE))))))
                (vreset! l_rset (JR/invoke l_abSqlTable :jm_executeSQLStatement_1 @l_sqlStatement))
                (vreset! l_rsmd (JR/invoke @l_rset :jm_getMetaData_0))
                (vreset! l_colNum (JR/invoke @l_rsmd :jm_getColumnCount_0))
                (vreset! l_QUERY_START (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/jvm-new java.lang.StringBuilder) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :INSERT_INTO)) :jm_append_1 @l_tableName) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :VALUES))))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (vreset! l_outputStream (AbSqlTableUtil/jm_getOutputStream_2 this @l_path @l_tableName))
                (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_QUERY_START)
                    (do (vreset! l_i 1)
                        (JR/jfor false false (< @l_i @l_colNum) (do (JR/vinc l_i 1 :int false))
                        (vreset! l_value (JR/invoke @l_rset :jm_getString_1 @l_i))
                        (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlTableUtil/jm_convertNewLines_1 this @l_value))
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SINGLE_QUOTE_COMMA_SEP))))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_rset :jm_getString_1 @l_colNum))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :END))
                    (vreset! l_sqlStatementLine (JR/to-string-of @l_stringBuffer))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :APPENDING)) (JR/s @l_sqlStatementLine)) this (JR/fget this :METHOD_BACKUP_TABLE))))
                    (JR/invoke @l_outputStream :jm_write_1 (JR/invoke @l_sqlStatementLine :jm_getBytes_0)))
                (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_outputStream)
                (JR/jreturn (str (JR/s (str (JR/s (JR/fget this :TABLE_LABEL)) (JR/s @l_tableName))) (JR/s (JR/fget this :BACKUP_SUCCESS)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Backup Table Failed\nSQL Statement" this (JR/fget this :METHOD_BACKUP_TABLE) @l_e)))
                (JR/jreturn (str (JR/s (str (JR/s (JR/fget this :TABLE_LABEL)) (JR/s @l_tableName))) (JR/s " Backup Failed")))) :else (throw jt)))))))))
(JR/signature 'AbSqlTableUtil :jm_backupTable_1 "Lorg/allbinary/logic/communication/sql/AbSqlTable;" 'jm_backupTable_1)

    
(defn jm_restoreTable_2 [this p_abSqlTable p_portion]
  (let [ l_abSqlTable p_abSqlTable l_portion p_portion l_tableName (volatile! nil) l_path (volatile! nil) l_current (volatile! nil) l_backupFile (volatile! nil) l_bufferedLineReader (volatile! nil) l_size (volatile! nil) l_section (volatile! nil) l_start (volatile! nil) l_end (volatile! nil) l_stringBuffer (volatile! nil) l_line (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_tableName (JR/invoke l_abSqlTable :jm_getTableName_0))
            (try (do
                (vreset! l_path (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :BACKUP_PATH))))
                (vreset! l_current (JR/invoke (JR/invoke l_portion :jm_getCurrent_0) :jm_intValue_0))
                (if (== @l_current 0)
                    (do
                    (if (JR/scall 'Directory :jm_create_1 (AbPath/jnew_1 @l_path))
                        (do
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :ERROR_CREATING)) (JR/s @l_path)) this (JR/fget this :METHOD_RESTORE_TABLE))))))))
                (vreset! l_backupFile (JR/scall 'AbFile :jm_createAbFile_2 @l_path (str (JR/s @l_tableName) (JR/s (JR/fget this :EXTENSION)))))
                (vreset! l_bufferedLineReader (BufferedLineReader/jnew_1 @l_backupFile))
                (vreset! l_size (JR/invoke @l_bufferedLineReader :jm_getSize_0))
                (vreset! l_section (JR/unchecked-add (JR/ldiv @l_size (JR/invoke (JR/invoke l_portion :jm_getTotal_0) :jm_intValue_0)) 1))
                (vreset! l_start (JR/unchecked-multiply @l_section @l_current))
                (vreset! l_end (JR/unchecked-add @l_start @l_section))
                (if (> @l_end @l_size)
                    (do
                    (vreset! l_end @l_size)))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TOTAL_LABEL))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_size)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SECTION_LABEL))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_start)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :DASH))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_end)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_RESTORE_TABLE))))
                (JR/invoke @l_bufferedLineReader :jm_readUpToLines_1 @l_start)
                (vreset! l_line (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
                (JR/jwhile false false (and (< (JR/invoke @l_bufferedLineReader :jm_getCurrent_0) @l_end) (JR/invoke @l_bufferedLineReader :jm_ready_0))
                    (vreset! l_line (JR/invoke @l_bufferedLineReader :jm_readLine_0))
                    (if (> (JR/slength @l_line) 1)
                        (do
                        (JR/invoke l_abSqlTable :jm_executeSQLStatement_1 @l_line))))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TABLE_LABEL))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_tableName)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :PORTION_RESTORED))
                (JR/jreturn (JR/to-string-of @l_stringBuffer)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Restore Table Failed\nSQL Statement" this (JR/fget this :METHOD_RESTORE_TABLE) @l_e)))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TABLE_LABEL))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_tableName)
                (JR/invoke @l_stringBuffer :jm_append_1 " Restoration Failed")
                (JR/jreturn (JR/to-string-of @l_stringBuffer))) :else (throw jt)))))))))
(JR/signature 'AbSqlTableUtil :jm_restoreTable_2 "Lorg/allbinary/logic/communication/sql/AbSqlTable;Lorg/allbinary/business/installer/Portion;" 'jm_restoreTable_2)



