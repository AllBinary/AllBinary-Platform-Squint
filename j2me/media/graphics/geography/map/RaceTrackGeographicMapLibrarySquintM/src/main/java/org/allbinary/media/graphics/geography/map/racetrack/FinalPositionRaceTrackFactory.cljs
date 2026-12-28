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
;; package org.allbinary.media.graphics.geography.map.racetrack

(ns FinalPositionRaceTrackFactory (:require-macros [JR]))

(JR/register 'FinalPositionRaceTrackFactory nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_FIRST_POSITION (atom 0))
(def jsv_index (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_FIRST_POSITION [] (JR/ensure-init jclinit-state jclinit) @jsv_FIRST_POSITION)
(defn jstatic_set_FIRST_POSITION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FIRST_POSITION v))
(defn jstatic_index [] (JR/ensure-init jclinit-state jclinit) @jsv_index)
(defn jstatic_set_index [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_index v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    (reset! jsv_FIRST_POSITION 1)
    (reset! jsv_index (FinalPositionRaceTrackFactory/jstatic_FIRST_POSITION))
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
  (let [o (JR/alloc 'FinalPositionRaceTrackFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil](JR/method
        (JR/locking (FinalPositionRaceTrackFactory/jstatic_CLASS_LOCK_OBJECT)
            (JR/jreturn (JR/ginc (fn [] (FinalPositionRaceTrackFactory/jstatic_index)) (fn [v] (FinalPositionRaceTrackFactory/jstatic_set_index v)) 1 :int true))))))

    
(defn jm_reset_0 []
  (let [this nil]
        (JR/locking (FinalPositionRaceTrackFactory/jstatic_CLASS_LOCK_OBJECT)
            (FinalPositionRaceTrackFactory/jstatic_set_index (FinalPositionRaceTrackFactory/jstatic_FIRST_POSITION)))))



