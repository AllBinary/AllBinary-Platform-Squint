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

(ns RaceTrackFrictionProperties (:require-macros [JR]))

(JR/register 'RaceTrackFrictionProperties nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ROAD_FRICTION_NOMINATOR 0)
  (JR/fdefault this :GROUND_FRICTION_NOMINATOR 0)
  this)

    
(defn jinit_2 [this p_roadFriction p_groundFriction]
  (let [ l_roadFriction (volatile! p_roadFriction) l_groundFriction (volatile! p_groundFriction)]
    nil (jinitfields this)
        (JR/fset this :ROAD_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_roadFriction)))
        (JR/fset this :GROUND_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_groundFriction))))
  this)

(defn jnew_2 [p_roadFriction p_groundFriction ]
  (let [o (JR/alloc 'RaceTrackFrictionProperties)] (jinit_2 o p_roadFriction p_groundFriction) o))

    
(defn jm_getRoadFrictionNominator_0 [this]
  (let []
        (JR/fget this :ROAD_FRICTION_NOMINATOR)))

    
(defn jm_getGroundFrictionNominator_0 [this]
  (let []
        (JR/fget this :GROUND_FRICTION_NOMINATOR)))



