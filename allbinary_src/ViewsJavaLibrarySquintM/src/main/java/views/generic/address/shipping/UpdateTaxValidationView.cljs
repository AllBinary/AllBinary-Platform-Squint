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

(ns UpdateTaxValidationView (:require-macros [JR]))

(JR/register 'UpdateTaxValidationView 'ShippingAddressView '[ValidationComponentInterface])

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
  (let [o (JR/alloc 'UpdateTaxValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_storeFrontInterface (volatile! nil) l_billingAddressesEntity (volatile! nil) l_streetAddressList (volatile! nil) l_count (volatile! nil) l_size (volatile! nil) l_aStreetAddress (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/fset this :streetAddress (StreetAddress/jnew_1 (JR/invoke this :jm_getRequest_0)))
        (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)))
        (if (JR/eq (JR/invoke (JR/invoke (JR/scall 'TaxFactory :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) @l_storeFrontInterface) :jm_isValid_2 (JR/fget this :streetAddress) @l_storeFrontInterface) false)
            (do
            (JR/jreturn false)))
        (vreset! l_billingAddressesEntity (ShippingAddressesEntity/jnew_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0)))
        (vreset! l_streetAddressList (JR/invoke @l_billingAddressesEntity :jm_get_0))
        (if (nil? @l_streetAddressList)
            (do
            (JR/jreturn false)))
        (vreset! l_count 0)
        (vreset! l_size (JR/invoke @l_streetAddressList :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_aStreetAddress (JR/invoke @l_streetAddressList :jm_get_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_aStreetAddress :jm_getName_0) :jm_compareTo_1 (JR/sget 'ShippingAddressData "TAX")) 0)
                (do
                (JR/vinc l_count 1 :int false)))))
        (if (not (== @l_count 1))
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_validationInfo_0 [this]
  (let []
        "Unable to update tax location."))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'UpdateTaxValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'ShippingAddressView this :jm_getTransformInfoInterface_0)))



