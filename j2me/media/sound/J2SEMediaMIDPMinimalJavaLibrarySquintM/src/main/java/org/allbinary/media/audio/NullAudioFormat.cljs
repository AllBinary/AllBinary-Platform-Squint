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
;; package org.allbinary.media.audio

(ns NullAudioFormat (:require-macros [JR]))

(JR/register 'NullAudioFormat nil '[])

(def jsv_NULL_AUDIO_FORMAT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_AUDIO_FORMAT [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_AUDIO_FORMAT)
(defn jstatic_set_NULL_AUDIO_FORMAT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_AUDIO_FORMAT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_AUDIO_FORMAT (JR/jvm-new javax.sound.sampled.AudioFormat javax.sound.sampled.AudioFormat$Encoding/PCM_UNSIGNED 0.0 0 0 0 0.0 false))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullAudioFormat)] (jinit_0 o) o))



