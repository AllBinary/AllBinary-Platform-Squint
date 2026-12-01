;; Generated Code Do Not Modify
;; package org.apache.commons.fileupload

(ns FileItemUtil (:require-macros [JR]))

(JR/register 'FileItemUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileItemUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :DEFAULT_CHARSET nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :DEFAULT_CHARSET "ISO-8859-1")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'FileItemUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileItemUtil/jstatic_instance)))

    
(defn jm_getString_1_oAB [this p_byteArray]
  (let [ l_byteArray (volatile! p_byteArray)]
        (JR/new-string @l_byteArray (JR/fget this :DEFAULT_CHARSET))))
(JR/signature 'FileItemUtil :jm_getString_1 "[B" 'jm_getString_1_oAB)

(declare jm_getString_1_oAB jm_getString_1_oLorg_apache_commons_fileupload_FileItemStream_)
(defn jm_getString_1 [& jargs]
  (JR/overload "jm_getString_1" [["[B" jm_getString_1_oAB]["Lorg/apache/commons/fileupload/FileItemStream;" jm_getString_1_oLorg_apache_commons_fileupload_FileItemStream_]] (rest jargs) jargs))

    
(defn jm_getString_1_oLorg_apache_commons_fileupload_FileItemStream_ [this p_fileItem]
  (let [ l_fileItem (volatile! p_fileItem)]
        (JR/new-string (JR/invoke this :jm_getBytes_1 @l_fileItem) (JR/fget this :DEFAULT_CHARSET))))
(JR/signature 'FileItemUtil :jm_getString_1 "Lorg/apache/commons/fileupload/FileItemStream;" 'jm_getString_1_oLorg_apache_commons_fileupload_FileItemStream_)

    
(defn jm_getBytes_1 [this p_fileItem]
  (let [ l_fileItem (volatile! p_fileItem) l_streamUtil (volatile! nil) l_inputStream (volatile! nil) l_outputStream (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (vreset! l_streamUtil (JR/scall 'StreamUtil :jm_getInstance_0))
        (vreset! l_inputStream nil)
        (vreset! l_outputStream nil)
        (try (do
            (vreset! l_inputStream (JR/invoke @l_fileItem :jm_openStream_0))
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (if (JR/invoke @l_fileItem :jm_isFormField_0)
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "FileItemStream FieldName: ") (JR/s (JR/invoke @l_fileItem :jm_getFieldName_0))) this "write()"))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Uploaded File FieldName: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getFieldName_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " name = ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getName_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "write()")))
            (vreset! l_outputStream (JR/invoke @l_streamUtil :jm_get_3 @l_inputStream @l_outputStream (JR/anew "BYTE" 1 16384)))
            (JR/jreturn (JR/invoke @l_outputStream :jm_toByteArray_0)))
            (finally
            (JR/invoke @l_streamUtil :jm_close_1 @l_outputStream)
            (JR/invoke @l_streamUtil :jm_close_1 @l_inputStream))))))
(JR/signature 'FileItemUtil :jm_getBytes_1 "Lorg/apache/commons/fileupload/FileItemStream;" 'jm_getBytes_1)

    
(defn jm_write_2 [this p_fileItem p_file]
  (let [ l_fileItem (volatile! p_fileItem) l_file (volatile! p_file)]
        (JR/invoke @l_fileItem :jm_write_1 (JR/scall 'AbFileNativeUtil :jm_get_1 @l_file))))
(JR/signature 'FileItemUtil :jm_write_2 "Lorg/apache/commons/fileupload/FileItem;Lorg/allbinary/logic/io/file/AbFile;" 'jm_write_2)



