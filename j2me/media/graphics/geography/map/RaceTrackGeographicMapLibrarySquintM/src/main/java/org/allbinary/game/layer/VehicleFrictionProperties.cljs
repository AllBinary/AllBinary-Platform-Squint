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
;; package org.allbinary.game.layer

(ns VehicleFrictionProperties (:require-macros [JR]))

(JR/register 'VehicleFrictionProperties 'FrictionProperties '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :TIRE_FRICTION_NOMINATOR 0)
  (JR/fdefault this :BRAKE_FRICTION_NOMINATOR 0)
  (JR/fdefault this :AIR_FRICTION_NOMINATOR 0)
  (JR/fdefault this :CRASH_FRICTION_NOMINATOR 0)
  this)

    
(defn jinit_4 [this p_tireFriction p_brakeFriction p_airFriction p_crashFriction]
  (let [ l_tireFriction (volatile! p_tireFriction) l_brakeFriction (volatile! p_brakeFriction) l_airFriction (volatile! p_airFriction) l_crashFriction (volatile! p_crashFriction)]
    (FrictionProperties/jinit_0 this) (jinitfields this)
        (JR/fset this :TIRE_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_tireFriction)))
        (JR/fset this :BRAKE_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_brakeFriction)))
        (JR/fset this :AIR_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_airFriction)))
        (JR/fset this :CRASH_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_crashFriction))))
  this)

(defn jnew_4 [p_tireFriction p_brakeFriction p_airFriction p_crashFriction ]
  (let [o (JR/alloc 'VehicleFrictionProperties)] (jinit_4 o p_tireFriction p_brakeFriction p_airFriction p_crashFriction) o))

    
(defn jm_getTireFrictionNominator_0 [this]
  (let []
        (JR/fget this :TIRE_FRICTION_NOMINATOR)))

    
(defn jm_getBrakeFrictionNominator_0 [this]
  (let []
        (JR/fget this :BRAKE_FRICTION_NOMINATOR)))

    
(defn jm_getAirFrictionNominator_0 [this]
  (let []
        (JR/fget this :AIR_FRICTION_NOMINATOR)))

    
(defn jm_getCrashFrictionNominator_0 [this]
  (let []
        (JR/fget this :CRASH_FRICTION_NOMINATOR)))



