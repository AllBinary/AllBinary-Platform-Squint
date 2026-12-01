;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.input.form

(ns PlayersSingletonFactory (:require-macros [JR]))

(JR/register 'PlayersSingletonFactory nil '[])

(def jsv_total (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_total [] (JR/ensure-init jclinit-state jclinit) @jsv_total)
(defn jstatic_set_total [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_total v))

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PlayersSingletonFactory)] (jinit_0 o) o))



