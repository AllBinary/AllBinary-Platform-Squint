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
;; package org.allbinary.image.opengles

(ns ModifierOpenGLESImageProcessor (:require-macros [JR]))

(JR/register 'ModifierOpenGLESImageProcessor 'OpenGLESImageProcessor '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (ModifierOpenGLESImageProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (OpenGLESImageProcessor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ModifierOpenGLESImageProcessor)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ModifierOpenGLESImageProcessor/jstatic_instanceC)))

    
(defn jm_colorMask_5 [this p_gl p_red p_green p_blue p_alpha]
  (let [ l_gl (volatile! p_gl) l_red (volatile! p_red) l_green (volatile! p_green) l_blue (volatile! p_blue) l_alpha (volatile! p_alpha)]
        (JR/invoke @l_gl :jm_glColor4f_4 @l_red @l_green @l_blue @l_alpha)))
(JR/signature 'ModifierOpenGLESImageProcessor :jm_colorMask_5 "Ljavax/microedition/khronos/opengles/GL10;FFFF" 'jm_colorMask_5)



