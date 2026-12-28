;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

;; No demo is active unless the game supplies one. 
(ns BaseRenderQualitySource (:require-macros [JR]))

(JR/register 'BaseRenderQualitySource nil '[RenderQualitySource])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BaseRenderQualitySource)] (jinit_0 o) o))

    
(defn jm_scene_0 [this]
  (let []
        (JR/sget 'FrameQuality "NONE")))

    
(defn jm_targetMs_0 [this]
  (let []
        33))



