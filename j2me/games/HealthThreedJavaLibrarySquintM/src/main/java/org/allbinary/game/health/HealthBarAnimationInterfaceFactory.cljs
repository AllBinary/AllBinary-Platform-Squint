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
;; package org.allbinary.game.health

(ns HealthBarAnimationInterfaceFactory (:require-macros [JR]))

(JR/register 'HealthBarAnimationInterfaceFactory nil '[AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'HealthBarAnimationInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstanceByLocation_2 [this p_layerInterface p_location]
  (let [ l_layerInterface (volatile! p_layerInterface) l_location (volatile! p_location)]
        (HealthBarThreedAnimation/jnew_2 @l_layerInterface @l_location)))
(JR/signature 'HealthBarAnimationInterfaceFactory :jm_getInstanceByLocation_2 "Lorg/allbinary/layer/AllBinaryLayer;I" 'jm_getInstanceByLocation_2)

    
(defn jm_getInstance_1 [this p_instanceId]
  (let [ l_instanceId (volatile! p_instanceId)]
        nil))
(JR/signature 'HealthBarAnimationInterfaceFactory :jm_getInstance_1 "I" 'jm_getInstance_1)

    
(defn jm_getInstanceAnimation_1 [this p_animationInterface]
  (let [ l_animationInterface (volatile! p_animationInterface)]
        nil))
(JR/signature 'HealthBarAnimationInterfaceFactory :jm_getInstanceAnimation_1 "Lorg/allbinary/animation/Animation;" 'jm_getInstanceAnimation_1)

    
(defn jm_setInitialScale_1 [this p_scaleProperties]
  (let [ l_scaleProperties (volatile! p_scaleProperties)]
        nil))
(JR/signature 'HealthBarAnimationInterfaceFactory :jm_setInitialScale_1 "Lorg/allbinary/media/ScaleProperties;" 'jm_setInitialScale_1)



