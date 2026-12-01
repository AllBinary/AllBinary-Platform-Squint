;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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

(ns ImageModifierUtil (:require-macros [JR]))

(JR/register 'ImageModifierUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageModifierUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :imageCopyUtil nil)
  (JR/fdefault this :features nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :imageCopyUtil (JR/scall 'ImageCopyUtil :jm_getInstance_0))
    (JR/fset this :features (JR/scall 'Features :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ImageModifierUtil)] (jinit_0 o) o))

    
(defn jm_getInstanceOrCreate_0 []
  (let [this nil]
        (ImageModifierUtil/jstatic_instance)))

    
(defn jm_setBasicColorP_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor)]
        nil))
(JR/signature 'ImageModifierUtil :jm_setBasicColorP_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBasicColorP_1)

    
(defn jm_setColor_4 [this p_unusedOriginalImage p_image p_imageIndex p_basicColor]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_basicColor (volatile! p_basicColor) l_newBufferedImage (volatile! nil) l_swtImage (volatile! nil) l_r (volatile! nil) l_g (volatile! nil) l_b (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_imageData (volatile! nil) l_rx (volatile! nil) l_gx (volatile! nil) l_bx (volatile! nil) l_index3 (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_newBufferedImage nil)
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_swtImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_swtImage :jm_getImage_0)))
            (do
            (vreset! l_swtImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_swtImage :jm_getImage_0))))
        (vreset! l_r (JR/fget @l_basicColor :red))
        (vreset! l_g (JR/fget @l_basicColor :green))
        (vreset! l_b (JR/fget @l_basicColor :blue))
        (vreset! l_width (JR/invoke @l_image :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_image :jm_getHeight_0))
        (vreset! l_imageData (JR/invoke @l_newBufferedImage :jm_getImageData_0))
        (if (== (JR/fget @l_imageData :depth) 24)
            (do
            (vreset! l_rx 0)
            (vreset! l_gx 0)
            (vreset! l_bx 0)
            (vreset! l_index3 0)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_width) (do (JR/vinc l_index 1 :int false))
                (do (vreset! l_index2 0)
                    (JR/jfor false false (< @l_index2 @l_height) (do (JR/vinc l_index2 1 :int false))
                    (vreset! l_index3 (int (JR/unchecked-add (JR/imul @l_index2 (JR/fget @l_imageData :bytesPerLine)) (JR/imul @l_index 4))))
                    (vreset! l_rx (JR/ishl (bit-and (JR/aget* (JR/fget @l_imageData :data) @l_index3) (int 0xFF)) 16))
                    (vreset! l_gx (JR/ishl (bit-and (JR/aget* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index3 1))) (int 0xFF)) 8))
                    (vreset! l_bx (bit-and (JR/aget* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index3 2))) (int 0xFF)))
                    (if (or (or (not (== @l_rx 0)) (not (== @l_gx 0))) (not (== @l_bx 0)))
                        (do
                        (JR/aset* (JR/fget @l_imageData :data) @l_index3 (JR/i8 @l_r))
                        (JR/aset* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index3 1)) (JR/i8 @l_g))
                        (JR/aset* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index3 2)) (JR/i8 @l_b))))))))))))
(JR/signature 'ImageModifierUtil :jm_setColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_setColor_4)

    
(defn jm_changeColor_4 [this p_unusedOriginalImage p_image p_imageIndex p_basicColor]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_basicColor (volatile! p_basicColor) l_openGLESImage (volatile! nil) l_newBufferedImage (volatile! nil) l_swtImage (volatile! nil) l_MAX (volatile! nil) l_r (volatile! nil) l_g (volatile! nil) l_b (volatile! nil) l_rx (volatile! nil) l_gx (volatile! nil) l_bx (volatile! nil) l_imageData (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)](JR/method
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))
            (do
            (if (>= (JR/invoke @l_image :jm_getType_0) (JR/sget 'OpenGLESImage "TYPE"))
                (do
                (vreset! l_openGLESImage (JR/scall 'SwtOpenGLESImageBridge :jm_getOpenGLESImage_1 @l_image))
                (JR/fset @l_openGLESImage :imageProcessor (JR/scall 'ModifierOpenGLESImageProcessor :jm_getInstance_0))
                (JR/fset (JR/fget @l_openGLESImage :openGLESImageProperties) :redf (JR/invoke @l_basicColor :jm_getRedComponent_0))
                (JR/fset (JR/fget @l_openGLESImage :openGLESImageProperties) :greenf (JR/invoke @l_basicColor :jm_getGreenComponent_0))
                (JR/fset (JR/fget @l_openGLESImage :openGLESImageProperties) :bluef (JR/invoke @l_basicColor :jm_getBlueComponent_0))
                (JR/jreturn)))))
        (vreset! l_newBufferedImage nil)
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_swtImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_swtImage :jm_getImage_0)))
            (do
            (vreset! l_swtImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_swtImage :jm_getImage_0))))
        (vreset! l_MAX 255.0)
        (vreset! l_r (/ (double (JR/f32 (JR/fget @l_basicColor :red))) @l_MAX))
        (vreset! l_g (/ (double (JR/f32 (JR/fget @l_basicColor :green))) @l_MAX))
        (vreset! l_b (/ (double (JR/f32 (JR/fget @l_basicColor :blue))) @l_MAX))
        (vreset! l_rx 0)
        (vreset! l_gx 0)
        (vreset! l_bx 0)
        (vreset! l_imageData (JR/invoke @l_newBufferedImage :jm_getImageData_0))
        (if (== (JR/fget @l_imageData :depth) 24)
            (do
            (vreset! l_size (JR/alen (JR/fget @l_imageData :data)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (vreset! l_index (int (JR/unchecked-add @l_index 4))))
                (vreset! l_rx (JR/ishl (bit-and (JR/aget* (JR/fget @l_imageData :data) @l_index) (int 0xFF)) 16))
                (vreset! l_gx (JR/ishl (bit-and (JR/aget* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index 1))) (int 0xFF)) 8))
                (vreset! l_bx (bit-and (JR/aget* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index 2))) (int 0xFF)))
                (vreset! l_rx (JR/d2i (* @l_rx @l_r)))
                (vreset! l_gx (JR/d2i (* @l_gx @l_g)))
                (vreset! l_bx (JR/d2i (* @l_bx @l_b)))
                (JR/aset* (JR/fget @l_imageData :data) @l_index (JR/i8 @l_rx))
                (JR/aset* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index 1)) (JR/i8 @l_gx))
                (JR/aset* (JR/fget @l_imageData :data) (int (JR/unchecked-add @l_index 2)) (JR/i8 @l_bx)))))))))
