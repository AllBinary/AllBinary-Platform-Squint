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

(ns BasicPaymentType (:require-macros [JR]))

(JR/register 'BasicPaymentType nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :value nil)
  (JR/fdefault this :paymentGatewayInterfaceFactoryInterface nil)
  (JR/fdefault this :paymentGatewayDomNodeFactoryInterface nil)
  this)

    
(defn jinit_1 [this p_paymentMethod]
  (let [ l_paymentMethod (volatile! p_paymentMethod)]
    nil (jinitfields this)
        (JR/invoke this :jm_init_1 @l_paymentMethod))
  this)

(defn jnew_1 [p_paymentMethod ]
  (let [o (JR/alloc 'BasicPaymentType)] (jinit_1 o p_paymentMethod) o))

    
(defn jinit_3 [this p_paymentMethod p_paymentGatewayInterfaceFactoryInterface p_paymentGatewayDomNodeFactoryInterface]
  (let [ l_paymentMethod (volatile! p_paymentMethod) l_paymentGatewayInterfaceFactoryInterface (volatile! p_paymentGatewayInterfaceFactoryInterface) l_paymentGatewayDomNodeFactoryInterface (volatile! p_paymentGatewayDomNodeFactoryInterface)]
    nil (jinitfields this)
        (JR/invoke this :jm_init_1 @l_paymentMethod)
        (JR/fset this :paymentGatewayInterfaceFactoryInterface @l_paymentGatewayInterfaceFactoryInterface)
        (JR/fset this :paymentGatewayDomNodeFactoryInterface @l_paymentGatewayDomNodeFactoryInterface))
  this)

(defn jnew_3 [p_paymentMethod p_paymentGatewayInterfaceFactoryInterface p_paymentGatewayDomNodeFactoryInterface ]
  (let [o (JR/alloc 'BasicPaymentType)] (jinit_3 o p_paymentMethod p_paymentGatewayInterfaceFactoryInterface p_paymentGatewayDomNodeFactoryInterface) o))

    
(defn jm_init_1 [this p_paymentMethod]
  (let [ l_paymentMethod (volatile! p_paymentMethod) l_hashMap (volatile! nil) l_UNDERSCORE (volatile! nil) l_replace (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_UNDERSCORE "_")
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE) @l_UNDERSCORE)
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP) @l_UNDERSCORE)
        (JR/invoke @l_hashMap :jm_put_2 "-" @l_UNDERSCORE)
        (vreset! l_replace (Replace/jnew_1 @l_hashMap))
        (JR/fset this :name (JR/invoke @l_replace :jm_all_1 @l_paymentMethod))
        (JR/fset this :value @l_paymentMethod)
        (JR/invoke (JR/scall 'BasicPaymentTypeUtil :jm_getInstance_0) :jm_add_1 this)))
(JR/signature 'BasicPaymentType :jm_init_1 "Ljava/lang/String;" 'jm_init_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getValue_0 [this]
  (let []
        (JR/fget this :value)))

    
(defn jm_getPaymentGatewayInterfaceFactoryInterface_0 [this]
  (let []
        (if (nil? (JR/fget this :paymentGatewayInterfaceFactoryInterface))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "PaymentGatewayInterfaceFactoryInterface is Null"))))
        (JR/fget this :paymentGatewayInterfaceFactoryInterface)))

    
(defn jm_getPaymentGatewayDomNodeFactoryInterface_0 [this]
  (let []
        (if (nil? (JR/fget this :paymentGatewayDomNodeFactoryInterface))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "PaymentGatewayDomNodeFactoryInterface is Null"))))
        (JR/fget this :paymentGatewayDomNodeFactoryInterface)))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getName_0)))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :name))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :value))
        @l_vector))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) (JR/fget this :name))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "VALUE")) (JR/fget this :value))
        @l_hashMap))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :name)))



