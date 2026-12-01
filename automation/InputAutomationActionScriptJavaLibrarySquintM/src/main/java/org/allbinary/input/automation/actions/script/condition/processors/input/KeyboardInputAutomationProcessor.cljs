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
;; package org.allbinary.input.automation.actions.script.condition.processors.input

(ns KeyboardInputAutomationProcessor (:require-macros [JR]))

(JR/register 'KeyboardInputAutomationProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'KeyboardInputAutomationProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [p_keyActionScriptInputInterface]
  (let [this nil l_keyActionScriptInputInterface (volatile! p_keyActionScriptInputInterface) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_inputRobotInterface (volatile! nil) l_integer (volatile! nil) l_timeHelper (volatile! nil) l_toLong (volatile! nil) l_index (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s (JR/to-string-of @l_keyActionScriptInputInterface))) "KeyInputAutomationProcessor" (JR/fget @l_commonStrings :PROCESS))
        (vreset! l_inputRobotInterface (JR/invoke @l_keyActionScriptInputInterface :jm_getInputRobotInterface_0))
        (vreset! l_integer (JR/invoke @l_keyActionScriptInputInterface :jm_getKeyArray_0))
        (if (== (JR/invoke @l_keyActionScriptInputInterface :jm_getDelayBetweenKeys_0) 0)
            (do
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen (JR/invoke @l_keyActionScriptInputInterface :jm_getKeyArray_0))) (do (JR/vinc l_index 1 :int false))
                (if (JR/invoke @l_keyActionScriptInputInterface :jm_isPress_0)
                    (do
                    (JR/invoke @l_inputRobotInterface :jm_keyPress_1 (JR/aget* @l_integer @l_index))))))
            (java.lang.Thread/sleep (JR/invoke @l_keyActionScriptInputInterface :jm_getTime_0))
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen (JR/invoke @l_keyActionScriptInputInterface :jm_getKeyArray_0)) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (if (JR/invoke @l_keyActionScriptInputInterface :jm_isRelease_0)
                    (do
                    (JR/invoke @l_inputRobotInterface :jm_keyRelease_1 (JR/aget* @l_integer @l_index)))))))
            (do
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen (JR/invoke @l_keyActionScriptInputInterface :jm_getKeyArray_0))) (do (JR/vinc l_index 1 :int false))
                (if (JR/invoke @l_keyActionScriptInputInterface :jm_isPress_0)
                    (do
                    (JR/invoke @l_inputRobotInterface :jm_keyPress_1 (JR/aget* @l_integer @l_index))))
                (java.lang.Thread/sleep (JR/invoke @l_keyActionScriptInputInterface :jm_getTime_0))
                (if (JR/invoke @l_keyActionScriptInputInterface :jm_isRelease_0)
                    (do
                    (JR/invoke @l_inputRobotInterface :jm_keyRelease_1 (JR/aget* @l_integer @l_index))))
                (vreset! l_timeHelper (TimeDelayHelper/jnew_1 (JR/invoke @l_keyActionScriptInputInterface :jm_getDelayBetweenKeys_0)))
                (vreset! l_toLong 0)
                (JR/jwhile false false (or (not (JR/invoke @l_timeHelper :jm_isTimeTNT_0)) (> @l_toLong 6000))
                    (JR/vinc l_toLong 1 :int false)
                    (java.lang.Thread/sleep 50))))))))



