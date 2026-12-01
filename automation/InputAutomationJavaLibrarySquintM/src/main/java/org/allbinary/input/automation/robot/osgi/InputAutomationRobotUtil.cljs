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
;; package org.allbinary.input.automation.robot.osgi

(ns InputAutomationRobotUtil (:require-macros [JR]))

(JR/register 'InputAutomationRobotUtil nil '[])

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
  (let [o (JR/alloc 'InputAutomationRobotUtil)] (jinit_0 o) o))

    
(defn jm_getChangeEvent_1 [p_inputRobotInterface]
  (let [this nil l_inputRobotInterface (volatile! p_inputRobotInterface) l_inputAutomationRobotInterfaceWrapper (volatile! nil) l_inputAutomationRobotChangeEvent (volatile! nil)]
        (vreset! l_inputAutomationRobotInterfaceWrapper (InputAutomationRobotInterfaceWrapper/jnew_1 @l_inputRobotInterface))
        (vreset! l_inputAutomationRobotChangeEvent (InputAutomationRobotChangeEvent/jnew_1 @l_inputAutomationRobotInterfaceWrapper))
        @l_inputAutomationRobotChangeEvent))



