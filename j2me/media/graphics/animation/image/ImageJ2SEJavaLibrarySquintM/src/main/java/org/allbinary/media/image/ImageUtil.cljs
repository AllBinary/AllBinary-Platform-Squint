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

(ns ImageUtil (:require-macros [JR]))

(JR/register 'ImageUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :IIOIMAGE_POOL_NAME nil)
  (JR/fdefault this :CREATE_BUFFERED_IMAGE nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :IIOIMAGE_POOL_NAME "IIOIMAGE_POOL_NAME")
    (JR/fset this :CREATE_BUFFERED_IMAGE "createBufferedImage")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageUtil)] (jinit_0 o) o))

    
(defn jm_getDefaultConfiguration_0 [this]
  (let [ l_ge (volatile! nil) l_gd (volatile! nil)]
        (vreset! l_ge (java.awt.GraphicsEnvironment/getLocalGraphicsEnvironment))
        (vreset! l_gd (JR/invoke @l_ge :jm_getDefaultScreenDevice_0))
        (JR/invoke @l_gd :jm_getDefaultConfiguration_0)))

    
(defn jm_create_2 [this p_width p_height]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height) l_graphicsConfiguration (volatile! nil)]
        (vreset! l_graphicsConfiguration (JR/invoke this :jm_getDefaultConfiguration_0))
        (JR/invoke @l_graphicsConfiguration :jm_createCompatibleImage_3 @l_width @l_height java.awt.Transparency/TRANSLUCENT)))
(JR/signature 'ImageUtil :jm_create_2 "II" 'jm_create_2)

    
(defn jm_createBufferedImageForResize_3 [this p_bufferedImageArray p_percent p_scale]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_percent (volatile! p_percent) l_scale (volatile! p_scale) l_size (volatile! nil) l_scaledBufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_newWidth (volatile! nil) l_newHeight (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (vreset! l_scaledBufferedImageArray (JR/anew "Object" 1 @l_size))
        (vreset! l_bufferedImage nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (vreset! l_newWidth (JR/idiv (JR/imul (JR/invoke @l_bufferedImage :jm_getWidth_0) @l_percent) 100))
            (vreset! l_newHeight (JR/idiv (JR/imul (JR/invoke @l_bufferedImage :jm_getHeight_0) @l_percent) 100))
            (JR/aset* @l_scaledBufferedImageArray @l_index (JR/invoke this :jm_createBufferedImage_4 @l_bufferedImage @l_newWidth @l_newHeight @l_scale))))
        @l_scaledBufferedImageArray))
(JR/signature 'ImageUtil :jm_createBufferedImageForResize_3 "[Ljava/awt/image/BufferedImage;IZ" 'jm_createBufferedImageForResize_3)

    
(defn jm_createBufferedImage2_3 [this p_bufferedImageArray p_percent p_scale]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_percent (volatile! p_percent) l_scale (volatile! p_scale) l_size (volatile! nil) l_scaledBufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_newWidth (volatile! nil) l_newHeight (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (vreset! l_scaledBufferedImageArray (JR/anew "Object" 1 @l_size))
        (vreset! l_bufferedImage nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (vreset! l_newWidth (JR/d2i (* (JR/f32 (JR/invoke @l_bufferedImage :jm_getWidth_0)) @l_percent)))
            (vreset! l_newHeight (JR/d2i (* (JR/f32 (JR/invoke @l_bufferedImage :jm_getHeight_0)) @l_percent)))
            (JR/aset* @l_scaledBufferedImageArray @l_index (JR/invoke this :jm_createBufferedImage_4 @l_bufferedImage @l_newWidth @l_newHeight @l_scale))))
        @l_scaledBufferedImageArray))
(JR/signature 'ImageUtil :jm_createBufferedImage2_3 "[Ljava/awt/image/BufferedImage;FZ" 'jm_createBufferedImage2_3)

    
(defn jm_createBufferedImage3_4 [this p_bufferedImageArray p_width p_height p_scale]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_width (volatile! p_width) l_height (volatile! p_height) l_scale (volatile! p_scale) l_size (volatile! nil) l_scaledBufferedImageArray (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (vreset! l_scaledBufferedImageArray (JR/anew "Object" 1 @l_size))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_scaledBufferedImageArray @l_index (JR/invoke this :jm_createBufferedImage_4 (JR/aget* @l_bufferedImageArray @l_index) @l_width @l_height @l_scale))))
        @l_scaledBufferedImageArray))
