;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary

(ns AndroidUtil (:require-macros [JR]))

(JR/register 'AndroidUtil nil '[])

(def jsv_NULL_ACTIVITY (atom nil))
(def jsv_version (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_ACTIVITY [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_ACTIVITY)
(defn jstatic_set_NULL_ACTIVITY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_ACTIVITY v))
(defn jstatic_version [] (JR/ensure-init jclinit-state jclinit) @jsv_version)
(defn jstatic_set_version [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_version v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_ACTIVITY (Activity/jnew_0))
    (reset! jsv_version (java.lang.Integer/parseInt (JR/fget (JR/sget 'Build "VERSION") :SDK)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidUtil)] (jinit_0 o) o))

    
(defn jm_isMemoryRestrictive_0 []
  (let [this nil](JR/method
        (if (< (AndroidUtil/jstatic_version) 30)
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_isAndroid_0 []
  (let [this nil]
        true))



