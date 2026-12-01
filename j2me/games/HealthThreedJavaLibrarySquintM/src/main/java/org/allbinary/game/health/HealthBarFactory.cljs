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

(ns HealthBarFactory (:require-macros [JR]))

(JR/register 'HealthBarFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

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
  (let [o (JR/alloc 'HealthBarFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_4 [this p_layerInterface p_healthInterface p_location p_direction]
  (let [ l_layerInterface (volatile! p_layerInterface) l_healthInterface (volatile! p_healthInterface) l_location (volatile! p_location) l_direction (volatile! p_direction) l_featuredAnimationInterfaceFactoryInterfaceFactory (volatile! nil) l_healthBarAnimationInterfaceFactory (volatile! nil)]
        (if (JR/invoke (JR/scall 'OpenGLFeatureUtil :jm_getInstance_0) :jm_isAnyThreed_0)
            (do
            (vreset! l_featuredAnimationInterfaceFactoryInterfaceFactory (JR/scall 'FeaturedAnimationInterfaceFactoryInterfaceFactory :jm_getInstance_0))
            (vreset! l_healthBarAnimationInterfaceFactory (JR/invoke @l_featuredAnimationInterfaceFactoryInterfaceFactory :jm_get_1 (JR/sget 'Health "NAME")))
            (HealthBar/jnew_4 @l_layerInterface @l_healthInterface (JR/invoke @l_healthBarAnimationInterfaceFactory :jm_getInstanceByLocation_2 @l_layerInterface @l_location) @l_direction))
            (do
            (HealthBar/jnew_4 @l_layerInterface @l_healthInterface (HealthBarTwodAnimation/jnew_2 @l_layerInterface @l_location) @l_direction)))))
(JR/signature 'HealthBarFactory :jm_getInstance_4 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/game/health/Health;II" 'jm_getInstance_4)



