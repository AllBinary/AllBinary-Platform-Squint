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

(ns AlphaBaseProcessor (:require-macros [JR]))

(JR/register 'AlphaBaseProcessor nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AlphaBaseProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AlphaBaseProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AlphaBaseProcessor/jstatic_instance)))

    
(defn jm_setAlpha_4 [this p_imageModifierUtil p_originalImage p_imageToShow p_alpha]
  (let [ l_imageModifierUtil (volatile! p_imageModifierUtil) l_originalImage (volatile! p_originalImage) l_imageToShow (volatile! p_imageToShow) l_alpha (volatile! p_alpha)]
        nil))
(JR/signature 'AlphaBaseProcessor :jm_setAlpha_4 "Lorg/allbinary/media/image/ImageModifierUtil;Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;I" 'jm_setAlpha_4)



