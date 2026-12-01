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

(ns KeyboardActionScriptInputData (:require-macros [JR]))

(JR/register 'KeyboardActionScriptInputData nil '[])

(def jsv_NAME (atom nil))
(def jsv_KEY (atom nil))
(def jsv_DELAY_BETWEEN_KEYS (atom nil))
(def jsv_PRESS (atom nil))
(def jsv_RELEASE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_KEY [] (JR/ensure-init jclinit-state jclinit) @jsv_KEY)
(defn jstatic_set_KEY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_KEY v))
(defn jstatic_DELAY_BETWEEN_KEYS [] (JR/ensure-init jclinit-state jclinit) @jsv_DELAY_BETWEEN_KEYS)
(defn jstatic_set_DELAY_BETWEEN_KEYS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DELAY_BETWEEN_KEYS v))
(defn jstatic_PRESS [] (JR/ensure-init jclinit-state jclinit) @jsv_PRESS)
(defn jstatic_set_PRESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PRESS v))
(defn jstatic_RELEASE [] (JR/ensure-init jclinit-state jclinit) @jsv_RELEASE)
(defn jstatic_set_RELEASE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_RELEASE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "KEY_ACTION_INPUT_NAME")
    (reset! jsv_KEY "KEY_ACTION_INPUT_KEY")
    (reset! jsv_DELAY_BETWEEN_KEYS "KEY_ACTION_INPUT_DELAY_BETWEEN_KEYS")
    (reset! jsv_PRESS "KEY_ACTION_INPUT_PRESS")
    (reset! jsv_RELEASE "KEY_ACTION_INPUT_RELEASE")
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
  (let [o (JR/alloc 'KeyboardActionScriptInputData)] (jinit_0 o) o))



