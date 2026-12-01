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
;; package org.allbinary.animation.transition.shake

(ns ShakeAnimationListener (:require-macros [JR]))

(JR/register 'ShakeAnimationListener nil '[])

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
  (let [o (JR/alloc 'ShakeAnimationListener)] (jinit_0 o) o))

    
(defn jm_onSmallShakeEvent_0 [this]
  (let []
        nil))

    
(defn jm_onMediumShakeEvent_0 [this]
  (let []
        nil))

    
(defn jm_onLargeShakeEvent_0 [this]
  (let []
        nil))

    
(defn jm_onShakeEvent_1 [this p_shakeEvent]
  (let [ l_shakeEvent (volatile! p_shakeEvent)]
        nil))
(JR/signature 'ShakeAnimationListener :jm_onShakeEvent_1 "Lorg/allbinary/animation/transition/shake/ShakeEvent;" 'jm_onShakeEvent_1)

    
(defn jm_getType_0 [this]
  (let []
        0))



