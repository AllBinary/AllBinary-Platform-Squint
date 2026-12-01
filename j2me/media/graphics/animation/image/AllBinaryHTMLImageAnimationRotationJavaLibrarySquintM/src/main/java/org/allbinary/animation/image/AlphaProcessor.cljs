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

(ns AlphaProcessor (:require-macros [JR]))

(JR/register 'AlphaProcessor 'AlphaBaseProcessor '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (AlphaProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (AlphaBaseProcessor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AlphaProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AlphaProcessor/jstatic_instanceC)))

    
(defn jm_setAlpha_4 [this p_imageModifierUtil p_originalImage p_imageToShow p_alpha]
  (let [ l_imageModifierUtil (volatile! p_imageModifierUtil) l_originalImage (volatile! p_originalImage) l_imageToShow (volatile! p_imageToShow) l_alpha (volatile! p_alpha)]
        (JR/invoke @l_imageModifierUtil :jm_setAlpha3_2 @l_imageToShow @l_alpha)))
(JR/signature 'AlphaProcessor :jm_setAlpha_4 "Lorg/allbinary/media/image/ImageModifierUtil;Ljavax/microedition/lcdui/Image;Ljavax/microedition/lcdui/Image;I" 'jm_setAlpha_4)



