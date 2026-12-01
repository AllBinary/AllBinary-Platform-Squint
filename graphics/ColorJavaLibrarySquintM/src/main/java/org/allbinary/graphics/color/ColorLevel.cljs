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
;; package org.allbinary.graphics.color

(ns ColorLevel (:require-macros [JR]))

(JR/register 'ColorLevel nil '[])

(def jsv_COLOR_MASK (atom 0))
(def jsv_MIN (atom 0))
(def jsv_AVG (atom 0))
(def jsv_LIGHT (atom 0))
(def jsv_HIGH (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_COLOR_MASK [] (JR/ensure-init jclinit-state jclinit) @jsv_COLOR_MASK)
(defn jstatic_set_COLOR_MASK [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COLOR_MASK v))
(defn jstatic_MIN [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN)
(defn jstatic_set_MIN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN v))
(defn jstatic_AVG [] (JR/ensure-init jclinit-state jclinit) @jsv_AVG)
(defn jstatic_set_AVG [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_AVG v))
(defn jstatic_LIGHT [] (JR/ensure-init jclinit-state jclinit) @jsv_LIGHT)
(defn jstatic_set_LIGHT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LIGHT v))
(defn jstatic_HIGH [] (JR/ensure-init jclinit-state jclinit) @jsv_HIGH)
(defn jstatic_set_HIGH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_HIGH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_COLOR_MASK (int 0x00FFFFFF))
    (reset! jsv_MIN (int 0x44))
    (reset! jsv_AVG (int 0x77))
    (reset! jsv_LIGHT (int 0xAA))
    (reset! jsv_HIGH (int 0xEE))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ColorLevel)] (jinit_0 o) o))



