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
;; package org.allbinary.business.user.commerce.money.payment.gateway

(ns PaymentGatewayPageData (:require-macros [JR]))

(JR/register 'PaymentGatewayPageData nil '[])

(def jsv_EXTENSION (atom nil))
(def jsv_NAME (atom nil))
(def jsv_FORWARDMAKEPAYMENT (atom nil))
(def jsv_PAYMENTOPTIONS (atom nil))
(def jsv_STARTCHECKOUT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_EXTENSION [] (JR/ensure-init jclinit-state jclinit) @jsv_EXTENSION)
(defn jstatic_set_EXTENSION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_EXTENSION v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_FORWARDMAKEPAYMENT [] (JR/ensure-init jclinit-state jclinit) @jsv_FORWARDMAKEPAYMENT)
(defn jstatic_set_FORWARDMAKEPAYMENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FORWARDMAKEPAYMENT v))
(defn jstatic_PAYMENTOPTIONS [] (JR/ensure-init jclinit-state jclinit) @jsv_PAYMENTOPTIONS)
(defn jstatic_set_PAYMENTOPTIONS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PAYMENTOPTIONS v))
(defn jstatic_STARTCHECKOUT [] (JR/ensure-init jclinit-state jclinit) @jsv_STARTCHECKOUT)
(defn jstatic_set_STARTCHECKOUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STARTCHECKOUT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_EXTENSION ".jsp")
    (reset! jsv_NAME (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (reset! jsv_FORWARDMAKEPAYMENT "MakePayment.jsp")
    (reset! jsv_PAYMENTOPTIONS (str (JR/s "PaymentOptions") (JR/s (PaymentGatewayPageData/jstatic_EXTENSION))))
    (reset! jsv_STARTCHECKOUT (str (JR/s "StartCheckout") (JR/s (PaymentGatewayPageData/jstatic_EXTENSION))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MAKEPAYMENT nil)
  (JR/fdefault this :CHECKOUT nil)
  (JR/fdefault this :SHIPPING nil)
  (JR/fdefault this :SHIPPINGADDRESS nil)
  (JR/fdefault this :SHIPPINGADDRESSACTION nil)
  (JR/fdefault this :BILLINGADDRESS nil)
  (JR/fdefault this :PAYMENT nil)
  (JR/fdefault this :AUTHORIZE nil)
  (JR/fdefault this :FINISH nil)
  this)

    
(defn jinit_2 [this p_location p_paymentMethod]
  (let [ l_location (volatile! p_location) l_paymentMethod (volatile! p_paymentMethod) l_paymentMethodString (volatile! nil) l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_paymentMethodString (str (JR/s (PaymentGatewayPageData/jstatic_NAME)) (JR/s @l_paymentMethod)))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_location)
        (JR/invoke @l_stringBuffer :jm_append_1 "MakePayment")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :MAKEPAYMENT (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "Checkout")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :CHECKOUT (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "Shipping")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :SHIPPING (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "ShippingAddress")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :SHIPPINGADDRESS (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "ShippingAddressAction")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :SHIPPINGADDRESSACTION (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "BillingAddress")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :BILLINGADDRESS (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "Payment")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :PAYMENT (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "Authorize")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :AUTHORIZE (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_paymentMethodString)
        (JR/invoke @l_stringBuffer :jm_append_1 "PaymentFinish")
        (JR/invoke @l_stringBuffer :jm_append_1 (PaymentGatewayPageData/jstatic_EXTENSION))
        (JR/fset this :FINISH (JR/to-string-of @l_stringBuffer)))
  this)

(defn jnew_2 [p_location p_paymentMethod ]
  (let [o (JR/alloc 'PaymentGatewayPageData)] (jinit_2 o p_location p_paymentMethod) o))



