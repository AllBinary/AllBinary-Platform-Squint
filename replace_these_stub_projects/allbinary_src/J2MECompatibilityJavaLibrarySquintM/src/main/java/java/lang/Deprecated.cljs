;; Generated Code Do Not Modify
;; package java.lang

;;J2SE to J2ME compatibility
(ns Deprecated (:require-macros [JR]))

(JR/register 'Deprecated nil '[])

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
  (let [o (JR/alloc 'Deprecated)] (jinit_0 o) o))



