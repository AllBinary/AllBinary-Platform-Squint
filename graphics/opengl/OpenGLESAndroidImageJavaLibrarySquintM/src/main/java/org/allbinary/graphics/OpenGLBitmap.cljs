;; Generated Code Do Not Modify
;; package org.allbinary.graphics

(ns OpenGLBitmap (:require-macros [JR]))

(JR/register 'OpenGLBitmap 'PlatformBitmapBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :bitmap nil)
  this)

    
(defn jinit_1 [this p_bitmap]
  (let [ l_bitmap (volatile! p_bitmap)]
    (PlatformBitmapBase/jinit_0 this) (jinitfields this)
        (JR/fset this :bitmap @l_bitmap))
  this)

(defn jnew_1 [p_bitmap ]
  (let [o (JR/alloc 'OpenGLBitmap)] (jinit_1 o p_bitmap) o))

    
(defn jm_getPixels_7 [this p_pixels p_offset p_stride p_x p_y p_width p_height]
  (let [ l_pixels (volatile! p_pixels) l_offset (volatile! p_offset) l_stride (volatile! p_stride) l_x (volatile! p_x) l_y (volatile! p_y) l_width (volatile! p_width) l_height (volatile! p_height)]
        (JR/invoke (JR/fget this :bitmap) :jm_getPixels_7 @l_pixels @l_offset @l_stride @l_x @l_y @l_width @l_height)))
(JR/signature 'OpenGLBitmap :jm_getPixels_7 "[IIIIIII" 'jm_getPixels_7)

    
(defn jm_setPixels_7 [this p_pixels p_offset p_stride p_x p_y p_width p_height]
  (let [ l_pixels (volatile! p_pixels) l_offset (volatile! p_offset) l_stride (volatile! p_stride) l_x (volatile! p_x) l_y (volatile! p_y) l_width (volatile! p_width) l_height (volatile! p_height)]
        (JR/invoke (JR/fget this :bitmap) :jm_setPixels_7 @l_pixels @l_offset @l_stride @l_x @l_y @l_width @l_height)))
(JR/signature 'OpenGLBitmap :jm_setPixels_7 "[IIIIIII" 'jm_setPixels_7)

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/invoke (JR/fget this :bitmap) :jm_getWidth_0)))

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/invoke (JR/fget this :bitmap) :jm_getHeight_0)))

    
(defn jm_recycle_0 [this]
  (let []
        (JR/invoke (JR/fget this :bitmap) :jm_recycle_0)))



