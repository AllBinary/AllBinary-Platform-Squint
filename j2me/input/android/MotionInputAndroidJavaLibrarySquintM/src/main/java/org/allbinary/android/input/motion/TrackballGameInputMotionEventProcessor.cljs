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

(ns TrackballGameInputMotionEventProcessor (:require-macros [JR]))

(JR/register 'TrackballGameInputMotionEventProcessor 'MotionEventProcessor '[])

(def jsv_PROCESSOR (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_PROCESSOR [] (JR/ensure-init jclinit-state jclinit) @jsv_PROCESSOR)
(defn jstatic_set_PROCESSOR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROCESSOR v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_PROCESSOR (TrackballGameInputMotionEventProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :listener nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :listener (SingleKeyPressGameKeyFromMotionGestureEventListener/jnew_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TrackballGameInputMotionEventProcessor/jstatic_PROCESSOR)))

    
(defn jinit_0 [this]
  (let []
    (MotionEventProcessor/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TrackballGameInputMotionEventProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_motionEvent]
  (let [ l_motionEvent (volatile! p_motionEvent) l_x (volatile! nil) l_y (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_x (JR/invoke @l_motionEvent :jm_getX_0))
            (vreset! l_y (JR/invoke @l_motionEvent :jm_getY_0))
            (if (< @l_x 0.0)
                (do
                (JR/invoke (JR/fget this :listener) :jm_onCompleteMotionGestureInputEvent_1 (JR/scall 'LeftTrackballInputToGameKeyEventAction :jm_getInstance_0)))
                (if (> @l_x 0.0)
                (do
                (JR/invoke (JR/fget this :listener) :jm_onCompleteMotionGestureInputEvent_1 (JR/scall 'RightTrackballInputToGameKeyEventAction :jm_getInstance_0)))))
            (if (< @l_y 0.0)
                (do
                (JR/invoke (JR/fget this :listener) :jm_onCompleteMotionGestureInputEvent_1 (JR/scall 'UpTrackballInputToGameKeyEventAction :jm_getInstance_0)))
                (if (> @l_y 0.0)
                (do
                (JR/invoke (JR/fget this :listener) :jm_onCompleteMotionGestureInputEvent_1 (JR/scall 'DownTrackballInputToGameKeyEventAction :jm_getInstance_0))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'TrackballGameInputMotionEventProcessor :jm_process_1 "Landroid/view/MotionEvent;" 'jm_process_1)



