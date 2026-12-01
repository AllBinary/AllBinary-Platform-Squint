;; Generated Code Do Not Modify
;; package org.allbinary.image.opengles

(ns OpenGLStrings (:require-macros [JR]))

(JR/register 'OpenGLStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :GL_ERROR_LABEL nil)
  (JR/fdefault this :SET nil)
    (JR/fset this :GL_ERROR_LABEL "GLError: ")
    (JR/fset this :SET "set(GL10)")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLStrings/jstatic_instance)))



