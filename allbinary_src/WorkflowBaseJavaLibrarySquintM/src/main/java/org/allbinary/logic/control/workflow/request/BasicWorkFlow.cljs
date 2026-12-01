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
;; package org.allbinary.logic.control.workflow.request

(ns BasicWorkFlow (:require-macros [JR]))

(JR/register 'BasicWorkFlow nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :workFlowDoc nil)
  (JR/fdefault this :workFlowName nil)
  (JR/fdefault this :storeName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let [ l_workFlowNode (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :workFlowName (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (JR/fset this :workFlowDoc (JR/scall 'DomDocumentHelper :jm_create_0))
        (vreset! l_workFlowNode (JR/invoke (JR/fget this :workFlowDoc) :jm_createElement_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :WORKFLOW)))
        (JR/invoke (JR/fget this :workFlowDoc) :jm_appendChild_1 @l_workFlowNode))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicWorkFlow)] (jinit_0 o) o))

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_weblisketSession (volatile! nil) l_requestHashMap (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
        (JR/fset this :storeName (JR/invoke @l_weblisketSession :jm_getStoreName_0))
        (vreset! l_requestHashMap (JR/invoke (RequestParams/jnew_1 @l_pageContext) :jm_toHashMap_0))
        (JR/fset this :workFlowName (JR/invoke @l_requestHashMap :jm_get_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME)))
        (JR/fset this :workFlowDoc (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_requestHashMap :jm_get_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :DATA)))))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'BasicWorkFlow)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/fset this :workFlowName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME)))
        (JR/fset this :storeName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (JR/fset this :workFlowDoc (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :DATA)))))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'BasicWorkFlow)] (jinit_1 o p_hashMap) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :workFlowName)))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/fget this :storeName)))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getName_0)))

    
(defn jm_toVector_0 [this]
  (let [ l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_values (BasicArrayListD/jnew_0))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :workFlowName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :storeName))
        (JR/invoke @l_values :jm_add_1 (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/fget this :workFlowDoc)))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_add_1 @l_time)
        (JR/invoke @l_values :jm_add_1 @l_time)
        @l_values))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME) (JR/fget this :workFlowName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :DATA) (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/fget this :workFlowDoc)))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_keySet (volatile! nil) l_node (volatile! nil) l_nameArray (volatile! nil) l_size (volatile! nil) l_name (volatile! nil) l_value (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
            (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :WORKFLOW)))
            (vreset! l_nameArray (JR/invoke @l_keySet :jm_toArray_0))
            (vreset! l_size (JR/alen @l_nameArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_name (JR/aget* @l_nameArray @l_index))
                (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 @l_name))
                (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_name @l_value))))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toXmlNode()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'BasicWorkFlow :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/fget this :workFlowDoc)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toXmlDoc()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_isValid_0 [this]
  (let [ l_returnBoolean (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_returnBoolean true)
            (if (nil? (JR/fget this :workFlowName))
                (do
                (vreset! l_returnBoolean false)))
            (JR/jreturn @l_returnBoolean))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (nil? (JR/fget this :workFlowName))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "No WorkFlow name specified.")))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Getting Validation Info")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'BasicWorkFlow :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)



