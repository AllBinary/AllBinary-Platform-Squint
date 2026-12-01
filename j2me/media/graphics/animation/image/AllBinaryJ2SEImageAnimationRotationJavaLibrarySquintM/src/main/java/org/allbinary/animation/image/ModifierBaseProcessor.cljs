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

(ns ModifierBaseProcessor (:require-macros [JR]))

(JR/register 'ModifierBaseProcessor nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ModifierBaseProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ModifierBaseProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ModifierBaseProcessor/jstatic_instance)))

    
(defn jm_updateColor_5 [this p_imageModifierUtil p_originalImage p_imageToShow p_index p_basicColor]
  (let [ l_imageModifierUtil (volatile! p_imageModifierUtil) l_originalImage (volatile! p_originalImage) l_imageToShow (volatile! p_imageToShow) l_index (volatile! p_index) l_basicColor (volatile! p_basicColor)]
        nil))
(JR/signature 'ModifierBaseProcessor :jm_updateColor_5 "Lorg/allbinary/media/image/ImageModifierUtil;Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;ILorg/allbinary/graphics/color/BasicColor;" 'jm_updateColor_5)

    
(defn jm_updateAlpha_5 [this p_imageModifierUtil p_originalImage p_imageToShow p_index p_alpha]
  (let [ l_imageModifierUtil (volatile! p_imageModifierUtil) l_originalImage (volatile! p_originalImage) l_imageToShow (volatile! p_imageToShow) l_index (volatile! p_index) l_alpha (volatile! p_alpha)]
        nil))
(JR/signature 'ModifierBaseProcessor :jm_updateAlpha_5 "Lorg/allbinary/media/image/ImageModifierUtil;Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;II" 'jm_updateAlpha_5)



