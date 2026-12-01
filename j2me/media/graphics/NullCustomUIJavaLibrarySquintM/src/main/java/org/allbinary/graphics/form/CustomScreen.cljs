;; Generated Code Do Not Modify
;; package org.allbinary.graphics.form

(ns CustomScreen (:require-macros [JR]))

(JR/register 'CustomScreen 'CustomDisplayable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (CustomDisplayable/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CustomScreen)] (jinit_0 o) o))



