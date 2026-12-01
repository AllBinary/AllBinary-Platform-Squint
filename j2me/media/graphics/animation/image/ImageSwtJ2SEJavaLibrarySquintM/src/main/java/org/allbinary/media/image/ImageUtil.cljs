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
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :IIOIMAGE_POOL_NAME nil)
  (JR/fdefault this :CREATE_BUFFERED_IMAGE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :IIOIMAGE_POOL_NAME "IIOIMAGE_POOL_NAME")
    (JR/fset this :CREATE_BUFFERED_IMAGE "createBufferedImage")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)) :else (throw jt))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageUtil)] (jinit_0 o) o))

    
(defn jm_create_2 [this p_width p_height]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height) l_display (volatile! nil)]
        (vreset! l_display (JR/invoke (JR/sget 'BareMain "shell") :jm_getDisplay_0))
        (Image/jnew_3 @l_display @l_width @l_height)))
(JR/signature 'ImageUtil :jm_create_2 "II" 'jm_create_2)

    
(defn jm_createBufferedImage_3 [this p_bufferedImageArray p_percent p_scale]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_percent (volatile! p_percent) l_scale (volatile! p_scale) l_size (volatile! nil) l_scaledBufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_imageData (volatile! nil) l_newWidth (volatile! nil) l_newHeight (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (vreset! l_scaledBufferedImageArray (JR/anew "Object" 1 @l_size))
        (vreset! l_bufferedImage nil)
        (vreset! l_imageData nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (vreset! l_imageData (JR/invoke @l_bufferedImage :jm_getImageData_0))
            (vreset! l_newWidth (JR/idiv (JR/imul (JR/fget @l_imageData :width) @l_percent) 100))
            (vreset! l_newHeight (JR/idiv (JR/imul (JR/fget @l_imageData :height) @l_percent) 100))
            (JR/aset* @l_scaledBufferedImageArray @l_index (JR/invoke this :jm_createBufferedImage5_4 @l_bufferedImage @l_newWidth @l_newHeight @l_scale))))
        @l_scaledBufferedImageArray))
(JR/signature 'ImageUtil :jm_createBufferedImage_3 "[Lorg/eclipse/swt/graphics/Image;IZ" 'jm_createBufferedImage_3)

    
(defn jm_createBufferedImage2_3 [this p_bufferedImageArray p_percent p_scale]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_percent (volatile! p_percent) l_scale (volatile! p_scale) l_size (volatile! nil) l_scaledBufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_imageData (volatile! nil) l_newWidth (volatile! nil) l_newHeight (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (vreset! l_scaledBufferedImageArray (JR/anew "Object" 1 @l_size))
        (vreset! l_bufferedImage nil)
        (vreset! l_imageData nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray @l_index))
            (vreset! l_imageData (JR/invoke @l_bufferedImage :jm_getImageData_0))
            (vreset! l_newWidth (JR/d2i (* (JR/f32 (JR/fget @l_imageData :width)) @l_percent)))
            (vreset! l_newHeight (JR/d2i (* (JR/f32 (JR/fget @l_imageData :height)) @l_percent)))
            (JR/aset* @l_scaledBufferedImageArray @l_index (JR/invoke this :jm_createBufferedImage5_4 @l_bufferedImage @l_newWidth @l_newHeight @l_scale))))
        @l_scaledBufferedImageArray))
(JR/signature 'ImageUtil :jm_createBufferedImage2_3 "[Lorg/eclipse/swt/graphics/Image;FZ" 'jm_createBufferedImage2_3)

    
(defn jm_createBufferedImage3_4 [this p_bufferedImageArray p_width p_height p_scale]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_width (volatile! p_width) l_height (volatile! p_height) l_scale (volatile! p_scale) l_size (volatile! nil) l_scaledBufferedImageArray (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_bufferedImageArray))
        (vreset! l_scaledBufferedImageArray (JR/anew "Object" 1 @l_size))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_scaledBufferedImageArray @l_index (JR/invoke this :jm_createBufferedImage5_4 (JR/aget* @l_bufferedImageArray @l_index) @l_width @l_height @l_scale))))
        @l_scaledBufferedImageArray))
