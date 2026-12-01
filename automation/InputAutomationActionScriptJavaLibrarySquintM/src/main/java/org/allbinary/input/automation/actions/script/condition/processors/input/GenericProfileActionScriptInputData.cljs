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

(ns GenericProfileActionScriptInputData (:require-macros [JR]))

(JR/register 'GenericProfileActionScriptInputData nil '[])

(def jsv_NAME (atom nil))
(def jsv_TYPE (atom nil))
(def jsv_DELAY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE)
(defn jstatic_set_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE v))
(defn jstatic_DELAY [] (JR/ensure-init jclinit-state jclinit) @jsv_DELAY)
(defn jstatic_set_DELAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DELAY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_NAME")
    (reset! jsv_TYPE "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_TYPE")
    (reset! jsv_DELAY "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_DELAY")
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
  (let [o (JR/alloc 'GenericProfileActionScriptInputData)] (jinit_0 o) o))



