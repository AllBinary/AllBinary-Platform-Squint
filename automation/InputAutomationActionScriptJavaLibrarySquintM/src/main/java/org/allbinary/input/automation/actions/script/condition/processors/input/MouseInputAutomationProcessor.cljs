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

(ns MouseInputAutomationProcessor (:require-macros [JR]))

(JR/register 'MouseInputAutomationProcessor nil '[])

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
  (let [o (JR/alloc 'MouseInputAutomationProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [p_mouseActionScriptInputInterface]
  (let [this nil l_mouseActionScriptInputInterface (volatile! p_mouseActionScriptInputInterface) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_inputRobotInterface (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke @l_logUtil :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Start - Processing Mouse Input at: ") :jm_append_1 (JR/to-string-of (JR/invoke @l_mouseActionScriptInputInterface :jm_getPoint_0))) :jm_append_1 " clicks: ") :jm_appendint_1 (JR/invoke @l_mouseActionScriptInputInterface :jm_getButtonClicks_0))) "MouseInputAutomationProcessor" (JR/fget @l_commonStrings :PROCESS))
        (vreset! l_inputRobotInterface (JR/invoke @l_mouseActionScriptInputInterface :jm_getInputRobotInterface_0))
        (if (and (not (== (JR/fget (JR/invoke @l_mouseActionScriptInputInterface :jm_getPoint_0) :x) (int (JR/unchecked-negate (JR/c2i 1))))) (not (== (JR/fget (JR/invoke @l_mouseActionScriptInputInterface :jm_getPoint_0) :y) (int (JR/unchecked-negate (JR/c2i 1))))))
            (do
            (JR/invoke @l_inputRobotInterface :jm_mouseMove_1 (JR/invoke @l_mouseActionScriptInputInterface :jm_getPoint_0))))
        (java.lang.Thread/sleep (JR/invoke @l_mouseActionScriptInputInterface :jm_getTime_0))
        (if (not (== (JR/invoke @l_mouseActionScriptInputInterface :jm_getButtonClicks_0) 0))
            (do
            (JR/invoke @l_inputRobotInterface :jm_mousePress_1 (JR/invoke @l_mouseActionScriptInputInterface :jm_getButtonClicks_0))
            (java.lang.Thread/sleep (JR/invoke @l_mouseActionScriptInputInterface :jm_getTime_0))
            (JR/invoke @l_inputRobotInterface :jm_mouseRelease_1 (JR/invoke @l_mouseActionScriptInputInterface :jm_getButtonClicks_0))))
        (java.lang.Thread/sleep (JR/invoke @l_mouseActionScriptInputInterface :jm_getTime_0))))



