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
;; package views.generic.address.shipping

(ns UpdateValidationView (:require-macros [JR]))

(JR/register 'UpdateValidationView 'ShippingAddressView '[ValidationComponentInterface])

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
        (ShippingAddressView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'UpdateValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [](JR/method
        (JR/fset this :streetAddress (StreetAddress/jnew_1 (JR/invoke this :jm_getRequest_0)))
        (if (JR/eq (JR/invoke (JR/fget this :streetAddress) :jm_isValid_0) false)
            (do
            (JR/jreturn false)))
        (JR/invoke (JR/fget this :streetAddress) :jm_isValid_0))))

    
(defn jm_validationInfo_0 [this]
  (let []
        (JR/invoke (JR/fget this :streetAddress) :jm_validationInfo_0)))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'UpdateValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'ShippingAddressView this :jm_getTransformInfoInterface_0)))