(JR/signature 'ImageUtil :jm_createBufferedImage3_4 "[Ljava/awt/image/BufferedImage;IIZ" 'jm_createBufferedImage3_4)

    
(defn jm_createBufferedImageForSave_3 [this p_bufferedImage p_newWidth p_newHeight]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight)]
        (JR/invoke this :jm_createBufferedImage_4 @l_bufferedImage @l_newWidth @l_newHeight true)))
(JR/signature 'ImageUtil :jm_createBufferedImageForSave_3 "Ljava/awt/image/BufferedImage;II" 'jm_createBufferedImageForSave_3)

    
(defn jm_createBufferedImage_4 [this p_bufferedImage p_newWidth p_newHeight p_scale]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight) l_scale (volatile! p_scale)]
        (JR/invoke this :jm_createBufferedImageAllowTranslate_5 @l_bufferedImage @l_newWidth @l_newHeight @l_scale false)))
(JR/signature 'ImageUtil :jm_createBufferedImage_4 "Ljava/awt/image/BufferedImage;IIZ" 'jm_createBufferedImage_4)

    
(defn jm_createBufferedImageAllowTranslate_5 [this p_bufferedImage p_newWidth p_newHeight p_scale p_allowTranslate]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight) l_scale (volatile! p_scale) l_allowTranslate (volatile! p_allowTranslate) l_width (volatile! nil) l_height (volatile! nil) l_d_newWidth (volatile! nil) l_d_newHeight (volatile! nil) l_widthRatio (volatile! nil) l_heightRatio (volatile! nil) l_ratioX (volatile! nil) l_ratioY (volatile! nil) l_affineTransform (volatile! nil) l_dx (volatile! nil) l_dy (volatile! nil) l_newBufferedImage (volatile! nil) l_graphics (volatile! nil)]
        (vreset! l_width (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getWidth_0))))
        (vreset! l_height (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getHeight_0))))
        (vreset! l_d_newWidth (double (JR/c2i @l_newWidth)))
        (vreset! l_d_newHeight (double (JR/c2i @l_newHeight)))
        (vreset! l_widthRatio (/ (double @l_d_newWidth) @l_width))
        (vreset! l_heightRatio (/ (double @l_d_newHeight) @l_height))
        (vreset! l_ratioX 1.0)
        (vreset! l_ratioY 1.0)
        (if @l_scale
            (do
            (vreset! l_ratioX @l_widthRatio)
            (vreset! l_ratioY @l_heightRatio)))
        (vreset! l_affineTransform (java.awt.geom.AffineTransform/getScaleInstance @l_ratioX @l_ratioY))
        (if (and (not @l_scale) @l_allowTranslate)
            (do
            (vreset! l_dx (/ (double (- (double (JR/c2i @l_newWidth)) @l_width)) 2.0))
            (vreset! l_dy (/ (double (- (double (JR/c2i @l_newHeight)) @l_height)) 2.0))
            (JR/invoke @l_affineTransform :jm_translate_2 @l_dx @l_dy)))
        (vreset! l_newBufferedImage (JR/jvm-new java.awt.image.BufferedImage @l_newWidth @l_newHeight java.awt.image.BufferedImage/TYPE_INT_ARGB_PRE))
        (vreset! l_graphics (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (JR/invoke @l_graphics :jm_drawRenderedImage_2 @l_bufferedImage @l_affineTransform)
        @l_newBufferedImage))
