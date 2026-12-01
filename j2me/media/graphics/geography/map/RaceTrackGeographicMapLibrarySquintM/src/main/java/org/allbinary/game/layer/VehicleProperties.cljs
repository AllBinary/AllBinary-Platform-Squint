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

(ns VehicleProperties (:require-macros [JR]))

(JR/register 'VehicleProperties nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :velocityProperties nil)
  (JR/fdefault this :vehicleFrictionProperties nil)
  this)

    
(defn jinit_2 [this p_velocityProperties p_vehicleFrictionProperties]
  (let [ l_velocityProperties (volatile! p_velocityProperties) l_vehicleFrictionProperties (volatile! p_vehicleFrictionProperties)]
    nil (jinitfields this)
        (JR/fset this :velocityProperties @l_velocityProperties)
        (JR/fset this :vehicleFrictionProperties @l_vehicleFrictionProperties))
  this)

(defn jnew_2 [p_velocityProperties p_vehicleFrictionProperties ]
  (let [o (JR/alloc 'VehicleProperties)] (jinit_2 o p_velocityProperties p_vehicleFrictionProperties) o))

    
(defn jm_getVehicleFrictionProperties_0 [this]
  (let []
        (JR/fget this :vehicleFrictionProperties)))

    
(defn jm_setVehicleFrictionProperties_1 [this p_vehicleFrictionProperties]
  (let [ l_vehicleFrictionProperties (volatile! p_vehicleFrictionProperties)]
        (JR/fset this :vehicleFrictionProperties @l_vehicleFrictionProperties)))
(JR/signature 'VehicleProperties :jm_setVehicleFrictionProperties_1 "Lorg/allbinary/game/layer/VehicleFrictionProperties;" 'jm_setVehicleFrictionProperties_1)

    
(defn jm_getVelocityProperties_0 [this]
  (let []
        (JR/fget this :velocityProperties)))



