;; Generated Code Do Not Modify
;; package org.osgi.framework

(ns Constants (:require-macros [JR]))

(JR/register 'Constants nil '[])

(def jsv_BUNDLE_SYMBOLICNAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_BUNDLE_SYMBOLICNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_BUNDLE_SYMBOLICNAME)
(defn jstatic_set_BUNDLE_SYMBOLICNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BUNDLE_SYMBOLICNAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_BUNDLE_SYMBOLICNAME (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    nil))

(defn jclinit [] (jclinit_p1) nil)



