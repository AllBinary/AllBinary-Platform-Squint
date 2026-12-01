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
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :resourceCallbackStrings nil)
  (JR/fdefault this :playnUtil nil)
  (JR/fdefault this :alphaArray nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :resourceCallbackStrings (JR/scall 'ResourceCallbackStrings :jm_getInstance_0))
    (JR/fset this :playnUtil (JR/scall 'HTMLPlaynUtil :jm_getInstance_0))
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
        nil))
(JR/signature 'ImageModifierUtil :jm_setColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_setColor_4)

    
(defn jm_changeColor_4 [this p_unusedOriginalImage p_image p_imageIndex p_basicColor]
  (let [ l_unusedOriginalImage (volatile! p_unusedOriginalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_basicColor (volatile! p_basicColor)]
        nil))
(JR/signature 'ImageModifierUtil :jm_changeColor_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_changeColor_4)

    
(defn jm_setAlpha_4 [this p_originalImage p_image p_imageIndex p_alpha]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_alpha (volatile! p_alpha) l_alphaF (volatile! nil) l_alphaFloat (volatile! nil)]
        (vreset! l_alphaF (JR/f32 @l_alpha))
        (vreset! l_alphaFloat (/ (double @l_alphaF) 255.0))
        (JR/invoke this :jm_setAlphaF_4 @l_originalImage @l_image @l_imageIndex @l_alphaFloat)))
(JR/signature 'ImageModifierUtil :jm_setAlpha_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;II" 'jm_setAlpha_4)

    
(defn jm_setAlphaF_4 [this p_originalImage p_image p_imageIndex p_alpha]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_alpha (volatile! p_alpha)]
        (if (JR/aget* (JR/fget this :alphaArray) @l_imageIndex)
            (do
            (JR/aset* (JR/fget this :alphaArray) @l_imageIndex false)
            (JR/invoke this :jm_setAlpha2_4 @l_originalImage @l_image @l_imageIndex @l_alpha)))))
(JR/signature 'ImageModifierUtil :jm_setAlphaF_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;IF" 'jm_setAlphaF_4)

    
(defn jm_setAlpha2_4 [this p_originalImage p_image p_imageIndex p_alpha]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_imageIndex (volatile! p_imageIndex) l_alpha (volatile! p_alpha) l_htmlImage (volatile! nil) l_canvasImage (volatile! nil) l_originalPlaynImage (volatile! nil) l_canvas (volatile! nil)]
        (vreset! l_htmlImage @l_image)
        (vreset! l_canvasImage (JR/invoke @l_htmlImage :jm_getImage_0))
        (vreset! l_originalPlaynImage (JR/invoke @l_originalImage :jm_getImage_0))
        (vreset! l_canvas (JR/invoke (JR/fget this :playnUtil) :jm_getCanvas_1 @l_canvasImage))
        (JR/invoke @l_canvas :jm_clear_0)
        (JR/invoke @l_canvas :jm_setAlpha_1 @l_alpha)
        (JR/invoke @l_canvas :jm_draw_3 @l_originalPlaynImage 0 0)))
(JR/signature 'ImageModifierUtil :jm_setAlpha2_4 "Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;IF" 'jm_setAlpha2_4)

    
(defn jm_setAlpha3_2 [this p_image p_alpha]
  (let [ l_image (volatile! p_image) l_alpha (volatile! p_alpha) l_alphaF (volatile! nil) l_alphaFloat (volatile! nil) l_htmlImage (volatile! nil) l_canvasImage (volatile! nil) l_canvas (volatile! nil)]
        (vreset! l_alphaF @l_alpha)
        (vreset! l_alphaFloat (/ (double @l_alphaF) 255.0))
        (vreset! l_htmlImage @l_image)
        (vreset! l_canvasImage (JR/invoke @l_htmlImage :jm_getImage_0))
        (vreset! l_canvas (JR/invoke (JR/fget this :playnUtil) :jm_getCanvas_1 @l_canvasImage))
        (JR/invoke @l_canvas :jm_setAlpha_1 @l_alphaFloat)))
(JR/signature 'ImageModifierUtil :jm_setAlpha3_2 "Ljavax/microedition/lcdui/Image;F" 'jm_setAlpha3_2)

    
(defn jm_getImageArray_1 [this p_originalImageArray]
  (let [ l_originalImageArray (volatile! p_originalImageArray) l_size (volatile! nil) l_imageArray (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_originalImageArray))
        (JR/fset this :alphaArray (JR/anew "BOOLEAN" 1 @l_size))
        (vreset! l_imageArray (JR/anew "Object" 1 @l_size))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_imageArray @l_index (JR/aget* @l_originalImageArray @l_index))
            (JR/invoke this :jm_handleImage_3 @l_imageArray @l_index (JR/aget* @l_originalImageArray @l_index))))
        @l_imageArray))
