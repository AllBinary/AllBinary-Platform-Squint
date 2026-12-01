;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot  
;; Generated Code Do Not Modify
;; package org.allbinary.media.audio

(ns SelectBuildingSound (:require-macros [JR]))

(JR/register 'SelectBuildingSound 'CompositeSound '[])

(def jsv_soundInterface (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_soundInterface [] (JR/ensure-init jclinit-state jclinit) @jsv_soundInterface)
(defn jstatic_set_soundInterface [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_soundInterface v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_soundInterface (SelectBuildingSound/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        (CompositeSound/jinit_1 this "resource:/wav/select_building.wav") (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SelectBuildingSound)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SelectBuildingSound/jstatic_soundInterface)))



