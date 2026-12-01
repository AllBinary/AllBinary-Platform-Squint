;;
;; AllBinary Open License Version 1
;; Copyright (c) 2009 AllBinary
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
;; package org.allbinary.android.input.motion

(ns BaseGameInputMotionEventProcessor (:require-macros [JR]))

(JR/register 'BaseGameInputMotionEventProcessor 'MotionEventProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :gameMotionGestureListener nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (MotionEventProcessor/jinit_0 this) (jinitfields this)
        (JR/fset this :gameMotionGestureListener (GameMotionGestureListener/jnew_1 (JR/scall 'MotionGestureReceiveInterfaceFactory :jm_getInstance_0)))
        (JR/invoke this :jm_addListener_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BaseGameInputMotionEventProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_motionEvent]
  (let [ l_motionEvent (volatile! p_motionEvent)]
        nil))
(JR/signature 'BaseGameInputMotionEventProcessor :jm_process_1 "Landroid/view/MotionEvent;" 'jm_process_1)

    
(defn jm_addListener_0 [this]
  (let [ l_motionGesturesHandler (volatile! nil)]
        (vreset! l_motionGesturesHandler (JR/scall 'BasicMotionGesturesHandler :jm_getInstance_0))
        (JR/invoke @l_motionGesturesHandler :jm_addListenerInterface_1 (JR/fget this :gameMotionGestureListener))))



