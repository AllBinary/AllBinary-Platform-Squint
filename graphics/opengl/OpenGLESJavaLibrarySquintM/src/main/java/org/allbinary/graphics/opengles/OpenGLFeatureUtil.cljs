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

(ns OpenGLFeatureUtil (:require-macros [JR]))

(JR/register 'OpenGLFeatureUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLFeatureUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :anyThreed false)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLFeatureUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_openGLConfiguration (volatile! nil) l_features (volatile! nil) l_openGLFeatureFactory (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_openGLConfiguration (JR/scall 'OpenGLConfiguration :jm_getInstance_0))
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
        (JR/fset this :anyThreed (and (JR/invoke @l_openGLConfiguration :jm_isOpenGL_0) (or (JR/invoke @l_features :jm_isFeature_1 (JR/fget @l_openGLFeatureFactory :OPENGL_2D_AND_3D)) (JR/invoke @l_features :jm_isFeature_1 (JR/fget @l_openGLFeatureFactory :OPENGL_3D))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLFeatureUtil)] (jinit_0 o) o))

    
(defn jm_isAnyThreed_0 [this]
  (let []
        (JR/fget this :anyThreed)))



