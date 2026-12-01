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
;; package org.allbinary.logic.io.file

;;data/init/views/TestStore/template/type/genericTemplateObjectConfig.xml
(ns FileUtil (:require-macros [JR]))

(JR/register 'FileUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :directory nil)
  (JR/fdefault this :logConfigTypeFactory nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :streamUtil nil)
  (JR/fdefault this :WRITE_LABEL nil)
  (JR/fdefault this :DATA_LABEL nil)
  (JR/fdefault this :WRITE_METHOD nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
    (JR/fset this :logConfigTypeFactory (JR/scall 'LogConfigTypeFactory :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :streamUtil (JR/scall 'StreamUtil :jm_getInstance_0))
    (JR/fset this :WRITE_LABEL "Write file: ")
    (JR/fset this :DATA_LABEL " data: ")
    (JR/fset this :WRITE_METHOD "write")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FileUtil)] (jinit_0 o) o))

    
(defn jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_file_AbFile_ [this p_inputStream p_file]
  (let [ l_inputStream (volatile! p_inputStream) l_file (volatile! p_file) l_dataOutputStream (volatile! nil)]
        (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_file))
        (JR/invoke this :jm_write_2 @l_inputStream @l_dataOutputStream)))
(JR/signature 'FileUtil :jm_write_2 "Ljava/io/InputStream;Lorg/allbinary/logic/io/file/AbFile;" 'jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_file_AbFile_)

(declare jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_file_AbFile_ jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_AbDataOutputStream_ jm_write_2_oLjava_lang_String_Ljava_lang_String_)
(defn jm_write_2 [& jargs]
  (JR/overload "jm_write_2" [["Ljava/io/InputStream;Lorg/allbinary/logic/io/file/AbFile;" jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_file_AbFile_]["Ljava/io/InputStream;Lorg/allbinary/logic/io/AbDataOutputStream;" jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_AbDataOutputStream_]["Ljava/lang/String;Ljava/lang/String;" jm_write_2_oLjava_lang_String_Ljava_lang_String_]] (rest jargs) jargs))

    
(defn jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_AbDataOutputStream_ [this p_inputStream p_dataOutputStream]
  (let [ l_inputStream (volatile! p_inputStream) l_dataOutputStream (volatile! p_dataOutputStream)]
        (try (do
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_get_3 @l_inputStream @l_dataOutputStream (JR/anew "BYTE" 1 16384)))
            (JR/invoke @l_dataOutputStream :jm_flush_0))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataOutputStream)))))
(JR/signature 'FileUtil :jm_write_2 "Ljava/io/InputStream;Lorg/allbinary/logic/io/AbDataOutputStream;" 'jm_write_2_oLjava_io_InputStream_Lorg_allbinary_logic_io_AbDataOutputStream_)

    
(defn jm_write_3 [this p_inputStream p_dataOutputStream p_buffer]
  (let [ l_inputStream (volatile! p_inputStream) l_dataOutputStream (volatile! p_dataOutputStream) l_buffer (volatile! p_buffer)]
        (try (do
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_get_3 @l_inputStream @l_dataOutputStream @l_buffer))
            (JR/invoke @l_dataOutputStream :jm_flush_0))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataOutputStream)))))
(JR/signature 'FileUtil :jm_write_3 "Ljava/io/InputStream;Lorg/allbinary/logic/io/AbDataOutputStream;[B" 'jm_write_3)

    
(defn jm_copy_2_oLorg_allbinary_logic_io_AbFileInputStream_Lorg_allbinary_logic_io_AbDataOutputStream_ [this p_dataInputStream p_dataOutputStream]
  (let [ l_dataInputStream (volatile! p_dataInputStream) l_dataOutputStream (volatile! p_dataOutputStream)]
        (try (do
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_get_3 @l_dataInputStream @l_dataOutputStream (JR/anew "BYTE" 1 16384)))
            (JR/invoke @l_dataOutputStream :jm_flush_0))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataOutputStream)
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataInputStream)))))
(JR/signature 'FileUtil :jm_copy_2 "Lorg/allbinary/logic/io/AbFileInputStream;Lorg/allbinary/logic/io/AbDataOutputStream;" 'jm_copy_2_oLorg_allbinary_logic_io_AbFileInputStream_Lorg_allbinary_logic_io_AbDataOutputStream_)

