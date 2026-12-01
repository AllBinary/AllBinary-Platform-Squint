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
;; package org.allbinary.android.input.motion.api1

(ns GameInputMotionEventProcessorAPI1 (:require-macros [JR]))

(JR/register 'GameInputMotionEventProcessorAPI1 'BaseGameInputMotionEventProcessor '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :motionRecognizer nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :motionRecognizer (AllMotionRecognizer/jnew_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (GameInputMotionEventProcessorAPI1/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (GameInputMotionEventProcessorAPI1/jstatic_set_instance (GameInputMotionEventProcessorAPI1/jnew_0))))
        (GameInputMotionEventProcessorAPI1/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (BaseGameInputMotionEventProcessor/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GameInputMotionEventProcessorAPI1)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_motionEvent]
  (let [ l_motionEvent (volatile! p_motionEvent) l_x (volatile! nil) l_y (volatile! nil) l_action (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_x (JR/i32 (JR/invoke @l_motionEvent :jm_getX_0)))
            (vreset! l_y (JR/i32 (JR/invoke @l_motionEvent :jm_getY_0)))
            (vreset! l_action (JR/invoke @l_motionEvent :jm_getAction_0))
            (if (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_DOWN"))
                (do
                (JR/invoke (JR/fget this :motionRecognizer) :jm_processStartMotionEvent_4 @l_x @l_y (JR/invoke @l_motionEvent :jm_getDeviceId_0) 0))
                (if (or (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_UP")) (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_CANCEL")))
                (do
                (JR/invoke (JR/fget this :motionRecognizer) :jm_processEndMotionEvent_4 @l_x @l_y (JR/invoke @l_motionEvent :jm_getDeviceId_0) 0))
                (if (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_MOVE"))
                (do
                (JR/invoke (JR/fget this :motionRecognizer) :jm_processDraggedMotionEvent_4 @l_x @l_y (JR/invoke @l_motionEvent :jm_getDeviceId_0) 0))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'GameInputMotionEventProcessorAPI1 :jm_process_1 "Landroid/view/MotionEvent;" 'jm_process_1)



