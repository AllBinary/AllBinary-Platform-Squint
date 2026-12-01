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

(ns ImageSwtRotationUtil (:require-macros [JR]))

(JR/register 'ImageSwtRotationUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageSwtRotationUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :imageUtil nil)
  (JR/fdefault this :gameFeatureFactory nil)
  (JR/fdefault this :features nil)
  (JR/fdefault this :NO_COPY nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
    (JR/fset this :gameFeatureFactory (JR/scall 'GameFeatureFactory :jm_getInstance_0))
    (JR/fset this :features (JR/scall 'Features :jm_getInstance_0))
    (JR/fset this :NO_COPY "SWT should not copy images after initial loading as the alpha is not honored")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageSwtRotationUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageSwtRotationUtil)] (jinit_0 o) o))

    
(defn jm_getRotatedImage_2 [this p_bufferedImage p_totalAngle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_totalAngle (volatile! p_totalAngle)](JR/method
        (if (not (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :gameFeatureFactory) :POST_IMAGE_LOADING_MODIFICATION)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_COPY) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/jreturn @l_bufferedImage)))
        @l_bufferedImage)))
(JR/signature 'ImageSwtRotationUtil :jm_getRotatedImage_2 "Lorg/eclipse/swt/graphics/Image;I" 'jm_getRotatedImage_2)

    
(defn jm_getRotatedImage2_4 [this p_bufferedImage p_newBufferedImage p_gc p_angle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newBufferedImage (volatile! p_newBufferedImage) l_gc (volatile! p_gc) l_angle (volatile! p_angle)](JR/method
        (if (not (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/fget this :gameFeatureFactory) :POST_IMAGE_LOADING_MODIFICATION)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_COPY) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/jreturn @l_bufferedImage)))
        @l_bufferedImage)))
(JR/signature 'ImageSwtRotationUtil :jm_getRotatedImage2_4 "Lorg/eclipse/swt/graphics/Image;Lorg/eclipse/swt/graphics/Image;Lorg/eclipse/swt/graphics/GC;F" 'jm_getRotatedImage2_4)

    
(defn jm_rotateImage_4 [this p_originalSwtImage p_newSwtImage p_gc p_totalAngle]
  (let [ l_originalSwtImage (volatile! p_originalSwtImage) l_newSwtImage (volatile! p_newSwtImage) l_gc (volatile! p_gc) l_totalAngle (volatile! p_totalAngle)]
        (JR/invoke this :jm_getRotatedImage2_4 @l_originalSwtImage @l_newSwtImage @l_gc @l_totalAngle)))
(JR/signature 'ImageSwtRotationUtil :jm_rotateImage_4 "Lorg/eclipse/swt/graphics/Image;Lorg/eclipse/swt/graphics/Image;Lorg/eclipse/swt/graphics/GC;I" 'jm_rotateImage_4)

    
(defn jm_getRotatedImageSWT_4 [this p_bufferedImage p_newSwtImage p_gc p_totalAngle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newSwtImage (volatile! p_newSwtImage) l_gc (volatile! p_gc) l_totalAngle (volatile! p_totalAngle)]
        (JR/invoke this :jm_getRotatedImage2_4 @l_bufferedImage @l_newSwtImage @l_gc @l_totalAngle)))
(JR/signature 'ImageSwtRotationUtil :jm_getRotatedImageSWT_4 "Lorg/eclipse/swt/graphics/Image;Lorg/eclipse/swt/graphics/Image;Lorg/eclipse/swt/graphics/GC;I" 'jm_getRotatedImageSWT_4)

    
(defn jm_getRotatedImages_3 [this p_bufferedImage p_numberOfFrames p_totalAngle]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_numberOfFrames (volatile! p_numberOfFrames) l_totalAngle (volatile! p_totalAngle) l_bufferedImageArray (volatile! nil) l_angle (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_bufferedImageArray (JR/anew "Object" 1 @l_numberOfFrames))
        (vreset! l_angle 0)
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_angle (JR/imul (JR/idiv @l_totalAngle @l_size) @l_index))
            (JR/aset* @l_bufferedImageArray @l_index (JR/invoke this :jm_getRotatedImage_2 @l_bufferedImage @l_angle))))
        @l_bufferedImageArray))
(JR/signature 'ImageSwtRotationUtil :jm_getRotatedImages_3 "Lorg/eclipse/swt/graphics/Image;II" 'jm_getRotatedImages_3)

    
(defn jm_createSpriteImage_1 [this p_bufferedImageArray]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_columns (volatile! nil) l_rows (volatile! nil) l_size (volatile! nil) l_firstBufferedImage (volatile! nil) l_imageData (volatile! nil) l_bufferedImage (volatile! nil) l_gc (volatile! nil) l_columnIndex (volatile! nil) l_rowIndex (volatile! nil) l_nextBufferedImage (volatile! nil) l_index (volatile! nil)]
        (vreset! l_columns 9)
        (vreset! l_rows 0)
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (if (< @l_size @l_columns)
            (do
            (vreset! l_columns @l_size)))
        (vreset! l_rows (JR/idiv @l_size @l_columns))
        (if (not (== (rem @l_size @l_columns) 0))
            (do
            (JR/vinc l_rows 1 :int false)))
        (vreset! l_firstBufferedImage (JR/aget* @l_bufferedImageArray 0))
        (vreset! l_imageData (JR/invoke @l_firstBufferedImage :jm_getImageData_0))
        (vreset! l_bufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_create_2 (JR/imul (JR/fget @l_imageData :width) @l_columns) (JR/imul (JR/fget @l_imageData :height) @l_rows)))
        (vreset! l_gc (GC/jnew_1 @l_bufferedImage))
        (JR/invoke @l_gc :jm_setAntialias_1 (JR/sget 'SWT "ON"))
        (JR/invoke @l_gc :jm_setInterpolation_1 (JR/sget 'SWT "HIGH"))
        (vreset! l_columnIndex 0)
        (vreset! l_rowIndex 0)
        (vreset! l_nextBufferedImage nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (and (not (== (JR/idiv @l_index 9) 0)) (== (rem @l_index 9) 0))
                (do
                (JR/vinc l_rowIndex 1 :int false)
                (vreset! l_columnIndex 0)))
            (vreset! l_nextBufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (vreset! l_imageData (JR/invoke @l_nextBufferedImage :jm_getImageData_0))
            (JR/invoke @l_gc :jm_drawImage_9 @l_bufferedImage 0 0 (JR/fget (JR/invoke @l_bufferedImage :jm_getBounds_0) :width) (JR/fget (JR/invoke @l_bufferedImage :jm_getBounds_0) :height) (JR/imul (JR/fget @l_imageData :width) @l_columnIndex) (JR/imul (JR/fget @l_imageData :height) @l_rowIndex) (JR/fget @l_imageData :width) (JR/fget @l_imageData :height))
            (JR/vinc l_columnIndex 1 :int false)))
        (JR/invoke @l_gc :jm_dispose_0)
        @l_bufferedImage))
(JR/signature 'ImageSwtRotationUtil :jm_createSpriteImage_1 "[Lorg/eclipse/swt/graphics/Image;" 'jm_createSpriteImage_1)



