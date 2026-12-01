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
;; package org.allbinary.logic.visual.transform.info

(ns BasicViewData (:require-macros [JR]))

(JR/register 'BasicViewData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicViewData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :GENERICDIR nil)
  (JR/fdefault this :USERDIR nil)
  (JR/fdefault this :ADDRESSDIR nil)
  (JR/fdefault this :BILLINGADDRESSDIR nil)
  (JR/fdefault this :SHIPPINGADDRESSDIR nil)
  (JR/fdefault this :COMMERCEDIR nil)
  (JR/fdefault this :INVENTORYDIR nil)
  (JR/fdefault this :BASKETDIR nil)
  (JR/fdefault this :ITEMDIR nil)
  (JR/fdefault this :MONEYDIR nil)
  (JR/fdefault this :SHIPPINGDIR nil)
  (JR/fdefault this :ORDERDIR nil)
  (JR/fdefault this :ORDEREMAILDIR nil)
  (JR/fdefault this :ORDERHISTORYDIR nil)
  (JR/fdefault this :ORDERREVIEWDIR nil)
  (JR/fdefault this :PAYMENTDIR nil)
  (JR/fdefault this :GENERATIONDIR nil)
  (JR/fdefault this :PRODUCTSDIR nil)
  (JR/fdefault this :IGNOREXMLXSL nil)
  (JR/fdefault this :REVIEWORDERVIEWXSL nil)
  (JR/fdefault this :ORDERVIEWXSL nil)
  (JR/fdefault this :INVENTORYXSL nil)
  (JR/fdefault this :BASKETXSL nil)
  (JR/fdefault this :CHECKOUTBASKETXSL nil)
  (JR/fdefault this :MINIBASKETXSL nil)
  (JR/fdefault this :BILLINGADDRESSCHANGEFORMXSL nil)
  (JR/fdefault this :BILLINGADDRESSINPUTFORMXSL nil)
  (JR/fdefault this :BILLINGADDRESSVIEWXSL nil)
  (JR/fdefault this :SHIPPINGADDRESSCHANGEFORMXSL nil)
  (JR/fdefault this :SHIPPINGADDRESSINPUTFORMXSL nil)
  (JR/fdefault this :SHIPPINGADDRESSVIEWXSL nil)
  (JR/fdefault this :NEWTAXADDRESSXSL nil)
  (JR/fdefault this :EDITTAXADDRESSXSL nil)
  (JR/fdefault this :SHIPPINGMETHODSXSL nil)
  (JR/fdefault this :ORDERCUSTOMEREMAILVIEWXSL nil)
  (JR/fdefault this :ORDERMANAGEREMAILVIEWXSL nil)
  (JR/fdefault this :EDITCUSTOMERXSL nil)
  (JR/fdefault this :ORDERHISTORYXSL nil)
  (JR/fdefault this :PAYMENTVIEWXSL nil)
  (JR/fdefault this :SUMMARYXSL nil)
  (JR/fdefault this :PAYMENTGATEWAYOPTIONSXSL nil)
  (JR/fdefault this :MAKEPAYMENTVIEWXSL nil)
    (JR/fset this :GENERICDIR "generic/")
    (JR/fset this :USERDIR (str (JR/s (JR/fget this :GENERICDIR)) (JR/s "user/")))
    (JR/fset this :ADDRESSDIR (str (JR/s (JR/fget this :USERDIR)) (JR/s "address/")))
    (JR/fset this :BILLINGADDRESSDIR (str (JR/s (JR/fget this :ADDRESSDIR)) (JR/s "billing/")))
    (JR/fset this :SHIPPINGADDRESSDIR (str (JR/s (JR/fget this :ADDRESSDIR)) (JR/s "shipping/")))
    (JR/fset this :COMMERCEDIR (str (JR/s (JR/fget this :USERDIR)) (JR/s "commerce/")))
    (JR/fset this :INVENTORYDIR (str (JR/s (JR/fget this :COMMERCEDIR)) (JR/s "inventory/")))
    (JR/fset this :BASKETDIR (str (JR/s (JR/fget this :INVENTORYDIR)) (JR/s "basket/")))
    (JR/fset this :ITEMDIR (str (JR/s (JR/fget this :INVENTORYDIR)) (JR/s "item/")))
    (JR/fset this :MONEYDIR (str (JR/s (JR/fget this :COMMERCEDIR)) (JR/s "money/")))
    (JR/fset this :SHIPPINGDIR (str (JR/s (JR/fget this :COMMERCEDIR)) (JR/s "shipping/")))
    (JR/fset this :ORDERDIR (str (JR/s (JR/fget this :INVENTORYDIR)) (JR/s "order/")))
    (JR/fset this :ORDEREMAILDIR (str (JR/s (JR/fget this :ORDERDIR)) (JR/s "email/")))
    (JR/fset this :ORDERHISTORYDIR (str (JR/s (JR/fget this :ORDERDIR)) (JR/s "history/")))
    (JR/fset this :ORDERREVIEWDIR (str (JR/s (JR/fget this :ORDERDIR)) (JR/s "review/")))
    (JR/fset this :PAYMENTDIR (str (JR/s (JR/fget this :MONEYDIR)) (JR/s "payment/")))
    (JR/fset this :GENERATIONDIR (str (JR/s (JR/fget this :GENERICDIR)) (JR/s "generation/")))
    (JR/fset this :PRODUCTSDIR (str (JR/s (JR/fget this :GENERICDIR)) (JR/s "products/")))
    (JR/fset this :IGNOREXMLXSL (str (JR/s (JR/fget this :GENERICDIR)) (JR/s "ignoreXmlView.xsl")))
    (JR/fset this :REVIEWORDERVIEWXSL (str (JR/s (JR/fget this :ORDERREVIEWDIR)) (JR/s "reviewOrderView.xsl")))
    (JR/fset this :ORDERVIEWXSL (JR/fget this :REVIEWORDERVIEWXSL))
    (JR/fset this :INVENTORYXSL (str (JR/s (JR/fget this :INVENTORYDIR)) (JR/s "inventory.xsl")))
    (JR/fset this :BASKETXSL (str (JR/s (JR/fget this :BASKETDIR)) (JR/s "basket.xsl")))
    (JR/fset this :CHECKOUTBASKETXSL (str (JR/s (JR/fget this :BASKETDIR)) (JR/s "staticBasket.xsl")))
    (JR/fset this :MINIBASKETXSL (str (JR/s (JR/fget this :BASKETDIR)) (JR/s "miniBasket.xsl")))
    (JR/fset this :BILLINGADDRESSCHANGEFORMXSL (str (JR/s (JR/fget this :BILLINGADDRESSDIR)) (JR/s "billingAddressChangeForm.xsl")))
    (JR/fset this :BILLINGADDRESSINPUTFORMXSL (str (JR/s (JR/fget this :BILLINGADDRESSDIR)) (JR/s "billingAddressInputForm.xsl")))
    (JR/fset this :BILLINGADDRESSVIEWXSL (str (JR/s (JR/fget this :BILLINGADDRESSDIR)) (JR/s "billingAddressView.xsl")))
    (JR/fset this :SHIPPINGADDRESSCHANGEFORMXSL (str (JR/s (JR/fget this :SHIPPINGADDRESSDIR)) (JR/s "shippingAddressChangeForm.xsl")))
    (JR/fset this :SHIPPINGADDRESSINPUTFORMXSL (str (JR/s (JR/fget this :SHIPPINGADDRESSDIR)) (JR/s "shippingAddressInputForm.xsl")))
    (JR/fset this :SHIPPINGADDRESSVIEWXSL (str (JR/s (JR/fget this :SHIPPINGADDRESSDIR)) (JR/s "shippingAddressView.xsl")))
    (JR/fset this :NEWTAXADDRESSXSL (str (JR/s (JR/fget this :SHIPPINGADDRESSDIR)) (JR/s "newTaxAddressView.xsl")))
    (JR/fset this :EDITTAXADDRESSXSL (str (JR/s (JR/fget this :SHIPPINGADDRESSDIR)) (JR/s "editTaxAddressView.xsl")))
    (JR/fset this :SHIPPINGMETHODSXSL (str (JR/s (JR/fget this :SHIPPINGDIR)) (JR/s "shippingMethods.xsl")))
    (JR/fset this :ORDERCUSTOMEREMAILVIEWXSL (str (JR/s (JR/fget this :ORDEREMAILDIR)) (JR/s "orderCustomerEmailView.xsl")))
    (JR/fset this :ORDERMANAGEREMAILVIEWXSL (str (JR/s (JR/fget this :ORDEREMAILDIR)) (JR/s "orderManagerEmailView.xsl")))
    (JR/fset this :EDITCUSTOMERXSL (str (JR/s (JR/fget this :USERDIR)) (JR/s "editCustomerInputForm.xsl")))
    (JR/fset this :ORDERHISTORYXSL (str (JR/s (JR/fget this :ORDERHISTORYDIR)) (JR/s "orderHistory.xsl")))
    (JR/fset this :PAYMENTVIEWXSL (str (JR/s (JR/fget this :PAYMENTDIR)) (JR/s "paymentView.xsl")))
    (JR/fset this :SUMMARYXSL (str (JR/s (JR/fget this :ITEMDIR)) (JR/s "summary/summary.xsl")))
    (JR/fset this :PAYMENTGATEWAYOPTIONSXSL (str (JR/s (JR/fget this :PAYMENTDIR)) (JR/s "paymentGatewayOptions.xsl")))
    (JR/fset this :MAKEPAYMENTVIEWXSL (str (JR/s (str (JR/s (JR/fget this :PAYMENTDIR)) (JR/s "invoice/"))) (JR/s "makePayment.xsl")))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BasicViewData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicViewData)] (jinit_0 o) o))



