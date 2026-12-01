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
;; package bundle.input.automation.module.generic

(ns InputAutomationGenericModuleBundleActivator (:require-macros [JR]))

(JR/register 'InputAutomationGenericModuleBundleActivator 'InputAutomationModuleBundleActivator '[])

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
    (InputAutomationModuleBundleActivator/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationGenericModuleBundleActivator)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let [ l_inputAutomationGenericModuleServiceFactory (volatile! nil)]
        (vreset! l_inputAutomationGenericModuleServiceFactory (JR/scall 'InputAutomationGenericModuleServiceFactory :jm_getInstance_0))
        (JR/invoke this :jm_setInputAutomationModuleInterface_1 (JR/invoke @l_inputAutomationGenericModuleServiceFactory :jm_getInputAutomationModuleInterfaceArray_0))
        (JR/invoke this :jm_setServiceFactory_1 @l_inputAutomationGenericModuleServiceFactory)))



