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

(ns ValidationView (:require-macros [JR]))

(JR/register 'ValidationView 'ShippingAddressesView '[ValidationComponentInterface])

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
        (ShippingAddressesView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'ValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_billingAddressesEntity (volatile! nil) l_size (volatile! nil) l_streetAddress (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_billingAddressesEntity (ShippingAddressesEntity/jnew_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0)))
        (JR/fset this :streetAddressList (JR/invoke @l_billingAddressesEntity :jm_get_0))
        (if (nil? (JR/fget this :streetAddressList))
            (do
            (JR/jreturn false)))
        (vreset! l_size (JR/invoke (JR/fget this :streetAddressList) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_streetAddress (JR/invoke (JR/fget this :streetAddressList) :jm_get_1 @l_index))
            (if (JR/eq (JR/invoke @l_streetAddress :jm_isValid_0) false)
                (do
                (JR/invoke (JR/fget this :streetAddressList) :jm_remove_1 @l_streetAddress)))))
        (if (< (JR/invoke (JR/fget this :streetAddressList) :jm_size_0) 1)
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_validationInfo_0 [this]
  (let []
        "No Shipping Addresses to display.<br />"))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'ValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'ShippingAddressesView this :jm_getTransformInfoInterface_0)))



