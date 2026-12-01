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

;;Note: if request is destroyed or messed up this will not work. Use fileRequestParams
(ns RequestParams (:require-macros [JR]))

(JR/register 'RequestParams nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :map nil)
  (JR/fdefault this :KEY nil)
  (JR/fdefault this :VALUE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :KEY "Key: ")
    (JR/fset this :VALUE " Value: ")
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New RequestParams Size: 0" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RequestParams)] (jinit_0 o) o))

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_request]
  (let [ l_request (volatile! p_request)]
    nil (jinitfields this)
        (JR/fset this :map (JR/invoke @l_request :jm_getParameterMap_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "RequestParams Size: ") (JR/s (JR/invoke (JR/invoke (JR/invoke this :jm_getMap_0) :jm_keySet_0) :jm_size_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

(declare jinit_1_oLjavax_servlet_http_HttpServletRequest_ jinit_1_oLjavax_servlet_jsp_PageContext_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]["Ljavax/servlet/jsp/PageContext;" jinit_1_oLjavax_servlet_jsp_PageContext_]] (rest jargs) jargs))

(defn jnew_1 [p_request ]
  (let [o (JR/alloc 'RequestParams)] (jinit_1 o p_request) o))

    
(defn jinit_1_oLjavax_servlet_jsp_PageContext_ [this p_pageContext]
  (let [ l_pageContext (volatile! p_pageContext)]
    nil (jinitfields this)
        (JR/fset this :map (JR/invoke (JR/invoke @l_pageContext :jm_getRequest_0) :jm_getParameterMap_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Request Params Size: ") (JR/s (JR/invoke (JR/invoke (JR/invoke this :jm_getMap_0) :jm_keySet_0) :jm_size_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

    
(defn jm_setMap_1 [this p_map]
  (let [ l_map (volatile! p_map)]
        (JR/fset this :map @l_map)))
(JR/signature 'RequestParams :jm_setMap_1 "Ljava/util/Map;" 'jm_setMap_1)

    
(defn jm_getMap_0 [this]
  (let []
        (JR/fget this :map)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_stringBuffer (volatile! nil) l_keys (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_values (volatile! nil) l_i (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'RequestData "REQUEST")))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_keys (JR/invoke (JR/fget this :map) :jm_keySet_0))
            (vreset! l_keyArray (JR/invoke @l_keys :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                (vreset! l_key (JR/aget* @l_keyArray @l_i))
                (vreset! l_values (JR/invoke (JR/fget this :map) :jm_get_1 @l_key))
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :KEY))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :VALUE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/aget* @l_values 0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "toXmlNode(document)")
                (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_4 @l_document (JR/sget 'RequestData "PARAMETER") (JR/new-string @l_key) (JR/new-string (JR/aget* @l_values 0))))))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toXmlNode(document)" @l_e)
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'RequestParams :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_keys (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_stringBuffer (volatile! nil) l_key (volatile! nil) l_values (volatile! nil) l_i (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_keys (JR/invoke (JR/fget this :map) :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keys :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keyArray))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_key (JR/aget* @l_keyArray @l_i))
            (vreset! l_values (JR/invoke (JR/fget this :map) :jm_get_1 @l_key))
            (JR/invoke @l_hashMap :jm_put_2 (JR/new-string @l_key) (JR/new-string (JR/aget* @l_values 0)))))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "RequestParams: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :map)))
        (JR/invoke @l_stringBuffer :jm_append_1 "\ntoHashMap: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_hashMap))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "toHashMap()")
        @l_hashMap))



