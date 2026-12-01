;; Generated Code Do Not Modify
;; package org.allbinary.logic.control.crypt

(ns Encoder (:require-macros [JR]))

(JR/register 'Encoder nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Encoder)] (jinit_0 o) o))

    
(defn jm_encode_1 [p_value]
  (let [this nil l_value (volatile! p_value)]
        nil))

    
(defn jm_decode_1 [p_value]
  (let [this nil l_value (volatile! p_value)]
        nil))



