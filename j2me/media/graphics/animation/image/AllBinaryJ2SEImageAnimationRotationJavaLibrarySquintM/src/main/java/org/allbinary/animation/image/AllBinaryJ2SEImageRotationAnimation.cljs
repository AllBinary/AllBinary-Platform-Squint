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

(ns AllBinaryJ2SEImageRotationAnimation (:require-macros [JR]))

(JR/register 'AllBinaryJ2SEImageRotationAnimation 'ImageBaseRotationAnimation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageRotationUtil nil)
  (JR/fdefault this :imageModifierUtil nil)
  (JR/fdefault this :realOriginalImage nil)
  (JR/fdefault this :originalImageArray nil)
  (JR/fdefault this :twoImages nil)
  (JR/fdefault this :imageToShow nil)
  (JR/fdefault this :bufferedImageIndex 0)
  (JR/fdefault this :lastScaleX 0.0)
  (JR/fdefault this :lastScaleY 0.0)
  (JR/fdefault this :scaleX 0.0)
  (JR/fdefault this :scaleY 0.0)
  (JR/fdefault this :maxScaleX 0.0)
  (JR/fdefault this :maxScaleY 0.0)
  (JR/fdefault this :alphaProcessor nil)
  (JR/fdefault this :setColorProcessor nil)
  (JR/fdefault this :changeColorProcessor nil)
  (JR/fdefault this :scaleProcessor nil)
    (JR/fset this :imageRotationUtil (JR/scall 'ImageRotationUtil :jm_getInstance_0))
    (JR/fset this :imageModifierUtil (JR/scall 'ImageModifierUtil :jm_getInstanceOrCreate_0))
    (JR/fset this :originalImageArray (JR/anew "Object" 1 1))
    (JR/fset this :twoImages (JR/anew "Object" 1 2))
    (JR/fset this :lastScaleX 1.0)
    (JR/fset this :lastScaleY 1.0)
    (JR/fset this :scaleX 1.0)
    (JR/fset this :scaleY 1.0)
    (JR/fset this :alphaProcessor (JR/scall 'ModifierBaseProcessor :jm_getInstance_0))
    (JR/fset this :setColorProcessor (JR/scall 'ModifierBaseProcessor :jm_getInstance_0))
    (JR/fset this :changeColorProcessor (JR/scall 'ModifierBaseProcessor :jm_getInstance_0))
    (JR/fset this :scaleProcessor (JR/scall 'ScaleProcessor :jm_getInstance_0))
  this)

    
(defn jinit_5 [this p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_angleInfo (volatile! p_angleInfo) l_totalAngle (volatile! p_totalAngle) l_animationBehavior (volatile! p_animationBehavior)]
        (ImageBaseRotationAnimation/jinit_4 this @l_image @l_angleInfo @l_totalAngle @l_animationBehavior) (jinitfields this)
        (JR/fset this :realOriginalImage @l_originalImage)
        (JR/aset* (JR/fget this :originalImageArray) 0 @l_originalImage)
        (JR/fset this :imageToShow @l_image)
        (JR/aset* (JR/fget this :twoImages) 0 @l_image)
        (JR/aset* (JR/fget this :twoImages) 1 (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImageForRotation_1 @l_image)))
  this)

(defn jnew_5 [p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior ]
  (let [o (JR/alloc 'AllBinaryJ2SEImageRotationAnimation)] (jinit_5 o p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior) o))

    
(defn jm_setBasicColorP_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor) l_changed (volatile! nil)]
        (vreset! l_changed false)
        (if (or (nil? (JR/invoke this :jm_getBasicColorP_0)) (not (== (JR/invoke (JR/invoke this :jm_getBasicColorP_0) :jm_intValue_0) (JR/invoke @l_basicColor :jm_intValue_0))))
            (do
            (vreset! l_changed true)))
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_setBasicColorP_1 @l_basicColor)
        (if @l_changed
            (do
            (JR/fset this :setColorProcessor (JR/scall 'SetColorProcessor :jm_getInstance_0))
            (JR/invoke this :jm_updateImage_0)))))
(JR/signature 'AllBinaryJ2SEImageRotationAnimation :jm_setBasicColorP_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBasicColorP_1)

    
(defn jm_changeBasicColor_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor) l_changed (volatile! nil)]
        (vreset! l_changed false)
        (if (or (nil? (JR/invoke this :jm_getChangeBasicColor_0)) (not (== (JR/invoke (JR/invoke this :jm_getChangeBasicColor_0) :jm_intValue_0) (JR/invoke @l_basicColor :jm_intValue_0))))
            (do
            (vreset! l_changed true)))
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_changeBasicColor_1 @l_basicColor)
        (if @l_changed
            (do
            (JR/fset this :changeColorProcessor (JR/scall 'ChangeColorProcessor :jm_getInstance_0))
            (JR/invoke this :jm_updateImage_0)))))
(JR/signature 'AllBinaryJ2SEImageRotationAnimation :jm_changeBasicColor_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_changeBasicColor_1)

    
(defn jm_setAlpha_1 [this p_alpha]
  (let [ l_alpha (volatile! p_alpha) l_changed (volatile! nil)]
        (vreset! l_changed false)
        (if (not (JR/eq (JR/fget this :alphaP) @l_alpha))
            (do
            (vreset! l_changed true)))
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_setAlpha_1 @l_alpha)
        (if @l_changed
            (do
            (JR/fset this :alphaProcessor (JR/scall 'AlphaProcessor :jm_getInstance_0))
            (JR/invoke this :jm_updateImage_0)))))
(JR/signature 'AllBinaryJ2SEImageRotationAnimation :jm_setAlpha_1 "I" 'jm_setAlpha_1)

    
(defn jm_setScale_2 [this p_scaleX p_scaleY]
  (let [ l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY)]
        (JR/fset this :scaleX @l_scaleX)
        (JR/fset this :scaleY @l_scaleY)
        (if (or (not (== (JR/fget this :scaleX) (JR/fget this :lastScaleX))) (not (== (JR/fget this :scaleY) (JR/fget this :lastScaleY))))
            (do
            (JR/invoke (JR/fget this :scaleProcessor) :jm_update_8 (JR/fget this :realOriginalImage) (JR/fget this :originalImageArray) (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex) (JR/fget this :scaleX) (JR/fget this :scaleY) (JR/fget this :maxScaleX) (JR/fget this :maxScaleY))
            (JR/invoke this :jm_updateImage_0)))
        (JR/fset this :lastScaleX (JR/fget this :scaleX))
        (JR/fset this :lastScaleY (JR/fget this :scaleY))))
(JR/signature 'AllBinaryJ2SEImageRotationAnimation :jm_setScale_2 "FF" 'jm_setScale_2)

    
(defn jm_setMaxScale_2 [this p_maxScaleX p_maxScaleY]
  (let [ l_maxScaleX (volatile! p_maxScaleX) l_maxScaleY (volatile! p_maxScaleY)]
        (JR/fset this :maxScaleX @l_maxScaleX)
        (JR/fset this :maxScaleY @l_maxScaleY)
        (JR/invoke (JR/fget this :scaleProcessor) :jm_update_8 (JR/fget this :realOriginalImage) (JR/fget this :originalImageArray) (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex) (JR/fget this :scaleX) (JR/fget this :scaleY) (JR/fget this :maxScaleX) (JR/fget this :maxScaleY))
        (JR/invoke this :jm_updateImage_0)))
(JR/signature 'AllBinaryJ2SEImageRotationAnimation :jm_setMaxScale_2 "FF" 'jm_setMaxScale_2)

    
(defn jm_nextRotation_0 [this]
  (let []
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_nextRotation_0)
        (JR/invoke this :jm_updateImage_0)))

    
(defn jm_previousRotation_0 [this]
  (let []
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_previousRotation_0)
        (JR/invoke this :jm_updateImage_0)))

    
(defn jm_updateImage_0 [this]
  (let []
        (JR/invoke (JR/fget this :imageRotationUtil) :jm_rotateImage_3 (JR/aget* (JR/fget this :originalImageArray) 0) (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)) (int (JR/unchecked-add (JR/invoke (JR/fget this :angleInfo) :jm_getAngle_0) 90)))
        (JR/invoke (JR/fget this :alphaProcessor) :jm_updateAlpha_5 (JR/fget this :imageModifierUtil) (JR/sget 'NullImage "NULL_IMAGE") (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)) 0 (JR/fget this :alphaP))
        (JR/invoke (JR/fget this :setColorProcessor) :jm_updateColor_5 (JR/fget this :imageModifierUtil) (JR/sget 'NullImage "NULL_IMAGE") (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)) 0 (JR/fget this :basicColor))
        (JR/invoke (JR/fget this :changeColorProcessor) :jm_updateColor_5 (JR/fget this :imageModifierUtil) (JR/sget 'NullImage "NULL_IMAGE") (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)) 0 (JR/fget this :changeBasicColorP))
        (JR/invoke this :jm_swap_0)))

    
(defn jm_setFrame_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_setFrame_1 @l_index)
        (JR/invoke this :jm_updateImage_0)))
(JR/signature 'AllBinaryJ2SEImageRotationAnimation :jm_setFrame_1 "I" 'jm_setFrame_1)

    
(defn jm_swap_0 [this]
  (let []
        (JR/fset this :imageToShow (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)))
        (if (== (JR/fget this :bufferedImageIndex) 0)
            (do
            (JR/fset this :bufferedImageIndex 1))
            (do
            (JR/fset this :bufferedImageIndex 0)))))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke @l_graphics :jm_drawImage_4 (JR/fget this :imageToShow) @l_x @l_y (JR/fget this :anchor))))
(JR/signature 'AllBinaryJ2SEImageRotationAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)

    
(defn jm_close_0 [this]
  (let [ l_disposalUtil (volatile! nil) l_size2 (volatile! nil) l_index (volatile! nil) l_size (volatile! nil)]
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_close_0)
        (vreset! l_disposalUtil (JR/scall 'DisposalUtil :jm_getInstance_0))
        (vreset! l_size2 (JR/alen (JR/fget this :twoImages)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/aget* (JR/fget this :twoImages) @l_index))))
        (vreset! l_size (JR/alen (JR/fget this :originalImageArray)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/aget* (JR/fget this :originalImageArray) @l_index))))
        (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/fget this :realOriginalImage))
        (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/fget this :imageToShow))))

    
(defn jm_finalize_0 [this]
  (let [ l_disposalUtil (volatile! nil) l_size2 (volatile! nil) l_index (volatile! nil) l_size (volatile! nil)]
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_finalize_0)
        (vreset! l_disposalUtil (JR/scall 'DisposalUtil :jm_getInstance_0))
        (vreset! l_size2 (JR/alen (JR/fget this :twoImages)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/aget* (JR/fget this :twoImages) @l_index))))
        (vreset! l_size (JR/alen (JR/fget this :originalImageArray)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/aget* (JR/fget this :originalImageArray) @l_index))))
        (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/fget this :realOriginalImage))
        (JR/invoke @l_disposalUtil :jm_disposeImage_1 (JR/fget this :imageToShow))))



