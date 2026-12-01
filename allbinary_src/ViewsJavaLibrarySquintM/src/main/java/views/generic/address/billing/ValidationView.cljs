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
;; package views.generic.address.billing

(ns ValidationView (:require-macros [JR]))

(JR/register 'ValidationView 'BillingAddressesView '[ValidationComponentInterface])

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
        (BillingAddressesView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'ValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_billingAddressesEntity (volatile! nil)](JR/method
        (vreset! l_billingAddressesEntity (BillingAddressesEntity/jnew_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0)))
        (JR/fset this :streetAddresses (JR/invoke @l_billingAddressesEntity :jm_get_0))
        (if (nil? (JR/fget this :streetAddresses))
            (do
            (JR/jreturn false)))
        (if (< (JR/invoke (JR/fget this :streetAddresses) :jm_size_0) 1)
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_validationInfo_0 [this]
  (let []
        "No Billing Addresses to display.<br />"))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'ValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'BillingAddressesView this :jm_getTransformInfoInterface_0)))



