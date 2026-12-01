;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; II
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.transform.template.customizer.includes.meta

(ns MetasValidation (:require-macros [JR]))

(JR/register 'MetasValidation 'Validation '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :metaValidationVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_contentValue (volatile! nil) l_keywordsMetaValidation (volatile! nil) l_abstractMetaValidation (volatile! nil) l_descriptionMetaValidation (volatile! nil)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))
        (JR/fset this :metaValidationVector (BasicArrayListD/jnew_0))
        (vreset! l_contentValue (str (JR/s (JR/invoke (JR/fget this :storeFrontInterface) :jm_getName_0)) (JR/s " E-Commerce Site")))
        (vreset! l_keywordsMetaValidation (MetaValidation/jnew_4 (JR/fget (JR/scall 'HtmlMetaAttributeDataFactory :jm_getInstance_0) :NAME) "Keywords" (JR/fget (JR/scall 'HtmlMetaAttributeValuesData :jm_getInstance_0) :KEYWORDS) @l_contentValue))
        (vreset! l_abstractMetaValidation (MetaValidation/jnew_4 (JR/fget (JR/scall 'HtmlMetaAttributeDataFactory :jm_getInstance_0) :NAME) "Abstract" (JR/fget (JR/scall 'HtmlMetaAttributeValuesData :jm_getInstance_0) :ABSTRACT) @l_contentValue))
        (vreset! l_descriptionMetaValidation (MetaValidation/jnew_4 (JR/fget (JR/scall 'HtmlMetaAttributeDataFactory :jm_getInstance_0) :NAME) "Description" (JR/fget (JR/scall 'HtmlMetaAttributeValuesData :jm_getInstance_0) :DESCRIPTION) @l_contentValue))
        (JR/invoke (JR/fget this :metaValidationVector) :jm_add_1 @l_keywordsMetaValidation)
        (JR/invoke (JR/fget this :metaValidationVector) :jm_add_1 @l_abstractMetaValidation)
        (JR/invoke (JR/fget this :metaValidationVector) :jm_add_1 @l_descriptionMetaValidation))
  this)

(declare jinit_1_oLjava_lang_String_ jinit_1_oLorg_w3c_dom_Document_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["Lorg/w3c/dom/Document;" jinit_1_oLorg_w3c_dom_Document_]] (rest jargs) jargs))

(defn jnew_1 [p_storeName ]
  (let [o (JR/alloc 'MetasValidation)] (jinit_1 o p_storeName) o))

    
(defn jinit_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document (volatile! p_document)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :NOT_IMPLEMENTED))))
  this)

    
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
(JR/signature 'MetasValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_metaArray (volatile! nil) l_size (volatile! nil) l_metaValidation (volatile! nil) l_i (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'HtmlMetasData :jm_getInstance_0) :NAME)))
        (vreset! l_metaArray (JR/invoke (JR/fget this :metaValidationVector) :jm_toArrayType_1 (JR/anew "Object" 1 (JR/invoke (JR/fget this :metaValidationVector) :jm_size_0))))
        (vreset! l_size (JR/alen @l_metaArray))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_metaValidation (JR/aget* @l_metaArray @l_i))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_metaValidation :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'MetasValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



