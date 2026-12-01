;; Generated Code Do Not Modify
;; package org.allbinary

(ns AndroidResources (:require-macros [JR]))

(JR/register 'AndroidResources nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AndroidResources/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :drawable nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :layout nil)
  (JR/fdefault this :raw nil)
  (JR/fdefault this :string nil)
    (JR/fset this :drawable (R_drawable/jnew_0))
    (JR/fset this :id (R_id/jnew_0))
    (JR/fset this :layout (R_layout/jnew_0))
    (JR/fset this :raw (R_raw/jnew_0))
    (JR/fset this :string (R_string/jnew_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidResources)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AndroidResources/jstatic_instance)))



