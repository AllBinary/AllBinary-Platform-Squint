;; Generated Code Do Not Modify
;; package org.allbinary.game.input

(ns AndroidAPI1KeyFactory (:require-macros [JR]))

(JR/register 'AndroidAPI1KeyFactory 'AndroidKeyFactory '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (AndroidAPI1KeyFactory/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (AndroidAPI1KeyFactory/jstatic_set_instance (AndroidAPI1KeyFactory/jnew_0))))
        (AndroidAPI1KeyFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (AndroidKeyFactory/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidAPI1KeyFactory)] (jinit_0 o) o))



