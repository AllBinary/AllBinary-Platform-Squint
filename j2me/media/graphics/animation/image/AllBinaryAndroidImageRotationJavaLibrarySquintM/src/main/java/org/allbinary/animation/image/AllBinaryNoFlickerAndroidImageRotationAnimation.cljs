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

(ns AllBinaryNoFlickerAndroidImageRotationAnimation (:require-macros [JR]))

(JR/register 'AllBinaryNoFlickerAndroidImageRotationAnimation 'ImageBaseRotationAnimation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageModifierUtil nil)
  (JR/fdefault this :androidImageUtil nil)
  (JR/fdefault this :matrix nil)
  (JR/fdefault this :halfWidth 0)
  (JR/fdefault this :halfHeight 0)
  (JR/fdefault this :increment 0)
  (JR/fdefault this :originalImage nil)
  (JR/fdefault this :twoImages nil)
  (JR/fdefault this :imageToShow nil)
  (JR/fdefault this :bufferedImageIndex 0)
    (JR/fset this :imageModifierUtil (JR/scall 'ImageModifierUtil :jm_getInstanceOrCreate_0))
    (JR/fset this :androidImageUtil (JR/scall 'AndroidImageUtil :jm_getInstance_0))
    (JR/fset this :matrix (Matrix/jnew_0))
    (JR/fset this :twoImages (JR/anew "Object" 1 2))
  this)

    
(defn jinit_5 [this p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior]
  (let [ l_originalImage p_originalImage l_image p_image l_angleInfo p_angleInfo l_totalAngle p_totalAngle l_animationBehavior p_animationBehavior]
        (ImageBaseRotationAnimation/jinit_4 this l_image l_angleInfo l_totalAngle l_animationBehavior) (jinitfields this)
        (JR/fset this :originalImage l_originalImage)
        (JR/fset this :halfWidth (JR/ishr (JR/invoke l_image :jm_getWidth_0) 1))
        (JR/fset this :halfHeight (JR/ishr (JR/invoke l_image :jm_getHeight_0) 1))
        (JR/fset this :increment (JR/invoke (JR/invoke (JR/fget this :angleInfo) :jm_getAngleIncrementInfo_0) :jm_getAngleIncrement_0))
        (JR/fset this :imageToShow l_image)
        (JR/aset* (JR/fget this :twoImages) 0 l_image)
        (JR/aset* (JR/fget this :twoImages) 1 (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImage_1 l_image)))
  this)

(defn jnew_5 [p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior ]
  (let [o (JR/alloc 'AllBinaryNoFlickerAndroidImageRotationAnimation)] (jinit_5 o p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior) o))

    
(defn jm_setBasicColorP_1 [this p_basicColor]
  (let [ l_basicColor p_basicColor l_changed (volatile! nil)]
        (vreset! l_changed false)
        (if (or (nil? (JR/invoke this :jm_getBasicColorP_0)) (not (== (JR/invoke (JR/invoke this :jm_getBasicColorP_0) :jm_intValue_0) (JR/invoke l_basicColor :jm_intValue_0))))
            (do
            (JR/invoke (JR/fget this :imageModifierUtil) :jm_setColor_4 (JR/fget this :originalImage) (JR/fget this :imageToShow) 0 l_basicColor)
            (vreset! l_changed true)))
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_setBasicColorP_1 l_basicColor)
        (if @l_changed
            (do
            (JR/invoke (JR/fget this :matrix) :jm_setRotate_3 0.0 (JR/f32 (JR/fget this :halfWidth)) (JR/f32 (JR/fget this :halfHeight)))
            (AllBinaryNoFlickerAndroidImageRotationAnimation/jm_updateImage_0 this)))))
(JR/signature 'AllBinaryNoFlickerAndroidImageRotationAnimation :jm_setBasicColorP_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBasicColorP_1)

    
(defn jm_changeBasicColor_1 [this p_basicColor]
  (let [ l_basicColor p_basicColor]
        (JR/invoke this :jm_setBasicColorP_1 l_basicColor)))
(JR/signature 'AllBinaryNoFlickerAndroidImageRotationAnimation :jm_changeBasicColor_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_changeBasicColor_1)

    
(defn jm_setAlpha_1 [this p_alpha]
  (let [ l_alpha p_alpha l_changed (volatile! nil)]
        (vreset! l_changed false)
        (if (not (JR/eq (JR/fget this :alphaP) l_alpha))
            (do
            (vreset! l_changed true)))
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_setAlpha_1 l_alpha)
        (JR/invoke (JR/fget this :imageModifierUtil) :jm_setAlpha_4 (JR/fget this :originalImage) (JR/fget this :imageToShow) 0 (JR/fget this :alphaP))
        (if @l_changed
            (do
            (JR/invoke (JR/fget this :matrix) :jm_setRotate_3 0.0 (JR/f32 (JR/fget this :halfWidth)) (JR/f32 (JR/fget this :halfHeight)))
            (AllBinaryNoFlickerAndroidImageRotationAnimation/jm_updateImage_0 this)))))
(JR/signature 'AllBinaryNoFlickerAndroidImageRotationAnimation :jm_setAlpha_1 "I" 'jm_setAlpha_1)

    
(defn jm_nextRotation_0 [this]
  (let []
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_nextRotation_0)
        (JR/invoke (JR/fget this :matrix) :jm_setRotate_3 (JR/f32 (JR/fget this :increment)) (JR/f32 (JR/fget this :halfWidth)) (JR/f32 (JR/fget this :halfHeight)))
        (AllBinaryNoFlickerAndroidImageRotationAnimation/jm_updateImage_0 this)))

    
(defn jm_previousRotation_0 [this]
  (let []
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_previousRotation_0)
        (JR/invoke (JR/fget this :matrix) :jm_setRotate_3 (JR/f32 (int (JR/unchecked-negate (JR/c2i (JR/fget this :increment))))) (JR/f32 (JR/fget this :halfWidth)) (JR/f32 (JR/fget this :halfHeight)))
        (AllBinaryNoFlickerAndroidImageRotationAnimation/jm_updateImage_0 this)))

    
(defn jm_updateImage_0 [this]
  (let []
        (JR/invoke (JR/fget this :androidImageUtil) :jm_rotate_4 (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)) (JR/fget this :originalImage) (JR/fget this :matrix) (JR/fget (JR/fget this :imageModifierUtil) :paint))
        (JR/invoke this :jm_swap_0)))

    
(defn jm_setFrame_1 [this p_index]
  (let [ l_index p_index l_currentFrame (volatile! nil) l_newFrame (volatile! nil)]
        (vreset! l_currentFrame (JR/invoke (JR/fget this :circularIndexUtil) :jm_getIndex_0))
        (JR/invoke (JR/fget this :circularIndexUtil) :jm_setIndex_1 l_index)
        (vreset! l_newFrame (JR/invoke (JR/fget this :circularIndexUtil) :jm_getIndex_0))
        (JR/invoke (JR/fget this :angleInfo) :jm_adjustAngle_1 @l_newFrame)
        (JR/invoke (JR/fget this :matrix) :jm_setRotate_3 (* (JR/f32 (int (JR/unchecked-subtract @l_newFrame @l_currentFrame))) (JR/f32 (JR/fget this :increment))) (JR/f32 (JR/fget this :halfWidth)) (JR/f32 (JR/fget this :halfHeight)))
        (AllBinaryNoFlickerAndroidImageRotationAnimation/jm_updateImage_0 this)))
(JR/signature 'AllBinaryNoFlickerAndroidImageRotationAnimation :jm_setFrame_1 "I" 'jm_setFrame_1)

    
(defn jm_swap_0 [this]
  (let []
        (JR/fset this :imageToShow (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)))
        (if (== (JR/fget this :bufferedImageIndex) 0)
            (do
            (JR/fset this :bufferedImageIndex 1))
            (do
            (JR/fset this :bufferedImageIndex 0)))))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics p_graphics l_x p_x l_y p_y]
        (JR/invoke l_graphics :jm_drawImage_4 (JR/fget this :imageToShow) l_x l_y (JR/fget this :anchor))))
(JR/signature 'AllBinaryNoFlickerAndroidImageRotationAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



