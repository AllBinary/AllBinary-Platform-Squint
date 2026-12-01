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

(ns MirrorImageUtil (:require-macros [JR]))

(JR/register 'MirrorImageUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (MirrorImageUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :imageUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (MirrorImageUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MirrorImageUtil)] (jinit_0 o) o))

    
(defn jm_getImage_3 [this p_bufferedImage p_verticle p_horizontal]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_verticle (volatile! p_verticle) l_horizontal (volatile! p_horizontal) l_newBufferedImage (volatile! nil) l_g (volatile! nil) l_tx (volatile! nil) l_op (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "getImage")
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_create_2 (JR/invoke @l_bufferedImage :jm_getWidth_1 nil) (JR/invoke @l_bufferedImage :jm_getHeight_1 nil)))
        (vreset! l_g (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (if @l_verticle
            (do
            (vreset! l_tx (java.awt.geom.AffineTransform/getScaleInstance 1 (int (JR/unchecked-negate (JR/c2i 1)))))
            (JR/invoke @l_tx :jm_translate_2 0 (- (JR/invoke @l_bufferedImage :jm_getHeight_1 nil)))
            (vreset! l_op (JR/jvm-new java.awt.image.AffineTransformOp @l_tx java.awt.image.AffineTransformOp/TYPE_NEAREST_NEIGHBOR))
            (vreset! l_bufferedImage (JR/invoke @l_op :jm_filter_2 @l_bufferedImage nil))))
        (if @l_horizontal
            (do
            (vreset! l_tx (java.awt.geom.AffineTransform/getScaleInstance (int (JR/unchecked-negate (JR/c2i 1))) 1))
            (JR/invoke @l_tx :jm_translate_2 (- (JR/invoke @l_bufferedImage :jm_getWidth_1 nil)) 0)
            (vreset! l_op (JR/jvm-new java.awt.image.AffineTransformOp @l_tx java.awt.image.AffineTransformOp/TYPE_NEAREST_NEIGHBOR))
            (vreset! l_bufferedImage (JR/invoke @l_op :jm_filter_2 @l_bufferedImage nil))))
        (JR/invoke @l_g :jm_drawImage_6 @l_bufferedImage 0 0 (JR/invoke @l_bufferedImage :jm_getWidth_1 nil) (JR/invoke @l_bufferedImage :jm_getHeight_1 nil) nil)
        (JR/invoke @l_g :jm_dispose_0)
        @l_newBufferedImage))
(JR/signature 'MirrorImageUtil :jm_getImage_3 "Ljava/awt/image/BufferedImage;ZZ" 'jm_getImage_3)

    
(defn jm_getImages_3 [this p_bufferedImage p_verticle p_horizontal]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_verticle (volatile! p_verticle) l_horizontal (volatile! p_horizontal) l_width (volatile! nil) l_height (volatile! nil) l_cellHeight (volatile! nil) l_cellWidth (volatile! nil) l_numberOfFramesPerOrientation (volatile! nil) l_numberOfFrames (volatile! nil) l_bufferedImageArray (volatile! nil) l_y (volatile! nil) l_x (volatile! nil) l_index (volatile! nil)]
        (vreset! l_width (JR/invoke @l_bufferedImage :jm_getWidth_0))
        (vreset! l_height (JR/invoke @l_bufferedImage :jm_getHeight_0))
        (vreset! l_cellHeight @l_height)
        (vreset! l_cellWidth @l_height)
        (vreset! l_numberOfFramesPerOrientation (JR/idiv @l_width @l_cellWidth))
        (vreset! l_numberOfFrames @l_numberOfFramesPerOrientation)
        (if @l_verticle
            (do
            (vreset! l_numberOfFrames (JR/imul @l_numberOfFrames 2))))
        (if @l_horizontal
            (do
            (vreset! l_numberOfFrames (JR/imul @l_numberOfFrames 2))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "numberOfFramesPerOrientation: ") (JR/s @l_numberOfFramesPerOrientation))) (JR/s " numberOfFrames: "))) (JR/s @l_numberOfFrames)) this "getImages")
        (vreset! l_bufferedImageArray (JR/anew "Object" 1 @l_numberOfFrames))
        (vreset! l_y 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfFramesPerOrientation) (do (JR/vinc l_index 1 :int false))
            (vreset! l_x (JR/imul @l_index @l_cellWidth))
            (JR/aset* @l_bufferedImageArray @l_index (JR/invoke @l_bufferedImage :jm_getSubimage_4 @l_x @l_y @l_cellWidth @l_cellHeight))))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfFramesPerOrientation) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_bufferedImageArray (int (JR/unchecked-add @l_index @l_numberOfFramesPerOrientation)) (JR/invoke this :jm_getImage_3 (JR/aget* @l_bufferedImageArray @l_index) @l_verticle @l_horizontal))))
        @l_bufferedImageArray))
(JR/signature 'MirrorImageUtil :jm_getImages_3 "Ljava/awt/image/BufferedImage;ZZ" 'jm_getImages_3)



