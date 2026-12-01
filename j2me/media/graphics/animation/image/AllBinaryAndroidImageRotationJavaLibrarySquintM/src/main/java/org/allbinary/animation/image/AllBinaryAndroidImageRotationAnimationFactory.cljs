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
;; package org.allbinary.animation.image

(ns AllBinaryAndroidImageRotationAnimationFactory (:require-macros [JR]))

(JR/register 'AllBinaryAndroidImageRotationAnimationFactory 'BaseImageAnimationFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :angleIncrement 0)
  (JR/fdefault this :resizeCanvasForRotation false)
  this)

    
(defn jm_createFactory_4 [p_image p_width p_height p_animationBehaviorFactory]
  (let [this nil l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory)]
        (AllBinaryAndroidImageRotationAnimationFactory/jnew_6 @l_image @l_width @l_height (JR/i16 (JR/idiv (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/invoke (JR/scall 'GameConfigurationCentral :jm_getInstance_0) :jm_getGameControlFidelity_0))) @l_animationBehaviorFactory false)))

    
(defn jm_createFactoryA_5 [p_image p_width p_height p_angleIncrement p_animationBehaviorFactory]
  (let [this nil l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_angleIncrement (volatile! p_angleIncrement) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory)]
        (AllBinaryAndroidImageRotationAnimationFactory/jnew_6 @l_image @l_width @l_height @l_angleIncrement @l_animationBehaviorFactory false)))

    
(defn jm_createFactoryU_2 [p_image p_animationBehaviorFactory]
  (let [this nil l_image (volatile! p_image) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory) l_androidImageRotationAnimationFactory (volatile! nil)]
        (vreset! l_androidImageRotationAnimationFactory (AllBinaryAndroidImageRotationAnimationFactory/jnew_6 @l_image (JR/invoke @l_image :jm_getWidth_0) (JR/invoke @l_image :jm_getHeight_0) (JR/i16 (JR/idiv (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/invoke (JR/scall 'GameConfigurationCentral :jm_getInstance_0) :jm_getGameControlFidelity_0))) @l_animationBehaviorFactory false))
        (JR/invoke @l_androidImageRotationAnimationFactory :jm_init_2 (int (JR/unchecked-negate (JR/c2i (JR/ishr (JR/invoke @l_image :jm_getWidth_0) 2)))) (int (JR/unchecked-negate (JR/c2i (JR/ishr (JR/invoke @l_image :jm_getHeight_0) 2)))))
        @l_androidImageRotationAnimationFactory))

    
(defn jm_createFactoryDXYU_4 [p_image p_dx p_dy p_animationBehaviorFactory]
  (let [this nil l_image (volatile! p_image) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory) l_androidImageRotationAnimationFactory (volatile! nil)]
        (vreset! l_androidImageRotationAnimationFactory (AllBinaryAndroidImageRotationAnimationFactory/jnew_6 @l_image (JR/invoke @l_image :jm_getWidth_0) (JR/invoke @l_image :jm_getHeight_0) (JR/i16 (JR/idiv (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/invoke (JR/scall 'GameConfigurationCentral :jm_getInstance_0) :jm_getGameControlFidelity_0))) @l_animationBehaviorFactory false))
        (JR/invoke @l_androidImageRotationAnimationFactory :jm_init_2 @l_dx @l_dy)
        @l_androidImageRotationAnimationFactory))

    
(defn jm_createFactoryADXY_8 [p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation]
  (let [this nil l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_angleIncrement (volatile! p_angleIncrement) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory) l_resizeCanvasForRotation (volatile! p_resizeCanvasForRotation) l_androidImageRotationAnimationFactory (volatile! nil)]
        (vreset! l_androidImageRotationAnimationFactory (AllBinaryAndroidImageRotationAnimationFactory/jnew_6 @l_image @l_width @l_height @l_angleIncrement @l_animationBehaviorFactory @l_resizeCanvasForRotation))
        (JR/invoke @l_androidImageRotationAnimationFactory :jm_init_2 @l_dx @l_dy)
        @l_androidImageRotationAnimationFactory))

    
(defn jm_init_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :dx @l_dx)
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :dy @l_dy)
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :originalDx @l_dx)
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :originalDy @l_dy)))
(JR/signature 'AllBinaryAndroidImageRotationAnimationFactory :jm_init_2 "II" 'jm_init_2)

    
(defn jinit_6 [this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation]
  (let [ l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_angleIncrement (volatile! p_angleIncrement) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory) l_resizeCanvasForRotation (volatile! p_resizeCanvasForRotation)]
        (BaseImageAnimationFactory/jinit_7 this @l_image (JR/scall 'PrimitiveIntUtil :jm_getArrayInstance_0) @l_width @l_height 0 0 @l_animationBehaviorFactory) (jinitfields this)
        (JR/fset this :angleIncrement @l_angleIncrement)
        (JR/fset this :resizeCanvasForRotation @l_resizeCanvasForRotation))
  this)

(defn jnew_6 [p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation ]
  (let [o (JR/alloc 'AllBinaryAndroidImageRotationAnimationFactory)] (jinit_6 o p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation) o))

    
(defn jm_getCanvasImage_0 [this]
  (let [ l_features (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (if (and (JR/fget this :resizeCanvasForRotation) (not (JR/invoke @l_features :jm_isDefault_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))))
            (do
            (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImageScale_3 (JR/invoke this :jm_getImage_0) 1.44 false))
            (do
            (JR/invoke this :jm_getImage_0)))))

    
(defn jm_getInstance_1 [this p_instanceId]
  (let [ l_instanceId (volatile! p_instanceId) l_canvasImage (volatile! nil) l_scaledImage (volatile! nil) l_copyOfScaledImage (volatile! nil)]
        (vreset! l_canvasImage (JR/invoke this :jm_getCanvasImage_0))
        (vreset! l_scaledImage (JR/invoke (JR/fget this :animationFactoryImageScaleUtil) :jm_createImage_5 @l_canvasImage (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :width) (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :height) (JR/fget (JR/fget this :scaleProperties) :scaleWidth) (JR/fget (JR/fget this :scaleProperties) :scaleHeight)))
        (vreset! l_copyOfScaledImage (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImage_1 @l_scaledImage))
        (if (or (not (== (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dx) 0)) (not (== (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dy) 0)))
            (do
            (JR/invoke (JR/fget this :animationFactoryImageScaleUtil) :jm_processAdjust_1 this)
            (AllBinaryAdjustedAndroidImageRotationAnimation/jnew_7 @l_scaledImage @l_copyOfScaledImage (JR/scall 'AngleInfo :jm_getInstance_1 (JR/fget this :angleIncrement)) (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dx) (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dy) (JR/invoke (JR/fget this :animationBehaviorFactory) :jm_getOrCreateInstance_0)))
            (do
            (AllBinaryFlickerAndroidImageRotationAnimation/jnew_5 @l_scaledImage @l_copyOfScaledImage (JR/scall 'AngleInfo :jm_getInstance_1 (JR/fget this :angleIncrement)) (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/invoke (JR/fget this :animationBehaviorFactory) :jm_getOrCreateInstance_0))))))
(JR/signature 'AllBinaryAndroidImageRotationAnimationFactory :jm_getInstance_1 "I" 'jm_getInstance_1)



