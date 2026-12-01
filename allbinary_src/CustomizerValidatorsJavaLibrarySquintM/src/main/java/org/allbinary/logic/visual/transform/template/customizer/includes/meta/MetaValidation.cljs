;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; III
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.transform.template.customizer.includes.meta

(ns MetaValidation (:require-macros [JR]))

(JR/register 'MetaValidation 'Validation '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :label nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :httpEquiv nil)
  (JR/fdefault this :content nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_4 [this p_htmlMetaAttributeData p_label p_attributeValue p_contentValue]
  (let [ l_htmlMetaAttributeData (volatile! p_htmlMetaAttributeData) l_label (volatile! p_label) l_attributeValue (volatile! p_attributeValue) l_contentValue (volatile! p_contentValue)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :label @l_label)
        (if (JR/invoke @l_htmlMetaAttributeData :jm_equals_1 (JR/fget (JR/scall 'HtmlMetaAttributeDataFactory :jm_getInstance_0) :HTTP_EQUIV))
            (do
            (JR/fset this :httpEquiv @l_attributeValue))
            (if (JR/invoke @l_htmlMetaAttributeData :jm_equals_1 (JR/fget (JR/scall 'HtmlMetaAttributeDataFactory :jm_getInstance_0) :NAME))
            (do
            (JR/fset this :name @l_attributeValue))))
        (JR/fset this :content @l_contentValue))
  this)

(defn jnew_4 [p_htmlMetaAttributeData p_label p_attributeValue p_contentValue ]
  (let [o (JR/alloc 'MetaValidation)] (jinit_4 o p_htmlMetaAttributeData p_label p_attributeValue p_contentValue) o))

    
(defn jinit_1 [this p_document]
  (let [ l_document (volatile! p_document)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :NOT_IMPLEMENTED))))
  this)

(defn jnew_1 [p_document ]
  (let [o (JR/alloc 'MetaValidation)] (jinit_1 o p_document) o))

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'MetaValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_htmlMetaAttributeDataFactory (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_htmlMetaAttributeDataFactory (JR/scall 'HtmlMetaAttributeDataFactory :jm_getInstance_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/fget (JR/scall 'HtmlMetaData :jm_getInstance_0) :LABEL)) (JR/fget this :label))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/fget @l_htmlMetaAttributeDataFactory :NAME)) (JR/fget this :name))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/fget @l_htmlMetaAttributeDataFactory :HTTP_EQUIV)) (JR/fget this :httpEquiv))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/fget @l_htmlMetaAttributeDataFactory :CONTENT)) (JR/fget this :content))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/to-string-of (JR/fget (JR/scall 'HtmlMetaData :jm_getInstance_0) :NAME)) (JR/invoke this :jm_toHashMap_0)))
        @l_node))
(JR/signature 'MetaValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