(JR/signature 'ImageModifierUtil :jm_getImageArray_1 "[Ljavax/microedition/lcdui/Image;" 'jm_getImageArray_1)

    
(defn jm_handleImage_3 [this p_imageArray p_index p_image]
  (let [ l_imageArray (volatile! p_imageArray) l_index (volatile! p_index) l_image (volatile! p_image) l_image3 (volatile! nil) l_callback (volatile! nil)]
        (vreset! l_image3 (JR/invoke @l_image :jm_getImage_0))
        (if (some? @l_image3)
            (do
            (if (or (or (JR/invoke @l_image3 :jm_isReady_0) (<= (JR/add (JR/invoke @l_image3 :jm_width_0) (JR/invoke @l_image3 :jm_height_0)) 0)) (JR/eq (JR/invoke @l_image :jm_getName_0) (JR/fget (JR/fget this :resourceCallbackStrings) :FROM_DATA)))
                (do
                (JR/invoke this :jm_copy_4 @l_imageArray @l_index @l_image @l_image3))
                (do
                (vreset! l_callback (ImageModifierUtil_ImageCopyCallback/jnew_5 this this @l_imageArray @l_index @l_image @l_image3))
                (JR/invoke @l_image3 :jm_addCallback_1 @l_callback))))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :resourceCallbackStrings) :NULL)) (JR/s (JR/invoke @l_image :jm_isMutable_0))) this (JR/fget (JR/fget this :resourceCallbackStrings) :HANDLE_IMAGE))))))
(JR/signature 'ImageModifierUtil :jm_handleImage_3 "[Ljavax/microedition/lcdui/Image;ILjavax/microedition/lcdui/Image;" 'jm_handleImage_3)

    
(defn jm_copy_4 [this p_imageArray p_index p_image p_image3]
  (let [ l_imageArray (volatile! p_imageArray) l_index (volatile! p_index) l_image (volatile! p_image) l_image3 (volatile! p_image3) l_image2 (volatile! nil) l_graphics (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_image2 (JR/scall 'Image :jm_createImageWH_2 (JR/i32 (JR/invoke @l_image3 :jm_width_0)) (JR/i32 (JR/invoke @l_image3 :jm_height_0))))
            (vreset! l_graphics (JR/invoke @l_image2 :jm_getGraphics_0))
            (JR/invoke @l_graphics :jm_drawImage_4 @l_image 0 0 (JR/sget 'Anchor "TOP_LEFT"))
            (JR/aset* @l_imageArray @l_index @l_image2))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :commonStrings) :EXCEPTION_LABEL)) (JR/s (JR/fget (JR/fget this :resourceCallbackStrings) :DONE))) this (JR/fget (JR/fget this :resourceCallbackStrings) :HANDLE_IMAGE))) :else (throw jt)))))))
(JR/signature 'ImageModifierUtil :jm_copy_4 "[Ljavax/microedition/lcdui/Image;ILjavax/microedition/lcdui/Image;Lplayn/core/CoreImage;" 'jm_copy_4)

    
(defn jm_reset_0 [this]
  (let [ l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen (JR/fget this :alphaArray)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :alphaArray) @l_index true)))))


(ns ImageModifierUtil_ImageCopyCallback (:require-macros [JR]))

(JR/register 'ImageModifierUtil_ImageCopyCallback nil '[Callback])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageModifierUtil nil)
  (JR/fdefault this :imageArray nil)
  (JR/fdefault this :index 0)
  (JR/fdefault this :image nil)
  (JR/fdefault this :image3 nil)
  this)

        
(defn jinit_5 [this p_imageModifierUtil p_imageArray p_index p_image p_image3]
  (let [ l_imageModifierUtil (volatile! p_imageModifierUtil) l_imageArray (volatile! p_imageArray) l_index (volatile! p_index) l_image (volatile! p_image) l_image3 (volatile! p_image3)]
    nil (jinitfields this)
            (JR/fset this :imageModifierUtil @l_imageModifierUtil)
            (JR/fset this :imageArray @l_imageArray)
            (JR/fset this :index @l_index)
            (JR/fset this :image @l_image)
            (JR/fset this :image3 @l_image3))
  this)

(defn jnew_5 [jouter p_imageModifierUtil p_imageArray p_index p_image p_image3 ]
  (let [o (JR/alloc 'ImageModifierUtil_ImageCopyCallback)] (JR/fset o :jouter jouter) (jinit_5 o p_imageModifierUtil p_imageArray p_index p_image p_image3) o))

        
(defn jm_onSuccess_1 [this p_resource]
  (let [ l_resource (volatile! p_resource) l_logUtil (volatile! nil) l_resourceCallbackStrings (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_resourceCallbackStrings (JR/fget (JR/fget this :imageModifierUtil) :resourceCallbackStrings))
            (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s (JR/fget @l_resourceCallbackStrings :DONE)) (JR/s (JR/invoke (JR/fget this :image) :jm_getName_0))) this (JR/fget @l_resourceCallbackStrings :HANDLE_IMAGE))
            (JR/invoke (JR/fget this :imageModifierUtil) :jm_copy_4 (JR/fget this :imageArray) (JR/fget this :index) (JR/fget this :image) (JR/fget this :image3))))
(JR/signature 'ImageModifierUtil_ImageCopyCallback :jm_onSuccess_1 "Ljava/lang/Object;" 'jm_onSuccess_1)

        
(defn jm_onFailure_1 [this p_e]
  (let [ l_e (volatile! p_e) l_logUtil (volatile! nil) l_resourceCallbackStrings (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_resourceCallbackStrings (JR/fget (JR/fget this :imageModifierUtil) :resourceCallbackStrings))
            (JR/invoke @l_logUtil :jm_put_4 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/fget (JR/fget this :imageModifierUtil) :commonStrings) :EXCEPTION_LABEL)) :jm_append_1 (JR/fget @l_resourceCallbackStrings :ERROR)) :jm_append_1 (JR/invoke (JR/fget this :image) :jm_getName_0))) this (JR/fget @l_resourceCallbackStrings :HANDLE_IMAGE) @l_e)))
(JR/signature 'ImageModifierUtil_ImageCopyCallback :jm_onFailure_1 "Ljava/lang/Throwable;" 'jm_onFailure_1)



