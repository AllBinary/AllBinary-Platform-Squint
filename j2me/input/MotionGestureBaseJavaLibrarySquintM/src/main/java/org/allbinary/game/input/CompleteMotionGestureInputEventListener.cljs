;; Generated Code Do Not Modify
;; package org.allbinary.game.input

(ns CompleteMotionGestureInputEventListener (:require-macros [JR]))

(JR/register 'CompleteMotionGestureInputEventListener nil '[CompleteMotionGestureInputEventListenerInterface])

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
  (let [o (JR/alloc 'CompleteMotionGestureInputEventListener)] (jinit_0 o) o))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        nil))
(JR/signature 'CompleteMotionGestureInputEventListener :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onCompleteMotionGestureInputEvent_1 [this p_completeMotionGestureInputEvent]
  (let [ l_completeMotionGestureInputEvent (volatile! p_completeMotionGestureInputEvent)]
        nil))
(JR/signature 'CompleteMotionGestureInputEventListener :jm_onCompleteMotionGestureInputEvent_1 "Lorg/allbinary/game/input/CompleteMotionGestureInputEvent;" 'jm_onCompleteMotionGestureInputEvent_1)



