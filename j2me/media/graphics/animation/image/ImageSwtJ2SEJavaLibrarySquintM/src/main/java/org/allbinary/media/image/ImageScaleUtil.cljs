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
  (JR/fdefault this :imageCopyUtil nil)
  (JR/fdefault this :gameFeatureFactory nil)
  (JR/fdefault this :features nil)
  (JR/fdefault this :NO_COPY nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :imageCopyUtil (JR/scall 'ImageCopyUtil :jm_getInstance_0))
    (JR/fset this :gameFeatureFactory (JR/scall 'GameFeatureFactory :jm_getInstance_0))
    (JR/fset this :features (JR/scall 'Features :jm_getInstance_0))
    (JR/fset this :NO_COPY "SWT should not copy images after initial loading as the alpha is not honored")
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
  (let [ l_imageCache (volatile! p_imageCache) l_originalImage (volatile! p_originalImage) l_scaleNominatorX (volatile! p_scaleNominatorX) l_scaleDenominatorX (volatile! p_scaleDenominatorX) l_scaleNominatorY (volatile! p_scaleNominatorY) l_scaleDenominatorY (volatile! p_scaleDenominatorY) l_cached (volatile! p_cached) l_mutable (volatile! p_mutable) l_width (volatile! nil) l_height (volatile! nil) l_scaleX (volatile! nil) l_scaleY (volatile! nil) l_scaledImage (volatile! nil)](JR/method
        (if (not (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :gameFeatureFactory) :POST_IMAGE_LOADING_MODIFICATION)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_COPY) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/jreturn @l_originalImage)))
        (vreset! l_width (JR/invoke @l_originalImage :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_originalImage :jm_getHeight_0))
        (vreset! l_scaleX (/ (double @l_scaleNominatorX) @l_scaleDenominatorX))
        (vreset! l_scaleY (/ (double @l_scaleNominatorY) @l_scaleDenominatorY))
        (vreset! l_scaledImage (JR/invoke (JR/fget this :imageCopyUtil) :jm_createImageWH_4 @l_originalImage (JR/d2i (* @l_scaleX (JR/f32 @l_width))) (JR/d2i (* @l_scaleY (JR/f32 @l_height))) @l_mutable))
        @l_scaledImage)))
(JR/signature 'ImageScaleUtil :jm_createImage3_8 "Lorg/allbinary/image/ImageCache;Ljavax/microedition/lcdui/Image;FFFFZZ" 'jm_createImage3_8)

    
(defn jm_scale2_8 [this p_originalImage p_originalImageArray p_ximageToShowArray p_unused p_scaleX p_scaleY p_maxScaleX p_maxScaleY]
  (let [ l_originalImage (volatile! p_originalImage) l_originalImageArray (volatile! p_originalImageArray) l_ximageToShowArray (volatile! p_ximageToShowArray) l_unused (volatile! p_unused) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_maxScaleX (volatile! p_maxScaleX) l_maxScaleY (volatile! p_maxScaleY)]
        (JR/invoke this :jm_scale_9 @l_originalImage @l_originalImageArray @l_ximageToShowArray @l_unused @l_scaleX @l_scaleY @l_maxScaleX @l_maxScaleY true)))
(JR/signature 'ImageScaleUtil :jm_scale2_8 "Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;IFFFF" 'jm_scale2_8)

    
(defn jm_scale_9 [this p_originalImage p_originalImageArray p_ximageToShowArray p_unused p_scaleX p_scaleY p_maxScaleX p_maxScaleY p_mutable]
  (let [ l_originalImage (volatile! p_originalImage) l_originalImageArray (volatile! p_originalImageArray) l_ximageToShowArray (volatile! p_ximageToShowArray) l_unused (volatile! p_unused) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_maxScaleX (volatile! p_maxScaleX) l_maxScaleY (volatile! p_maxScaleY) l_mutable (volatile! p_mutable) l_width (volatile! nil) l_height (volatile! nil) l_scaledImage (volatile! nil)]
        (vreset! l_width (JR/invoke @l_originalImage :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_originalImage :jm_getHeight_0))
        (vreset! l_scaledImage (JR/invoke (JR/fget this :imageCopyUtil) :jm_createImageWH_4 @l_originalImage (JR/d2i (* @l_scaleX (JR/f32 @l_width))) (JR/d2i (* @l_scaleY (JR/f32 @l_height))) @l_mutable))
        (JR/aset* @l_originalImageArray 0 @l_scaledImage)))
(JR/signature 'ImageScaleUtil :jm_scale_9 "Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;IFFFFZ" 'jm_scale_9)



