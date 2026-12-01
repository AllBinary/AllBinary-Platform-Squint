;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.game.layer.building

(ns SimulatedBuildingPropertiesFactory (:require-macros [JR]))

(JR/register 'SimulatedBuildingPropertiesFactory 'BuildingPropertiesFactory '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (SimulatedBuildingPropertiesFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (BuildingPropertiesFactory/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SimulatedBuildingPropertiesFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SimulatedBuildingPropertiesFactory/jstatic_instanceC)))

    
(defn jm_getEfficiencyPerLevel_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer)]
        0))
(JR/signature 'SimulatedBuildingPropertiesFactory :jm_getEfficiencyPerLevel_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getEfficiencyPerLevel_1)

    
(defn jm_getDamageFloaters_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer) l_damageFloaters (volatile! nil)]
        (vreset! l_damageFloaters (JR/scall 'DamageFloaters :jm_getInstance_0))
        (JR/fset this :damageFloatersPaintableInterface @l_damageFloaters)
        @l_damageFloaters))
(JR/signature 'SimulatedBuildingPropertiesFactory :jm_getDamageFloaters_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getDamageFloaters_1)

    
(defn jm_getHealthBar_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer)]
        (JR/scall 'NullPaintable :jm_getInstance_0)))
(JR/signature 'SimulatedBuildingPropertiesFactory :jm_getHealthBar_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getHealthBar_1)

    
(defn jm_getHashtable_0 [this]
  (let []
        (JR/fget (JR/scall 'StdUtil :jm_getInstance_0) :NULL_TABLE)))

    
(defn jm_getTrackingEvent_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer)]
        (TrackingEvent/jnew_1 (JR/scall 'TrackingEventHandler :jm_getInstance_0))))
(JR/signature 'SimulatedBuildingPropertiesFactory :jm_getTrackingEvent_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getTrackingEvent_1)



