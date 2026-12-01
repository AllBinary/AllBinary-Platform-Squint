;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

(ns OpenGLLogUtil (:require-macros [JR]))

(JR/register 'OpenGLLogUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLLogUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MAX_TEXTURE nil)
  (JR/fdefault this :LOG_ERROR nil)
  (JR/fdefault this :IMAGE nil)
    (JR/fset this :MAX_TEXTURE " Max Texture Size: ")
    (JR/fset this :LOG_ERROR "logError")
    (JR/fset this :IMAGE " Image: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLLogUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLLogUtil/jstatic_instance)))

    
(defn jm_logError_1 [this p_gl]
  (let [ l_gl (volatile! p_gl) l_error (volatile! nil) l_stringBuffer (volatile! nil) l_maxTextureSize (volatile! nil)]
        (vreset! l_error (JR/invoke @l_gl :jm_glGetError_0))
        (if (not (== @l_error (JR/sget 'GL10 "GL_NO_ERROR")))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'OpenGLStrings :jm_getInstance_0) :GL_ERROR_LABEL))
            (JR/invoke @l_stringBuffer :jm_appendint_1 @l_error)
            (if (== @l_error 1281)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :MAX_TEXTURE))
                (vreset! l_maxTextureSize (JR/anew "INT" 1 1))
                (JR/invoke @l_gl :jm_glGetIntegerv_3 (JR/sget 'GL10 "GL_MAX_TEXTURE_SIZE") @l_maxTextureSize 0)
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/aget* @l_maxTextureSize 0))))
            (if (== @l_error 1280)
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/scall 'OpenGLStrings :jm_getInstance_0) :SET)))
                (do
                (JR/scall 'ForcedLogUtil :jm_log_2 (JR/to-string-of @l_stringBuffer) this)))))))
(JR/signature 'OpenGLLogUtil :jm_logError_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_logError_1)

    
(defn jm_logError_2 [this p_gl p_image]
  (let [ l_gl (volatile! p_gl) l_image (volatile! p_image) l_error (volatile! nil) l_stringBuffer (volatile! nil) l_maxTextureSize (volatile! nil)]
        (vreset! l_error (JR/invoke @l_gl :jm_glGetError_0))
        (if (not (== @l_error (JR/sget 'GL10 "GL_NO_ERROR")))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'OpenGLStrings :jm_getInstance_0) :GL_ERROR_LABEL))
            (JR/invoke @l_stringBuffer :jm_appendint_1 @l_error)
            (if (== @l_error 1281)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :MAX_TEXTURE))
                (vreset! l_maxTextureSize (JR/anew "INT" 1 1))
                (JR/invoke @l_gl :jm_glGetIntegerv_3 (JR/sget 'GL10 "GL_MAX_TEXTURE_SIZE") @l_maxTextureSize 0)
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/aget* @l_maxTextureSize 0))))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IMAGE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_image))
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :LOG_ERROR))))))
(JR/signature 'OpenGLLogUtil :jm_logError_2 "Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/lcdui/Image;" 'jm_logError_2)