(declare jm_copy_2_oLorg_allbinary_logic_io_AbFileInputStream_Lorg_allbinary_logic_io_AbDataOutputStream_ jm_copy_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_)
(defn jm_copy_2 [& jargs]
  (JR/overload "jm_copy_2" [["Lorg/allbinary/logic/io/AbFileInputStream;Lorg/allbinary/logic/io/AbDataOutputStream;" jm_copy_2_oLorg_allbinary_logic_io_AbFileInputStream_Lorg_allbinary_logic_io_AbDataOutputStream_]["Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;" jm_copy_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_]] (rest jargs) jargs))

    
(defn jm_fixPath_4 [this p_file p_path p_realPath p_cloud]
  (let [ l_file (volatile! p_file) l_path (volatile! p_path) l_realPath (volatile! p_realPath) l_cloud (volatile! p_cloud) l_beginIndex (volatile! nil) l_endIndex (volatile! nil) l_fixedPathString (volatile! nil) l_fixedPath (volatile! nil) l_string (volatile! nil) l_outPath (volatile! nil)]
        (vreset! l_beginIndex (int (JR/unchecked-add (JR/invoke (JR/invoke @l_file :jm_getPath_0) :jm_indexOf_1 @l_cloud) (JR/slength @l_cloud))))
        (vreset! l_endIndex (JR/invoke (JR/invoke @l_file :jm_getPath_0) :jm_indexOf_1 (JR/invoke @l_file :jm_getName_0)))
        (vreset! l_fixedPathString (str (JR/s (JR/invoke @l_realPath :jm_toFileSystemString_0)) (JR/s (JR/invoke (JR/invoke @l_file :jm_getPath_0) :jm_substring_2 @l_beginIndex @l_endIndex))))
        (vreset! l_fixedPath (AbPath/jnew_2 @l_fixedPathString (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke (JR/fget this :directory) :jm_create_1 @l_fixedPath)
        (vreset! l_string (JR/invoke @l_fixedPath :jm_toFileSystemString_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_string this "fixPath")))
        (vreset! l_outPath (AbPath/jnew_2 @l_string (JR/invoke @l_file :jm_getName_0)))
        @l_outPath))
(JR/signature 'FileUtil :jm_fixPath_4 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;Ljava/lang/String;" 'jm_fixPath_4)

    
(defn jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_Ljava_lang_String_ [this p_file p_path p_realPath p_cloud]
  (let [ l_file (volatile! p_file) l_path (volatile! p_path) l_realPath (volatile! p_realPath) l_cloud (volatile! p_cloud)]
        (JR/invoke this :jm_copyToCloud_6 @l_file @l_path @l_realPath @l_cloud false false)))
(JR/signature 'FileUtil :jm_copyToCloud_4 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;Ljava/lang/String;" 'jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_Ljava_lang_String_)

(declare jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_Ljava_lang_String_ jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_ZZ)
(defn jm_copyToCloud_4 [& jargs]
  (JR/overload "jm_copyToCloud_4" [["Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;Ljava/lang/String;" jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_Ljava_lang_String_]["Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;ZZ" jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_ZZ]] (rest jargs) jargs))

    
(defn jm_copyToCloud_6 [this p_file p_path p_realPath p_cloud p_overwriteNewer p_overwriteAll]
  (let [ l_file (volatile! p_file) l_path (volatile! p_path) l_realPath (volatile! p_realPath) l_cloud (volatile! p_cloud) l_overwriteNewer (volatile! p_overwriteNewer) l_overwriteAll (volatile! p_overwriteAll) l_outPath (volatile! nil) l_outFile (volatile! nil) l_stringBuffer (volatile! nil) l_dataOutputStream (volatile! nil) l_fileInputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outPath (JR/invoke this :jm_fixPath_4 @l_file @l_path @l_realPath @l_cloud))
            (vreset! l_outFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_outPath))
            (if (not (JR/invoke this :jm_copyPrepare_4 @l_file @l_outFile @l_overwriteNewer @l_overwriteAll))
                (do
                (JR/jreturn))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Out File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_outFile :jm_getPath_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " In File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getPath_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " to cloud.")
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyToCloud")))))
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_outFile))
            (vreset! l_fileInputStream (AbFileLocalInputStream/jnew_1 @l_file))
            (JR/invoke this :jm_copy_2 @l_fileInputStream @l_dataOutputStream))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILEERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Error Copying File File: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_file))
                (JR/invoke @l_stringBuffer :jm_append_1 " to cloud.")
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyToCloud" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'FileUtil :jm_copyToCloud_6 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;Ljava/lang/String;ZZ" 'jm_copyToCloud_6)

    
(defn jm_copyToCloud_2 [this p_file p_outFile]
  (let [ l_file (volatile! p_file) l_outFile (volatile! p_outFile)]
        (JR/invoke this :jm_copyToCloud_4 @l_file @l_outFile false false)))
