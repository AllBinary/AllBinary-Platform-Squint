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

(ns AppRendererShaderUpdaterFactory (:require-macros [JR]))

(JR/register 'AppRendererShaderUpdaterFactory 'ShaderUpdater '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (AppRendererShaderUpdaterFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NULL_SHADER_COMPOSITE_ARRAY nil)
  (JR/fdefault this :shaderCompositeArray nil)
  (JR/fdefault this :shaderOpenGLProcessorArray nil)
    (JR/fset this :NULL_SHADER_COMPOSITE_ARRAY (JR/anew "Object" 1 0))
    (JR/fset this :shaderCompositeArray (JR/fget this :NULL_SHADER_COMPOSITE_ARRAY))
    (JR/fset this :shaderOpenGLProcessorArray (JR/anew "Object" 1 0))
  this)

(defn jinit_0 [this]
  (ShaderUpdater/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AppRendererShaderUpdaterFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AppRendererShaderUpdaterFactory/jstatic_instanceC)))

    
(defn jm_getTestShaders_0 [this]
  (let []
        (JR/fget this :shaderOpenGLProcessorArray)))

    
(defn jm_setShaderComposite_1 [this p_object3d]
  (let [ l_object3d (volatile! p_object3d)]
        nil))
(JR/signature 'AppRendererShaderUpdaterFactory :jm_setShaderComposite_1 "Ljava/lang/Object;" 'jm_setShaderComposite_1)



