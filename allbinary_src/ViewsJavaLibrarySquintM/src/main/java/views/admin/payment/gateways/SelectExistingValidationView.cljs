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
;; package views.admin.payment.gateways

(ns SelectExistingValidationView (:require-macros [JR]))

(JR/register 'SelectExistingValidationView 'HttpStoreComponentView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'SelectExistingValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'SelectExistingValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception "validationInfo"))))

    
(defn jm_toXmlDoc_0 [this]
  (let []
        nil))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'SelectExistingValidationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_view_0 [this]
  (let []
        (JR/invoke (SelectExistingView/jnew_1 (JR/invoke this :jm_getTransformInfoInterface_0)) :jm_view_0)))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'HttpStoreComponentView this :jm_getTransformInfoInterface_0)))



