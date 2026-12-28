;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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

(ns OpenGLCapabilities (:require-macros [JR]))

(JR/register 'OpenGLCapabilities nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLCapabilities/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :CUSTOM_GL_SURFACE_VIEW false)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :initialized false)
  (JR/fdefault this :glVersionString nil)
  (JR/fdefault this :glShaderVersionString nil)
  (JR/fdefault this :shaderVersion 0)
  (JR/fdefault this :glRenderer nil)
  (JR/fdefault this :glVendor nil)
  (JR/fdefault this :glExtensions nil)
  (JR/fdefault this :possiblyAccelerated false)
  (JR/fdefault this :acceleratedString nil)
  (JR/fdefault this :maxTextureSize 0)
  (JR/fdefault this :VERSION_1_0 nil)
  (JR/fdefault this :VERSION_1_1 nil)
  (JR/fdefault this :VERSION_2_0 nil)
  (JR/fdefault this :VERSION_3_0 nil)
  (JR/fdefault this :VERSION_3_1 nil)
  (JR/fdefault this :VERSION_3_2 nil)
  (JR/fdefault this :VERSION_HIGHER_THAN_EXISTS nil)
  (JR/fdefault this :VERSION_UNK nil)
  (JR/fdefault this :GL_EXT_GPU_SHADER_100 nil)
  (JR/fdefault this :GL_EXT_GPU_SHADER4 nil)
  (JR/fdefault this :glVersion nil)
  (JR/fdefault this :glInstanceVersion nil)
  (JR/fdefault this :glExtensionDrawTexture false)
  (JR/fdefault this :glThreedDrawTexture false)
  (JR/fdefault this :glExtensionGPUShader4 false)
  (JR/fdefault this :glExtensionGPUShader100 false)
  (JR/fdefault this :vertexBufferObjectSupport false)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :CUSTOM_GL_SURFACE_VIEW true)
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :initialized false)
    (JR/fset this :glVersionString (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :glShaderVersionString (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :shaderVersion 0)
    (JR/fset this :glRenderer (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :glVendor (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :glExtensions (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :acceleratedString (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
    (JR/fset this :maxTextureSize 64)
    (JR/fset this :VERSION_1_0 "1.0")
    (JR/fset this :VERSION_1_1 "1.1")
    (JR/fset this :VERSION_2_0 "2.0")
    (JR/fset this :VERSION_3_0 "3.0")
    (JR/fset this :VERSION_3_1 "3.1")
    (JR/fset this :VERSION_3_2 "3.2")
    (JR/fset this :VERSION_HIGHER_THAN_EXISTS "999.999")
    (JR/fset this :VERSION_UNK "Unk")
    (JR/fset this :GL_EXT_GPU_SHADER_100 "GL_ARB_shading_language_100")
    (JR/fset this :GL_EXT_GPU_SHADER4 "GL_EXT_gpu_shader4")
    (JR/fset this :glVersion (JR/fget this :glVersionString))
    (JR/fset this :glInstanceVersion (JR/fget this :VERSION_UNK))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLCapabilities/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLCapabilities)] (jinit_0 o) o))

    
(defn jm_isInitialized_0 [this]
  (let []
        (JR/fget this :initialized)))

    
(defn jm_requireInitialization_0 [this]
  (let []
        nil))

    
(defn jm_initCapabilities_1 [this p_gl]
  (let [ l_gl p_gl l_METHOD_NAME (volatile! nil) l_features (volatile! nil) l_openGLFeatureFactory (volatile! nil) l_openGLImageSpecificFactory (volatile! nil) l_stringBuffer (volatile! nil) l_GL_SHADING_LANGUAGE_VERSION (volatile! nil) l_fixedES (volatile! nil) l_startIndex (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil) l_stringUtil (volatile! nil) l_maxTextureSizeArray (volatile! nil)]
        (vreset! l_METHOD_NAME "initGLCapabilities")
        (try (do
            (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
            (vreset! l_openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
            (vreset! l_openGLImageSpecificFactory (JR/scall 'OpenGLImageSpecificFactory :jm_getInstance_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/fset this :glVersionString (JR/invoke l_gl :jm_glGetString_1 (JR/sget 'GL10 "GL_VERSION")))
            (vreset! l_GL_SHADING_LANGUAGE_VERSION (int 0x8b8c))
            (vreset! l_fixedES (and (some? (JR/fget this :glVersionString)) (or (or (JR/invoke (JR/fget this :glVersionString) :jm_startsWith_1 "OpenGL ES-CM 1.") (JR/invoke (JR/fget this :glVersionString) :jm_startsWith_1 "OpenGL ES-CL 1.")) (JR/invoke (JR/fget this :glVersionString) :jm_startsWith_1 "OpenGL ES 1."))))
            (JR/fset this :glShaderVersionString (if @l_fixedES nil (JR/invoke l_gl :jm_glGetString_1 @l_GL_SHADING_LANGUAGE_VERSION)))
            (if (nil? (JR/fget this :glShaderVersionString))
                (do
                (JR/fset this :glShaderVersionString (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))))
            (try (do
                (if (and (some? (JR/fget this :glShaderVersionString)) (>= (JR/invoke (JR/fget this :glShaderVersionString) :jm_indexOf_1 \.) 0))
                    (do
                    (vreset! l_startIndex (JR/invoke (JR/fget this :glShaderVersionString) :jm_lastIndexOf_1 \space))
                    (if (>= @l_startIndex 0)
                        (do
                        (JR/fset this :glShaderVersionString (JR/invoke (JR/fget this :glShaderVersionString) :jm_substring_1 (int (JR/unchecked-add @l_startIndex 1))))))
                    (JR/fset this :shaderVersion (java.lang.Integer/parseInt (JR/invoke (JR/fget this :glShaderVersionString) :jm_replace_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :PERIOD) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this @l_METHOD_NAME @l_e)) :else (throw jt)))))
            (JR/fset this :glRenderer (JR/invoke l_gl :jm_glGetString_1 (JR/sget 'GL10 "GL_RENDERER")))
            (JR/fset this :glVendor (JR/invoke l_gl :jm_glGetString_1 (JR/sget 'GL10 "GL_VENDOR")))
            (JR/fset this :glExtensions (JR/invoke l_gl :jm_glGetString_1 (JR/sget 'GL10 "GL_EXTENSIONS")))
            (if (>= (JR/invoke (JR/fget this :glExtensions) :jm_indexOf_1 (JR/fget this :GL_EXT_GPU_SHADER_100)) 0)
                (do
                (JR/fset this :glExtensionGPUShader100 true))
                (do
                (JR/fset this :glExtensionGPUShader100 false)))
            (if (>= (JR/invoke (JR/fget this :glExtensions) :jm_indexOf_1 (JR/fget this :GL_EXT_GPU_SHADER4)) 0)
                (do
                (JR/fset this :glExtensionGPUShader4 true))
                (do
                (JR/fset this :glExtensionGPUShader4 false)))
            (if (nil? (JR/fget this :glRenderer))
                (do
                (JR/fset this :glRenderer (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))))
            (if (>= (JR/invoke (JR/invoke (JR/fget this :glRenderer) :jm_toLowerCase_0) :jm_indexOf_1 "pixelflinger") 0)
                (do
                (JR/fset this :acceleratedString (str (JR/s "Probably Not for ") (JR/s (JR/fget this :glRenderer))))
                (JR/fset this :possiblyAccelerated false))
                (do
                (JR/fset this :acceleratedString (str (JR/s "Probably for ") (JR/s (JR/fget this :glRenderer))))
                (JR/fset this :possiblyAccelerated true)))
            (JR/fset this :glExtensionDrawTexture false)
            (if (nil? (JR/fget this :glVersionString))
                (do
                (JR/fset this :glVersionString (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
                (JR/fset this :glVersion (JR/fget this :VERSION_UNK)))
                (if (>= (JR/invoke (JR/fget this :glVersionString) :jm_indexOf_1 " 1.0") 0)
                (do
                (JR/fset this :glVersion (JR/fget this :VERSION_1_0)))
                (if (>= (JR/invoke (JR/fget this :glVersionString) :jm_indexOf_1 " 1.1") 0)
                (do
                (JR/fset this :glVersion (JR/fget this :VERSION_1_1)))
                (if (JR/invoke (JR/fget this :glVersionString) :jm_startsWith_1 "OpenGL ES 2.0")
                (do
                (JR/fset this :glVersion (JR/fget this :VERSION_2_0)))
                (if (JR/invoke (JR/fget this :glVersionString) :jm_startsWith_1 "OpenGL ES 3.0")
                (do
                (JR/fset this :glVersion (JR/fget this :VERSION_3_0)))
                (if (JR/invoke (JR/fget this :glVersionString) :jm_startsWith_1 "OpenGL ES 3.1")
                (do
                (JR/fset this :glVersion (JR/fget this :VERSION_3_1)))
                (if (JR/invoke (JR/fget this :glVersionString) :jm_startsWith_1 "OpenGL ES 3.2")
                (do
                (JR/fset this :glVersion (JR/fget this :VERSION_3_2)))
                (do
                (JR/fset this :glVersion (JR/fget this :VERSION_UNK))))))))))
            (if (JR/instance-of l_gl 'GL11)
                (do
                (JR/fset this :glInstanceVersion (JR/fget this :VERSION_1_1)))
                (if (JR/instance-of l_gl 'GL10)
                (do
                (JR/fset this :glInstanceVersion (JR/fget this :VERSION_1_0)))))
            (if (nil? (JR/fget this :glVendor))
                (do
                (JR/fset this :glVendor (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))))
            (if (nil? (JR/fget this :glExtensions))
                (do
                (JR/fset this :glExtensions (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))))
            (if (JR/fget this :possiblyAccelerated)
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "VBO:?") :jm_appendboolean_1 (JR/eq (JR/fget this :glInstanceVersion) (JR/fget this :VERSION_1_1))) :jm_append_1 "||") :jm_appendboolean_1 (OpenGLCapabilities/jm_isExtension_1 this (JR/fget @l_openGLFeatureFactory :OPENGL_VERTEX_BUFFER_OBJECT)))) this @l_METHOD_NAME)
                (if (or (JR/eq (JR/fget this :glInstanceVersion) (JR/fget this :VERSION_1_1)) (OpenGLCapabilities/jm_isExtension_1 this (JR/fget @l_openGLFeatureFactory :OPENGL_VERTEX_BUFFER_OBJECT)))
                    (do
                    (if (JR/scall 'AndroidUtil :jm_isAndroid_0)
                        (do
                        (JR/scall 'PreLogUtil :jm_put_3 "VBO implementation was detected, but disabled by default for Android" this @l_METHOD_NAME))
                        (do
                        (JR/scall 'PreLogUtil :jm_put_3 "VBO implementation was detected, but disabled for now" this @l_METHOD_NAME)))))))
            (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
            (if (JR/invoke @l_features :jm_isDefault_1 (JR/fget @l_openGLFeatureFactory :OPENGL_AUTO_SELECT))
                (do
                (if (JR/fget this :vertexBufferObjectSupport)
                    (do
                    (JR/invoke @l_openGLImageSpecificFactory :jm_setImageFactory_1 (OpenGLESGL11VBOImageFactory/jnew_0)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "OpenGL is on but ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 (JR/fget @l_openGLFeatureFactory :OPENGL_DRAW_TEXTURE)))
                    (JR/invoke @l_stringBuffer :jm_append_1 " was not available")
                    (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_stringBuffer) this @l_METHOD_NAME)
                    (JR/invoke @l_openGLImageSpecificFactory :jm_setImageFactory_1 (OpenGLESGL10ImageFactory/jnew_0)))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 (JR/fget @l_openGLFeatureFactory :OPENGL_AUTO_SELECT)))
                (JR/invoke @l_stringBuffer :jm_append_1 " is not on")
                (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_stringBuffer) this @l_METHOD_NAME)
                (JR/invoke @l_openGLImageSpecificFactory :jm_setImageFactory_1 (OpenGLESGL10ImageFactory/jnew_0))))
            (vreset! l_maxTextureSizeArray (JR/anew "INT" 1 1))
            (JR/invoke l_gl :jm_glGetIntegerv_3 (JR/sget 'GL10 "GL_MAX_TEXTURE_SIZE") @l_maxTextureSizeArray 0)
            (JR/fset this :maxTextureSize (JR/aget* @l_maxTextureSizeArray 0))
            (JR/fset this :initialized true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this @l_METHOD_NAME @l_e)) :else (throw jt)))))))
(JR/signature 'OpenGLCapabilities :jm_initCapabilities_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_initCapabilities_1)

    
(defn jm_isExtension_1 [this p_gameFeature]
  (let [ l_gameFeature p_gameFeature l_index (volatile! nil)]
        (vreset! l_index (JR/invoke (JR/fget this :glExtensions) :jm_indexOf_1 (JR/invoke l_gameFeature :jm_getName_0)))
        (if (>= @l_index 0)
            (do
            true)
            (do
            false))))
(JR/signature 'OpenGLCapabilities :jm_isExtension_1 "Lorg/allbinary/graphics/opengles/OpenGLFeature;" 'jm_isExtension_1)

    
(defn jm_isGlExtensionDrawTexture_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :glExtensionDrawTexture)))

    
(defn jm_isGlExtensionGPUShader100_0 [this]
  (let []
        (JR/fget this :glExtensionGPUShader100)))

    
(defn jm_isGlExtensionGPUShader4_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :glExtensionGPUShader4)))

    
(defn jm_getGlVersion_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :glVersion)))

    
(defn jm_getGlVersionString_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :glVersionString)))

    
(defn jm_getGlShaderVersion_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :glShaderVersionString)))

    
(defn jm_isGlThreedDrawTexture_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :glThreedDrawTexture)))

    
(defn jm_getGlRenderer_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :glRenderer)))

    
(defn jm_isVertexBufferObjectSupport_0 [this]
  (let []
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (JR/fget this :vertexBufferObjectSupport)))

    
(defn jm_isTextureSizeValid_1 [this p_widthAndHeight]
  (let [ l_widthAndHeight p_widthAndHeight](JR/method
        (OpenGLCapabilities/jm_requireInitialization_0 this)
        (if (>= (JR/fget this :maxTextureSize) l_widthAndHeight)
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'OpenGLCapabilities :jm_isTextureSizeValid_1 "I" 'jm_isTextureSizeValid_1)

    
(defn jm_toString_0 [this]
  (let [ l_commonSeps (volatile! nil) l_stringBuffer (volatile! nil) l_tokenizer (volatile! nil) l_list (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "GL_VERSION: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :glVersionString))
        (JR/invoke @l_stringBuffer :jm_append_1 " GL_SHADING_LANGUAGE_VERSION: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :glShaderVersionString))
        (JR/invoke @l_stringBuffer :jm_append_1 " GL_RENDERER: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :glRenderer))
        (JR/invoke @l_stringBuffer :jm_append_1 " GL_VENDOR: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :glVendor))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 " Is Accelerated: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :acceleratedString))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 " VBO Support: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isVertexBufferObjectSupport_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 " Max Texture Size: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :maxTextureSize))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 " GL_EXTENSIONS: ")
        (try (do
            (vreset! l_tokenizer (Tokenizer/jnew_1 (JR/fget @l_commonSeps :SPACE)))
            (vreset! l_list (JR/invoke @l_tokenizer :jm_getTokensFromString_2 (JR/fget this :glExtensions) (BasicArrayListD/jnew_0)))
            (vreset! l_size (JR/invoke @l_list :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 (JR/aget* (JR/fget @l_list :objectArray) @l_index))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :TOSTRING) @l_e)) :else (throw jt)))))
        (JR/to-string-of @l_stringBuffer)))



