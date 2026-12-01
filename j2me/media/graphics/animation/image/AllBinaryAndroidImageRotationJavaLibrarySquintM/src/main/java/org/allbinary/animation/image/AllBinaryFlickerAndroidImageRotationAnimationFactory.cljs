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

(ns AllBinaryFlickerAndroidImageRotationAnimationFactory (:require-macros [JR]))

(JR/register 'AllBinaryFlickerAndroidImageRotationAnimationFactory nil '[AnimationInterfaceFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :image nil)
  (JR/fdefault this :angleIncrement 0)
  (JR/fdefault this :animationBehaviorFactory nil)
    (JR/fset this :image (JR/sget 'NullImage "NULL_IMAGE"))
  this)

    
(defn jinit_5 [this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory]
  (let [ l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_angleIncrement (volatile! p_angleIncrement) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory)]
    nil (jinitfields this)
        (JR/invoke this :jm_setImage_1 @l_image)
        (JR/fset this :angleIncrement @l_angleIncrement)
        (JR/fset this :animationBehaviorFactory @l_animationBehaviorFactory))
  this)

(defn jnew_5 [p_image p_width p_height p_angleIncrement p_animationBehaviorFactory ]
  (let [o (JR/alloc 'AllBinaryFlickerAndroidImageRotationAnimationFactory)] (jinit_5 o p_image p_width p_height p_angleIncrement p_animationBehaviorFactory) o))

    
(defn jm_getInstance_1 [this p_instanceId]
  (let [ l_instanceId (volatile! p_instanceId) l_image (volatile! nil)]
        (vreset! l_image (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImage_1 (JR/invoke this :jm_getImage_0)))
        (AllBinaryFlickerAndroidImageRotationAnimation/jnew_5 (JR/invoke this :jm_getImage_0) @l_image (JR/scall 'AngleInfo :jm_getInstance_1 (JR/fget this :angleIncrement)) (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :TOTAL_ANGLE) (JR/invoke (JR/fget this :animationBehaviorFactory) :jm_getOrCreateInstance_0))))
(JR/signature 'AllBinaryFlickerAndroidImageRotationAnimationFactory :jm_getInstance_1 "I" 'jm_getInstance_1)

    
(defn jm_getAngleIncrement_0 [this]
  (let []
        (JR/fget this :angleIncrement)))

    
(defn jm_setImage_1 [this p_image]
  (let [ l_image (volatile! p_image)]
        (JR/fset this :image @l_image)))
(JR/signature 'AllBinaryFlickerAndroidImageRotationAnimationFactory :jm_setImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_setImage_1)

    
(defn jm_getImage_0 [this]
  (let []
        (JR/fget this :image)))

    
(defn jm_setInitialScale_1 [this p_scaleProperties]
  (let [ l_scaleProperties (volatile! p_scaleProperties)]
        nil))
(JR/signature 'AllBinaryFlickerAndroidImageRotationAnimationFactory :jm_setInitialScale_1 "Lorg/allbinary/media/ScaleProperties;" 'jm_setInitialScale_1)



