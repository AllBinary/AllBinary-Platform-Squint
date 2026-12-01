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

(ns InputAutomationRobotInterfaceWrapper (:require-macros [JR]))

(JR/register 'InputAutomationRobotInterfaceWrapper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputRobotInterface nil)
  this)

    
(defn jinit_1 [this p_inputRobotInterface]
  (let [ l_inputRobotInterface (volatile! p_inputRobotInterface)]
    nil (jinitfields this)
        (JR/invoke this :jm_setInputRobotInterface_1 @l_inputRobotInterface))
  this)

(defn jnew_1 [p_inputRobotInterface ]
  (let [o (JR/alloc 'InputAutomationRobotInterfaceWrapper)] (jinit_1 o p_inputRobotInterface) o))

    
(defn jm_getInputRobotInterface_0 [this]
  (let []
        (JR/fget this :inputRobotInterface)))

    
(defn jm_setInputRobotInterface_1 [this p_inputRobotInterface]
  (let [ l_inputRobotInterface (volatile! p_inputRobotInterface)]
        (JR/fset this :inputRobotInterface @l_inputRobotInterface)))
(JR/signature 'InputAutomationRobotInterfaceWrapper :jm_setInputRobotInterface_1 "Lorg/allbinary/input/automation/robot/InputRobotInterface;" 'jm_setInputRobotInterface_1)



