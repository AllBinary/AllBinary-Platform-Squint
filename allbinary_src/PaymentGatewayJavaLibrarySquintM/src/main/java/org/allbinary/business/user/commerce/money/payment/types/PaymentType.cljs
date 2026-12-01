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
;; package org.allbinary.business.user.commerce.money.payment.types

(ns PaymentType (:require-macros [JR]))

(JR/register 'PaymentType nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :basicPaymentType nil)
  (JR/fdefault this :paymentTransactionInterfaceFactoryInterface nil)
  (JR/fdefault this :paymentProcessorInterfaceFactoryInterface nil)
  this)

    
(defn jinit_1 [this p_basicPaymentType]
  (let [ l_basicPaymentType (volatile! p_basicPaymentType)]
    nil (jinitfields this)
        (JR/fset this :basicPaymentType @l_basicPaymentType)
        (JR/fset this :paymentTransactionInterfaceFactoryInterface nil)
        (JR/fset this :paymentProcessorInterfaceFactoryInterface nil)
        (JR/invoke (JR/scall 'PaymentTypeUtil :jm_getInstance_0) :jm_add_1 this))
  this)

(defn jnew_1 [p_basicPaymentType ]
  (let [o (JR/alloc 'PaymentType)] (jinit_1 o p_basicPaymentType) o))

    
(defn jinit_3 [this p_basicPaymentType p_paymentTransactionInterfaceFactoryInterface p_paymentProcessorInterfaceFactoryInterface]
  (let [ l_basicPaymentType (volatile! p_basicPaymentType) l_paymentTransactionInterfaceFactoryInterface (volatile! p_paymentTransactionInterfaceFactoryInterface) l_paymentProcessorInterfaceFactoryInterface (volatile! p_paymentProcessorInterfaceFactoryInterface)]
    nil (jinitfields this)
        (JR/fset this :basicPaymentType @l_basicPaymentType)
        (JR/fset this :paymentTransactionInterfaceFactoryInterface @l_paymentTransactionInterfaceFactoryInterface)
        (JR/fset this :paymentProcessorInterfaceFactoryInterface @l_paymentProcessorInterfaceFactoryInterface)
        (JR/invoke (JR/scall 'PaymentTypeUtil :jm_getInstance_0) :jm_add_1 this))
  this)

(defn jnew_3 [p_basicPaymentType p_paymentTransactionInterfaceFactoryInterface p_paymentProcessorInterfaceFactoryInterface ]
  (let [o (JR/alloc 'PaymentType)] (jinit_3 o p_basicPaymentType p_paymentTransactionInterfaceFactoryInterface p_paymentProcessorInterfaceFactoryInterface) o))

    
(defn jm_getPaymentTransactionInterfaceFactoryInterface_0 [this]
  (let []
        (if (nil? (JR/fget this :paymentTransactionInterfaceFactoryInterface))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "PaymentTransactionInterfaceFactoryInterface is Null"))))
        (JR/fget this :paymentTransactionInterfaceFactoryInterface)))

    
(defn jm_getPaymentProcessorInterfaceFactoryInterface_0 [this]
  (let []
        (if (nil? (JR/fget this :paymentProcessorInterfaceFactoryInterface))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "PaymentProcessorInterfaceFactoryInterface is Null"))))
        (JR/fget this :paymentProcessorInterfaceFactoryInterface)))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_addAllList_1 (JR/invoke (JR/invoke this :jm_getBasicPaymentType_0) :jm_toVector_0))
        (if (some? (JR/fget this :paymentTransactionInterfaceFactoryInterface))
            (do
            (JR/invoke @l_vector :jm_add_1 (JR/class-name (JR/fget this :paymentTransactionInterfaceFactoryInterface)))))
        (if (some? (JR/fget this :paymentProcessorInterfaceFactoryInterface))
            (do
            (JR/invoke @l_vector :jm_add_1 (JR/class-name (JR/fget this :paymentProcessorInterfaceFactoryInterface)))))
        @l_vector))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_putAll_1 (JR/invoke (JR/invoke this :jm_getBasicPaymentType_0) :jm_toHashMap_0))
        (if (some? (JR/fget this :paymentTransactionInterfaceFactoryInterface))
            (do
            (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE")) (JR/class-name (JR/fget this :paymentTransactionInterfaceFactoryInterface)))))
        (if (some? (JR/fget this :paymentProcessorInterfaceFactoryInterface))
            (do
            (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PAYMENTPROCESSORINTERFACEFACTORYINTERFACE")) (JR/class-name (JR/fget this :paymentProcessorInterfaceFactoryInterface)))))
        @l_hashMap))

    
(defn jm_getBasicPaymentType_0 [this]
  (let []
        (JR/fget this :basicPaymentType)))



