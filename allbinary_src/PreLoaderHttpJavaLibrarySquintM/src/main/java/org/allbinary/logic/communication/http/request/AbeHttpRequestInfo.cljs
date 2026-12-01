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

(ns AbeHttpRequestInfo (:require-macros [JR]))

(JR/register 'AbeHttpRequestInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :abeHttpRequestInfoData nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :httpUserAgent nil)
  (JR/fdefault this :remoteAddress nil)
  (JR/fdefault this :remoteHost nil)
  (JR/fdefault this :remoteHostByAddr nil)
  (JR/fdefault this :remotePort nil)
  (JR/fdefault this :requestedFilePath nil)
    (JR/fset this :NAME "AbeHttpRequestInfo")
    (JR/fset this :abeHttpRequestInfoData (JR/scall 'AbeHttpRequestInfoData :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
  this)

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_stringUtil (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/fset this :httpUserAgent (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :HTTP_USER_AGENT))))
        (JR/fset this :remoteAddress (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_ADDRESS))))
        (JR/fset this :remoteHost (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_HOST))))
        (JR/fset this :remoteHostByAddr (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_HOST_BY_ADDRESS))))
        (JR/fset this :remotePort (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_PORT))))
        (JR/fset this :requestedFilePath (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REQUEST_FILE_PATH)))))
  this)

(declare jinit_1_oLjava_util_HashMap_ jinit_1_oLjavax_servlet_http_HttpServletRequest_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]] (rest jargs) jargs))

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'AbeHttpRequestInfo)] (jinit_1 o p_hashMap) o))

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_httpServletRequest]
  (let [ l_httpServletRequest (volatile! p_httpServletRequest) l_stringUtil (volatile! nil) l_enumuration (volatile! nil) l_key (volatile! nil) l_value (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/fset this :httpUserAgent (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_enumuration (JR/invoke @l_httpServletRequest :jm_getHeaderNames_0))
        (JR/jwhile false false (JR/invoke @l_enumuration :jm_hasMoreElements_0)
            (vreset! l_key (JR/invoke @l_enumuration :jm_nextElement_0))
            (vreset! l_value (JR/invoke @l_httpServletRequest :jm_getHeader_1 @l_key))
            (if (>= (JR/invoke @l_key :jm_indexOf_1 "user") 0)
                (do
                (JR/fset this :httpUserAgent (str (JR/s (str (JR/s (str (JR/s "key: ") (JR/s @l_key))) (JR/s " value: "))) (JR/s @l_value))))))
        (JR/fset this :remoteHostByAddr (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/fset this :remoteAddress (JR/invoke @l_httpServletRequest :jm_getRemoteAddr_0))
        (JR/fset this :remoteHost (JR/invoke @l_httpServletRequest :jm_getRemoteHost_0))
        (JR/fset this :requestedFilePath (JR/invoke @l_httpServletRequest :jm_getServletPath_0))
        (JR/fset this :remotePort (JR/s (JR/invoke @l_httpServletRequest :jm_getRemotePort_0))))
  this)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :abeHttpRequestInfoData) :HTTP_USER_AGENT) (JR/fget this :httpUserAgent))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_ADDRESS) (JR/fget this :remoteAddress))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_HOST) (JR/fget this :remoteHost))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_HOST_BY_ADDRESS) (JR/fget this :remoteHostByAddr))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_PORT) (JR/fget this :remotePort))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REQUEST_FILE_PATH) (JR/fget this :requestedFilePath))
        @l_hashMap))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :httpUserAgent))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :remoteAddress))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :remoteHost))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :remoteHostByAddr))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :remotePort))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :requestedFilePath))
        @l_vector))

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :NAME)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON_SEP)) :jm_append_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :HTTP_USER_AGENT)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON_SEP)) :jm_append_1 (JR/fget this :httpUserAgent)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE)) :jm_append_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_ADDRESS)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON_SEP)) :jm_append_1 (JR/fget this :remoteAddress)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE)) :jm_append_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_HOST)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON_SEP)) :jm_append_1 (JR/fget this :remoteHost)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE)) :jm_append_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_HOST_BY_ADDRESS)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON_SEP)) :jm_append_1 (JR/fget this :remoteHostByAddr)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE)) :jm_append_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REMOTE_PORT)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON_SEP)) :jm_append_1 (JR/fget this :remotePort)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE)) :jm_append_1 (JR/fget (JR/fget this :abeHttpRequestInfoData) :REQUEST_FILE_PATH)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON_SEP)) :jm_append_1 (JR/fget this :requestedFilePath)))))



