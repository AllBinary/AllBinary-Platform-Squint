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
;; package org.allbinary.game.layer

(ns AdvancedRTSProperties (:require-macros [JR]))

(JR/register 'AdvancedRTSProperties nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :shakeListener nil)
  (JR/fdefault this :vibration nil)
  (JR/fdefault this :duration 0)
  (JR/fdefault this :waypointBehaviorBase nil)
  this)

    
(defn jm_createPropertiesSimulated_0 []
  (let [this nil]
        (AdvancedRTSProperties/jnew_4 (JR/sget 'NoShakeAnimationListener "NO_SHAKE_ANIMATION_LISTENER") (JR/sget 'AllBinaryNoVibration "NO_VIBRATION") 0 (WaypointBehaviorBase/jnew_0))))

    
(defn jm_createProperties_0 []
  (let [this nil]
        (AdvancedRTSProperties/jnew_4 (JR/scall 'ShakeAnimationListenerFactory :jm_getInstance_0) (JR/scall 'AllBinaryVibration :jm_getInstance_0) (* (JR/invoke (JR/invoke (JR/fget (JR/scall 'GameConfigurationCentral :jm_getInstance_0) :VIBRATION) :jm_getValue_0) :jm_intValue_0) 100) (WaypointBehaviorBase/jnew_0))))

    
(defn jinit_4 [this p_shakeListener p_vibration p_duration p_waypointBehaviorBase]
  (let [ l_shakeListener (volatile! p_shakeListener) l_vibration (volatile! p_vibration) l_duration (volatile! p_duration) l_waypointBehaviorBase (volatile! p_waypointBehaviorBase)]
    nil (jinitfields this)
        (JR/fset this :shakeListener @l_shakeListener)
        (JR/fset this :vibration @l_vibration)
        (JR/fset this :duration @l_duration)
        (JR/fset this :waypointBehaviorBase @l_waypointBehaviorBase))
  this)

(defn jnew_4 [p_shakeListener p_vibration p_duration p_waypointBehaviorBase ]
  (let [o (JR/alloc 'AdvancedRTSProperties)] (jinit_4 o p_shakeListener p_vibration p_duration p_waypointBehaviorBase) o))



