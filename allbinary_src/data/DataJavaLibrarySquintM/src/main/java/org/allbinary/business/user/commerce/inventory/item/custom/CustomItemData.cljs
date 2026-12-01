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
;; package org.allbinary.business.user.commerce.inventory.item.custom

(ns CustomItemData (:require-macros [JR]))

(JR/register 'CustomItemData nil '[])

(def jsv_PACKAGE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_PACKAGE [] (JR/ensure-init jclinit-state jclinit) @jsv_PACKAGE)
(defn jstatic_set_PACKAGE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PACKAGE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_PACKAGE "CUSTOMITEM_PACKAGE")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CustomItemData)] (jinit_0 o) o))



