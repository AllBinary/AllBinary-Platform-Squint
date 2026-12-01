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

(ns AllBinaryHTMLImageRotationAnimation (:require-macros [JR]))

(JR/register 'AllBinaryHTMLImageRotationAnimation 'ImageBaseRotationAnimation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageRotationUtil nil)
  (JR/fdefault this :imageModifierUtil nil)
  (JR/fdefault this :originalImage nil)
  (JR/fdefault this :twoImages nil)
  (JR/fdefault this :canvasSurfaceArray nil)
  (JR/fdefault this :imageToShow nil)
  (JR/fdefault this :bufferedImageIndex 0)
  (JR/fdefault this :alphaProcessor nil)
    (JR/fset this :imageRotationUtil (JR/scall 'ImageRotationUtil :jm_getInstance_0))
    (JR/fset this :imageModifierUtil (JR/scall 'ImageModifierUtil :jm_getInstanceOrCreate_0))
    (JR/fset this :twoImages (JR/anew "Object" 1 2))
    (JR/fset this :canvasSurfaceArray (JR/anew "Object" 1 2))
    (JR/fset this :alphaProcessor (JR/scall 'AlphaBaseProcessor :jm_getInstance_0))
  this)

    
(defn jinit_5 [this p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_angleInfo (volatile! p_angleInfo) l_totalAngle (volatile! p_totalAngle) l_animationBehavior (volatile! p_animationBehavior)]
        (ImageBaseRotationAnimation/jinit_4 this @l_image @l_angleInfo @l_totalAngle @l_animationBehavior) (jinitfields this)
        (JR/fset this :originalImage @l_originalImage)
        (JR/fset this :imageToShow @l_image)
        (JR/aset* (JR/fget this :twoImages) 0 @l_image)
        (JR/aset* (JR/fget this :twoImages) 1 (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImage_1 @l_image))
        (JR/aset* (JR/fget this :canvasSurfaceArray) 0 (JR/invoke this :jm_getCanvasSurface_1 (JR/aget* (JR/fget this :twoImages) 0)))
        (JR/aset* (JR/fget this :canvasSurfaceArray) 1 (JR/invoke this :jm_getCanvasSurface_1 (JR/aget* (JR/fget this :twoImages) 1))))
  this)

(defn jnew_5 [p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior ]
  (let [o (JR/alloc 'AllBinaryHTMLImageRotationAnimation)] (jinit_5 o p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior) o))

    
(defn jm_getCanvasSurface_1 [this p_image]
  (let [ l_image (volatile! p_image) l_htmlImage (volatile! nil) l_canvasImage (volatile! nil) l_playN (volatile! nil) l_htmlGraphics (volatile! nil) l_canvas (volatile! nil)]
        (vreset! l_htmlImage @l_image)
        (vreset! l_canvasImage (JR/invoke @l_htmlImage :jm_getImage_0))
        (vreset! l_playN (JR/scall 'PlayN :jm_getInstance_0))
        (vreset! l_htmlGraphics (JR/invoke @l_playN :jm_graphics_0))
        (vreset! l_canvas (JR/invoke @l_htmlGraphics :jm_get_1 @l_canvasImage))
        (JR/invoke @l_canvas :jm_translate_2 (JR/idiv (JR/invoke (JR/fget this :originalImage) :jm_getWidth_0) 2) (JR/idiv (JR/invoke (JR/fget this :originalImage) :jm_getHeight_0) 2))
        @l_canvas))
(JR/signature 'AllBinaryHTMLImageRotationAnimation :jm_getCanvasSurface_1 "Ljavax/microedition/lcdui/Image;" 'jm_getCanvasSurface_1)

    
(defn jm_setBasicColorP_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor) l_changed (volatile! nil)]
        (vreset! l_changed false)
        (if (or (nil? (JR/invoke this :jm_getBasicColorP_0)) (not (== (JR/invoke (JR/invoke this :jm_getBasicColorP_0) :jm_intValue_0) (JR/invoke @l_basicColor :jm_intValue_0))))
            (do
            (vreset! l_changed true)))
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_setBasicColorP_1 @l_basicColor)
        (if @l_changed
            (do
            (JR/invoke this :jm_updateImage_0)))))
(JR/signature 'AllBinaryHTMLImageRotationAnimation :jm_setBasicColorP_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBasicColorP_1)

    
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
(JR/signature 'AllBinaryHTMLImageRotationAnimation :jm_setAlpha_1 "I" 'jm_setAlpha_1)

    
(defn jm_nextRotation_0 [this]
  (let []
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_nextRotation_0)
        (JR/invoke this :jm_updateImage_0)))

    
(defn jm_previousRotation_0 [this]
  (let []
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_previousRotation_0)
        (JR/invoke this :jm_updateImage_0)))

    
(defn jm_updateImage_0 [this]
  (let [ l_canvasSurface (volatile! nil)]
        (vreset! l_canvasSurface (JR/aget* (JR/fget this :canvasSurfaceArray) (JR/fget this :bufferedImageIndex)))
        (JR/invoke @l_canvasSurface :jm_save_0)
        (JR/invoke (JR/fget this :imageRotationUtil) :jm_rotateImageCanvasSurfaceClear_4 (JR/fget this :originalImage) (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)) @l_canvasSurface (int (JR/unchecked-add (JR/invoke (JR/fget this :angleInfo) :jm_getAngle_0) 90)))
        (JR/invoke (JR/fget this :alphaProcessor) :jm_setAlpha_4 (JR/fget this :imageModifierUtil) (JR/fget this :originalImage) (JR/aget* (JR/fget this :twoImages) (JR/fget this :bufferedImageIndex)) (JR/fget this :alphaP))
        (JR/invoke (JR/fget this :imageRotationUtil) :jm_drawImage_3 (JR/fget this :originalImage) (JR/fget this :imageToShow) @l_canvasSurface)
        (JR/invoke @l_canvasSurface :jm_restore_0)
        (JR/invoke this :jm_swap_0)))

    
(defn jm_setFrame_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke-super 'ImageBaseRotationAnimation this :jm_setFrame_1 @l_index)
        (JR/invoke this :jm_updateImage_0)))
(JR/signature 'AllBinaryHTMLImageRotationAnimation :jm_setFrame_1 "I" 'jm_setFrame_1)

    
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
(JR/signature 'AllBinaryHTMLImageRotationAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



