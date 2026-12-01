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

(ns BuildingPropertiesFactory (:require-macros [JR]))

(JR/register 'BuildingPropertiesFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BuildingPropertiesFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :damageFloatersPaintableInterface nil)
    (JR/fset this :damageFloatersPaintableInterface (JR/scall 'NullPaintable :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BuildingPropertiesFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BuildingPropertiesFactory/jstatic_instance)))

    
(defn jm_getEfficiencyPerLevel_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer)]
        (int (JR/unchecked-add (JR/idiv 10000 (JR/invoke @l_buildingLayer :jm_getMaxLevel_0)) (rem 10000 (JR/invoke @l_buildingLayer :jm_getMaxLevel_0))))))
(JR/signature 'BuildingPropertiesFactory :jm_getEfficiencyPerLevel_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getEfficiencyPerLevel_1)

    
(defn jm_getDamageFloaters_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer) l_damageFloaters (volatile! nil)]
        (vreset! l_damageFloaters (JR/scall 'DamageFloaters :jm_getInstance_0))
        (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'GameFeatureFactory :jm_getInstance_0) :DAMAGE_FLOATERS))
            (do
            (vreset! l_damageFloaters (PtsDamageFloaters/jnew_1 @l_buildingLayer))
            (JR/fset this :damageFloatersPaintableInterface @l_damageFloaters))
            (do
            (vreset! l_damageFloaters (DamageFloaters/jnew_0))))
        @l_damageFloaters))
(JR/signature 'BuildingPropertiesFactory :jm_getDamageFloaters_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getDamageFloaters_1)

    
(defn jm_getHealthBar_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer) l_healthBar (volatile! nil)]
        (vreset! l_healthBar (JR/scall 'NullPaintable :jm_getInstance_0))
        (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'GameFeatureFactory :jm_getInstance_0) :HEALTH_BARS))
            (do
            (vreset! l_healthBar (HealthBar/jnew_4 @l_buildingLayer (JR/invoke @l_buildingLayer :jm_getHealthInterface_0) (HealthBarTwodAnimation/jnew_2 @l_buildingLayer (JR/fget (JR/scall 'BasicHudFactory :jm_getInstance_0) :BOTTOMLEFT)) (int (JR/unchecked-negate (JR/c2i 1)))))))
        @l_healthBar))
(JR/signature 'BuildingPropertiesFactory :jm_getHealthBar_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getHealthBar_1)

    
(defn jm_getHashtable_0 [this]
  (let []
        (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0)))

    
(defn jm_getTrackingEvent_1 [this p_buildingLayer]
  (let [ l_buildingLayer (volatile! p_buildingLayer)]
        (TrackingEvent/jnew_1 @l_buildingLayer)))
(JR/signature 'BuildingPropertiesFactory :jm_getTrackingEvent_1 "Lorg/allbinary/game/layer/building/BuildingLayer;" 'jm_getTrackingEvent_1)



