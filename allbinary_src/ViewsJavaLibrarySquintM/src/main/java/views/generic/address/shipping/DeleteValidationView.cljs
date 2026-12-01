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

(ns DeleteValidationView (:require-macros [JR]))

(JR/register 'DeleteValidationView 'ShippingAddressView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :value nil)
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_httpTransformInfoInterface (volatile! nil)]
        (ShippingAddressView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (vreset! l_httpTransformInfoInterface (JR/invoke this :jm_getTransformInfoInterface_0))
        (JR/fset this :value (JR/invoke (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0) :jm_getRequest_0) :jm_getParameter_1 (JR/sget 'StreetAddressData "ID"))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'DeleteValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_billingAddressesEntity (volatile! nil)](JR/method
        (if (some? (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0))
            (do
            (JR/jreturn false)))
        (vreset! l_billingAddressesEntity (ShippingAddressesEntity/jnew_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0)))
        (JR/fset this :streetAddress (JR/invoke @l_billingAddressesEntity :jm_get_1 (long (JR/fget this :value))))
        (if (nil? (JR/fget this :streetAddress))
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
(JR/signature 'DeleteValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'ShippingAddressView this :jm_getTransformInfoInterface_0)))



