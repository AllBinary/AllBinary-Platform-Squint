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
  (let [ l_images (volatile! p_images) l_width (volatile! p_width) l_height (volatile! p_height) l_scaledImages (volatile! nil) l_index (volatile! nil)]
        (vreset! l_scaledImages (JR/anew "Object" 1 (JR/alen @l_images)))
        (do (vreset! l_index (JR/alen @l_images))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (JR/aset* @l_scaledImages @l_index (JR/invoke this :jm_scale_3 (JR/aget* @l_images @l_index) @l_width @l_height))))
        @l_scaledImages))
(JR/signature 'ImageJ2MEScaleUtil :jm_scaleArray_3 "[Ljavax/microedition/lcdui/Image;II" 'jm_scaleArray_3)

    
(defn jm_scale_3 [this p_image p_width p_height]
  (let [ l_image (volatile! p_image) l_width (volatile! p_width) l_height (volatile! p_height) l_scaledImage (volatile! nil)]
        (vreset! l_scaledImage (JR/invoke (JR/scall 'ImageCopyUtil :jm_getInstance_0) :jm_createImageWH_4 @l_image @l_width @l_height true))
        @l_scaledImage))
(JR/signature 'ImageJ2MEScaleUtil :jm_scale_3 "Ljavax/microedition/lcdui/Image;II" 'jm_scale_3)



