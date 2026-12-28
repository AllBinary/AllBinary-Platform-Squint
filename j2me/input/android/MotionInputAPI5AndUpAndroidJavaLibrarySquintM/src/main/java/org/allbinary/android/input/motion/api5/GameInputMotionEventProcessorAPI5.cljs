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
;; package org.allbinary.android.input.motion.api5

(ns GameInputMotionEventProcessorAPI5 (:require-macros [JR]))

(JR/register 'GameInputMotionEventProcessorAPI5 'BaseGameInputMotionEventProcessor '[])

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
  (JR/fdefault this :displayInfo nil)
  (JR/fdefault this :motionRecognizerArray nil)
  (JR/fdefault this :TOTAL_MINUS_ONE 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (GameInputMotionEventProcessorAPI5/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (GameInputMotionEventProcessorAPI5/jstatic_set_instance (GameInputMotionEventProcessorAPI5/jnew_0))))
        (GameInputMotionEventProcessorAPI5/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_size (volatile! nil) l_index (volatile! nil)]
    (BaseGameInputMotionEventProcessor/jinit_0 this) (jinitfields this)
        (vreset! l_size (JR/fget (JR/scall 'GameInputMotionInfoAPI5 :jm_getInstance_0) :MAX_POINTERS))
        (JR/fset this :motionRecognizerArray (JR/anew "Object" 1 @l_size))
        (JR/fset this :TOTAL_MINUS_ONE @l_size)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :motionRecognizerArray) @l_index (AllMotionRecognizer/jnew_0)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GameInputMotionEventProcessorAPI5)] (jinit_0 o) o))

    
