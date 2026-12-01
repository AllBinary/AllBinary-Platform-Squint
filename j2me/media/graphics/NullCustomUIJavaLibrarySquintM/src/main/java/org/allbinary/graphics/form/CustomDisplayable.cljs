;; Generated Code Do Not Modify
;; package org.allbinary.graphics.form

(ns CustomDisplayable (:require-macros [JR]))

(JR/register 'CustomDisplayable nil '[])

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
  (let [o (JR/alloc 'CustomDisplayable)] (jinit_0 o) o))

    
(defn jm_setTitle_1 [this p_title]
  (let [ l_title (volatile! p_title)]
        nil))
(JR/signature 'CustomDisplayable :jm_setTitle_1 "Ljava/lang/String;" 'jm_setTitle_1)



