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
;; package org.allbinary.business.user.commerce.money.payment.gateway.transaction

(ns PaymentTransactionInterfaceFactory (:require-macros [JR]))

(JR/register 'PaymentTransactionInterfaceFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PaymentTransactionInterfaceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PaymentTransactionInterfaceFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentTransactionInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_orderReview]
  (let [ l_orderReview (volatile! p_orderReview) l_gatewayName (volatile! nil) l_paymentType (volatile! nil) l_paymentTransactionInterfaceFactoryInterface (volatile! nil) l_paymentTransactionInterface (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_gatewayName (JR/invoke @l_orderReview :jm_getPaymentMethod_0))
            (if (some? @l_gatewayName)
                (do
                (vreset! l_paymentType (JR/invoke (JR/scall 'PaymentTypeUtil :jm_getInstance_0) :jm_get_1 @l_gatewayName))
                (vreset! l_paymentTransactionInterfaceFactoryInterface (JR/invoke @l_paymentType :jm_getPaymentTransactionInterfaceFactoryInterface_0))
                (vreset! l_paymentTransactionInterface (JR/invoke @l_paymentTransactionInterfaceFactoryInterface :jm_getInstance_1 @l_orderReview))
                (JR/jreturn @l_paymentTransactionInterface)))
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s (str (JR/s "Failed to create PaymentTransactionInterface: ") (JR/s "GatewayName is: "))) (JR/s @l_gatewayName)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENTERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate test data" this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'PaymentTransactionInterfaceFactory :jm_getInstance_1 "Lorg/allbinary/business/user/commerce/inventory/order/OrderHistory;" 'jm_getInstance_1)



