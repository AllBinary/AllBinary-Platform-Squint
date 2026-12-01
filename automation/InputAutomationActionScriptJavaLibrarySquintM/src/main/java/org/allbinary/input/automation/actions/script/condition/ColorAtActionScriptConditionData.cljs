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

(ns ColorAtActionScriptConditionData (:require-macros [JR]))

(JR/register 'ColorAtActionScriptConditionData nil '[])

(def jsv_NAME (atom nil))
(def jsv_LOCATION_X (atom nil))
(def jsv_LOCATION_Y (atom nil))
(def jsv_MIN_RED (atom nil))
(def jsv_MAX_RED (atom nil))
(def jsv_MIN_GREEN (atom nil))
(def jsv_MAX_GREEN (atom nil))
(def jsv_MIN_BLUE (atom nil))
(def jsv_MAX_BLUE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_LOCATION_X [] (JR/ensure-init jclinit-state jclinit) @jsv_LOCATION_X)
(defn jstatic_set_LOCATION_X [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOCATION_X v))
(defn jstatic_LOCATION_Y [] (JR/ensure-init jclinit-state jclinit) @jsv_LOCATION_Y)
(defn jstatic_set_LOCATION_Y [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOCATION_Y v))
(defn jstatic_MIN_RED [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN_RED)
(defn jstatic_set_MIN_RED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN_RED v))
(defn jstatic_MAX_RED [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_RED)
(defn jstatic_set_MAX_RED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_RED v))
(defn jstatic_MIN_GREEN [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN_GREEN)
(defn jstatic_set_MIN_GREEN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN_GREEN v))
(defn jstatic_MAX_GREEN [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_GREEN)
(defn jstatic_set_MAX_GREEN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_GREEN v))
(defn jstatic_MIN_BLUE [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN_BLUE)
(defn jstatic_set_MIN_BLUE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN_BLUE v))
(defn jstatic_MAX_BLUE [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_BLUE)
(defn jstatic_set_MAX_BLUE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_BLUE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "COLOR_AT_ACTION_CONDITION_NAME")
    (reset! jsv_LOCATION_X "COLOR_AT_ACTION_CONDITION_LOCATION_X")
    (reset! jsv_LOCATION_Y "COLOR_AT_ACTION_CONDITION_LOCATION_Y")
    (reset! jsv_MIN_RED "COLOR_AT_ACTION_CONDITION_MIN_RED")
    (reset! jsv_MAX_RED "COLOR_AT_ACTION_CONDITION_MAX_RED")
    (reset! jsv_MIN_GREEN "COLOR_AT_ACTION_CONDITION_MIN_GREEN")
    (reset! jsv_MAX_GREEN "COLOR_AT_ACTION_CONDITION_MAX_GREEN")
    (reset! jsv_MIN_BLUE "COLOR_AT_ACTION_CONDITION_MIN_BLUE")
    (reset! jsv_MAX_BLUE "COLOR_AT_ACTION_CONDITION_MAX_BLUE")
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
  (let [o (JR/alloc 'ColorAtActionScriptConditionData)] (jinit_0 o) o))



