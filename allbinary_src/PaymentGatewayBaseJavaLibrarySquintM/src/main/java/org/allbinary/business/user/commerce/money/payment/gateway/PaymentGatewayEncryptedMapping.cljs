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

(ns PaymentGatewayEncryptedMapping (:require-macros [JR]))

(JR/register 'PaymentGatewayEncryptedMapping nil '[TableMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :paymentGatewayInterface nil)
  this)

    
(defn jinit_1 [this p_paymentGatewayInterface]
  (let [ l_paymentGatewayInterface (volatile! p_paymentGatewayInterface)]
    nil (jinitfields this)
        (JR/fset this :paymentGatewayInterface @l_paymentGatewayInterface))
  this)

(defn jnew_1 [p_paymentGatewayInterface ]
  (let [o (JR/alloc 'PaymentGatewayEncryptedMapping)] (jinit_1 o p_paymentGatewayInterface) o))

    
(defn jm_toHashMap_0 [this]
  (let []
        (JR/invoke (JR/fget this :paymentGatewayInterface) :jm_toHashMap_1 true)))

    
(defn jm_toVector_0 [this]
  (let []
        (JR/invoke (JR/fget this :paymentGatewayInterface) :jm_toVector_1 true)))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke (JR/fget this :paymentGatewayInterface) :jm_getKey_0)))



