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
;; package org.allbinary.business.user.commerce.money.payment.gateway.processor

(ns PaymentProcessorInterfaceFactory (:require-macros [JR]))

(JR/register 'PaymentProcessorInterfaceFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PaymentProcessorInterfaceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PaymentProcessorInterfaceFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentProcessorInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface p_transformInfoInterface l_paymentTransactionInterface (volatile! nil) l_gatewayName (volatile! nil) l_paymentType (volatile! nil) l_paymentProcessorInterfaceFactoryInterface (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_paymentTransactionInterface (JR/invoke (JR/scall 'PaymentTransactionInterfaceRequestFactory :jm_getInstance_0) :jm_getInstance_1 l_transformInfoInterface))
                (vreset! l_gatewayName (JR/invoke (JR/invoke @l_paymentTransactionInterface :jm_getOrderHistory_0) :jm_getPaymentMethod_0))
                (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_gatewayName))
                    (do
                    (vreset! l_paymentType (JR/invoke (JR/scall 'PaymentTypeUtil :jm_getInstance_0) :jm_get_1 @l_gatewayName))
                    (vreset! l_paymentProcessorInterfaceFactoryInterface (JR/invoke @l_paymentType :jm_getPaymentProcessorInterfaceFactoryInterface_0))
                    (JR/jreturn (JR/invoke @l_paymentProcessorInterfaceFactoryInterface :jm_getInstance_2 l_transformInfoInterface @l_paymentTransactionInterface))))
                (JR/jthrow (JR/jvm-new java.lang.Exception "Error Getting PaymentProcessorInterface")))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENTERROR))
                    (do
                    (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
                (JR/jthrow @l_e)) :else (throw jt)))))))))
(JR/signature 'PaymentProcessorInterfaceFactory :jm_getInstance_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_1)



