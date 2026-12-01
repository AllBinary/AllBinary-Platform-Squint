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

(ns AddTaxValidationView (:require-macros [JR]))

(JR/register 'AddTaxValidationView 'ShippingAddressView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (ShippingAddressView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'AddTaxValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_storeFrontInterface (volatile! nil) l_taxInterface (volatile! nil) l_billingAddressesEntity (volatile! nil) l_streetAddressList (volatile! nil) l_size (volatile! nil) l_aStreetAddress (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/fset this :streetAddress (StreetAddress/jnew_1 (JR/invoke this :jm_getRequest_0)))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)))
            (vreset! l_taxInterface (JR/invoke (JR/scall 'TaxFactory :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) @l_storeFrontInterface))
            (if (nil? @l_taxInterface)
                (do
                (JR/jreturn false)))
            (if (JR/eq (JR/invoke @l_taxInterface :jm_isValid_2 (JR/fget this :streetAddress) @l_storeFrontInterface) false)
                (do
                (JR/jreturn false)))
            (vreset! l_billingAddressesEntity (ShippingAddressesEntity/jnew_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0)))
            (vreset! l_streetAddressList (JR/invoke @l_billingAddressesEntity :jm_get_0))
            (if (nil? @l_streetAddressList)
                (do
                (JR/jreturn false)))
            (vreset! l_size (JR/invoke @l_streetAddressList :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_aStreetAddress (JR/invoke @l_streetAddressList :jm_get_1 @l_index))
                (if (== (JR/invoke (JR/invoke @l_aStreetAddress :jm_getName_0) :jm_compareTo_1 (JR/sget 'ShippingAddressData "TAX")) 0)
                    (do
                    (JR/jreturn false)))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_storeFrontInterface (volatile! nil) l_taxInterface (volatile! nil) l_billingAddressesEntity (volatile! nil) l_streetAddressList (volatile! nil) l_size (volatile! nil) l_aStreetAddress (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)))
            (vreset! l_taxInterface (JR/invoke (JR/scall 'TaxFactory :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) @l_storeFrontInterface))
            (if (nil? @l_taxInterface)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Unable to Load Tax Component<br/>"))
                (do
                (if (JR/eq (JR/invoke @l_taxInterface :jm_isValid_2 (JR/fget this :streetAddress) @l_storeFrontInterface) false)
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Unable to validate address with Tax Component<br/>")))))
            (vreset! l_billingAddressesEntity (ShippingAddressesEntity/jnew_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0)))
            (vreset! l_streetAddressList (JR/invoke @l_billingAddressesEntity :jm_get_0))
            (vreset! l_size (JR/invoke @l_streetAddressList :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_aStreetAddress (JR/invoke @l_streetAddressList :jm_get_1 @l_index))
                (if (== (JR/invoke (JR/invoke @l_aStreetAddress :jm_getName_0) :jm_compareTo_1 (JR/sget 'ShippingAddressData "TAX")) 0)
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Not a valid tax location<br/>")))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to create validateInfo" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Creating ValidationInfo")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'AddTaxValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'ShippingAddressView this :jm_getTransformInfoInterface_0)))



