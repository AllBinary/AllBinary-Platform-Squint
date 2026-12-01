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
;; package org.allbinary.media.image

(ns ImageRotationUtil (:require-macros [JR]))

(JR/register 'ImageRotationUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageRotationUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :playnUtil nil)
    (JR/fset this :playnUtil (JR/scall 'HTMLPlaynUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageRotationUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageRotationUtil)] (jinit_0 o) o))

    
(defn jm_rotateImage_3 [this p_originalImage p_image p_totalAngle]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_totalAngle (volatile! p_totalAngle) l_htmlImage (volatile! nil) l_canvasImage (volatile! nil) l_canvas (volatile! nil) l_image2 (volatile! nil)]
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_htmlImage @l_image)
            (vreset! l_canvasImage (JR/invoke @l_htmlImage :jm_getImage_0))
            (vreset! l_canvas (JR/invoke (JR/fget this :playnUtil) :jm_getCanvas_1 @l_canvasImage))
            (JR/invoke @l_canvas :jm_save_0)
            (JR/invoke @l_canvas :jm_clear_0)
            (JR/invoke @l_canvas :jm_translate_2 (JR/idiv (JR/invoke @l_originalImage :jm_getWidth_0) 2) (JR/idiv (JR/invoke @l_originalImage :jm_getHeight_0) 2))
            (vreset! l_image2 (JR/invoke this :jm_rotateImageCanvasSurface_4 @l_originalImage @l_image @l_canvas @l_totalAngle))
            (JR/invoke this :jm_drawImage_3 @l_originalImage @l_image @l_canvas)
            (JR/invoke @l_canvas :jm_restore_0)
            @l_image2)
            (do
            nil))))
(JR/signature 'ImageRotationUtil :jm_rotateImage_3 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;I" 'jm_rotateImage_3)

    
(defn jm_rotateImageCanvasSurfaceClear_4 [this p_originalImage p_image p_canvasSurface p_totalAngle]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_canvasSurface (volatile! p_canvasSurface) l_totalAngle (volatile! p_totalAngle)]
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (JR/invoke @l_canvasSurface :jm_translate_2 (JR/idiv (int (JR/unchecked-negate (JR/c2i (JR/invoke @l_originalImage :jm_getWidth_0)))) 2) (JR/idiv (int (JR/unchecked-negate (JR/c2i (JR/invoke @l_originalImage :jm_getHeight_0)))) 2))
            (JR/invoke @l_canvasSurface :jm_clear_0)
            (JR/invoke @l_canvasSurface :jm_translate_2 (JR/idiv (JR/invoke @l_originalImage :jm_getWidth_0) 2) (JR/idiv (JR/invoke @l_originalImage :jm_getHeight_0) 2))
            (JR/invoke this :jm_rotateImageCanvasSurface_4 @l_originalImage @l_image @l_canvasSurface @l_totalAngle))
            (do
            nil))))
(JR/signature 'ImageRotationUtil :jm_rotateImageCanvasSurfaceClear_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;Lplayn/core/Canvas;I" 'jm_rotateImageCanvasSurfaceClear_4)

    
(defn jm_rotateImageCanvasSurface_4 [this p_originalImage p_image p_canvasSurface p_totalAngle]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_canvasSurface (volatile! p_canvasSurface) l_totalAngle (volatile! p_totalAngle)]
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (JR/invoke @l_canvasSurface :jm_rotate_1 (JR/f32 (java.lang.Math/toRadians (double @l_totalAngle))))
            @l_image)
            (do
            nil))))
(JR/signature 'ImageRotationUtil :jm_rotateImageCanvasSurface_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;Lplayn/core/Canvas;I" 'jm_rotateImageCanvasSurface_4)

    
(defn jm_drawImage_3 [this p_originalImage p_image p_canvasSurface]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_canvasSurface (volatile! p_canvasSurface) l_originalPlayNImage (volatile! nil) l_originalHTMLImage (volatile! nil)]
        (vreset! l_originalPlayNImage nil)
        (if (JR/invoke @l_originalImage :jm_isMutable_0)
            (do
            (vreset! l_originalHTMLImage @l_originalImage)
            (vreset! l_originalPlayNImage (JR/invoke @l_originalHTMLImage :jm_getImage_0)))
            (do
            (vreset! l_originalHTMLImage @l_originalImage)
            (vreset! l_originalPlayNImage (JR/invoke @l_originalHTMLImage :jm_getImage_0))))
        (JR/invoke @l_canvasSurface :jm_draw_3 @l_originalPlayNImage (JR/idiv (int (JR/unchecked-negate (JR/c2i (JR/invoke @l_originalImage :jm_getWidth_0)))) 2) (JR/idiv (int (JR/unchecked-negate (JR/c2i (JR/invoke @l_originalImage :jm_getHeight_0)))) 2))))
(JR/signature 'ImageRotationUtil :jm_drawImage_3 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;Lplayn/core/Canvas;" 'jm_drawImage_3)

    
(defn jm_createRotatedImage_2 [this p_originalImage p_rotationInDegrees]
  (let [ l_originalImage (volatile! p_originalImage) l_rotationInDegrees (volatile! p_rotationInDegrees) l_image (volatile! nil) l_rotatedImage (volatile! nil)]
        (vreset! l_image (JR/invoke (JR/scall 'ImageCreationUtil :jm_getInstance_0) :jm_createImageWH_2 (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0)))
        (vreset! l_rotatedImage (JR/invoke this :jm_rotateImage_3 @l_originalImage @l_image @l_rotationInDegrees))
        (if (nil? @l_rotatedImage)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Mutable"))))
        @l_rotatedImage))
(JR/signature 'ImageRotationUtil :jm_createRotatedImage_2 "Ljavax/microedition/lcdui/Image;I" 'jm_createRotatedImage_2)



