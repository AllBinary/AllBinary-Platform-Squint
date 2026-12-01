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
;; package org.allbinary.logic.communication.http.file.upload

(ns HttpFileUploadUtil (:require-macros [JR]))

(JR/register 'HttpFileUploadUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HttpFileUploadUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HttpFileUploadUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HttpFileUploadUtil)] (jinit_0 o) o))

    
(defn jm_isValid_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)](JR/method
        (if (and (some? @l_anyType) (not (string? @l_anyType)))
            (do
            (if (JR/instance-of @l_anyType 'FileItem)
                (do
                (JR/jreturn true))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Object Not Instance Of FileItem but is: ") (JR/s (JR/scall 'ClassUtil :jm_viewAll_2 @l_anyType (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))))))))
        false)))
(JR/signature 'HttpFileUploadUtil :jm_isValid_1 "Ljava/lang/Object;" 'jm_isValid_1)

    
(defn jm_log_1_oLorg_apache_commons_fileupload_FileItemStream_ [p_fileItem]
  (let [this nil l_fileItem (volatile! p_fileItem) l_logUtil (volatile! nil) l_stringBuffer (volatile! nil) l_commonSeps (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "FileItem Log:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Content Type:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getContentType_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Field Name:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getFieldName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Name:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Size:")
        (JR/invoke @l_stringBuffer :jm_append_1 " Not Calculated Yet")
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTP))
            (do
            (JR/invoke @l_logUtil :jm_putF_3 (JR/to-string-of @l_stringBuffer) (HttpFileUploadUtil/jm_getInstance_0) "log()")))))

(declare jm_log_1_oLorg_apache_commons_fileupload_FileItemStream_ jm_log_1_oLorg_apache_commons_fileupload_FileItem_)
(defn jm_log_1 [& jargs]
  (JR/overload "jm_log_1" [["Lorg/apache/commons/fileupload/FileItemStream;" jm_log_1_oLorg_apache_commons_fileupload_FileItemStream_]["Lorg/apache/commons/fileupload/FileItem;" jm_log_1_oLorg_apache_commons_fileupload_FileItem_]] jargs jargs))

    
(defn jm_log_1_oLorg_apache_commons_fileupload_FileItem_ [p_fileItem]
  (let [this nil l_fileItem (volatile! p_fileItem) l_logUtil (volatile! nil) l_stringBuffer (volatile! nil) l_commonSeps (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "FileItem Log:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Content Type:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getContentType_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Field Name:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getFieldName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Name:")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_fileItem :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Size:")
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (long (JR/c2i (JR/invoke @l_fileItem :jm_getSize_0))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
            (do
            (JR/invoke @l_logUtil :jm_putF_3 (JR/to-string-of @l_stringBuffer) (HttpFileUploadUtil/jm_getInstance_0) "log()")))))



