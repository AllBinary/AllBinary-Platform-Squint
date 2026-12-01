;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.graphics.opengles

(ns WithNormalAttributePointerOpenGLProcessor (:require-macros [JR]))

(JR/register 'WithNormalAttributePointerOpenGLProcessor 'ObjectThreedOpenGLProcessor '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (WithNormalAttributePointerOpenGLProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WithNormalAttributePointerOpenGLProcessor/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (ObjectThreedOpenGLProcessor/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WithNormalAttributePointerOpenGLProcessor)] (jinit_0 o) o))

    
(defn jm_process_2 [this p_gl p_aObject3d]
  (let [ l_gl (volatile! p_gl) l_aObject3d (volatile! p_aObject3d)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WithNormalAttributePointerOpenGLProcessor :jm_process_2 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/Object;" 'jm_process_2)