(JR/signature 'ImageUtil :jm_createBufferedImage3_4 "[Lorg/eclipse/swt/graphics/Image;IIZ" 'jm_createBufferedImage3_4)

    
(defn jm_createBufferedImage4_3 [this p_bufferedImage p_newWidth p_newHeight]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight)]
        (JR/invoke this :jm_createBufferedImage5_4 @l_bufferedImage @l_newWidth @l_newHeight true)))
(JR/signature 'ImageUtil :jm_createBufferedImage4_3 "Lorg/eclipse/swt/graphics/Image;II" 'jm_createBufferedImage4_3)

    
(defn jm_createBufferedImage5_4 [this p_bufferedImage p_newWidth p_newHeight p_scale]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight) l_scale (volatile! p_scale)]
        (JR/invoke this :jm_createBufferedImage6_5 @l_bufferedImage @l_newWidth @l_newHeight @l_scale false)))
(JR/signature 'ImageUtil :jm_createBufferedImage5_4 "Lorg/eclipse/swt/graphics/Image;IIZ" 'jm_createBufferedImage5_4)

    
(defn jm_createBufferedImage6_5 [this p_bufferedImage p_newWidth p_newHeight p_scale p_allowTranslate]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight) l_scale (volatile! p_scale) l_allowTranslate (volatile! p_allowTranslate) l_imageData (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_d_newWidth (volatile! nil) l_d_newHeight (volatile! nil) l_widthRatio (volatile! nil) l_heightRatio (volatile! nil) l_ratioX (volatile! nil) l_ratioY (volatile! nil) l_dx (volatile! nil) l_dy (volatile! nil) l_newBufferedImage (volatile! nil) l_gc (volatile! nil) l_affineTransform (volatile! nil)]
        (vreset! l_imageData (JR/invoke @l_bufferedImage :jm_getImageData_0))
        (vreset! l_width (JR/f32 (JR/fget @l_imageData :width)))
        (vreset! l_height (JR/f32 (JR/fget @l_imageData :height)))
        (vreset! l_d_newWidth (JR/f32 @l_newWidth))
        (vreset! l_d_newHeight (JR/f32 @l_newHeight))
        (vreset! l_widthRatio (/ (double @l_d_newWidth) @l_width))
        (vreset! l_heightRatio (/ (double @l_d_newHeight) @l_height))
        (vreset! l_ratioX 1.0)
        (vreset! l_ratioY 1.0)
        (if @l_scale
            (do
            (vreset! l_ratioX @l_widthRatio)
            (vreset! l_ratioY @l_heightRatio)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_appendfloat_1 @l_width) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :FORWARD_SLASH)) :jm_appendfloat_1 @l_height) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON)) :jm_appendint_1 @l_newWidth) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :FORWARD_SLASH)) :jm_appendint_1 @l_newHeight) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON)) :jm_appendfloat_1 @l_widthRatio) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :FORWARD_SLASH)) :jm_appendfloat_1 @l_heightRatio)) this (JR/fget this :CREATE_BUFFERED_IMAGE))
        (vreset! l_dx 0.0)
        (vreset! l_dy 0.0)
        (if (and (not @l_scale) @l_allowTranslate)
            (do
            (vreset! l_dx (/ (double (- (JR/f32 @l_newWidth) @l_width)) 2.0))
            (vreset! l_dy (/ (double (- (JR/f32 @l_newHeight) @l_height)) 2.0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Translate dx: ") :jm_appendfloat_1 @l_dx) :jm_append_1 " dy: ") :jm_appendfloat_1 @l_dy)) this (JR/fget this :CREATE_BUFFERED_IMAGE))))
        (vreset! l_newBufferedImage (Image/jnew_3 (JR/invoke (JR/sget 'BareMain "shell") :jm_getDisplay_0) @l_newWidth @l_newHeight))
        (vreset! l_gc (GC/jnew_1 @l_newBufferedImage))
        (vreset! l_affineTransform (Transform/jnew_1 (JR/invoke @l_gc :jm_getDevice_0)))
        (JR/invoke @l_affineTransform :jm_scale_2 @l_ratioX @l_ratioY)
        (JR/invoke @l_affineTransform :jm_translate_2 @l_dx @l_dy)
        (JR/invoke @l_gc :jm_setTransform_1 @l_affineTransform)
        (JR/invoke @l_gc :jm_setAntialias_1 (JR/sget 'SWT "ON"))
        (JR/invoke @l_gc :jm_setInterpolation_1 (JR/sget 'SWT "HIGH"))
        (JR/invoke @l_gc :jm_drawImage_9 @l_bufferedImage 0 0 (JR/fget (JR/invoke @l_bufferedImage :jm_getBounds_0) :width) (JR/fget (JR/invoke @l_bufferedImage :jm_getBounds_0) :height) 0 0 @l_newWidth @l_newHeight)
        (JR/invoke @l_gc :jm_dispose_0)
        @l_newBufferedImage))
(JR/signature 'ImageUtil :jm_createBufferedImage6_5 "Lorg/eclipse/swt/graphics/Image;IIZZ" 'jm_createBufferedImage6_5)

    
(defn jm_drawTransformedImage_6 [this p_image p_parent p_dx p_dy p_width p_height]
  (let [ l_image (volatile! p_image) l_parent (volatile! p_parent) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_width (volatile! p_width) l_height (volatile! p_height) l_imageCanvas (volatile! nil)]
        (vreset! l_imageCanvas (Canvas/jnew_2 @l_parent (JR/sget 'SWT "NONE")))
        (JR/invoke @l_imageCanvas :jm_addPaintListener_1 (let [] (JR/anon 'PaintListener this {
            :jm_paintControl_1 (fn [jthis p_event] (let [ l_event (volatile! p_event) l_gc (volatile! nil) l_affineTransform (volatile! nil)]
                (vreset! l_gc (JR/fget @l_event :gc))
                (vreset! l_affineTransform (Transform/jnew_1 (JR/invoke @l_gc :jm_getDevice_0)))
                (JR/invoke @l_affineTransform :jm_translate_2 @l_dx @l_dy)
                (JR/invoke @l_gc :jm_setAntialias_1 (JR/sget 'SWT "ON"))
                (JR/invoke @l_gc :jm_setInterpolation_1 (JR/sget 'SWT "HIGH"))
                (JR/invoke @l_gc :jm_drawImage_9 @l_image 0 0 (JR/fget (JR/invoke @l_image :jm_getBounds_0) :width) (JR/fget (JR/invoke @l_image :jm_getBounds_0) :height) 0 0 @l_width @l_height)))} [])))
        @l_imageCanvas))
(JR/signature 'ImageUtil :jm_drawTransformedImage_6 "Lorg/eclipse/swt/graphics/Image;Lorg/eclipse/swt/widgets/Composite;IIII" 'jm_drawTransformedImage_6)

    
(defn jm_toString_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_commonLabels (volatile! nil) l_stringBuffer (volatile! nil) l_imageData (volatile! nil)]
        (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_imageData (JR/invoke @l_bufferedImage :jm_getImageData_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " org.eclipse.swt.graphics.Image: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonLabels :WIDTH_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_imageData :width))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonLabels :HEIGHT_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_imageData :height))
        (JR/invoke @l_stringBuffer :jm_append_1 " Type: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_imageData :type))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'ImageUtil :jm_toString_1 "Lorg/eclipse/swt/graphics/Image;" 'jm_toString_1)



