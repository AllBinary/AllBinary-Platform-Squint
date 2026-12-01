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
;; package bundle.input.automation.robot

(ns InputAutomationRobotService (:require-macros [JR]))

(JR/register 'InputAutomationRobotService nil '[InputAutomationRobotServiceInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputRobotInterfaceArray nil)
  this)

    
(defn jinit_1 [this p_inputRobotInterfaceArray]
  (let [ l_inputRobotInterfaceArray (volatile! p_inputRobotInterfaceArray)]
    nil (jinitfields this)
        (JR/invoke this :jm_setInputRobotInterfaceArray_1 @l_inputRobotInterfaceArray))
  this)

(defn jnew_1 [p_inputRobotInterfaceArray ]
  (let [o (JR/alloc 'InputAutomationRobotService)] (jinit_1 o p_inputRobotInterfaceArray) o))

    
(defn jm_getInputRobotInterfaceArray_0 [this]
  (let []
        (JR/fget this :inputRobotInterfaceArray)))

    
(defn jm_setInputRobotInterfaceArray_1 [this p_inputRobotInterfaceArray]
  (let [ l_inputRobotInterfaceArray (volatile! p_inputRobotInterfaceArray)]
        (JR/fset this :inputRobotInterfaceArray @l_inputRobotInterfaceArray)))
(JR/signature 'InputAutomationRobotService :jm_setInputRobotInterfaceArray_1 "[Lorg/allbinary/input/automation/robot/InputRobotInterface;" 'jm_setInputRobotInterfaceArray_1)