(JR/signature 'ImageModifierUtil :jm_changeColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_changeColor_4)

    
(defn jm_setAlpha_4 [this p_unusedOriginalImage p_image p_imageIndex p_alphaInt]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_alphaInt (volatile! p_alphaInt) l_openGLESImage (volatile! nil)](JR/method
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))
            (do
            (if (>= (JR/invoke @l_image :jm_getType_0) (JR/sget 'OpenGLESImage "TYPE"))
                (do
                (vreset! l_openGLESImage (JR/scall 'SwtOpenGLESImageBridge :jm_getOpenGLESImage_1 @l_image))
                (JR/fset @l_openGLESImage :imageProcessor (JR/scall 'ModifierOpenGLESImageProcessor :jm_getInstance_0))
                (JR/fset (JR/fget @l_openGLESImage :openGLESImageProperties) :alphaf (/ (double (JR/f32 @l_alphaInt)) 255.0))
                (JR/jreturn)))))
        (JR/invoke this :jm_setAlphaSWT_2 @l_image @l_alphaInt))))
(JR/signature 'ImageModifierUtil :jm_setAlpha_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;II" 'jm_setAlpha_4)

    
(defn jm_setAlphaSWT_2 [this p_image p_alphaInt]
  (let [ l_image (volatile! p_image) l_alphaInt (volatile! p_alphaInt) l_alpha (volatile! nil) l_newBufferedImage (volatile! nil) l_swtImage (volatile! nil)]
        (vreset! l_alpha (JR/i8 @l_alphaInt))
        (vreset! l_newBufferedImage nil)
        (if (JR/invoke @l_image :jm_isMutable_0)
            (do
            (vreset! l_swtImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_swtImage :jm_getImage_0)))
            (do
            (vreset! l_swtImage @l_image)
            (vreset! l_newBufferedImage (JR/invoke @l_swtImage :jm_getImage_0))))
        (JR/fset (JR/invoke @l_newBufferedImage :jm_getImageData_0) :alpha @l_alpha)))
(JR/signature 'ImageModifierUtil :jm_setAlphaSWT_2 "Ljavax/microedition/lcdui/Image;I" 'jm_setAlphaSWT_2)

    
(defn jm_getImageArray_1 [this p_originalImageArray]
  (let [ l_originalImageArray (volatile! p_originalImageArray) l_newImageArray (volatile! nil) l_size (volatile! nil) l_originalImage (volatile! nil) l_image (volatile! nil) l_index (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_newImageArray (JR/anew "Object" 1 (JR/alen @l_originalImageArray)))
            (vreset! l_size (JR/alen @l_newImageArray))
            (vreset! l_originalImage nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_originalImage (JR/aget* @l_originalImageArray @l_index))
                (vreset! l_image (JR/invoke (JR/fget this :imageCopyUtil) :jm_createImage_1 @l_originalImage))
                (JR/aset* @l_newImageArray @l_index @l_image)))
            (JR/jreturn @l_newImageArray))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget @l_commonStrings :EXCEPTION) this "getImageArray" @l_e)
            (JR/jreturn @l_originalImageArray)) :else (throw jt))))))))
(JR/signature 'ImageModifierUtil :jm_getImageArray_1 "[Ljavax/microedition/lcdui/Image;" 'jm_getImageArray_1)

    
(defn jm_handleImage_3 [this p_imageArray p_index p_image]
  (let [ l_imageArray (volatile! p_imageArray) l_index (volatile! p_index) l_image (volatile! p_image)]
        nil))
(JR/signature 'ImageModifierUtil :jm_handleImage_3 "[Ljavax/microedition/lcdui/Image;ILjavax/microedition/lcdui/Image;" 'jm_handleImage_3)

    
(defn jm_reset_0 [this]
  (let []
        nil))



