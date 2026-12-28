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
;; package org.allbinary.input.media.image.capture

(ns ProcessingFrameIndexFactory (:require-macros [JR]))

(JR/register 'ProcessingFrameIndexFactory nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_currentFrame (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_currentFrame [] (JR/ensure-init jclinit-state jclinit) @jsv_currentFrame)
(defn jstatic_set_currentFrame [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_currentFrame v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    (reset! jsv_currentFrame 0)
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
  (let [o (JR/alloc 'ProcessingFrameIndexFactory)] (jinit_0 o) o))

    
(defn jm_next_0 []
  (let [this nil](JR/method
        (JR/locking (ProcessingFrameIndexFactory/jstatic_CLASS_LOCK_OBJECT)
            (JR/jreturn (JR/ginc (fn [] (ProcessingFrameIndexFactory/jstatic_currentFrame)) (fn [v] (ProcessingFrameIndexFactory/jstatic_set_currentFrame v)) 1 :long true))))))



