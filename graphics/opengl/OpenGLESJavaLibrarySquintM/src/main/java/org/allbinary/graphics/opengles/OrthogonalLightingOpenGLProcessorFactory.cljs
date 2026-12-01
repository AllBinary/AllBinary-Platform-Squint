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
;; package org.allbinary.graphics.opengles

(ns OrthogonalLightingOpenGLProcessorFactory (:require-macros [JR]))

(JR/register 'OrthogonalLightingOpenGLProcessorFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OrthogonalLightingOpenGLProcessorFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :sceneLightingOrthogonalModeOpenGLProcessor nil)
  (JR/fdefault this :sceneLightsOrthogonalModeOpenGLProcessor nil)
    (JR/fset this :sceneLightingOrthogonalModeOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
    (JR/fset this :sceneLightsOrthogonalModeOpenGLProcessor (JR/scall 'NullOpenGLProcessorFactory :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OrthogonalLightingOpenGLProcessorFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OrthogonalLightingOpenGLProcessorFactory/jstatic_instance)))



