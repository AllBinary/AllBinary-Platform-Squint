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

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :paint nil)
    (JR/fset this :paint (Paint/jnew_1 (JR/sget 'Paint "ANTI_ALIAS_FLAG")))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ImageModifierUtil)] (jinit_0 o) o))

    
(defn jm_getInstanceOrCreate_0 []
  (let [this nil]
        (ImageModifierUtil/jnew_0)))

    
(defn jm_setColor_4 [this p_unusedOriginalImage p_image p_imageIndex p_basicColor]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_basicColor (volatile! p_basicColor)]
        (JR/invoke (JR/fget this :paint) :jm_setColorFilter_1 (PorterDuffColorFilter/jnew_2 (JR/invoke @l_basicColor :jm_intValue_0) (JR/fget (JR/sget 'PorterDuff "Mode") :SRC_IN)))))
(JR/signature 'ImageModifierUtil :jm_setColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_setColor_4)

    
(defn jm_changeColor_4 [this p_unusedOriginalImage p_image p_imageIndex p_basicColor]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_basicColor (volatile! p_basicColor)]
        (JR/invoke (JR/fget this :paint) :jm_setColorFilter_1 (PorterDuffColorFilter/jnew_2 (JR/invoke @l_basicColor :jm_intValue_0) (JR/fget (JR/sget 'PorterDuff "Mode") :SRC_IN)))))
(JR/signature 'ImageModifierUtil :jm_changeColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_changeColor_4)

    
(defn jm_setAlpha_4 [this p_originalImage p_image p_imageIndex p_alphaInt]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_alphaInt (volatile! p_alphaInt)]
        (if (not (== @l_alphaInt (JR/invoke (JR/fget this :paint) :jm_getAlpha_0)))
            (do
            (JR/invoke (JR/fget this :paint) :jm_setAlpha_1 @l_alphaInt)))))
(JR/signature 'ImageModifierUtil :jm_setAlpha_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;II" 'jm_setAlpha_4)

    
(defn jm_getImageArray_1 [this p_originalImageArray]
  (let [ l_originalImageArray (volatile! p_originalImageArray)]
        @l_originalImageArray))
(JR/signature 'ImageModifierUtil :jm_getImageArray_1 "[Ljavax/microedition/lcdui/Image;" 'jm_getImageArray_1)

    
(defn jm_handleImage_3 [this p_imageArray p_index p_image]
  (let [ l_imageArray (volatile! p_imageArray) l_index (volatile! p_index) l_image (volatile! p_image)]
        nil))
(JR/signature 'ImageModifierUtil :jm_handleImage_3 "[Ljavax/microedition/lcdui/Image;ILjavax/microedition/lcdui/Image;" 'jm_handleImage_3)

    
(defn jm_reset_0 [this]
  (let []
        nil))



