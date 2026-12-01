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
;; package org.allbinary.graphics.opengles.shader

(ns UniformCameraPositionOpenGLProcessor (:require-macros [JR]))

(JR/register 'UniformCameraPositionOpenGLProcessor 'OpenGLObject3dProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_shaderComposite p_handleIndex]
  (let [ l_shaderComposite (volatile! p_shaderComposite) l_handleIndex (volatile! p_handleIndex)]
    (OpenGLObject3dProcessor/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_2 [p_shaderComposite p_handleIndex ]
  (let [o (JR/alloc 'UniformCameraPositionOpenGLProcessor)] (jinit_2 o p_shaderComposite p_handleIndex) o))

    
(defn jm_process_2 [this p_gl p_anyType]
  (let [ l_gl (volatile! p_gl) l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'UniformCameraPositionOpenGLProcessor :jm_process_2 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/Object;" 'jm_process_2)