(JR/signature 'ImageUtil :jm_createBufferedImageAllowTranslate_5 "Ljava/awt/image/BufferedImage;IIZZ" 'jm_createBufferedImageAllowTranslate_5)

    
(defn jm_createBufferedImageWithLargerCanvas_3 [this p_bufferedImage p_newWidth p_newHeight]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight) l_width (volatile! nil) l_height (volatile! nil) l_d_newWidth (volatile! nil) l_d_newHeight (volatile! nil) l_widthRatio (volatile! nil) l_heightRatio (volatile! nil) l_dx2 (volatile! nil) l_dy2 (volatile! nil) l_dx (volatile! nil) l_dy (volatile! nil) l_dx4 (volatile! nil) l_dy4 (volatile! nil) l_newBufferedImage (volatile! nil) l_graphics (volatile! nil)]
        (vreset! l_width (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getWidth_0))))
        (vreset! l_height (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getHeight_0))))
        (vreset! l_d_newWidth (double (JR/c2i @l_newWidth)))
        (vreset! l_d_newHeight (double (JR/c2i @l_newHeight)))
        (vreset! l_widthRatio (/ (double @l_d_newWidth) @l_width))
        (vreset! l_heightRatio (/ (double @l_d_newHeight) @l_height))
        (vreset! l_dx2 (JR/d2i (- (double (JR/c2i @l_newWidth)) @l_width)))
        (vreset! l_dy2 (JR/d2i (- (double (JR/c2i @l_newHeight)) @l_height)))
        (vreset! l_dx (JR/idiv @l_dx2 2))
        (vreset! l_dy (JR/idiv @l_dy2 2))
        (vreset! l_dx4 (JR/idiv @l_dx2 4))
        (vreset! l_dy4 (JR/idiv @l_dy2 4))
        (vreset! l_newBufferedImage (JR/jvm-new java.awt.image.BufferedImage @l_newWidth @l_newHeight java.awt.image.BufferedImage/TYPE_INT_ARGB_PRE))
        (vreset! l_graphics (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (JR/invoke @l_graphics :jm_drawImage_4 @l_bufferedImage @l_dx4 @l_dy4 nil)
        @l_newBufferedImage))
(JR/signature 'ImageUtil :jm_createBufferedImageWithLargerCanvas_3 "Ljava/awt/image/BufferedImage;II" 'jm_createBufferedImageWithLargerCanvas_3)

    
(defn jm_convertToBufferedImage_1 [this p_toolkitImage]
  (let [ l_toolkitImage (volatile! p_toolkitImage) l_bufferedImage (volatile! nil) l_g2d (volatile! nil)](JR/method
        (if (nil? @l_toolkitImage)
            (do
            (JR/jreturn nil)))
        (vreset! l_bufferedImage (JR/jvm-new java.awt.image.BufferedImage (JR/invoke @l_toolkitImage :jm_getWidth_1 nil) (JR/invoke @l_toolkitImage :jm_getHeight_1 nil) java.awt.image.BufferedImage/TYPE_INT_ARGB))
        (vreset! l_g2d (JR/invoke @l_bufferedImage :jm_createGraphics_0))
        (JR/invoke @l_g2d :jm_drawImage_4 @l_toolkitImage 0 0 nil)
        (JR/invoke @l_g2d :jm_dispose_0)
        @l_bufferedImage)))
(JR/signature 'ImageUtil :jm_convertToBufferedImage_1 "Ljava/awt/Image;" 'jm_convertToBufferedImage_1)

    
(defn jm_getBufferedImage_1 [this p_image]
  (let [ l_image (volatile! p_image) l_bufferedImage (volatile! nil) l_j2seImage (volatile! nil)]
        (vreset! l_bufferedImage nil)
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_j2seImage @l_image)
            (vreset! l_bufferedImage (JR/invoke @l_j2seImage :jm_getImage_0)))
            (do
            (vreset! l_j2seImage @l_image)
            (vreset! l_bufferedImage (JR/invoke @l_j2seImage :jm_getImage_0))))
        @l_bufferedImage))
(JR/signature 'ImageUtil :jm_getBufferedImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_getBufferedImage_1)

    
(defn jm_toString_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_commonLabels (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " BufferedImage -")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonLabels :WIDTH_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_bufferedImage :jm_getWidth_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonLabels :HEIGHT_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_bufferedImage :jm_getHeight_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Type: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_bufferedImage :jm_getType_0))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'ImageUtil :jm_toString_1 "Ljava/awt/image/BufferedImage;" 'jm_toString_1)



