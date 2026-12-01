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

(ns CreditCardTypeFactory (:require-macros [JR]))

(JR/register 'CreditCardTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CreditCardTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :VISA nil)
  (JR/fdefault this :MASTERCARD nil)
  (JR/fdefault this :DISCOVER nil)
  (JR/fdefault this :AMERICANEXPRESS nil)
    (JR/fset this :VISA (CreditCardType/jnew_1 "Visa"))
    (JR/fset this :MASTERCARD (CreditCardType/jnew_1 "MasterCard"))
    (JR/fset this :DISCOVER (CreditCardType/jnew_1 "Discover"))
    (JR/fset this :AMERICANEXPRESS (CreditCardType/jnew_1 "AMX"))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CreditCardTypeFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CreditCardTypeFactory/jstatic_instance)))



