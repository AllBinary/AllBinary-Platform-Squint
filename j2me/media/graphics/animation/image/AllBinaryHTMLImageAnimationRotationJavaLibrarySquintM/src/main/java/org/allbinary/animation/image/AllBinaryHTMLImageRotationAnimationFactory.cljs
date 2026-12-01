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

(ns AllBinaryHTMLImageRotationAnimationFactory (:require-macros [JR]))

(JR/register 'AllBinaryHTMLImageRotationAnimationFactory 'BaseImageAnimationFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :angleIncrement 0)
  this)

    
(defn jm_createFactoryADXY_7 [p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory]
  (let [this nil l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_angleIncrement (volatile! p_angleIncrement) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory) l_htmlImageRotationAnimationFactory (volatile! nil)]
        (vreset! l_htmlImageRotationAnimationFactory (AllBinaryHTMLImageRotationAnimationFactory/jnew_5 @l_image @l_width @l_height @l_angleIncrement @l_animationBehaviorFactory))
        (JR/invoke @l_htmlImageRotationAnimationFactory :jm_init_2 @l_dx @l_dy)
        @l_htmlImageRotationAnimationFactory))

    
(defn jinit_5 [this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory]
  (let [ l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_angleIncrement (volatile! p_angleIncrement) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory)]
        (BaseImageAnimationFactory/jinit_7 this @l_image (JR/scall 'PrimitiveIntUtil :jm_getArrayInstance_0) @l_width @l_height 0 0 @l_animationBehaviorFactory) (jinitfields this)
        (JR/fset this :angleIncrement @l_angleIncrement))
  this)

(defn jnew_5 [p_image p_width p_height p_angleIncrement p_animationBehaviorFactory ]
  (let [o (JR/alloc 'AllBinaryHTMLImageRotationAnimationFactory)] (jinit_5 o p_image p_width p_height p_angleIncrement p_animationBehaviorFactory) o))

    
(defn jm_init_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :dx @l_dx)
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :dy @l_dy)
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :originalDx @l_dx)
        (JR/fset (JR/fget this :animationFactoryInitializationVisitor) :originalDy @l_dy)))
(JR/signature 'AllBinaryHTMLImageRotationAnimationFactory :jm_init_2 "II" 'jm_init_2)

    
(defn jm_getInstance_1 [this p_instanceId]
  (let [ l_instanceId (volatile! p_instanceId) l_scaledImage (volatile! nil) l_copyOfScaledImage (volatile! nil)]
        (vreset! l_scaledImage (JR/invoke (JR/fget this :animationFactoryImageScaleUtil) :jm_createImage_5 (JR/invoke this :jm_getImage_0) (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :width) (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :height) (JR/fget (JR/fget this :scaleProperties) :scaleWidth) (JR/fget (JR/fget this :scaleProperties) :scaleHeight)))
        (vreset! l_copyOfScaledImage (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImage_1 @l_scaledImage))
        (if (or (not (== (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dx) 0)) (not (== (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dy) 0)))
            (do
            (JR/invoke (JR/fget this :animationFactoryImageScaleUtil) :jm_processAdjust_1 this)
            (AllBinaryAdjustedHTMLImageRotationAnimation/jnew_7 @l_scaledImage @l_copyOfScaledImage (JR/scall 'AngleInfo :jm_getInstance_1 (JR/invoke this :jm_getAngleIncrement_0)) (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dx) (JR/fget (JR/fget this :animationFactoryInitializationVisitor) :dy) (JR/invoke (JR/fget this :animationBehaviorFactory) :jm_getOrCreateInstance_0)))
            (do
            (AllBinaryHTMLImageRotationAnimation/jnew_5 @l_scaledImage @l_copyOfScaledImage (JR/scall 'AngleInfo :jm_getInstance_1 (JR/fget this :angleIncrement)) (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/invoke (JR/fget this :animationBehaviorFactory) :jm_getOrCreateInstance_0))))))
(JR/signature 'AllBinaryHTMLImageRotationAnimationFactory :jm_getInstance_1 "I" 'jm_getInstance_1)

    
(defn jm_getAngleIncrement_0 [this]
  (let []
        (JR/fget this :angleIncrement)))



