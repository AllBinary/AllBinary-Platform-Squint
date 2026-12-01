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
;; package org.allbinary.business.user.commerce.shipping.modules

(ns PickUpShippingModule (:require-macros [JR]))

(JR/register 'PickUpShippingModule nil '[ShippingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :description nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :name "No Shipping (For Pickup Orders Only)")
    (JR/fset this :description "This shipping method is for pickup orders only.")
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PickUpShippingModule)] (jinit_0 o) o))

    
(defn jm_getCost_1 [this p_order]
  (let [ l_order (volatile! p_order)]
        (Money/jnew_0)))
(JR/signature 'PickUpShippingModule :jm_getCost_1 "Lorg/allbinary/business/user/commerce/inventory/order/OrderInterface;" 'jm_getCost_1)

    
(defn jm_getDescription_0 [this]
  (let []
        (JR/fget this :description)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))



