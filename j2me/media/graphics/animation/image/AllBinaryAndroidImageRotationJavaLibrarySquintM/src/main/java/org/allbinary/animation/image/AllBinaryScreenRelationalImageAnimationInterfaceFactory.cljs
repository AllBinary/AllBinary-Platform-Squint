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

(ns AllBinaryScreenRelationalImageAnimationInterfaceFactory (:require-macros [JR]))

(JR/register 'AllBinaryScreenRelationalImageAnimationInterfaceFactory 'BaseImageAnimationFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lastImage nil)
    (JR/fset this :lastImage (JR/sget 'NullImage "NULL_IMAGE"))
  this)

    
(defn jinit_2 [this p_image p_animationBehaviorFactory]
  (let [ l_image (volatile! p_image) l_animationBehaviorFactory (volatile! p_animationBehaviorFactory) l_androidImageInterface (volatile! nil) l_scale (volatile! nil)]
        (BaseImageAnimationFactory/jinit_7 this @l_image (JR/scall 'PrimitiveIntUtil :jm_getArrayInstance_0) 0 0 0 0 @l_animationBehaviorFactory) (jinitfields this)
        (if (not (JR/eq (JR/fget this :lastImage) (JR/sget 'NullImage "NULL_IMAGE")))
            (do
            (vreset! l_androidImageInterface (JR/fget this :lastImage))
            (JR/invoke (JR/invoke @l_androidImageInterface :jm_getBitmap_0) :jm_recycle_0)))
        (vreset! l_scale (JR/invoke (JR/scall 'ScreenRelationalUtil :jm_getInstance_0) :jm_getScaleImage_1 @l_image))
        (JR/fset this :lastImage (JR/invoke (JR/scall 'ImageScaleUtil :jm_getInstance_0) :jm_createImage_5 (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0) (JR/invoke this :jm_getImage_0) @l_scale @l_scale false)))
  this)

(defn jnew_2 [p_image p_animationBehaviorFactory ]
  (let [o (JR/alloc 'AllBinaryScreenRelationalImageAnimationInterfaceFactory)] (jinit_2 o p_image p_animationBehaviorFactory) o))

    
(defn jm_getInstance_1 [this p_instanceId]
  (let [ l_instanceId (volatile! p_instanceId)]
        (ImageAnimation/jnew_2 (JR/fget this :lastImage) (JR/invoke (JR/fget this :animationBehaviorFactory) :jm_getOrCreateInstance_0))))
(JR/signature 'AllBinaryScreenRelationalImageAnimationInterfaceFactory :jm_getInstance_1 "I" 'jm_getInstance_1)



