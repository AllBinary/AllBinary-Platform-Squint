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
;; package org.allbinary.animation.image

(ns AllBinaryPlatformImageRotationAnimationFactory (:require-macros [JR]))

(JR/register 'AllBinaryPlatformImageRotationAnimationFactory 'AllBinaryAndroidImageRotationAnimationFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_6 [this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation]
  (let [ l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_angleIncrement (volatile! p_angleIncrement) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory) l_resizeCanvasForRotation (volatile! p_resizeCanvasForRotation)]
        (AllBinaryAndroidImageRotationAnimationFactory/jinit_6 this @l_image @l_width @l_height @l_angleIncrement @l_animationBehaviorFactory @l_resizeCanvasForRotation) (jinitfields this))
  this)

(defn jnew_6 [p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation ]
  (let [o (JR/alloc 'AllBinaryPlatformImageRotationAnimationFactory)] (jinit_6 o p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation) o))



