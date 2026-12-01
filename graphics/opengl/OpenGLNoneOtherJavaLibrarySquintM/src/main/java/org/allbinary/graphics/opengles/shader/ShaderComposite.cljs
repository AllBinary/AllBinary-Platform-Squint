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

(ns ShaderComposite (:require-macros [JR]))

(JR/register 'ShaderComposite nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :disableProgramShaderOpenGLProcessor nil)
  (JR/fdefault this :requiresOpenGLVersion nil)
  (JR/fdefault this :shaderArray nil)
  (JR/fdefault this :shaderInitializer nil)
  (JR/fdefault this :compositeShaderUpdater nil)
  (JR/fdefault this :modelViewProjection nil)
  (JR/fdefault this :colorOpenGLProcessor nil)
  (JR/fdefault this :vertexOpenGLProcessor nil)
  (JR/fdefault this :useProgramShaderOpenGLProcessor nil)
  (JR/fdefault this :shaderMatrixOpenGLProcessor nil)
  (JR/fdefault this :colorEnableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :normalEnableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :vertexEnableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :textureEnableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :colorDisableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :normalDisableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :vertexDisableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :textureDisableVertexAttribArrayOpenGLProcessor nil)
  (JR/fdefault this :uniformLightPositionOpenGLProcessor nil)
  (JR/fdefault this :uniformLightColorOpenGLProcessor nil)
  (JR/fdefault this :uniformCameraPositionOpenGLProcessor nil)
  (JR/fdefault this :uniformTextureUnitOpenGLProcessor nil)
  (JR/fdefault this :programHandle 0)
    (JR/fset this :useProgramShaderOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :shaderMatrixOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :colorEnableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :normalEnableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :vertexEnableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :textureEnableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :colorDisableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :normalDisableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :vertexDisableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :textureDisableVertexAttribArrayOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :uniformLightPositionOpenGLProcessor (JR/scall 'NullOpenGLTextureProcessor :jm_getInstance_0))
    (JR/fset this :uniformLightColorOpenGLProcessor (JR/scall 'NullOpenGLTextureProcessor :jm_getInstance_0))
    (JR/fset this :uniformCameraPositionOpenGLProcessor (JR/scall 'NullOpenGLTextureProcessor :jm_getInstance_0))
    (JR/fset this :uniformTextureUnitOpenGLProcessor (JR/scall 'NullOpenGLTextureProcessor :jm_getInstance_0))
  this)

    
(defn jinit_8 [this p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor]
  (let [ l_requiresOpenGLVersion (volatile! p_requiresOpenGLVersion) l_shaderArray (volatile! p_shaderArray) l_compositeShaderUpdater (volatile! p_compositeShaderUpdater) l_shaderInitializer (volatile! p_shaderInitializer) l_modelViewProjection (volatile! p_modelViewProjection) l_colorOpenGLProcessor (volatile! p_colorOpenGLProcessor) l_vertexOpenGLProcessor (volatile! p_vertexOpenGLProcessor) l_disableProgramShaderOpenGLProcessor (volatile! p_disableProgramShaderOpenGLProcessor)]
    nil (jinitfields this)
        (JR/fset this :requiresOpenGLVersion @l_requiresOpenGLVersion)
        (JR/fset this :shaderArray @l_shaderArray)
        (JR/fset this :shaderInitializer @l_shaderInitializer)
        (JR/fset this :compositeShaderUpdater @l_compositeShaderUpdater)
        (JR/fset this :modelViewProjection @l_modelViewProjection)
        (JR/fset this :colorOpenGLProcessor @l_colorOpenGLProcessor)
        (JR/fset this :vertexOpenGLProcessor @l_vertexOpenGLProcessor)
        (JR/fset this :disableProgramShaderOpenGLProcessor @l_disableProgramShaderOpenGLProcessor))
  this)

(defn jnew_8 [p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor ]
  (let [o (JR/alloc 'ShaderComposite)] (jinit_8 o p_requiresOpenGLVersion p_shaderArray p_compositeShaderUpdater p_shaderInitializer p_modelViewProjection p_colorOpenGLProcessor p_vertexOpenGLProcessor p_disableProgramShaderOpenGLProcessor) o))

    
(defn jm_init_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        (JR/fset this :programHandle (JR/invoke (JR/fget this :shaderInitializer) :jm_init_3 @l_gl (JR/fget this :shaderArray) (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getArrayInstance_0)))))
(JR/signature 'ShaderComposite :jm_init_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_init_1)



