;; Generated Code Do Not Modify
;; package org.platform.opengl

(ns OpenGLGLU (:require-macros [JR]))

(JR/register 'OpenGLGLU nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLGLU/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLGLU)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLGLU/jstatic_instance)))

    
(defn jm_gluLookAt_10 [this p_gl p_eyeX p_eyeY p_eyeZ p_centerX p_centerY p_centerZ p_upX p_upY p_upZ]
  (let [ l_gl (volatile! p_gl) l_eyeX (volatile! p_eyeX) l_eyeY (volatile! p_eyeY) l_eyeZ (volatile! p_eyeZ) l_centerX (volatile! p_centerX) l_centerY (volatile! p_centerY) l_centerZ (volatile! p_centerZ) l_upX (volatile! p_upX) l_upY (volatile! p_upY) l_upZ (volatile! p_upZ)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLGLU :jm_gluLookAt_10 "Ljavax/microedition/khronos/opengles/GL10;FFFFFFFFF" 'jm_gluLookAt_10)

    
(defn jm_gluProject_12 [this p_gl p_objX p_objY p_objZ p_model p_modelOffset p_project p_projectOffset p_view p_viewOffset p_win p_winOffset]
  (let [ l_gl (volatile! p_gl) l_objX (volatile! p_objX) l_objY (volatile! p_objY) l_objZ (volatile! p_objZ) l_model (volatile! p_model) l_modelOffset (volatile! p_modelOffset) l_project (volatile! p_project) l_projectOffset (volatile! p_projectOffset) l_view (volatile! p_view) l_viewOffset (volatile! p_viewOffset) l_win (volatile! p_win) l_winOffset (volatile! p_winOffset)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLGLU :jm_gluProject_12 "Ljavax/microedition/khronos/opengles/GL10;FFF[FI[FI[II[FI" 'jm_gluProject_12)

    
(defn jm_gluUnProject_12 [this p_gl p_winX p_winY p_winZ p_model p_modelOffset p_project p_projectOffset p_view p_viewOffset p_obj p_objOffset]
  (let [ l_gl (volatile! p_gl) l_winX (volatile! p_winX) l_winY (volatile! p_winY) l_winZ (volatile! p_winZ) l_model (volatile! p_model) l_modelOffset (volatile! p_modelOffset) l_project (volatile! p_project) l_projectOffset (volatile! p_projectOffset) l_view (volatile! p_view) l_viewOffset (volatile! p_viewOffset) l_obj (volatile! p_obj) l_objOffset (volatile! p_objOffset)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLGLU :jm_gluUnProject_12 "Ljavax/microedition/khronos/opengles/GL10;FFF[FI[FI[II[FI" 'jm_gluUnProject_12)

    
(defn jm_glFrustumf_7 [this p_gl p_lt p_rt p_btm p_top p_zNear p_zFar]
  (let [ l_gl (volatile! p_gl) l_lt (volatile! p_lt) l_rt (volatile! p_rt) l_btm (volatile! p_btm) l_top (volatile! p_top) l_zNear (volatile! p_zNear) l_zFar (volatile! p_zFar)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLGLU :jm_glFrustumf_7 "Ljavax/microedition/khronos/opengles/GL10;FFFFFF" 'jm_glFrustumf_7)



