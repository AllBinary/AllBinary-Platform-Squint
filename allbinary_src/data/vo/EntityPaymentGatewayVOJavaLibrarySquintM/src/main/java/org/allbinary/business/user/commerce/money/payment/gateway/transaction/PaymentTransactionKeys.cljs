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

(ns PaymentTransactionKeys (:require-macros [JR]))

(JR/register 'PaymentTransactionKeys nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :key nil)
  this)

    
(defn jinit_1 [this p_value]
  (let [ l_value (volatile! p_value)]
    nil (jinitfields this)
        (JR/fset this :key @l_value))
  this)

(defn jnew_1 [p_value ]
  (let [o (JR/alloc 'PaymentTransactionKeys)] (jinit_1 o p_value) o))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :key)))



