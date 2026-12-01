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
  (JR/fdefault this :playnUtil nil)
    (JR/fset this :playnUtil (JR/scall 'HTMLPlaynUtil :jm_getInstance_0))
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
  (let [ l_imageCache (volatile! p_imageCache) l_originalImage (volatile! p_originalImage) l_scaleNominatorX (volatile! p_scaleNominatorX) l_scaleDenominatorX (volatile! p_scaleDenominatorX) l_scaleNominatorY (volatile! p_scaleNominatorY) l_scaleDenominatorY (volatile! p_scaleDenominatorY) l_cached (volatile! p_cached) l_mutable (volatile! p_mutable) l_scaleX (volatile! nil) l_scaleY (volatile! nil)]
        (vreset! l_scaleX (/ (double @l_scaleNominatorX) @l_scaleDenominatorX))
        (vreset! l_scaleY (/ (double @l_scaleNominatorY) @l_scaleDenominatorY))
        (JR/invoke this :jm_createImage_5 @l_imageCache @l_originalImage @l_scaleX @l_scaleY @l_cached)))
(JR/signature 'ImageScaleUtil :jm_createImage3_8 "Lorg/allbinary/image/ImageCache;Ljavax/microedition/lcdui/Image;FFFFZZ" 'jm_createImage3_8)

    
(defn jm_createImage_5 [this p_imageCache p_originalImage p_scaleX p_scaleY p_cached]
  (let [ l_imageCache (volatile! p_imageCache) l_originalImage (volatile! p_originalImage) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_cached (volatile! p_cached)]
        (JR/invoke this :jm_createImageInternal_3 @l_originalImage @l_scaleX @l_scaleY)))
(JR/signature 'ImageScaleUtil :jm_createImage_5 "Lorg/allbinary/image/ImageCache;Ljavax/microedition/lcdui/Image;FFZ" 'jm_createImage_5)

    
(defn jm_createImageInternal_3 [this p_originalImage p_scaleX p_scaleY]
  (let [ l_originalImage (volatile! p_originalImage) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_image (volatile! nil) l_originalPlayNImage (volatile! nil) l_originalHTMLImage (volatile! nil) l_htmlImage (volatile! nil) l_canvasImage (volatile! nil) l_canvas (volatile! nil)]
        (vreset! l_image (JR/invoke (JR/scall 'ImageCreationUtil :jm_getInstance_0) :jm_createImageWH_2 (JR/d2i (* (JR/f32 (JR/invoke @l_originalImage :jm_getWidth_0)) @l_scaleX)) (JR/d2i (* (JR/f32 (JR/invoke @l_originalImage :jm_getHeight_0)) @l_scaleY))))
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_originalPlayNImage nil)
            (if (JR/invoke @l_originalImage :jm_isMutable_0)
                (do
                (vreset! l_originalHTMLImage @l_originalImage)
                (vreset! l_originalPlayNImage (JR/invoke @l_originalHTMLImage :jm_getImage_0)))
                (do
                (vreset! l_originalHTMLImage @l_originalImage)
                (vreset! l_originalPlayNImage (JR/invoke @l_originalHTMLImage :jm_getImage_0))))
            (vreset! l_htmlImage @l_image)
            (vreset! l_canvasImage (JR/invoke @l_htmlImage :jm_getImage_0))
            (vreset! l_canvas (JR/invoke (JR/fget this :playnUtil) :jm_getCanvas_1 @l_canvasImage))
            (JR/invoke @l_canvas :jm_drawScale_9 @l_originalPlayNImage 0 0 (JR/invoke @l_image :jm_getWidth_0) (JR/invoke @l_image :jm_getHeight_0) 0 0 (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0))
            @l_image)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Mutable"))))))
(JR/signature 'ImageScaleUtil :jm_createImageInternal_3 "Ljavax/microedition/lcdui/Image;FF" 'jm_createImageInternal_3)



