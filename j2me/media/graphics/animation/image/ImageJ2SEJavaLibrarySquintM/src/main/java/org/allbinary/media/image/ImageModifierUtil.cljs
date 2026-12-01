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
  (JR/fdefault this :imageUtil nil)
  (JR/fdefault this :colorArray nil)
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
    (JR/fset this :colorArray (JR/anew "INT" 1 1))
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
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_basicColor (volatile! p_basicColor) l_newBufferedImage (volatile! nil) l_r (volatile! nil) l_g (volatile! nil) l_b (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_colorModel (volatile! nil) l_dataElements (volatile! nil) l_ax (volatile! nil) l_rx (volatile! nil) l_gx (volatile! nil) l_bx (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_getBufferedImage_1 @l_image))
        (vreset! l_r (JR/fget @l_basicColor :red))
        (vreset! l_g (JR/fget @l_basicColor :green))
        (vreset! l_b (JR/fget @l_basicColor :blue))
        (vreset! l_width (JR/invoke @l_image :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_image :jm_getHeight_0))
        (vreset! l_colorModel nil)
        (vreset! l_dataElements nil)
        (vreset! l_ax 0)
        (vreset! l_rx 0)
        (vreset! l_gx 0)
        (vreset! l_bx 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_width) (do (JR/vinc l_index 1 :int false))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_height) (do (JR/vinc l_index2 1 :int false))
                (vreset! l_colorModel (JR/invoke @l_newBufferedImage :jm_getColorModel_0))
                (vreset! l_dataElements (JR/invoke (JR/invoke @l_newBufferedImage :jm_getRaster_0) :jm_getDataElements_3 @l_index @l_index2 nil))
                (vreset! l_ax (JR/invoke @l_colorModel :jm_getAlpha_1 @l_dataElements))
                (vreset! l_rx (JR/invoke @l_colorModel :jm_getRed_1 @l_dataElements))
                (vreset! l_gx (JR/invoke @l_colorModel :jm_getGreen_1 @l_dataElements))
                (vreset! l_bx (JR/invoke @l_colorModel :jm_getBlue_1 @l_dataElements))
                (if (or (or (not (== @l_rx 0)) (not (== @l_gx 0))) (not (== @l_bx 0)))
                    (do
                    (JR/invoke @l_newBufferedImage :jm_setRGB_3 @l_index @l_index2 (bit-or (bit-or (bit-or (JR/ishl @l_ax 24) (JR/ishl @l_r 16)) (JR/ishl @l_g 8)) @l_b))))))))))
(JR/signature 'ImageModifierUtil :jm_setColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_setColor_4)

    
(defn jm_changeColor_4 [this p_unusedOriginalImage p_image p_imageIndex p_basicColor]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_basicColor (volatile! p_basicColor) l_newBufferedImage (volatile! nil) l_MAX (volatile! nil) l_r (volatile! nil) l_g (volatile! nil) l_b (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_colorModel (volatile! nil) l_dataElements (volatile! nil) l_ax (volatile! nil) l_rx (volatile! nil) l_gx (volatile! nil) l_bx (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_getBufferedImage_1 @l_image))
        (vreset! l_MAX 255.0)
        (vreset! l_r (/ (double (JR/f32 (JR/fget @l_basicColor :red))) @l_MAX))
        (vreset! l_g (/ (double (JR/f32 (JR/fget @l_basicColor :green))) @l_MAX))
        (vreset! l_b (/ (double (JR/f32 (JR/fget @l_basicColor :blue))) @l_MAX))
        (vreset! l_width (JR/invoke @l_image :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_image :jm_getHeight_0))
        (vreset! l_colorModel nil)
        (vreset! l_dataElements nil)
        (vreset! l_ax 0)
        (vreset! l_rx 0)
        (vreset! l_gx 0)
        (vreset! l_bx 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_width) (do (JR/vinc l_index 1 :int false))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_height) (do (JR/vinc l_index2 1 :int false))
                (vreset! l_colorModel (JR/invoke @l_newBufferedImage :jm_getColorModel_0))
                (vreset! l_dataElements (JR/invoke (JR/invoke @l_newBufferedImage :jm_getRaster_0) :jm_getDataElements_3 @l_index @l_index2 nil))
                (vreset! l_ax (JR/invoke @l_colorModel :jm_getAlpha_1 @l_dataElements))
                (vreset! l_rx (JR/invoke @l_colorModel :jm_getRed_1 @l_dataElements))
                (vreset! l_gx (JR/invoke @l_colorModel :jm_getGreen_1 @l_dataElements))
                (vreset! l_bx (JR/invoke @l_colorModel :jm_getBlue_1 @l_dataElements))
                (vreset! l_rx (JR/d2i (* @l_rx @l_r)))
                (vreset! l_gx (JR/d2i (* @l_gx @l_g)))
                (vreset! l_bx (JR/d2i (* @l_bx @l_b)))
                (JR/invoke @l_newBufferedImage :jm_setRGB_3 @l_index @l_index2 (bit-or (bit-or (bit-or (JR/ishl @l_ax 24) (JR/ishl @l_rx 16)) (JR/ishl @l_gx 8)) @l_bx))))))))
(JR/signature 'ImageModifierUtil :jm_changeColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_changeColor_4)

    
(defn jm_setAlpha_4 [this p_unusedOriginalImage p_image p_imageIndex p_alphaInt]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_alphaInt (volatile! p_alphaInt) l_alpha (volatile! nil) l_newBufferedImage (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_raster (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_alpha (JR/i8 @l_alphaInt))
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_getBufferedImage_1 @l_image))
        (vreset! l_width (JR/invoke @l_image :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_image :jm_getHeight_0))
        (vreset! l_raster (JR/invoke @l_newBufferedImage :jm_getAlphaRaster_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_width) (do (JR/vinc l_index 1 :int false))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_height) (do (JR/vinc l_index2 1 :int false))
                (JR/invoke @l_raster :jm_getPixel_3 @l_index @l_index2 (JR/fget this :colorArray))
                (JR/aset* (JR/fget this :colorArray) 0 (bit-and @l_alpha (JR/aget* (JR/fget this :colorArray) 0)))
                (JR/invoke @l_raster :jm_setPixel_3 @l_index @l_index2 (JR/fget this :colorArray))))))))
(JR/signature 'ImageModifierUtil :jm_setAlpha_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;II" 'jm_setAlpha_4)

    
(defn jm_getImageArray_1 [this p_originalImageArray]
  (let [ l_originalImageArray (volatile! p_originalImageArray) l_newImageArray (volatile! nil) l_size (volatile! nil) l_originalImage (volatile! nil) l_image (volatile! nil) l_index (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_newImageArray (JR/anew "Object" 1 (JR/alen @l_originalImageArray)))
            (vreset! l_size (JR/alen @l_newImageArray))
            (vreset! l_originalImage nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_originalImage (JR/aget* @l_originalImageArray @l_index))
                (vreset! l_image (JR/invoke (JR/scall 'ImageCreationUtil :jm_getInstance_0) :jm_createImageWH_2 (JR/invoke @l_originalImage :jm_getWidth_0) (JR/invoke @l_originalImage :jm_getHeight_0)))
                (JR/invoke (JR/invoke @l_image :jm_getGraphics_0) :jm_drawImage_4 @l_originalImage 0 0 (JR/sget 'Anchor "TOP_LEFT"))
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



