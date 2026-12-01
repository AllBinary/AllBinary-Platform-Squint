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
;; package org.allbinary.animation.image

(ns ScaleBaseProcessor (:require-macros [JR]))

(JR/register 'ScaleBaseProcessor nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ScaleBaseProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ScaleBaseProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ScaleBaseProcessor/jstatic_instance)))

    
(defn jm_update_8 [this p_originalImage p_originalImageArray p_imageToShowArray p_index p_scaleX p_scaleY p_maxScaleX p_maxScaleY]
  (let [ l_originalImage (volatile! p_originalImage) l_originalImageArray (volatile! p_originalImageArray) l_imageToShowArray (volatile! p_imageToShowArray) l_index (volatile! p_index) l_scaleX (volatile! p_scaleX) l_scaleY (volatile! p_scaleY) l_maxScaleX (volatile! p_maxScaleX) l_maxScaleY (volatile! p_maxScaleY)]
        nil))
(JR/signature 'ScaleBaseProcessor :jm_update_8 "Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;[Ljavax/microedition/lcdui/Image;IFFFF" 'jm_update_8)



