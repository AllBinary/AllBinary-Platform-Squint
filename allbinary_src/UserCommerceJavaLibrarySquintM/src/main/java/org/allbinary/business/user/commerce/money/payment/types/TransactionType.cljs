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

(ns TransactionType (:require-macros [JR]))

(JR/register 'TransactionType nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/fset this :name @l_name))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'TransactionType)] (jinit_1 o p_name) o))

    
(defn jm_isEqual_1 [this p_transactionType]
  (let [ l_transactionType (volatile! p_transactionType)]
        (if (== (JR/invoke (JR/to-string-of this) :jm_compareTo_1 (JR/to-string-of @l_transactionType)) 0)
            (do
            true)
            (do
            false))))
(JR/signature 'TransactionType :jm_isEqual_1 "Lorg/allbinary/business/user/commerce/money/payment/types/TransactionType;" 'jm_isEqual_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :name)))