(JR/signature 'FileUtil :jm_copyToCloud_2 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;" 'jm_copyToCloud_2)

    
(defn jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_ZZ [this p_file p_outFile p_overwriteNewer p_overwriteAll]
  (let [ l_file (volatile! p_file) l_outFile (volatile! p_outFile) l_overwriteNewer (volatile! p_overwriteNewer) l_overwriteAll (volatile! p_overwriteAll) l_stringBuffer (volatile! nil) l_dataOutputStream (volatile! nil) l_fileInputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (not (JR/invoke this :jm_copyPrepare_4 @l_file @l_outFile @l_overwriteNewer @l_overwriteAll))
                (do
                (JR/jreturn))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Out File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_outFile :jm_getPath_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " In File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getPath_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " to cloud.")
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyToCloud")))))
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_outFile))
            (vreset! l_fileInputStream (AbFileLocalInputStream/jnew_1 @l_file))
            (JR/invoke this :jm_copy_2 @l_fileInputStream @l_dataOutputStream))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILEERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Error Copying File File: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_file))
                (JR/invoke @l_stringBuffer :jm_append_1 " to cloud.")
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyToCloud" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'FileUtil :jm_copyToCloud_4 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;ZZ" 'jm_copyToCloud_4_oLorg_allbinary_logic_io_file_AbFile_Lorg_allbinary_logic_io_file_AbFile_ZZ)

    
(defn jm_copyPrepare_4 [this p_fromFile p_toFile p_overwriteNewer p_overwriteAll]
  (let [ l_fromFile (volatile! p_fromFile) l_toFile (volatile! p_toFile) l_overwriteNewer (volatile! p_overwriteNewer) l_overwriteAll (volatile! p_overwriteAll) l_stringBuffer (volatile! nil)](JR/method
        (if (JR/invoke @l_toFile :jm_exists_0)
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if @l_overwriteAll
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Overwriting File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_toFile :jm_getPath_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyFile")))
                (JR/invoke @l_toFile :jm_delete_0)
                (JR/invoke @l_toFile :jm_createNewFile_0))
                (if (and (< (JR/invoke @l_toFile :jm_lastModified_0) (JR/invoke @l_fromFile :jm_lastModified_0)) @l_overwriteNewer)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Newer by: ")
                    (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/unchecked-subtract (JR/invoke @l_fromFile :jm_lastModified_0) (JR/invoke @l_toFile :jm_lastModified_0)))
                    (JR/invoke @l_stringBuffer :jm_append_1 "ms ")
                    (JR/invoke @l_stringBuffer :jm_append_1 "Copying File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_toFile :jm_getPath_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyFile")))
                (JR/invoke @l_toFile :jm_delete_0)
                (JR/invoke @l_toFile :jm_createNewFile_0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "File Already Exists")
                    (if @l_overwriteNewer
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 " And Is Not Older"))
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 " And Not A In Overwrite Mode")))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :COLON_SEP))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_toFile :jm_getPath_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyFile")))
                (JR/jreturn false)))))
            (do
            (JR/invoke @l_toFile :jm_createNewFile_0)))
        true)))
