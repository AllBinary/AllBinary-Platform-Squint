;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

(ns RenderQualityStrings (:require-macros [JR]))

(JR/register 'RenderQualityStrings nil '[])

(def jsv_INSTANCE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_INSTANCE [] (JR/ensure-init jclinit-state jclinit) @jsv_INSTANCE)
(defn jstatic_set_INSTANCE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INSTANCE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_INSTANCE (RenderQualityStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :JOGL nil)
  (JR/fdefault this :DETAIL nil)
  (JR/fdefault this :CAMERA_BACK nil)
  (JR/fdefault this :CAR_GLOW nil)
  (JR/fdefault this :SAMPLER nil)
  (JR/fdefault this :LIGHT_POSITION nil)
  (JR/fdefault this :LIGHT_COLOR nil)
  (JR/fdefault this :CAMERA_POSITION nil)
  (JR/fdefault this :DIMENSION_SEPARATOR nil)
  (JR/fdefault this :BEGIN_METHOD nil)
  (JR/fdefault this :LINKED_PROGRAM nil)
  (JR/fdefault this :SHADER_LABEL nil)
  (JR/fdefault this :CREATE_METHOD nil)
  (JR/fdefault this :LINK_FAILURE nil)
  (JR/fdefault this :ES3_REQUIRED nil)
  (JR/fdefault this :LEGACY_CACHED nil)
  (JR/fdefault this :AUTOMATIC_METHOD nil)
    (JR/fset this :JOGL "JOGL")
    (JR/fset this :DETAIL "detail")
    (JR/fset this :CAMERA_BACK "cameraBack")
    (JR/fset this :CAR_GLOW "carGlow")
    (JR/fset this :SAMPLER "myTexture")
    (JR/fset this :LIGHT_POSITION "lightPos")
    (JR/fset this :LIGHT_COLOR "lightColor")
    (JR/fset this :CAMERA_POSITION "cameraPos")
    (JR/fset this :DIMENSION_SEPARATOR "x")
    (JR/fset this :BEGIN_METHOD "begin")
    (JR/fset this :LINKED_PROGRAM " linked=true program=")
    (JR/fset this :SHADER_LABEL " shader=")
    (JR/fset this :CREATE_METHOD "create")
    (JR/fset this :LINK_FAILURE "Failed to link ")
    (JR/fset this :ES3_REQUIRED "Expected an ES 3 context, got major version ")
    (JR/fset this :LEGACY_CACHED " quality=Legacy cached=true")
    (JR/fset this :AUTOMATIC_METHOD "automatic")
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RenderQualityStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RenderQualityStrings/jstatic_INSTANCE)))



