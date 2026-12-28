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

(ns TestInputForMotionRectanglesResultsWorker (:require-macros [JR]))

(JR/register 'TestInputForMotionRectanglesResultsWorker nil '[MotionRectanglesResultsListener])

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
  (let [o (JR/alloc 'TestInputForMotionRectanglesResultsWorker)] (jinit_0 o) o))

    
(defn jm_getMotionRectanglesVector_0 [this]
  (let []
        (JR/fget this :motionRectanglesVector)))

    
(defn jm_onMotionRectanglesImageComparisonResultsEvent_1 [this p_motionRectanglesImageComparisonResultsEvent]
  (let [ l_motionRectanglesImageComparisonResultsEvent p_motionRectanglesImageComparisonResultsEvent]
        (JR/invoke (JR/invoke this :jm_getMotionRectanglesVector_0) :jm_add_1 (JR/invoke l_motionRectanglesImageComparisonResultsEvent :jm_getMotionRectangles_0))
        (JR/invoke this :jm_run_0)))
(JR/signature 'TestInputForMotionRectanglesResultsWorker :jm_onMotionRectanglesImageComparisonResultsEvent_1 "Lorg/allbinary/media/image/comparison/motion/MotionRectanglesResultsEvent;" 'jm_onMotionRectanglesImageComparisonResultsEvent_1)

    
(defn jm_onEvent_1 [this p_allBinaryEventObject]
  (let [ l_allBinaryEventObject p_allBinaryEventObject]
        (JR/invoke this :jm_onMotionRectanglesImageComparisonResultsEvent_1 l_allBinaryEventObject)))
(JR/signature 'TestInputForMotionRectanglesResultsWorker :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :running))))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :running l_running))))
(JR/signature 'TestInputForMotionRectanglesResultsWorker :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_run_0 [this]
  (let [ l_timeHelper (volatile! nil) l_motionRectangles (volatile! nil) l_motionRectangleVector (volatile! nil) l_rectangle (volatile! nil) l_robotHashtable (volatile! nil) l_inputTypeNameArray (volatile! nil) l_size (volatile! nil) l_inputTypeNameString (volatile! nil) l_inputRobotInterface (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke this :jm_setRunning_1 true)
            (vreset! l_timeHelper (TimeDelayHelper/jnew_1 1000))
            (JR/invoke @l_timeHelper :jm_setStartTimeTNT_0)
            (vreset! l_motionRectangles (JR/invoke (JR/invoke this :jm_getMotionRectanglesVector_0) :jm_get_1 0))
            (vreset! l_motionRectangleVector (JR/invoke @l_motionRectangles :jm_getVector_0))
            (if (> (JR/invoke @l_motionRectangleVector :jm_size_0) 0)
                (do
                (vreset! l_rectangle (JR/invoke @l_motionRectangleVector :jm_get_1 0))
                (vreset! l_robotHashtable (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_get_0))
                (vreset! l_inputTypeNameArray (JR/invoke (JR/invoke @l_robotHashtable :jm_keySet_0) :jm_toArray_0))
                (vreset! l_size (JR/alen @l_inputTypeNameArray))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_inputTypeNameString (JR/aget* @l_inputTypeNameArray @l_index))
                    (vreset! l_inputRobotInterface (JR/invoke @l_robotHashtable :jm_get_1 @l_inputTypeNameString))
                    (JR/invoke @l_inputRobotInterface :jm_mouseMoveToTarget_1 @l_rectangle)
                    (if (== (JR/invoke (JR/invoke @l_inputRobotInterface :jm_getName_0) :jm_compareTo_1 (JR/sget 'TempInputRobotNames "DX_NAME")) 0)
                        (do
                        (JR/invoke @l_inputRobotInterface :jm_mousePress_1 java.awt.event.InputEvent/BUTTON1_MASK)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_mouseRelease_1 java.awt.event.InputEvent/BUTTON1_MASK)
                        (JR/invoke @l_inputRobotInterface :jm_mousePress_1 java.awt.event.InputEvent/BUTTON2_MASK)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_mouseRelease_1 java.awt.event.InputEvent/BUTTON2_MASK)
                        (JR/invoke @l_inputRobotInterface :jm_mousePress_1 java.awt.event.InputEvent/BUTTON3_MASK)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_mouseRelease_1 java.awt.event.InputEvent/BUTTON3_MASK)
                        (JR/invoke @l_inputRobotInterface :jm_keyPress_1 java.awt.event.KeyEvent/VK_1)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_keyRelease_1 java.awt.event.KeyEvent/VK_1)
                        (JR/invoke @l_inputRobotInterface :jm_keyPress_1 java.awt.event.KeyEvent/VK_2)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_keyRelease_1 java.awt.event.KeyEvent/VK_2)
                        (JR/invoke @l_inputRobotInterface :jm_keyPress_1 java.awt.event.KeyEvent/VK_3)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_keyRelease_1 java.awt.event.KeyEvent/VK_3)
                        (JR/invoke @l_inputRobotInterface :jm_keyPress_1 java.awt.event.KeyEvent/VK_4)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_keyRelease_1 java.awt.event.KeyEvent/VK_4)
                        (JR/invoke @l_inputRobotInterface :jm_keyPress_1 java.awt.event.KeyEvent/VK_F1)
                        (java.lang.Thread/sleep 300)
                        (JR/invoke @l_inputRobotInterface :jm_keyRelease_1 java.awt.event.KeyEvent/VK_F1)))))))
            (JR/finc this :index 1 :long false)
            (JR/invoke (JR/invoke this :jm_getMotionRectanglesVector_0) :jm_remove_1 @l_motionRectangles)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :ELAPSED)) (JR/s (JR/invoke @l_timeHelper :jm_getElapsedTNT_0))) this (JR/fget (JR/fget this :commonStrings) :RUN))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget (JR/fget this :commonStrings) :RUN)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :RUN) @l_e)) :else (throw jt)))))))



