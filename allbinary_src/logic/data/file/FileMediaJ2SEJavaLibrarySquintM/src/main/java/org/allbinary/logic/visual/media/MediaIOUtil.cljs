;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.media

(ns MediaIOUtil (:require-macros [JR]))

(JR/register 'MediaIOUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (MediaIOUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'MediaIOUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (MediaIOUtil/jstatic_instance)))

    
(defn jm_getReaderFormatNames_0 [this]
  (let []
        (javax.imageio.ImageIO/getReaderFormatNames)))

    
(defn jm_getWriterFormatNames_0 [this]
  (let []
        (javax.imageio.ImageIO/getWriterFormatNames)))



