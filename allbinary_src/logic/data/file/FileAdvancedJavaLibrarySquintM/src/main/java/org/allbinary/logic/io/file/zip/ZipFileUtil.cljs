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
;; package org.allbinary.logic.io.file.zip

(ns ZipFileUtil (:require-macros [JR]))

(JR/register 'ZipFileUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ZipFileUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ZipFileUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ZipFileUtil/jstatic_instance)))

    
(defn jm_create_2 [this p_outFilename p_fileBasicArrayList]
  (let [ l_outFilename (volatile! p_outFilename) l_fileBasicArrayList (volatile! p_fileBasicArrayList) l_zipFile (volatile! nil) l_outputStream (volatile! nil) l_streamUtil (volatile! nil) l_stringBuffer (volatile! nil) l_byteArray (volatile! nil) l_fileInputStream (volatile! nil) l_size (volatile! nil) l_current (volatile! nil) l_file (volatile! nil) l_e (volatile! nil) l_i (volatile! nil)]
        (try (do
            (vreset! l_zipFile (JR/scall 'AbFile :jm_createAbFile_1 @l_outFilename))
            (if (JR/invoke @l_zipFile :jm_exists_0)
                (do
                (JR/invoke @l_zipFile :jm_delete_0)))
            (JR/invoke @l_zipFile :jm_createNewFile_0)
            (vreset! l_outputStream (JR/jvm-new java.util.zip.ZipOutputStream (JR/scall 'AbFileOutputStream :jm_createFromAbFile_1 @l_zipFile)))
            (vreset! l_streamUtil (JR/scall 'StreamUtil :jm_getInstance_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_byteArray (JR/anew "BYTE" 1 16384))
            (vreset! l_fileInputStream nil)
            (vreset! l_size (JR/invoke @l_fileBasicArrayList :jm_size_0))
            (vreset! l_current 0)
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                (vreset! l_file (JR/invoke @l_fileBasicArrayList :jm_get_1 @l_i))
                (if (JR/invoke @l_file :jm_isDirectory_0)
                    (do
                    nil)
                    (if (JR/invoke @l_file :jm_isFile_0)
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_appendint_1 @l_current)
                    (JR/invoke @l_stringBuffer :jm_append_1 " Creating Zip File Entry: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getPath_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "create()")
                    (try (do
                        (vreset! l_fileInputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_file))
                        (JR/invoke @l_outputStream :jm_putNextEntry_1 (JR/jvm-new java.util.zip.ZipEntry (JR/invoke @l_file :jm_getPath_0)))
                        (JR/invoke @l_streamUtil :jm_get_3 @l_fileInputStream @l_outputStream @l_byteArray)
                        (JR/invoke @l_outputStream :jm_closeEntry_0)
                        (JR/invoke @l_streamUtil :jm_close_1 @l_fileInputStream))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Skipping File (Probably Local): ") (JR/s (JR/invoke @l_file :jm_getPath_0))) this "create()")) :else (throw jt))))))))
                (JR/vinc l_current 1 :int false)))
            (JR/invoke @l_streamUtil :jm_close_1 @l_outputStream))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "create" @l_e)) :else (throw jt)))))))
(JR/signature 'ZipFileUtil :jm_create_2 "Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" 'jm_create_2)

    
(defn jm_unzip_3 [this p_path p_zipFile p_fileName]
  (let [ l_path (volatile! p_path) l_zipFile (volatile! p_zipFile) l_fileName (volatile! p_fileName) l_buffer (volatile! nil) l_inputStream (volatile! nil) l_zipEntry (volatile! nil) l_stringBuffer (volatile! nil) l_fileUtil (volatile! nil) l_entryName (volatile! nil) l_entryFile (volatile! nil) l_dataOutputStream (volatile! nil)]
        (vreset! l_buffer (JR/anew "BYTE" 1 16384))
        (vreset! l_inputStream nil)
        (try (do
            (vreset! l_inputStream (JR/jvm-new java.util.zip.ZipInputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_zipFile)))
            (vreset! l_zipEntry nil)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_fileUtil (JR/scall 'FileUtil :jm_getInstance_0))
            (JR/jwhile false false (some? (vreset! l_zipEntry (JR/invoke @l_inputStream :jm_getNextEntry_0)))
                (vreset! l_entryName (JR/invoke @l_zipEntry :jm_getName_0))
                (if (JR/invoke @l_zipEntry :jm_isDirectory_0)
                    (do
                    nil)
                    (do
                    (vreset! l_entryFile (JR/scall 'AbFile :jm_createAbFile_1 (str (JR/s @l_path) (JR/s @l_entryName))))
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "ZipEntry Name: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_entryName)
                    (JR/invoke @l_stringBuffer :jm_append_1 " isFile: ")
                    (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke @l_entryFile :jm_isFile_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " isDirectory: ")
                    (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke @l_entryFile :jm_isDirectory_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " getParent: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_entryFile :jm_getParent_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "unzip")
                    (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_entryFile))
                    (JR/invoke @l_fileUtil :jm_write_3 @l_inputStream @l_dataOutputStream @l_buffer)))
                (JR/invoke @l_inputStream :jm_closeEntry_0)))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_inputStream)))))
(JR/signature 'ZipFileUtil :jm_unzip_3 "Ljava/lang/String;Lorg/allbinary/logic/io/file/AbFile;Ljava/lang/String;" 'jm_unzip_3)



