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

(ns NullShaderComposite (:require-macros [JR]))

(JR/register 'NullShaderComposite 'ShaderComposite '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (let [] (JR/anon 'NullShaderComposite nil {
        :jm_init_1 (fn [jthis p_gl] (let [ l_gl (volatile! p_gl)]
            nil))} [(JR/fget (JR/scall 'OpenGLCapabilities :jm_getInstance_0) :VERSION_2_0) (JR/afrom "Object" 1 [(Shader/jnew_0) (Shader/jnew_0)]) (JR/scall 'CompositeShaderUpdater :jm_getInstance_0) (JR/scall 'ShaderInitializer :jm_getInstance_0) (JR/scall 'ModelViewProjection :jm_getInstance_0) (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0) (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0) (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0)])))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (NullShaderComposite/jstatic_instance)))

    
(defn jinit_8 [this p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor]
  (let [ l_requiresOpenGLVersion (volatile! p_requiresOpenGLVersion) l_shaderArray (volatile! p_shaderArray) l_compositeShaderUpdater (volatile! p_compositeShaderUpdater) l_shaderInitializer (volatile! p_shaderInitializer) l_modelViewProjection (volatile! p_modelViewProjection) l_colorOpenGLProcessor (volatile! p_colorOpenGLProcessor) l_vertexOpenGLProcessor (volatile! p_vertexOpenGLProcessor) l_disableProgramShaderOpenGLProcessor (volatile! p_disableProgramShaderOpenGLProcessor)]
        (ShaderComposite/jinit_8 this @l_requiresOpenGLVersion @l_shaderArray @l_compositeShaderUpdater @l_shaderInitializer @l_modelViewProjection @l_colorOpenGLProcessor @l_vertexOpenGLProcessor @l_disableProgramShaderOpenGLProcessor) (jinitfields this)
        (JR/fset this :useProgramShaderOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0)))
  this)

(defn jnew_8 [p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor ]
  (let [o (JR/alloc 'NullShaderComposite)] (jinit_8 o p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor) o))



