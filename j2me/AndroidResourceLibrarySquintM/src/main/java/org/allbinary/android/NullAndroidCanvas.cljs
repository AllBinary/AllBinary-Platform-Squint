;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.android

(ns NullAndroidCanvas (:require-macros [JR]))

(JR/register 'NullAndroidCanvas nil '[])

(def jsv_NULL_CANVAS (atom nil))
(def jsv_NULL_MEDIA_PLAYER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_CANVAS [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_CANVAS)
(defn jstatic_set_NULL_CANVAS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_CANVAS v))
(defn jstatic_NULL_MEDIA_PLAYER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_MEDIA_PLAYER)
(defn jstatic_set_NULL_MEDIA_PLAYER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_MEDIA_PLAYER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_CANVAS (Canvas/jnew_0))
    (reset! jsv_NULL_MEDIA_PLAYER (MediaPlayer/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullAndroidCanvas)] (jinit_0 o) o))



