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
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :anchor 0)
  (JR/fdefault this :imageBasicArrayList nil)
  (JR/fdefault this :scaledImageBasicArrayList nil)
  (JR/fdefault this :scaleXBasicArrayList nil)
  (JR/fdefault this :scaleYBasicArrayList nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :anchor (JR/sget 'Anchor "TOP_LEFT"))
    (JR/fset this :imageBasicArrayList (BasicArrayListD/jnew_0))
    (JR/fset this :scaledImageBasicArrayList (BasicArrayListD/jnew_0))
    (JR/fset this :scaleXBasicArrayList (BasicArrayListD/jnew_0))
    (JR/fset this :scaleYBasicArrayList (BasicArrayListD/jnew_0))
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
  (let [ l_imageCache (volatile! p_imageCache) l_originalImage (volatile! p_originalImage) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_cached (volatile! p_cached) l_originalAndroidImage (volatile! nil) l_originalBitmap (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_index (volatile! nil) l_alreadyAvailable (volatile! nil) l_scaleX2Float (volatile! nil) l_scaleX2 (volatile! nil) l_scaleY2Float (volatile! nil) l_scaleY2 (volatile! nil) l_scaledImage (volatile! nil)]
        (vreset! l_originalAndroidImage @l_originalImage)
        (vreset! l_originalBitmap (JR/invoke @l_originalAndroidImage :jm_getBitmap_0))
        (vreset! l_width (JR/d2i (* (JR/f32 (JR/invoke @l_originalBitmap :jm_getWidth_0)) @l_scaleX)))
        (vreset! l_height (JR/d2i (* (JR/f32 (JR/invoke @l_originalBitmap :jm_getHeight_0)) @l_scaleY)))
        (vreset! l_index (JR/invoke (JR/fget this :imageBasicArrayList) :jm_indexOf_1 @l_originalImage))
        (vreset! l_alreadyAvailable false)
        (if (>= @l_index 0)
            (do
            (vreset! l_scaleX2Float (JR/invoke (JR/fget this :scaleXBasicArrayList) :jm_get_1 @l_index))
            (vreset! l_scaleX2 (JR/invoke @l_scaleX2Float :jm_floatValue_0))
            (vreset! l_scaleY2Float (JR/invoke (JR/fget this :scaleYBasicArrayList) :jm_get_1 @l_index))
            (vreset! l_scaleY2 (JR/invoke @l_scaleY2Float :jm_floatValue_0))
            (if (and (== @l_scaleX2 @l_scaleX) (== @l_scaleY2 @l_scaleY))
                (do
                (vreset! l_alreadyAvailable true)))))
        (if @l_alreadyAvailable
            (do
            (JR/invoke (JR/fget this :scaledImageBasicArrayList) :jm_get_1 @l_index))
            (do
            (vreset! l_scaledImage (JR/invoke this :jm_getScaledImage_7 @l_imageCache @l_originalImage @l_scaleX @l_scaleY @l_width @l_height @l_cached))
            (JR/invoke (JR/fget this :imageBasicArrayList) :jm_add_1 @l_originalImage)
            (JR/invoke (JR/fget this :scaledImageBasicArrayList) :jm_add_1 @l_scaledImage)
            (JR/invoke (JR/fget this :scaleXBasicArrayList) :jm_add_1 @l_scaleX)
            (JR/invoke (JR/fget this :scaleYBasicArrayList) :jm_add_1 @l_scaleY)
            @l_scaledImage))))
(JR/signature 'ImageScaleUtil :jm_createImage_5 "Lorg/allbinary/image/ImageCache;Ljavax/microedition/lcdui/Image;FFZ" 'jm_createImage_5)

    
(defn jm_getScaledImage_7 [this p_imageCache p_originalImage p_scaleX p_scaleY p_width p_height p_cached]
  (let [ l_imageCache (volatile! p_imageCache) l_originalImage (volatile! p_originalImage) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_width (volatile! p_width) l_height (volatile! p_height) l_cached (volatile! p_cached) l_image (volatile! nil) l_matrix (volatile! nil)]
        (vreset! l_image (JR/sget 'NullImage "NULL_IMAGE"))
        (if @l_cached
            (do
            (vreset! l_image (JR/invoke @l_imageCache :jm_get_3 (JR/class-name this) @l_width @l_height)))
            (do
            (vreset! l_image (JR/invoke @l_imageCache :jm_get_3 (JR/fget (JR/fget this :commonStrings) :CREATE_IMAGE) @l_width @l_height))))
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_matrix (Matrix/jnew_0))
            (JR/invoke this :jm_scale_4 @l_image @l_matrix @l_scaleX @l_scaleY)
            (JR/invoke (JR/invoke @l_image :jm_getGraphics_0) :jm_drawImage_4 @l_originalImage 0 0 (JR/fget this :anchor))
            @l_image)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Mutable"))))))
(JR/signature 'ImageScaleUtil :jm_getScaledImage_7 "Lorg/allbinary/image/ImageCache;Ljavax/microedition/lcdui/Image;FFIIZ" 'jm_getScaledImage_7)

    
(defn jm_scale_4 [this p_image p_matrix p_scaleX p_scaleY]
  (let [ l_image (volatile! p_image) l_matrix (volatile! p_matrix) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_canvas (volatile! nil)]
        (JR/invoke @l_matrix :jm_setScale_2 @l_scaleX @l_scaleY)
        (vreset! l_canvas (JR/invoke @l_image :jm_getCanvas_0))
        (JR/invoke @l_canvas :jm_concat_1 @l_matrix)))
(JR/signature 'ImageScaleUtil :jm_scale_4 "Ljavax/microedition/lcdui/Image;Landroid/graphics/Matrix;FF" 'jm_scale_4)



