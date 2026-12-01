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
;; package bundle.input.automation.module

(ns InputAutomationModuleService (:require-macros [JR]))

(JR/register 'InputAutomationModuleService nil '[InputAutomationModuleServiceInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputAutomationModuleInterfaceArray nil)
  this)

    
(defn jinit_1 [this p_inputAutomationModuleInterfaceArray]
  (let [ l_inputAutomationModuleInterfaceArray (volatile! p_inputAutomationModuleInterfaceArray)]
    nil (jinitfields this)
        (JR/invoke this :jm_setInputAutomationModuleInterfaceArray_1 @l_inputAutomationModuleInterfaceArray))
  this)

(defn jnew_1 [p_inputAutomationModuleInterfaceArray ]
  (let [o (JR/alloc 'InputAutomationModuleService)] (jinit_1 o p_inputAutomationModuleInterfaceArray) o))

    
(defn jm_getInputAutomationModuleInterfaceArray_0 [this]
  (let []
        (JR/fget this :inputAutomationModuleInterfaceArray)))

    
(defn jm_setInputAutomationModuleInterfaceArray_1 [this p_inputAutomationModuleInterfaceArray]
  (let [ l_inputAutomationModuleInterfaceArray (volatile! p_inputAutomationModuleInterfaceArray)]
        (JR/fset this :inputAutomationModuleInterfaceArray @l_inputAutomationModuleInterfaceArray)))
(JR/signature 'InputAutomationModuleService :jm_setInputAutomationModuleInterfaceArray_1 "[Lorg/allbinary/input/automation/module/InputAutomationModuleFactoryInterface;" 'jm_setInputAutomationModuleInterfaceArray_1)



