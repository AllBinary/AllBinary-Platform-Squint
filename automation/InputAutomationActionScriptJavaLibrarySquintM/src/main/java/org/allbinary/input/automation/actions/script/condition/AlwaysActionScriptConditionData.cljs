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
;; package org.allbinary.input.automation.actions.script.condition

(ns AlwaysActionScriptConditionData (:require-macros [JR]))

(JR/register 'AlwaysActionScriptConditionData nil '[])

(def jsv_NAME (atom nil))
(def jsv_IS_ON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_IS_ON [] (JR/ensure-init jclinit-state jclinit) @jsv_IS_ON)
(defn jstatic_set_IS_ON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_IS_ON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "ALWAYS_ACTION_CONDITION_NAME")
    (reset! jsv_IS_ON "ALWAYS_ACTION_CONDITION_IS_ON")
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
  (let [o (JR/alloc 'AlwaysActionScriptConditionData)] (jinit_0 o) o))



