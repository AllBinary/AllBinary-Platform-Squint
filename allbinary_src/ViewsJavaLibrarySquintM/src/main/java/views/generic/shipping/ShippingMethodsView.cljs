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
;; package views.generic.shipping

(ns ShippingMethodsView (:require-macros [JR]))

(JR/register 'ShippingMethodsView 'HttpStoreComponentView '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :shippingMethods nil)
  (JR/fdefault this :storeFrontInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0)))
        (JR/fset this :shippingMethods (ShippingMethods/jnew_2 (JR/fget this :abeClientInformation) (JR/fget this :storeFrontInterface))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'ShippingMethodsView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_shippingMethodsNode (volatile! nil) l_order (volatile! nil) l_basket (volatile! nil) l_shippingAddressesEntityInterface (volatile! nil) l_streetAddress (volatile! nil) l_shippingVector (volatile! nil) l_size (volatile! nil) l_shippingMethodNode (volatile! nil) l_shipping (volatile! nil) l_shippingView (volatile! nil) l_shippingCost (volatile! nil) l_subTotal (volatile! nil) l_taxRate (volatile! nil) l_tax (volatile! nil) l_total (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_shippingMethodsNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'ShippingMethodsData "SHIPPINGMETHODSORDERSUMMARIES")))
            (vreset! l_order (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getOrder_0))
            (vreset! l_basket (JR/invoke (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getOrder_0) :jm_getBasket_0))
            (vreset! l_shippingAddressesEntityInterface (JR/invoke (JR/scall 'ShippingAddressesEntityFactory :jm_getInstance_0) :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getUserName_0)))
            (vreset! l_streetAddress (JR/invoke @l_shippingAddressesEntityInterface :jm_getDefault_0))
            (vreset! l_shippingVector (JR/invoke (JR/fget this :shippingMethods) :jm_get_0))
            (vreset! l_size (JR/invoke @l_shippingVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_shippingMethodNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'ShippingMethodsData "SHIPPINGMETHODORDERSUMMARY")))
                (vreset! l_shipping (JR/invoke @l_shippingVector :jm_get_1 @l_index))
                (vreset! l_shippingView @l_shipping)
                (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/invoke @l_shippingView :jm_toXmlNode_1 @l_document))
                (vreset! l_shippingCost (JR/invoke @l_shipping :jm_getCost_1 @l_order))
                (vreset! l_subTotal (JR/invoke @l_basket :jm_getSubTotal_0))
                (vreset! l_taxRate (JR/invoke (JR/invoke (JR/scall 'TaxFactory :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) (JR/fget this :storeFrontInterface)) :jm_getTaxRate_2 @l_streetAddress (JR/fget this :storeFrontInterface)))
                (vreset! l_tax (Money/jnew_0))
                (vreset! l_total (Money/jnew_0))
                (JR/invoke @l_total :jm_add_1 (JR/to-string-of @l_shippingCost))
                (JR/invoke @l_total :jm_add_1 (JR/to-string-of @l_subTotal))
                (JR/invoke @l_tax :jm_add_1 (JR/to-string-of @l_total))
                (JR/invoke @l_tax :jm_multiply_1 @l_taxRate)
                (JR/invoke @l_total :jm_add_1 (JR/to-string-of @l_tax))
                (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'ShippingMethodsData "SHIPPINGCOST") (JR/to-string-of @l_shippingCost)))
                (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'ShippingMethodsData "TAXRATE") (JR/to-string-of @l_taxRate)))
                (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'ShippingMethodsData "SUBTOTAL") (JR/to-string-of @l_subTotal)))
                (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'ShippingMethodsData "TAX") (JR/to-string-of @l_tax)))
                (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'ShippingMethodsData "TOTAL") (JR/to-string-of @l_total)))
                (JR/invoke @l_shippingMethodNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/invoke (JR/invoke (JR/fget this :shippingMethods) :jm_getDefault_0) :jm_getName_0)))
                (JR/invoke @l_shippingMethodsNode :jm_appendChild_1 @l_shippingMethodNode)))
            (JR/jreturn @l_shippingMethodsNode))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'ShippingMethodsView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_view_0 [this]
  (let [ l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view ShippingMethods")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



