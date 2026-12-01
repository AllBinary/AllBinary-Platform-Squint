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
;; package org.allbinary.animation.compound

(ns SimultaneousCompoundRotationAnimationInterfaceFactory (:require-macros [JR]))

(JR/register 'SimultaneousCompoundRotationAnimationInterfaceFactory 'CompoundAnimationInterfaceFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory]
  (let [ l_basicAnimationInterfaceFactoryInterfaceArray (volatile! p_basicAnimationInterfaceFactoryInterfaceArray) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory)]
        (CompoundAnimationInterfaceFactory/jinit_2 this @l_basicAnimationInterfaceFactoryInterfaceArray @l_animationBehaviorFactory) (jinitfields this)
        (if (JR/eq @l_animationBehaviorFactory (JR/scall 'AnimationBehaviorFactory :jm_getInstance_0))
            (do
            (JR/scall 'ForcedLogUtil :jm_log_2 "Using default AnimationBehaviorFactory with IndexedAnimationFactory" this))))
  this)

(defn jnew_2 [p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory ]
  (let [o (JR/alloc 'SimultaneousCompoundRotationAnimationInterfaceFactory)] (jinit_2 o p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory) o))

    
(defn jm_createArray_1 [this p_size]
  (let [ l_size (volatile! p_size)]
        (JR/anew "Object" 1 @l_size)))
(JR/signature 'SimultaneousCompoundRotationAnimationInterfaceFactory :jm_createArray_1 "I" 'jm_createArray_1)

    
(defn jm_createAnimation_1 [this p_animationInterfaceArray]
  (let [ l_animationInterfaceArray (volatile! p_animationInterfaceArray)]
        (SimultaneousCompoundRotationAnimation/jnew_2 @l_animationInterfaceArray (JR/invoke (JR/fget this :animationBehaviorFactory) :jm_getOrCreateInstance_0))))
(JR/signature 'SimultaneousCompoundRotationAnimationInterfaceFactory :jm_createAnimation_1 "[Lorg/allbinary/animation/Animation;" 'jm_createAnimation_1)



