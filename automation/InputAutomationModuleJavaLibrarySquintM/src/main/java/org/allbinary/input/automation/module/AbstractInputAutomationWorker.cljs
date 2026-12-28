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
;; package org.allbinary.input.automation.module

(ns AbstractInputAutomationWorker (:require-macros [JR]))

(JR/register 'AbstractInputAutomationWorker nil '[RunnableInterface])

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
  (JR/fdefault this :index 0)
  (JR/fdefault this :running false)
  (JR/fdefault this :inputAutomationActionInterface nil)
  (JR/fdefault this :captureWorkerInterface nil)
  (JR/fdefault this :imageComparisonWorker nil)
  (JR/fdefault this :motionRectanglesWorker nil)
  (JR/fdefault this :captureThread nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_inputAutomationActionInterface]
  (let [ l_inputAutomationActionInterface p_inputAutomationActionInterface]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_inputAutomationActionInterface ]
  (let [o (JR/alloc 'AbstractInputAutomationWorker)] (jinit_1 o p_inputAutomationActionInterface) o))

    
(defn jm_setThread_1 [this p_thread]
  (let [ l_thread p_thread]
        nil))
(JR/signature 'AbstractInputAutomationWorker :jm_setThread_1 "Ljava/lang/Thread;" 'jm_setThread_1)

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :running))))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :running l_running))))
(JR/signature 'AbstractInputAutomationWorker :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_isAnyDataWorkerRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (and (some? (JR/fget this :captureThread)) (or (or (or (JR/invoke (JR/fget this :captureThread) :jm_isAlive_0) (JR/invoke (JR/invoke this :jm_getCaptureWorker_0) :jm_isRunning_0)) (JR/invoke (JR/invoke this :jm_getMotionRectanglesWorker_0) :jm_isRunning_0)) (JR/invoke (JR/invoke this :jm_getImageComparisonWorker_0) :jm_isRunning_0)))
                (do
                (JR/jreturn true)))
            (JR/jreturn false)))))

    
(defn jm_startDataWorkers_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/invoke this :jm_isAnyDataWorkerRunning_0))
                (do
                (JR/fset this :captureThread (JR/jvm-new java.lang.Thread (JR/invoke this :jm_getCaptureWorker_0)))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Starting CaptureWorkers - Need more images - Thread State: ") (JR/s (JR/to-string-of (JR/invoke (JR/fget this :captureThread) :jm_getState_0)))) this "startCaptureWorkers")
                (JR/invoke (JR/fget this :captureThread) :jm_start_0))))))

    
(defn jm_waitForDataWorkers_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/jwhile false false (JR/invoke this :jm_isAnyDataWorkerRunning_0)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Waiting" this (JR/fget (JR/fget this :commonStrings) :RUN))
                (java.lang.Thread/sleep 250)))))

    
(defn jm_stopDataWorkers_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getCaptureWorker_0) :jm_setRunning_1 false)))

    
(defn jm_process_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_run_0 [this]
  (let [ l_timeHelper (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke this :jm_setRunning_1 true)
            (vreset! l_timeHelper (TimeDelayHelper/jnew_1 1000))
            (JR/jwhile false false (JR/invoke this :jm_isRunning_0)
                (JR/invoke @l_timeHelper :jm_setStartTimeTNT_0)
                (JR/invoke this :jm_process_0)
                (JR/finc this :index 1 :long false)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :ELAPSED)) (JR/s (JR/invoke @l_timeHelper :jm_getElapsedTNT_0)))) (JR/s " Index: "))) (JR/s (JR/fget this :index))) this (JR/fget (JR/fget this :commonStrings) :RUN)))
            (JR/invoke this :jm_stopDataWorkers_0)
            (JR/invoke this :jm_waitForDataWorkers_0)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget (JR/fget this :commonStrings) :RUN)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :RUN) @l_e)) :else (throw jt)))))))

    
(defn jm_getInputAutomationActionInterface_0 [this]
  (let []
        (JR/fget this :inputAutomationActionInterface)))

    
(defn jm_setInputAutomationActionInterface_1 [this p_inputAutomationActionInterface]
  (let [ l_inputAutomationActionInterface p_inputAutomationActionInterface]
        (JR/fset this :inputAutomationActionInterface l_inputAutomationActionInterface)))
(JR/signature 'AbstractInputAutomationWorker :jm_setInputAutomationActionInterface_1 "Lorg/allbinary/input/automation/module/InputAutomationActionInterface;" 'jm_setInputAutomationActionInterface_1)

    
(defn jm_getCaptureWorker_0 [this]
  (let []
        (JR/fget this :captureWorkerInterface)))

    
(defn jm_setCaptureWorker_1 [this p_captureWorkerInterface]
  (let [ l_captureWorkerInterface p_captureWorkerInterface]
        (JR/fset this :captureWorkerInterface l_captureWorkerInterface)))
(JR/signature 'AbstractInputAutomationWorker :jm_setCaptureWorker_1 "Lorg/allbinary/input/media/image/capture/CaptureWorkerInterface;" 'jm_setCaptureWorker_1)

    
(defn jm_getImageComparisonWorker_0 [this]
  (let []
        (JR/fget this :imageComparisonWorker)))

    
(defn jm_setImageComparisonWorker_1 [this p_imageComparisonWorker]
  (let [ l_imageComparisonWorker p_imageComparisonWorker]
        (JR/fset this :imageComparisonWorker l_imageComparisonWorker)))
(JR/signature 'AbstractInputAutomationWorker :jm_setImageComparisonWorker_1 "Lorg/allbinary/media/image/comparison/ImageComparisonWorker;" 'jm_setImageComparisonWorker_1)

    
(defn jm_getMotionRectanglesWorker_0 [this]
  (let []
        (JR/fget this :motionRectanglesWorker)))

    
(defn jm_setMotionRectanglesWorker_1 [this p_motionRectanglesWorker]
  (let [ l_motionRectanglesWorker p_motionRectanglesWorker]
        (JR/fset this :motionRectanglesWorker l_motionRectanglesWorker)))
(JR/signature 'AbstractInputAutomationWorker :jm_setMotionRectanglesWorker_1 "Lorg/allbinary/media/image/comparison/motion/MotionRectanglesWorker;" 'jm_setMotionRectanglesWorker_1)