(defn jm_isValid_1 [this p_pointerId]
  (let [ l_pointerId p_pointerId l_message (volatile! nil)]
        (if (> l_pointerId (JR/fget this :TOTAL_MINUS_ONE))
            (do
            (vreset! l_message "Log that the pointer Ids are not what would be expected or Android has more than what I set my stuff to support pointerId: ")
            (JR/scall 'ForcedLogUtil :jm_log_2 (str (JR/s @l_message) (JR/s l_pointerId)) this)
            false)
            (do
            true))))
(JR/signature 'GameInputMotionEventProcessorAPI5 :jm_isValid_1 "I" 'jm_isValid_1)

    
(defn jm_process_1 [this p_motionEvent]
  (let [ l_motionEvent p_motionEvent l_action (volatile! nil) l_total (volatile! nil) l_message (volatile! nil) l_totalMinusOne (volatile! nil) l_pointerId (volatile! nil) l_scalableListener (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_pointerIndex (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_action (JR/invoke l_motionEvent :jm_getAction_0))
            (vreset! l_total (JR/alen (JR/fget this :motionRecognizerArray)))
            (if (> @l_total (JR/invoke l_motionEvent :jm_getPointerCount_0))
                (do
                (vreset! l_total (JR/invoke l_motionEvent :jm_getPointerCount_0)))
                (do
                (vreset! l_message "Log that Android has more pointers than I have expected so increase it motionEvent.getPointerCount(): ")
                (JR/scall 'ForcedLogUtil :jm_log_2 (str (JR/s @l_message) (JR/s (JR/invoke l_motionEvent :jm_getPointerCount_0))) this)))
            (vreset! l_totalMinusOne (int (JR/unchecked-subtract @l_total 1)))
            (if (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_DOWN"))
                (do
                (do (vreset! l_pointerIndex @l_totalMinusOne)
                    (JR/jfor false false (>= @l_pointerIndex 0) (do (JR/vinc l_pointerIndex -1 :int false))
                    (vreset! l_pointerId (JR/invoke l_motionEvent :jm_getPointerId_1 @l_pointerIndex))
                    (if (GameInputMotionEventProcessorAPI5/jm_isValid_1 this @l_pointerId)
                        (do
                        (vreset! l_scalableListener (JR/invoke (JR/fget this :displayInfo) :jm_getScalableListener_0))
                        (vreset! l_x (JR/i32 (/ (double (- (JR/invoke l_motionEvent :jm_getX_1 @l_pointerIndex) (JR/invoke (JR/fget this :displayInfo) :jm_getLeft_0))) (JR/invoke @l_scalableListener :jm_getRatio_1 (JR/invoke (JR/fget this :displayInfo) :jm_getRatio_0)))))
                        (vreset! l_y (JR/i32 (/ (double (- (JR/invoke l_motionEvent :jm_getY_1 @l_pointerIndex) (JR/invoke (JR/fget this :displayInfo) :jm_getTop_0))) (JR/invoke @l_scalableListener :jm_getRatio_1 (JR/invoke (JR/fget this :displayInfo) :jm_getRatio_0)))))
                        (JR/invoke (JR/aget* (JR/fget this :motionRecognizerArray) @l_pointerId) :jm_processStartMotionEvent_4 @l_x @l_y (JR/invoke l_motionEvent :jm_getDeviceId_0) 0))))))
                (if (or (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_UP")) (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_CANCEL")))
                (do
                (do (vreset! l_pointerIndex @l_totalMinusOne)
                    (JR/jfor false false (>= @l_pointerIndex 0) (do (JR/vinc l_pointerIndex -1 :int false))
                    (vreset! l_pointerId (JR/invoke l_motionEvent :jm_getPointerId_1 @l_pointerIndex))
                    (if (GameInputMotionEventProcessorAPI5/jm_isValid_1 this @l_pointerId)
                        (do
                        (vreset! l_scalableListener (JR/invoke (JR/fget this :displayInfo) :jm_getScalableListener_0))
                        (vreset! l_x (JR/i32 (/ (double (- (JR/invoke l_motionEvent :jm_getX_1 @l_pointerIndex) (JR/invoke (JR/fget this :displayInfo) :jm_getLeft_0))) (JR/invoke @l_scalableListener :jm_getRatio_1 (JR/invoke (JR/fget this :displayInfo) :jm_getRatio_0)))))
                        (vreset! l_y (JR/i32 (/ (double (- (JR/invoke l_motionEvent :jm_getY_1 @l_pointerIndex) (JR/invoke (JR/fget this :displayInfo) :jm_getTop_0))) (JR/invoke @l_scalableListener :jm_getRatio_1 (JR/invoke (JR/fget this :displayInfo) :jm_getRatio_0)))))
                        (JR/invoke (JR/aget* (JR/fget this :motionRecognizerArray) @l_pointerId) :jm_processEndMotionEvent_4 @l_x @l_y (JR/invoke l_motionEvent :jm_getDeviceId_0) 0))))))
                (if (JR/eq @l_action (JR/sget 'MotionEvent "ACTION_MOVE"))
                (do
                (do (vreset! l_pointerIndex @l_totalMinusOne)
                    (JR/jfor false false (>= @l_pointerIndex 0) (do (JR/vinc l_pointerIndex -1 :int false))
                    (vreset! l_pointerId (JR/invoke l_motionEvent :jm_getPointerId_1 @l_pointerIndex))
                    (if (GameInputMotionEventProcessorAPI5/jm_isValid_1 this @l_pointerId)
                        (do
                        (vreset! l_scalableListener (JR/invoke (JR/fget this :displayInfo) :jm_getScalableListener_0))
                        (vreset! l_x (JR/i32 (/ (double (- (JR/invoke l_motionEvent :jm_getX_1 @l_pointerIndex) (JR/invoke (JR/fget this :displayInfo) :jm_getLeft_0))) (JR/invoke @l_scalableListener :jm_getRatio_1 (JR/invoke (JR/fget this :displayInfo) :jm_getRatio_0)))))
                        (vreset! l_y (JR/i32 (/ (double (- (JR/invoke l_motionEvent :jm_getY_1 @l_pointerIndex) (JR/invoke (JR/fget this :displayInfo) :jm_getTop_0))) (JR/invoke @l_scalableListener :jm_getRatio_1 (JR/invoke (JR/fget this :displayInfo) :jm_getRatio_0)))))
                        (JR/invoke (JR/aget* (JR/fget this :motionRecognizerArray) @l_pointerId) :jm_processDraggedMotionEvent_4 @l_x @l_y (JR/invoke l_motionEvent :jm_getDeviceId_0) 0))))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'GameInputMotionEventProcessorAPI5 :jm_process_1 "Landroid/view/MotionEvent;" 'jm_process_1)



