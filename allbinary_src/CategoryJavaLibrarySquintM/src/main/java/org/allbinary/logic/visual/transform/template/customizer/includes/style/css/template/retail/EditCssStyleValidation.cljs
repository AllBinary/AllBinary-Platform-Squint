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
;; package org.allbinary.logic.visual.transform.template.customizer.includes.style.css.template.retail

(ns EditCssStyleValidation (:require-macros [JR]))

(JR/register 'EditCssStyleValidation 'CssStyleValidation '[ValidationInterface DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    (CssStyleValidation/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'EditCssStyleValidation)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document (volatile! p_document)]
        (CssStyleValidation/jinit_1 this @l_document) (jinitfields this))
  this)

(declare jinit_1_oLorg_w3c_dom_Document_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Document;" jinit_1_oLorg_w3c_dom_Document_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_document ]
  (let [o (JR/alloc 'EditCssStyleValidation)] (jinit_1 o p_document) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (CssStyleValidation/jinit_1 this @l_hashMap) (jinitfields this))
  this)

    
(defn jm_isValid_0 [this]
  (let []
        (JR/invoke-super 'CssStyleValidation this :jm_isValid_0)))

    
(defn jm_validationInfo_0 [this]
  (let []
        (JR/invoke-super 'CssStyleValidation this :jm_validationInfo_0)))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'EditCssStyleValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_styleNode (volatile! nil) l_size (volatile! nil) l_styleDomNodeInterface (volatile! nil) l_i (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'StylesData :jm_getInstance_0) :NAME)))
        (vreset! l_styleNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'StyleData :jm_getInstance_0) :NAME)))
        (JR/invoke @l_node :jm_appendChild_1 @l_styleNode)
        (JR/invoke @l_styleNode :jm_appendChild_1 (JR/invoke (ColorsView/jnew_0) :jm_toXmlNode_1 @l_document))
        (vreset! l_size (JR/invoke (JR/fget this :cssStyleElementVector) :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_styleDomNodeInterface (JR/invoke (JR/fget this :cssStyleElementVector) :jm_get_1 @l_i))
            (JR/invoke @l_styleNode :jm_appendChild_1 (JR/invoke @l_styleDomNodeInterface :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'EditCssStyleValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