(JR/signature 'FileUtil :jm_copyPrepare_4 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;ZZ" 'jm_copyPrepare_4)

    
(defn jm_copyFile_2 [this p_fromFile p_toFile]
  (let [ l_fromFile (volatile! p_fromFile) l_toFile (volatile! p_toFile)]
        (JR/invoke this :jm_copyFile_4 @l_fromFile @l_toFile false false)))
(JR/signature 'FileUtil :jm_copyFile_2 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;" 'jm_copyFile_2)

    
(defn jm_copyFile_4 [this p_fromFile p_toFile p_overwriteNewer p_overwriteAll]
  (let [ l_fromFile (volatile! p_fromFile) l_toFile (volatile! p_toFile) l_overwriteNewer (volatile! p_overwriteNewer) l_overwriteAll (volatile! p_overwriteAll) l_stringBuffer (volatile! nil) l_dataOutputStream (volatile! nil) l_fileInputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Copying ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke @l_fromFile :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " bytes from File: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fromFile :jm_getPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_toFile :jm_getPath_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyFile")))
            (if (not (JR/invoke this :jm_copyPrepare_4 @l_fromFile @l_toFile @l_overwriteNewer @l_overwriteAll))
                (do
                (JR/jreturn)))
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_toFile))
            (vreset! l_fileInputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_fromFile))
            (JR/invoke this :jm_copy_2 @l_fileInputStream @l_dataOutputStream))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILEERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Error Copying File fromFile: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_fromFile))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_toFile))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyFile" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'FileUtil :jm_copyFile_4 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;ZZ" 'jm_copyFile_4)

    
