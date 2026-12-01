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

(ns OpenGLESImageDraw (:require-macros [JR]))

(JR/register 'OpenGLESImageDraw nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLESImageDraw/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLESImageDraw)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLESImageDraw/jstatic_instance)))

    
(defn jm_drawRegion_9 [this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_viewHeight (volatile! p_viewHeight) l_x_src (volatile! p_x_src) l_y_src (volatile! p_y_src) l_width (volatile! p_width) l_height (volatile! p_height) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        nil))
(JR/signature 'OpenGLESImageDraw :jm_drawRegion_9 "Ljavax/microedition/khronos/opengles/GL10;IFFFFIII" 'jm_drawRegion_9)

    
(defn jm_draw_4 [this p_gl p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        nil))
(JR/signature 'OpenGLESImageDraw :jm_draw_4 "Ljavax/microedition/khronos/opengles/GL10;III" 'jm_draw_4)



