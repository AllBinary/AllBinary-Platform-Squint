;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer.unit

(ns DecalAnimationInterfaceFactory (:require-macros [JR]))

(JR/register 'DecalAnimationInterfaceFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (DecalAnimationInterfaceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DecalAnimationInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (DecalAnimationInterfaceFactory/jstatic_instance)))

    
(defn jm_getAnimationFactory_2 [this p_basicGameResources p_basicColor]
  (let [ l_basicGameResources (volatile! p_basicGameResources) l_basicColor (volatile! p_basicColor) l_animationInterfaceFactoryInterface (volatile! nil)]
        (vreset! l_animationInterfaceFactoryInterface nil)
        (if (JR/eq @l_basicColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :RED))
            (do
            (vreset! l_animationInterfaceFactoryInterface (JR/invoke (JR/scall 'FeaturedAnimationInterfaceFactoryInterfaceFactory :jm_getInstance_0) :jm_get_1 (JR/fget @l_basicGameResources :RESOURCE))))
            (do
            (vreset! l_animationInterfaceFactoryInterface (JR/scall 'NullRotationAnimationFactory :jm_getFactoryInstance_0))))
        @l_animationInterfaceFactoryInterface))
(JR/signature 'DecalAnimationInterfaceFactory :jm_getAnimationFactory_2 "Lorg/allbinary/game/layer/resources/BasicGameResources;Lorg/allbinary/graphics/color/BasicColor;" 'jm_getAnimationFactory_2)



