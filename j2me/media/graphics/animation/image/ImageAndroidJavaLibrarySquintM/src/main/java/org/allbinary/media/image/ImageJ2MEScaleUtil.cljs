;;
;; AllBinary Open License Version 1
;; Copyright (c) 2023 AllBinary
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

(ns ImageJ2MEScaleUtil (:require-macros [JR]))

(JR/register 'ImageJ2MEScaleUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageJ2MEScaleUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageJ2MEScaleUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageJ2MEScaleUtil)] (jinit_0 o) o))

    
(defn jm_scaleArray_3 [this p_images p_width p_height]
  (let [ l_images (volatile! p_images) l_width (volatile! p_width) l_height (volatile! p_height) l_image (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_images)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_image (JR/aget* @l_images @l_index))
            (JR/aset* @l_images @l_index (JR/invoke (JR/scall 'ImageScaleUtil :jm_getInstance_0) :jm_createImage2_7 (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0) @l_image (/ (double (JR/f32 @l_width)) 2.0) (JR/f32 (JR/invoke @l_image :jm_getWidth_0)) (JR/f32 @l_height) (JR/f32 (JR/invoke @l_image :jm_getHeight_0)) false))))
        @l_images))
(JR/signature 'ImageJ2MEScaleUtil :jm_scaleArray_3 "[Ljavax/microedition/lcdui/Image;II" 'jm_scaleArray_3)

    
(defn jm_scale_3 [this p_image p_width p_height]
  (let [ l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height)]
        (JR/invoke (JR/scall 'ImageScaleUtil :jm_getInstance_0) :jm_createImage2_7 (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0) @l_image (JR/f32 @l_width) (JR/f32 (JR/invoke @l_image :jm_getWidth_0)) (JR/f32 @l_height) (JR/f32 (JR/invoke @l_image :jm_getHeight_0)) false)))
(JR/signature 'ImageJ2MEScaleUtil :jm_scale_3 "Ljavax/microedition/lcdui/Image;II" 'jm_scale_3)