(defn jm_getNewDirectory_1 [p_fromFile]
  (let [this nil l_fromFile (volatile! p_fromFile) l_newDirectory (volatile! nil) l_separatorChar (volatile! nil) l_lastIndex (volatile! nil)]
        (vreset! l_newDirectory (JR/invoke @l_fromFile :jm_getPath_0))
        (vreset! l_separatorChar (JR/fget (JR/scall 'FilePathData :jm_getInstance_0) :PATH_START))
        (if (JR/invoke (JR/scall 'AbIOSystem :jm_getInstance_0) :jm_isType_1 "com.vobject.appengine.java.io")
            (do
            (vreset! l_separatorChar (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))))
        (vreset! l_lastIndex (JR/invoke @l_newDirectory :jm_lastIndexOf_1 @l_separatorChar))
        (if (>= @l_lastIndex (JR/slength @l_newDirectory))
            (do
            (vreset! l_newDirectory (JR/invoke @l_newDirectory :jm_substring_2 0 (int (JR/unchecked-subtract (JR/slength @l_newDirectory) 1))))
            (vreset! l_lastIndex (JR/invoke @l_newDirectory :jm_lastIndexOf_1 @l_separatorChar))))
        (JR/invoke @l_newDirectory :jm_substring_2 @l_lastIndex (JR/slength @l_newDirectory))))

    
(defn jm_copyDirectoryPortion_6 [this p_fromDirectoryAbPath p_toDirectoryAbPath p_overwriteNewer p_overwriteAll p_current p_total]
  (let [ l_fromDirectoryAbPath (volatile! p_fromDirectoryAbPath) l_toDirectoryAbPath (volatile! p_toDirectoryAbPath) l_overwriteNewer (volatile! p_overwriteNewer) l_overwriteAll (volatile! p_overwriteAll) l_current (volatile! p_current) l_total (volatile! p_total) l_file (volatile! nil) l_fileList (volatile! nil) l_size (volatile! nil) l_stringBuffer (volatile! nil) l_portion (volatile! nil) l_start (volatile! nil) l_end (volatile! nil) l_nextFile (volatile! nil) l_path (volatile! nil) l_beginIndex (volatile! nil) l_newPath (volatile! nil) l_toFile (volatile! nil) l_index (volatile! nil)]
        (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_fromDirectoryAbPath))
        (if (not (JR/invoke @l_file :jm_isDirectory_0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Not a directory: ") (JR/s (JR/invoke @l_file :jm_getPath_0)))))))
        (vreset! l_fileList (JR/invoke (JR/fget this :directory) :jm_search_2 @l_file true))
        (vreset! l_size (JR/invoke @l_fileList :jm_size_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Searched: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Total: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_size)
        (vreset! l_portion (int (JR/unchecked-add (JR/idiv @l_size @l_total) 1)))
        (vreset! l_start (JR/imul @l_portion @l_current))
        (vreset! l_end (int (JR/unchecked-add @l_start @l_portion)))
        (if (> @l_end @l_size)
            (do
            (vreset! l_end @l_size)))
        (JR/invoke @l_stringBuffer :jm_append_1 " Section: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_start)
        (JR/invoke @l_stringBuffer :jm_append_1 " - ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_end)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copySomeFilesToDirectory()")))
        (vreset! l_nextFile nil)
        (do (vreset! l_index @l_start)
            (JR/jfor false false (< @l_index @l_end) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextFile (JR/invoke @l_fileList :jm_get_1 @l_index))
            (if (JR/invoke @l_nextFile :jm_isDirectory_0)
                (do
                nil)
                (do
                (vreset! l_path (JR/invoke (AbPath/jnew_2 (JR/invoke @l_nextFile :jm_getPath_0) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) :jm_getPath_0))
                (vreset! l_beginIndex (JR/invoke (JR/invoke @l_fromDirectoryAbPath :jm_getPath_0) :jm_length_0))
                (if (< (JR/invoke @l_path :jm_indexOf_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) 0)
                    (do
                    (vreset! l_beginIndex (int (JR/unchecked-subtract @l_beginIndex (JR/invoke (JR/invoke (AbPath/jnew_2 (JR/scall 'URLGLOBALS :jm_getWebappPath_0) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) :jm_getPath_0) :jm_length_0))))))
                (vreset! l_newPath (str (JR/s (JR/invoke @l_toDirectoryAbPath :jm_toFileSystemString_0)) (JR/s (JR/invoke @l_path :jm_substring_1 @l_beginIndex))))
                (vreset! l_toFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (AbPath/jnew_2 @l_newPath (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
                (JR/invoke this :jm_copyFile_4 @l_nextFile @l_toFile @l_overwriteNewer @l_overwriteAll)))))))
(JR/signature 'FileUtil :jm_copyDirectoryPortion_6 "Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;ZZII" 'jm_copyDirectoryPortion_6)

    
(defn jm_copyDirectory_2 [this p_fromFile p_to]
  (let [ l_fromFile (volatile! p_fromFile) l_to (volatile! p_to) l_stringBuffer (volatile! nil) l_newDirectory (volatile! nil) l_newDirectoryAbPath (volatile! nil) l_fileArray (volatile! nil) l_size (volatile! nil) l_file (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Copying Directory from: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fromFile :jm_getPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_to :jm_getPath_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyDirectory")))
            (vreset! l_newDirectory (FileUtil/jm_getNewDirectory_1 @l_fromFile))
            (vreset! l_newDirectoryAbPath (AbPath/jnew_2 (str (JR/s (str (JR/s (JR/invoke @l_to :jm_getPath_0)) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)))) (JR/s @l_newDirectory)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (if (not (JR/invoke (JR/fget this :directory) :jm_create_1 @l_newDirectoryAbPath))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Failed to create directory: ") (JR/s @l_newDirectoryAbPath))))))
            (vreset! l_fileArray (JR/scall 'FileWrapperUtil :jm_wrapFiles_1 (JR/invoke @l_fromFile :jm_listFiles_0)))
            (vreset! l_size (JR/alen @l_fileArray))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Copying ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 @l_size)
                (JR/invoke @l_stringBuffer :jm_append_1 " files from: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fromFile :jm_getPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_to :jm_getPath_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyDirectory")))
            (vreset! l_file nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_file (JR/aget* @l_fileArray @l_index))
                (if (JR/invoke @l_file :jm_isFile_0)
                    (do
                    (JR/invoke this :jm_copyFile_2 @l_file (JR/scall 'AbFile :jm_createAbFilePathAndName_2 (JR/to-string-of @l_newDirectoryAbPath) (JR/invoke @l_file :jm_getName_0))))
                    (if (JR/invoke @l_file :jm_isDirectory_0)
                    (do
                    (JR/invoke this :jm_copyDirectory_2 @l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_newDirectoryAbPath)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "File Copy Error"))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILEERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Error Copying Directory fromFile: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_fromFile))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_to))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) "copyDirectory" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'FileUtil :jm_copyDirectory_2 "Lorg/allbinary/logic/io/file/AbFile;Lorg/allbinary/logic/io/file/AbFile;" 'jm_copyDirectory_2)

    
(defn jm_copy_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_ [this p_fromAbPath p_to]
  (JR/locking this (let [ l_fromAbPath (volatile! p_fromAbPath) l_to (volatile! p_to) l_COPY (volatile! nil) l_stringBuffer (volatile! nil) l_fromLocationFile (volatile! nil) l_toLocationFile (volatile! nil) l_fileArray (volatile! nil) l_file (volatile! nil) l_aFile (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_COPY "copy")
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Copying AbPaths from: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_fromAbPath))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_to))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) @l_COPY)))
            (if (nil? @l_fromAbPath)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Cannot Copy From A Null Location"))))
            (if (nil? @l_to)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Cannot Copy To A Null Location"))))
            (vreset! l_fromLocationFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_fromAbPath))
            (vreset! l_toLocationFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_to))
            (if (JR/invoke @l_fromLocationFile :jm_isFile_0)
                (do
                (if (JR/invoke @l_toLocationFile :jm_isDirectory_0)
                    (do
                    (vreset! l_file (JR/scall 'AbFile :jm_createAbFileWithChild_2 @l_toLocationFile (JR/invoke @l_fromLocationFile :jm_getName_0)))
                    (JR/invoke this :jm_copyFile_2 @l_fromLocationFile @l_file)
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "Copied file=")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fromLocationFile :jm_getName_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 " from: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fromLocationFile :jm_getPath_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_toLocationFile :jm_getPath_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) @l_COPY))))
                    (do
                    (JR/invoke this :jm_copyFile_2 @l_fromLocationFile @l_toLocationFile)
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "Copied file with new name ")
                        (JR/invoke @l_stringBuffer :jm_append_1 " from: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fromLocationFile :jm_getPath_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_toLocationFile :jm_getPath_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) @l_COPY))))))
                (if (and (JR/invoke @l_fromLocationFile :jm_isDirectory_0) (JR/invoke @l_toLocationFile :jm_isDirectory_0))
                (do
                (if (== (JR/c2i (JR/invoke (JR/invoke @l_fromAbPath :jm_toFileSystemString_0) :jm_charAt_1 (int (JR/unchecked-subtract (JR/invoke (JR/invoke @l_fromAbPath :jm_toFileSystemString_0) :jm_length_0) 1)))) (JR/c2i java.io.File/separatorChar))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Copying subdirectories" (FileUtil/jm_getInstance_0) @l_COPY)))
                    (vreset! l_fileArray (JR/scall 'FileWrapperUtil :jm_wrapFiles_1 (JR/invoke @l_fromLocationFile :jm_listFiles_0)))
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (JR/alen @l_fileArray)) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_file (JR/aget* @l_fileArray @l_index))
                        (if (JR/invoke @l_file :jm_isFile_0)
                            (do
                            (vreset! l_aFile (JR/scall 'AbFile :jm_createAbFileWithChild_2 @l_toLocationFile (JR/invoke @l_file :jm_getName_0)))
                            (JR/invoke this :jm_copyFile_2 @l_file @l_aFile))
                            (if (JR/invoke @l_file :jm_isDirectory_0)
                            (do
                            (JR/invoke this :jm_copyDirectory_2 @l_file @l_toLocationFile))
                            (do
                            (JR/jthrow (JR/jvm-new java.lang.Exception "File Copy Error")))))))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Copied subdirectories" (FileUtil/jm_getInstance_0) @l_COPY))))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Copyinhg directory" (FileUtil/jm_getInstance_0) @l_COPY)))
                    (JR/invoke this :jm_copyDirectory_2 @l_fromLocationFile @l_toLocationFile)
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILE))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Copied directory" (FileUtil/jm_getInstance_0) @l_COPY))))))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/fget this :logConfigTypeFactory) :FILEERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Error Copying fromAbPath: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_fromAbPath))
                (JR/invoke @l_stringBuffer :jm_append_1 " to: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_to))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) (FileUtil/jm_getInstance_0) @l_COPY @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))))
(JR/signature 'FileUtil :jm_copy_2 "Lorg/allbinary/logic/io/path/AbPath;Lorg/allbinary/logic/io/path/AbPath;" 'jm_copy_2_oLorg_allbinary_logic_io_path_AbPath_Lorg_allbinary_logic_io_path_AbPath_)

    
(defn jm_shouldSkip_2 [this p_file p_skipFiles]
  (let [ l_file (volatile! p_file) l_skipFiles (volatile! p_skipFiles) l_size (volatile! nil) l_skipFile (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen @l_skipFiles))
        (vreset! l_skipFile nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_skipFile (JR/aget* @l_skipFiles @l_index))
            (if (== (JR/invoke (JR/invoke @l_file :jm_getPath_0) :jm_compareTo_1 @l_skipFile) 0)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'FileUtil :jm_shouldSkip_2 "Lorg/allbinary/logic/io/file/AbFile;[Ljava/lang/String;" 'jm_shouldSkip_2)

    
(defn jm_write_2_oLjava_lang_String_Ljava_lang_String_ [this p_filePath p_string]
  (let [ l_filePath (volatile! p_filePath) l_string (volatile! p_string) l_dataOutputStream (volatile! nil) l_fileInputStreamFactory (volatile! nil) l_fileOutputStream (volatile! nil)]
        (vreset! l_dataOutputStream nil)
        (try (do
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :WRITE_LABEL)) :jm_append_1 @l_filePath) :jm_append_1 (JR/fget this :DATA_LABEL)) :jm_append_1 @l_string)) this (JR/fget this :WRITE_METHOD))
            (vreset! l_fileInputStreamFactory (JR/scall 'FileStreamFactory :jm_getInstance_0))
            (vreset! l_fileOutputStream (JR/invoke @l_fileInputStreamFactory :jm_getFileOutputStreamInstance_2 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) @l_filePath))
            (vreset! l_dataOutputStream (AbDataOutputStream/jnew_1 @l_fileOutputStream))
            (JR/invoke @l_dataOutputStream :jm_write_3 (JR/invoke @l_string :jm_getBytes_0) 0 (JR/slength @l_string))
            (JR/invoke @l_dataOutputStream :jm_flush_0))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataOutputStream)))))
(JR/signature 'FileUtil :jm_write_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_write_2_oLjava_lang_String_Ljava_lang_String_)

    
(defn jm_loadFileAsList_3 [this p_file p_max p_byteArray1]
  (let [ l_file (volatile! p_file) l_max (volatile! p_max) l_byteArray1 (volatile! p_byteArray1)]
        (JR/invoke (JR/scall 'FileUtil2 :jm_getInstance_0) :jm_loadFileAsList_3 @l_file @l_max @l_byteArray1)))
(JR/signature 'FileUtil :jm_loadFileAsList_3 "Lorg/allbinary/logic/io/file/AbFile;I[B" 'jm_loadFileAsList_3)



