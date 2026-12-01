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
;; package org.allbinary.game.displayable.canvas

(ns GameEventHandlerUtil (:require-macros [JR]))

(JR/register 'GameEventHandlerUtil nil '[])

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
  (let [o (JR/alloc 'GameEventHandlerUtil)] (jinit_0 o) o))

    
(defn jm_removeAllListeners_0 []
  (let [this nil]
        (JR/invoke (JR/scall 'BasicMotionGesturesHandler :jm_getInstance_0) :jm_removeAllListeners_0)
        (JR/invoke (JR/scall 'GameKeyEventHandler :jm_getInstance_0) :jm_removeAllListeners_0)
        (JR/invoke (JR/scall 'GameInputMotionEventProcessorFactory :jm_getInstance_0) :jm_addListener_0)))



