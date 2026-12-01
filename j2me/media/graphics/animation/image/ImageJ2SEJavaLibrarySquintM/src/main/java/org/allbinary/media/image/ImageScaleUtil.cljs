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

(ns ImageScaleUtil (:require-macros [JR]))

(JR/register 'ImageScaleUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageScaleUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageUtil nil)
  (JR/fdefault this :imageJ2SEUtil nil)
  (JR/fdefault this :imageCreationUtil nil)
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
    (JR/fset this :imageJ2SEUtil (JR/scall 'ImageJ2SEUtil :jm_getInstance_0))
    (JR/fset this :imageCreationUtil (JR/scall 'ImageCreationUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageScaleUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageScaleUtil)] (jinit_0 o) o))

    
(defn jm_createImage2_7 [this p_imageCache p_originalImage p_scaleNominatorX p_scaleDenominatorX p_scaleNominatorY p_scaleDenominatorY p_cached]
  (let [ l_imageCache (volatile! p_imageCache) l_originalImage (volatile! p_originalImage) l_scaleNominatorX (volatile! p_scaleNominatorX) l_scaleDenominatorX (volatile! p_scaleDenominatorX) l_scaleNominatorY (volatile! p_scaleNominatorY) l_scaleDenominatorY (volatile! p_scaleDenominatorY) l_cached (volatile! p_cached)]
        (JR/invoke this :jm_createImage3_8 @l_imageCache @l_originalImage @l_scaleNominatorX @l_scaleDenominatorX @l_scaleNominatorY @l_scaleDenominatorY @l_cached true)))
(JR/signature 'ImageScaleUtil :jm_createImage2_7 "Lorg/allbinary/image/ImageCache;Ljavax/microedition/lcdui/Image;FFFFZ" 'jm_createImage2_7)

    
(defn jm_createImage3_8 [this p_imageCache p_originalImage p_scaleNominatorX p_scaleDenominatorX p_scaleNominatorY p_scaleDenominatorY p_cached p_mutable]
  (let [ l_imageCache (volatile! p_imageCache) l_originalImage (volatile! p_originalImage) l_scaleNominatorX (volatile! p_scaleNominatorX) l_scaleDenominatorX (volatile! p_scaleDenominatorX) l_scaleNominatorY (volatile! p_scaleNominatorY) l_scaleDenominatorY (volatile! p_scaleDenominatorY) l_cached (volatile! p_cached) l_mutable (volatile! p_mutable) l_width (volatile! nil) l_height (volatile! nil) l_scaleX (volatile! nil) l_scaleY (volatile! nil) l_image (volatile! nil)]
        (vreset! l_width (JR/invoke @l_originalImage :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_originalImage :jm_getHeight_0))
        (vreset! l_scaleX (/ (double @l_scaleNominatorX) @l_scaleDenominatorX))
        (vreset! l_scaleY (/ (double @l_scaleNominatorY) @l_scaleDenominatorY))
        (vreset! l_image nil)
        (if @l_cached
            (do
            (vreset! l_image (JR/invoke @l_imageCache :jm_get_3 (JR/class-name this) (JR/d2i (* (JR/f32 @l_width) @l_scaleX)) (JR/d2i (* (JR/f32 @l_height) @l_scaleY)))))
            (do
            (vreset! l_image (JR/invoke @l_imageCache :jm_get_3 "createImage" (JR/d2i (* (JR/f32 @l_width) @l_scaleX)) (JR/d2i (* (JR/f32 @l_height) @l_scaleY))))))
        (JR/invoke this :jm_scale_5 @l_originalImage @l_image @l_scaleX @l_scaleY true)
        @l_image))
(JR/signature 'ImageScaleUtil :jm_createImage3_8 "Lorg/allbinary/image/ImageCache;Ljavax/microedition/lcdui/Image;FFFFZZ" 'jm_createImage3_8)

    
(defn jm_scale2_8 [this p_originalImage p_originalImageArray p_ximageToShowArray p_unused p_scaleX p_scaleY p_maxScaleX p_maxScaleY]
  (let [ l_originalImage (volatile! p_originalImage) l_originalImageArray (volatile! p_originalImageArray) l_ximageToShowArray (volatile! p_ximageToShowArray) l_unused (volatile! p_unused) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_maxScaleX (volatile! p_maxScaleX) l_maxScaleY (volatile! p_maxScaleY)]
        (if (or (> (* @l_maxScaleX (JR/f32 (JR/invoke @l_originalImage :jm_getWidth_0))) (JR/f32 (JR/invoke (JR/aget* @l_originalImageArray 0) :jm_getWidth_0))) (> (* @l_maxScaleY (JR/f32 (JR/invoke @l_originalImage :jm_getHeight_0))) (JR/f32 (JR/invoke (JR/aget* @l_originalImageArray 0) :jm_getHeight_0))))
            (do
            (JR/aset* @l_originalImageArray 0 (JR/invoke (JR/fget this :imageCreationUtil) :jm_createImage_4 (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0) @l_maxScaleX @l_maxScaleY))))
        (JR/invoke this :jm_scale_5 @l_originalImage (JR/aget* @l_originalImageArray 0) @l_scaleX @l_scaleY false)))
(JR/signature 'ImageScaleUtil :jm_scale2_8 "Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;IFFFF" 'jm_scale2_8)

    
(defn jm_scale_5 [this p_originalImage p_newMaxSizeImage p_scaleX p_scaleY p_clear]
  (let [ l_originalImage (volatile! p_originalImage) l_newMaxSizeImage (volatile! p_newMaxSizeImage) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_clear (volatile! p_clear) l_bufferedImage (volatile! nil) l_newBufferedImage (volatile! nil) l_at (volatile! nil) l_g (volatile! nil)]
        (vreset! l_bufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_getBufferedImage_1 @l_originalImage))
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_getBufferedImage_1 @l_newMaxSizeImage))
        (vreset! l_at (java.awt.geom.AffineTransform/getScaleInstance @l_scaleX @l_scaleY))
        (vreset! l_g (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (if @l_clear
            (do
            (JR/invoke @l_g :jm_setBackground_1 (JR/fget (JR/fget this :imageJ2SEUtil) :TRANSPARENT_COLOR))
            (JR/invoke @l_g :jm_clearRect_4 0 0 (JR/invoke @l_newBufferedImage :jm_getWidth_0) (JR/invoke @l_newBufferedImage :jm_getHeight_0))))
        (JR/invoke @l_g :jm_drawRenderedImage_2 @l_bufferedImage @l_at)
        (JR/invoke @l_g :jm_dispose_0)))
(JR/signature 'ImageScaleUtil :jm_scale_5 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;FFZ" 'jm_scale_5)



