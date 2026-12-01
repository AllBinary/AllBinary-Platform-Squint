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

(ns OrderData (:require-macros [JR]))

(JR/register 'OrderData nil '[])

(def jsv_ORDERS (atom nil))
(def jsv_ORDER (atom nil))
(def jsv_ID (atom nil))
(def jsv_CUSTOMERCOMMENT (atom nil))
(def jsv_CUSTOMERCANCELCOMMENT (atom nil))
(def jsv_STORECOMMENT (atom nil))
(def jsv_STORECANCELCOMMENT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ORDERS [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDERS)
(defn jstatic_set_ORDERS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDERS v))
(defn jstatic_ORDER [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDER)
(defn jstatic_set_ORDER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDER v))
(defn jstatic_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_ID)
(defn jstatic_set_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ID v))
(defn jstatic_CUSTOMERCOMMENT [] (JR/ensure-init jclinit-state jclinit) @jsv_CUSTOMERCOMMENT)
(defn jstatic_set_CUSTOMERCOMMENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CUSTOMERCOMMENT v))
(defn jstatic_CUSTOMERCANCELCOMMENT [] (JR/ensure-init jclinit-state jclinit) @jsv_CUSTOMERCANCELCOMMENT)
(defn jstatic_set_CUSTOMERCANCELCOMMENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CUSTOMERCANCELCOMMENT v))
(defn jstatic_STORECOMMENT [] (JR/ensure-init jclinit-state jclinit) @jsv_STORECOMMENT)
(defn jstatic_set_STORECOMMENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STORECOMMENT v))
(defn jstatic_STORECANCELCOMMENT [] (JR/ensure-init jclinit-state jclinit) @jsv_STORECANCELCOMMENT)
(defn jstatic_set_STORECANCELCOMMENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STORECANCELCOMMENT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ORDERS "ORDERS")
    (reset! jsv_ORDER "ORDER")
    (reset! jsv_ID "ORDER_ID")
    (reset! jsv_CUSTOMERCOMMENT "ORDER_CUSTOMER_COMMENT")
    (reset! jsv_CUSTOMERCANCELCOMMENT "ORDER_CUSTOMER_CANCEL_COMMENT")
    (reset! jsv_STORECOMMENT "ORDER_STORE_COMMENT")
    (reset! jsv_STORECANCELCOMMENT "ORDER_STORE_CANCEL_COMMENT")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OrderData)] (jinit_0 o) o))



