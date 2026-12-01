;; Generated Code Do Not Modify
;; package org.allbinary

(ns KotlinUtil (:require-macros [JR]))

(JR/register 'KotlinUtil nil '[])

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
  (let [o (JR/alloc 'KotlinUtil)] (jinit_0 o) o))

    
(defn jm_isKotlin_0 []
  (let [this nil]
        false))

    
(defn jm_getShortName_0 []
  (let [this nil]
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))



