;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.animation

(ns IndexedAnimationBehavior (:require-macros [JR]))

(JR/register 'IndexedAnimationBehavior 'AnimationBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :frameDelayTime 0)
  (JR/fdefault this :loopTotal 0)
  (JR/fdefault this :elapsedTime 0)
  (JR/fdefault this :loopIndex 0)
  this)

    
(defn jinit_2 [this p_loopTotal p_frameDelayTime]
  (let [ l_loopTotal (volatile! p_loopTotal) l_frameDelayTime (volatile! p_frameDelayTime)]
    (AnimationBehavior/jinit_0 this) (jinitfields this)
        (JR/fset this :loopTotal @l_loopTotal)
        (JR/fset this :frameDelayTime @l_frameDelayTime))
  this)

(defn jnew_2 [p_loopTotal p_frameDelayTime ]
  (let [o (JR/alloc 'IndexedAnimationBehavior)] (jinit_2 o p_loopTotal p_frameDelayTime) o))

    
(defn jm_reset_0 [this]
  (let []
        (JR/fset this :loopIndex 0)))



