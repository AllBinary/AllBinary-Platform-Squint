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
;; package org.allbinary.input.automation.configuration

(ns InputAutomationConfigurationModuleChangeEvent (:require-macros [JR]))

(JR/register 'InputAutomationConfigurationModuleChangeEvent nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputAutomationModuleConfiguration nil)
  this)

    
(defn jinit_1 [this p_inputAutomationModuleConfiguration]
  (let [ l_inputAutomationModuleConfiguration p_inputAutomationModuleConfiguration]
    nil (jinitfields this)
        (InputAutomationConfigurationModuleChangeEvent/jm_setInputAutomationModuleConfiguration_1 this l_inputAutomationModuleConfiguration))
  this)

(defn jnew_1 [p_inputAutomationModuleConfiguration ]
  (let [o (JR/alloc 'InputAutomationConfigurationModuleChangeEvent)] (jinit_1 o p_inputAutomationModuleConfiguration) o))

    
(defn jm_getInputAutomationModuleConfiguration_0 [this]
  (let []
        (JR/fget this :inputAutomationModuleConfiguration)))

    
(defn jm_setInputAutomationModuleConfiguration_1 [this p_inputAutomationModuleConfiguration]
  (let [ l_inputAutomationModuleConfiguration p_inputAutomationModuleConfiguration]
        (JR/fset this :inputAutomationModuleConfiguration l_inputAutomationModuleConfiguration)))
(JR/signature 'InputAutomationConfigurationModuleChangeEvent :jm_setInputAutomationModuleConfiguration_1 "Lorg/allbinary/input/automation/module/configuration/InputAutomationModuleConfiguration;" 'jm_setInputAutomationModuleConfiguration_1)



