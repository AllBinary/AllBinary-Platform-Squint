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
;; package org.allbinary.business.user.commerce.inventory.item.group

(ns BasicGroupItemData (:require-macros [JR]))

(JR/register 'BasicGroupItemData nil '[])

(def jsv_ITEM_ONE (atom nil))
(def jsv_ITEM_TWO (atom nil))
(def jsv_ITEM_THREE (atom nil))
(def jsv_ITEM_FOUR (atom nil))
(def jsv_ITEM_FIVE (atom nil))
(def jsv_ITEM_SIX (atom nil))
(def jsv_ITEM_SEVEN (atom nil))
(def jsv_ITEM_EIGHT (atom nil))
(def jsv_ITEM_NINE (atom nil))
(def jsv_ITEM_TEN (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ITEM_ONE [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_ONE)
(defn jstatic_set_ITEM_ONE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_ONE v))
(defn jstatic_ITEM_TWO [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_TWO)
(defn jstatic_set_ITEM_TWO [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_TWO v))
(defn jstatic_ITEM_THREE [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_THREE)
(defn jstatic_set_ITEM_THREE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_THREE v))
(defn jstatic_ITEM_FOUR [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_FOUR)
(defn jstatic_set_ITEM_FOUR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_FOUR v))
(defn jstatic_ITEM_FIVE [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_FIVE)
(defn jstatic_set_ITEM_FIVE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_FIVE v))
(defn jstatic_ITEM_SIX [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_SIX)
(defn jstatic_set_ITEM_SIX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_SIX v))
(defn jstatic_ITEM_SEVEN [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_SEVEN)
(defn jstatic_set_ITEM_SEVEN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_SEVEN v))
(defn jstatic_ITEM_EIGHT [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_EIGHT)
(defn jstatic_set_ITEM_EIGHT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_EIGHT v))
(defn jstatic_ITEM_NINE [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_NINE)
(defn jstatic_set_ITEM_NINE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_NINE v))
(defn jstatic_ITEM_TEN [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEM_TEN)
(defn jstatic_set_ITEM_TEN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEM_TEN v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ITEM_ONE "BASICGROUPITEM_ONE")
    (reset! jsv_ITEM_TWO "BASICGROUPITEM_TWO")
    (reset! jsv_ITEM_THREE "BASICGROUPITEM_THREE")
    (reset! jsv_ITEM_FOUR "BASICGROUPITEM_FOUR")
    (reset! jsv_ITEM_FIVE "BASICGROUPITEM_FIVE")
    (reset! jsv_ITEM_SIX "BASICGROUPITEM_SIX")
    (reset! jsv_ITEM_SEVEN "BASICGROUPITEM_SEVEN")
    (reset! jsv_ITEM_EIGHT "BASICGROUPITEM_EIGHT")
    (reset! jsv_ITEM_NINE "BASICGROUPITEM_NINE")
    (reset! jsv_ITEM_TEN "BASICGROUPITEM_TEN")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BasicGroupItemData)] (jinit_0 o) o))



