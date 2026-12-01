;; Generated Code Do Not Modify
;; package org.allbinary.device

(ns OpenGLESGraphics (:require-macros [JR]))

(JR/register 'OpenGLESGraphics 'Graphics '[OpenGLSurfaceChangedInterface GraphicsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :gl nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :gl (JR/sget 'NullGL10 "NULL_GL10"))
  this)

    
(defn jinit_0 [this]
  (let []
    (Graphics/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLESGraphics)] (jinit_0 o) o))

    
(defn jm_updateGL_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        nil))
(JR/signature 'OpenGLESGraphics :jm_updateGL_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_updateGL_1)

    
(defn jm_set_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        nil))
(JR/signature 'OpenGLESGraphics :jm_set_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_set_1)

    
(defn jm_init_0 [this]
  (let []
        nil))

    
(defn jm_update_0 [this]
  (let []
        nil))

    
(defn jm_setOrthoginalMode_0 [this]
  (let []
        nil))

    
(defn jm_setCameraMode_0 [this]
  (let []
        nil))

    
(defn jm_getGl10_0 [this]
  (let []
        (JR/fget this :gl)))

    
(defn jm_setFontDebug_2 [this p_font p_fontDebug]
  (let [ l_font (volatile! p_font) l_fontDebug (volatile! p_fontDebug)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLESGraphics :jm_setFontDebug_2 "Ljavax/microedition/lcdui/Font;Lorg/allbinary/graphics/font/FontDebugBase;" 'jm_setFontDebug_2)



