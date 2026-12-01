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
;; package org.allbinary.business.user.commerce.inventory.item

(ns ItemData (:require-macros [JR]))

(JR/register 'ItemData nil '[])

(def jsv_ITEM (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ITEM [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM)
(defn jstatic_set_ITEM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ITEM "ITEM")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ItemData)] (jinit_0 o) o))



