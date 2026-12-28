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
;; package org.allbinary.media.image.comparison.motion

(ns SaveMotionRectanglesResultsWorker (:require-macros [JR]))

(JR/register 'SaveMotionRectanglesResultsWorker nil '[MotionRectanglesResultsListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :running false)
  (JR/fdefault this :motionRectanglesVector nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :motionRectanglesVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SaveMotionRectanglesResultsWorker)] (jinit_0 o) o))

    
(defn jm_getMotionRectanglesVector_0 [this]
  (let []
        (JR/fget this :motionRectanglesVector)))

    
(defn jm_onMotionRectanglesImageComparisonResultsEvent_1 [this p_motionRectanglesResultsEvent]
  (let [ l_motionRectanglesResultsEvent p_motionRectanglesResultsEvent]
        (JR/invoke (JR/invoke this :jm_getMotionRectanglesVector_0) :jm_add_1 l_motionRectanglesResultsEvent)
        (JR/invoke this :jm_run_0)))
(JR/signature 'SaveMotionRectanglesResultsWorker :jm_onMotionRectanglesImageComparisonResultsEvent_1 "Lorg/allbinary/media/image/comparison/motion/MotionRectanglesResultsEvent;" 'jm_onMotionRectanglesImageComparisonResultsEvent_1)

    
(defn jm_onEvent_1 [this p_allBinaryEventObject]
  (let [ l_allBinaryEventObject p_allBinaryEventObject]
        (JR/invoke this :jm_onMotionRectanglesImageComparisonResultsEvent_1 l_allBinaryEventObject)))
(JR/signature 'SaveMotionRectanglesResultsWorker :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :running))))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :running l_running))))
(JR/signature 'SaveMotionRectanglesResultsWorker :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_run_0 [this]
  (let [ l_timeHelper (volatile! nil) l_motionRectanglesResultsEvent (volatile! nil) l_motionRectangles (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke this :jm_setRunning_1 true)
            (vreset! l_timeHelper (TimeDelayHelper/jnew_1 1000))
            (JR/invoke @l_timeHelper :jm_setStartTimeTNT_0)
            (vreset! l_motionRectanglesResultsEvent (JR/invoke (JR/invoke this :jm_getMotionRectanglesVector_0) :jm_get_1 0))
            (vreset! l_motionRectangles (JR/invoke @l_motionRectanglesResultsEvent :jm_getMotionRectangles_0))
            (JR/invoke (MotionRectanglesImageInputOutput/jnew_0) :jm_save_2 @l_motionRectangles (JR/invoke @l_motionRectanglesResultsEvent :jm_getFrame_0))
            (JR/invoke (JR/invoke this :jm_getMotionRectanglesVector_0) :jm_remove_1 @l_motionRectangles)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :ELAPSED)) (JR/s (JR/invoke @l_timeHelper :jm_getElapsedTNT_0))) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget (JR/fget this :commonStrings) :RUN)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :RUN) @l_e)) :else (throw jt)))))))



