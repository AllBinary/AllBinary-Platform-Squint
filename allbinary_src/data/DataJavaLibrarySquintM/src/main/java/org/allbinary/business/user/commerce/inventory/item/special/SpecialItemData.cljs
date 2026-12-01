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
;; package org.allbinary.business.user.commerce.inventory.item.special

(ns SpecialItemData (:require-macros [JR]))

(JR/register 'SpecialItemData nil '[])

(def jsv_START_TIME (atom nil))
(def jsv_END_TIME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_START_TIME [] (JR/ensure-init jclinit-state jclinit) @jsv_START_TIME)
(defn jstatic_set_START_TIME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_START_TIME v))
(defn jstatic_END_TIME [] (JR/ensure-init jclinit-state jclinit) @jsv_END_TIME)
(defn jstatic_set_END_TIME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_END_TIME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_START_TIME "SPECIALITEM_START_TIME")
    (reset! jsv_END_TIME "SPECIALITEM_END_TIME")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SpecialItemData)] (jinit_0 o) o))



