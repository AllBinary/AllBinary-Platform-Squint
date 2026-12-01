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

(ns InputAutomationRobotChangeEvent (:require-macros [JR]))

(JR/register 'InputAutomationRobotChangeEvent nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputAutomationRobotInterfaceWrapper nil)
  this)

    
(defn jinit_1 [this p_inputAutomationRobotInterfaceWrapper]
  (let [ l_inputAutomationRobotInterfaceWrapper (volatile! p_inputAutomationRobotInterfaceWrapper)]
    nil (jinitfields this)
        (JR/invoke this :jm_setInputAutomationRobotInterfaceWrapper_1 @l_inputAutomationRobotInterfaceWrapper))
  this)

(defn jnew_1 [p_inputAutomationRobotInterfaceWrapper ]
  (let [o (JR/alloc 'InputAutomationRobotChangeEvent)] (jinit_1 o p_inputAutomationRobotInterfaceWrapper) o))

    
(defn jm_getInputAutomationRobotInterfaceWrapper_0 [this]
  (let []
        (JR/fget this :inputAutomationRobotInterfaceWrapper)))

    
(defn jm_setInputAutomationRobotInterfaceWrapper_1 [this p_inputAutomationRobotInterfaceWrapper]
  (let [ l_inputAutomationRobotInterfaceWrapper (volatile! p_inputAutomationRobotInterfaceWrapper)]
        (JR/fset this :inputAutomationRobotInterfaceWrapper @l_inputAutomationRobotInterfaceWrapper)))
(JR/signature 'InputAutomationRobotChangeEvent :jm_setInputAutomationRobotInterfaceWrapper_1 "Lorg/allbinary/input/automation/robot/osgi/InputAutomationRobotInterfaceWrapper;" 'jm_setInputAutomationRobotInterfaceWrapper_1)



