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
;; package org.allbinary.business.user.commerce.inventory

(ns InventoryData (:require-macros [JR]))

(JR/register 'InventoryData nil '[])

(def jsv_INVENTORY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_INVENTORY [] (JR/ensure-init jclinit-state jclinit) @jsv_INVENTORY)
(defn jstatic_set_INVENTORY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INVENTORY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_INVENTORY "INVENTORY")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InventoryData)] (jinit_0 o) o))



