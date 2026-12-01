;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.animation.image

(ns LazyImageRotationAnimationFactory (:require-macros [JR]))

(JR/register 'LazyImageRotationAnimationFactory nil '[AnimationInterfaceFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :layoutIndex 0)
  (JR/fdefault this :animationInterfaceFactoryInterface nil)
  (JR/fdefault this :scaleProperties nil)
    (JR/fset this :scaleProperties (JR/sget 'ScaleProperties "instance"))
  this)

    
(defn jinit_3 [this p_layoutIndex p_associatedLazyAnimationId p_animationInterfaceFactoryInterface]
  (let [ l_layoutIndex (volatile! p_layoutIndex) l_associatedLazyAnimationId (volatile! p_associatedLazyAnimationId) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface)]
    nil (jinitfields this)
        (JR/fset this :layoutIndex @l_layoutIndex)
        (JR/fset this :animationInterfaceFactoryInterface @l_animationInterfaceFactoryInterface)
        (JR/fset (JR/scall 'ImageCacheFactory :jm_getInstance_0) :hasAnyLazyAnimationFactories true)
        (if (JR/eq (JR/fget (JR/fget this :animationInterfaceFactoryInterface) :animationBehaviorFactory) (JR/scall 'AnimationBehaviorFactory :jm_getInstance_0))
            (do
            (JR/scall 'ForcedLogUtil :jm_log_2 "Using default AnimationBehaviorFactory with IndexedAnimationFactory" this))))
  this)

(defn jnew_3 [p_layoutIndex p_associatedLazyAnimationId p_animationInterfaceFactoryInterface ]
  (let [o (JR/alloc 'LazyImageRotationAnimationFactory)] (jinit_3 o p_layoutIndex p_associatedLazyAnimationId p_animationInterfaceFactoryInterface) o))

    
(defn jm_getInstance_1 [this p_instanceId]
  (let [ l_instanceId (volatile! p_instanceId)]
        (if (JR/invoke (JR/invoke (JR/fget this :animationInterfaceFactoryInterface) :jm_getImage_0) :jm_isReady_0)
            (do
            (JR/invoke (JR/fget this :animationInterfaceFactoryInterface) :jm_setInitialScale_1 (JR/fget this :scaleProperties))
            (JR/invoke (JR/fget this :animationInterfaceFactoryInterface) :jm_getInstance_1 @l_instanceId))
            (do
            (LazyImageRotationAnimation/jnew_5 (JR/fget this :layoutIndex) @l_instanceId (JR/fget this :scaleProperties) (JR/fget this :animationInterfaceFactoryInterface) (JR/invoke (JR/fget (JR/fget this :animationInterfaceFactoryInterface) :animationBehaviorFactory) :jm_getOrCreateInstance_0))))))
(JR/signature 'LazyImageRotationAnimationFactory :jm_getInstance_1 "I" 'jm_getInstance_1)

    
(defn jm_setInitialScale_1 [this p_scaleProperties]
  (let [ l_scaleProperties (volatile! p_scaleProperties)]
        (JR/fset this :scaleProperties @l_scaleProperties)))
(JR/signature 'LazyImageRotationAnimationFactory :jm_setInitialScale_1 "Lorg/allbinary/media/ScaleProperties;" 'jm_setInitialScale_1)



