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

(ns CreditCardType (:require-macros [JR]))

(JR/register 'CreditCardType nil '[])

(def jsv_MAXLEN (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAXLEN [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXLEN)
(defn jstatic_set_MAXLEN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXLEN v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAXLEN 19)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_1 [this p_cardType]
  (let [ l_cardType (volatile! p_cardType)]
    nil (jinitfields this)
        (JR/fset this :name @l_cardType))
  this)

(defn jnew_1 [p_cardType ]
  (let [o (JR/alloc 'CreditCardType)] (jinit_1 o p_cardType) o))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :name)))



