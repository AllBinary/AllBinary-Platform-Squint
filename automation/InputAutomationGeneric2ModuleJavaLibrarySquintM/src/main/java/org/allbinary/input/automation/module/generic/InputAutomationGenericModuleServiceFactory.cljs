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
;; package org.allbinary.input.automation.module.generic

(ns InputAutomationGenericModuleServiceFactory (:require-macros [JR]))

(JR/register 'InputAutomationGenericModuleServiceFactory 'InputAutomationModuleServiceFactory '[])

(def jsv_inputAutomationGenericModuleServiceFactory (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_inputAutomationGenericModuleServiceFactory [] (JR/ensure-init jclinit-state jclinit) @jsv_inputAutomationGenericModuleServiceFactory)
(defn jstatic_set_inputAutomationGenericModuleServiceFactory [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_inputAutomationGenericModuleServiceFactory v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_inputAutomationGenericModuleServiceFactory (InputAutomationGenericModuleServiceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let [ l_inputAutomationModuleInterfaceArray (volatile! nil) l_e (volatile! nil)]
    (InputAutomationModuleServiceFactory/jinit_0 this) (jinitfields this)
        (try (do
            (vreset! l_inputAutomationModuleInterfaceArray (JR/anew "Object" 1 1))
            (JR/aset* @l_inputAutomationModuleInterfaceArray 0 (GenericModuleFactory/jnew_0))
            (JR/invoke this :jm_setInputAutomationModuleInterfaceArray_1 @l_inputAutomationModuleInterfaceArray))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)) :else (throw jt))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationGenericModuleServiceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InputAutomationGenericModuleServiceFactory/jstatic_inputAutomationGenericModuleServiceFactory)))



