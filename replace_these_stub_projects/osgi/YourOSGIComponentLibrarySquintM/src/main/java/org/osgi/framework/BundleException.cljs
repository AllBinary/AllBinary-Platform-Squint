;; Generated Code Do Not Modify
;; package org.osgi.framework

(ns BundleException (:require-macros [JR]))

(JR/register 'BundleException 'java.lang.Exception '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'java.lang.Exception [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BundleException)] (jinit_0 o) o))



