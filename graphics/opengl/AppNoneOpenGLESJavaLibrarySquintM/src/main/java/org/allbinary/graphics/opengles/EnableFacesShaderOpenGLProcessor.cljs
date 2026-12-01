;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

(ns EnableFacesShaderOpenGLProcessor (:require-macros [JR]))

(JR/register 'EnableFacesShaderOpenGLProcessor 'ObjectThreedOpenGLProcessor '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (EnableFacesShaderOpenGLProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (EnableFacesShaderOpenGLProcessor/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (ObjectThreedOpenGLProcessor/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'EnableFacesShaderOpenGLProcessor)] (jinit_0 o) o))

    
(defn jm_process_2 [this p_gl p_anyType]
  (let [ l_gl (volatile! p_gl) l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'EnableFacesShaderOpenGLProcessor :jm_process_2 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/Object;" 'jm_process_2)



