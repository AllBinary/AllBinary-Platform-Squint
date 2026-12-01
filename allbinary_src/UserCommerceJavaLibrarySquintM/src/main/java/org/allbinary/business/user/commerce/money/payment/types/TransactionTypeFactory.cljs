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

(ns TransactionTypeFactory (:require-macros [JR]))

(JR/register 'TransactionTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransactionTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :SALE nil)
  (JR/fdefault this :CREDIT nil)
  (JR/fdefault this :AUTHORIZATION nil)
  (JR/fdefault this :DELAYEDCAPTURE nil)
  (JR/fdefault this :VOID nil)
  (JR/fdefault this :INQUIRY nil)
    (JR/fset this :SALE (TransactionType/jnew_1 "Sale"))
    (JR/fset this :CREDIT (TransactionType/jnew_1 "Credit"))
    (JR/fset this :AUTHORIZATION (TransactionType/jnew_1 "Authorization"))
    (JR/fset this :DELAYEDCAPTURE (TransactionType/jnew_1 "Delayed Capture"))
    (JR/fset this :VOID (TransactionType/jnew_1 "Void"))
    (JR/fset this :INQUIRY (TransactionType/jnew_1 "Inquiry"))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TransactionTypeFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransactionTypeFactory/jstatic_instance)))



