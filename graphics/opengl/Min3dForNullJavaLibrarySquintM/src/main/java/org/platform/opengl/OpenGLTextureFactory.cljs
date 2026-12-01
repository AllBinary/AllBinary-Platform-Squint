;; Generated Code Do Not Modify
;; package org.platform.opengl

(ns OpenGLTextureFactory (:require-macros [JR]))

(JR/register 'OpenGLTextureFactory 'PlatformTextureBaseFactory '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLTextureFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :gluUtils nil)
    (JR/fset this :gluUtils (JR/scall 'OpenGLGLUUtils :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLTextureFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (PlatformTextureBaseFactory/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLTextureFactory)] (jinit_0 o) o))

    
(defn jm_load_6 [this p_gl p_target p_level p_image p_border p_flip]
  (let [ l_gl (volatile! p_gl) l_target (volatile! p_target) l_level (volatile! p_level) l_image (volatile! p_image) l_border (volatile! p_border) l_flip (volatile! p_flip)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLTextureFactory :jm_load_6 "Ljavax/microedition/khronos/opengles/GL10;IILjavax/microedition/lcdui/Image;IZ" 'jm_load_6)



