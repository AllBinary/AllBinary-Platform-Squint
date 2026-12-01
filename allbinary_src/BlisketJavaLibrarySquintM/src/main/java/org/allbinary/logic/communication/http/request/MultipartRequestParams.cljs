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
;; package org.allbinary.logic.communication.http.request

(ns MultipartRequestParams (:require-macros [JR]))

(JR/register 'MultipartRequestParams 'RequestParams '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :special false)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :special false)
  this)

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_request]
  (let [ l_request (volatile! p_request)]
        (RequestParams/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_processMultipartRequest_1 @l_request))
  this)

(declare jinit_1_oLjavax_servlet_http_HttpServletRequest_ jinit_1_oLjavax_servlet_jsp_PageContext_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]["Ljavax/servlet/jsp/PageContext;" jinit_1_oLjavax_servlet_jsp_PageContext_]] (rest jargs) jargs))

(defn jnew_1 [p_request ]
  (let [o (JR/alloc 'MultipartRequestParams)] (jinit_1 o p_request) o))

    
(defn jinit_1_oLjavax_servlet_jsp_PageContext_ [this p_pageContext]
  (let [ l_pageContext (volatile! p_pageContext)]
        (RequestParams/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_processMultipartRequest_1 (JR/invoke @l_pageContext :jm_getRequest_0)))
  this)

    
(defn jm_setSpecial_0 [this]
  (let []
        (JR/fset this :special true)))

    
(defn jm_processMultipartRequest_1 [this p_request]
  (let [ l_request (volatile! p_request) l_specialRequest (volatile! nil) l_multipartRequestList (volatile! nil) l_fileItemArray (volatile! nil) l_size (volatile! nil) l_fileItem (volatile! nil) l_name (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_specialRequest (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_multipartRequestList (JR/invoke (JR/scall 'AbFileUploadFactory :jm_getInstance_0) :jm_getFileItemStreamList_1 @l_request))
            (if (some? @l_multipartRequestList)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "FileItem List Size: ") (JR/s (JR/invoke @l_multipartRequestList :jm_size_0))) this "processMultipartRequest()")))
                (vreset! l_fileItemArray (JR/invoke @l_multipartRequestList :jm_toArray_0))
                (vreset! l_size (JR/alen @l_fileItemArray))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_fileItem (JR/aget* @l_fileItemArray @l_index))
                    (vreset! l_name (JR/invoke @l_fileItem :jm_getName_0))
                    (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_name)
                        (do
                        (JR/invoke @l_specialRequest :jm_put_2 (JR/invoke @l_fileItem :jm_getFieldName_0) (JR/invoke @l_fileItem :jm_getString_0)))
                        (do
                        (JR/invoke @l_specialRequest :jm_put_2 (JR/invoke @l_fileItem :jm_getFieldName_0) @l_fileItem)))))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Special Request Data: ") (JR/s (JR/to-string-of @l_specialRequest))) this "processMultipartRequest()")))
                (JR/invoke this :jm_setSpecial_0)
                (JR/invoke this :jm_setMap_1 @l_specialRequest))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'FileUploadBase_InvalidContentTypeException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUEST))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Using Normal RequestParams" this "processMultipartRequest()")))
            (JR/invoke-super 'RequestParams this :jm_setMap_1 (JR/invoke @l_request :jm_getParameterMap_0)))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPREQUESTERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Should Not Occur" this "processMultipartRequest()")))
            (JR/invoke-super 'RequestParams this :jm_setMap_1 (JR/invoke @l_request :jm_getParameterMap_0))) :else (throw jt)))))))
(JR/signature 'MultipartRequestParams :jm_processMultipartRequest_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_processMultipartRequest_1)

    
(defn jm_toHashMap_0 [this]
  (let []
        (if (JR/fget this :special)
            (do
            (JR/invoke this :jm_getMap_0))
            (do
            (JR/invoke-super 'RequestParams this :jm_toHashMap_0)))))



