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
;; package org.allbinary.business.user.commerce.inventory.order

(ns OrderProcessorUtil (:require-macros [JR]))

(JR/register 'OrderProcessorUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OrderProcessorUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ORDER_PROCESSED nil)
    (JR/fset this :ORDER_PROCESSED "Order Processed")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OrderProcessorUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OrderProcessorUtil/jstatic_instance)))

    
(defn jm_process_2 [this p_userName p_order]
  (let [ l_userName (volatile! p_userName) l_order (volatile! p_order) l_orderItems (volatile! nil) l_orderHistory (volatile! nil)]
        (vreset! l_orderItems (OrderItemsEntity/jnew_0))
        (vreset! l_orderHistory (OrderHistoryEntity/jnew_0))
        (JR/invoke @l_order :jm_setId_1 (JR/invoke (OrderIdGenerator/jnew_0) :jm_getNext_0))
        (JR/invoke @l_orderItems :jm_insert_2 @l_userName @l_order)
        (JR/invoke @l_orderHistory :jm_insert_2 @l_userName @l_order)
        (JR/fget this :ORDER_PROCESSED)))
(JR/signature 'OrderProcessorUtil :jm_process_2 "Ljava/lang/String;Lorg/allbinary/business/user/commerce/inventory/order/Order;" 'jm_process_2)



