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

(ns OpenGLVersionValidator (:require-macros [JR]))

(JR/register 'OpenGLVersionValidator nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLVersionValidator/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :EGL_CONTEXT_CLIENT_VERSION_VALUE 0)
    (JR/fset this :EGL_CONTEXT_CLIENT_VERSION_VALUE (int (JR/unchecked-negate (JR/c2i 1))))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLVersionValidator)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLVersionValidator/jstatic_instance)))

    
(defn jm_isGL31OrHigher_0 [this]
  (let []
        false))

    
(defn jm_isAvailable_1 [this p_glVersionRequired]
  (let [ l_glVersionRequired (volatile! p_glVersionRequired)]
        false))
(JR/signature 'OpenGLVersionValidator :jm_isAvailable_1 "Ljava/lang/String;" 'jm_isAvailable_1)

    
(defn jm_setShaderComposite_2 [this p_shaderComposite p_anyType]
  (let [ l_shaderComposite (volatile! p_shaderComposite) l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'OpenGLVersionValidator :jm_setShaderComposite_2 "Lorg/allbinary/graphics/opengles/shader/ShaderComposite;Ljava/lang/Object;" 'jm_setShaderComposite_2)



