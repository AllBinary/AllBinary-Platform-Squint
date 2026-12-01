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

(ns MouseActionScriptInputData (:require-macros [JR]))

(JR/register 'MouseActionScriptInputData nil '[])

(def jsv_NAME (atom nil))
(def jsv_BUTTONS (atom nil))
(def jsv_MOVE (atom nil))
(def jsv_MOVE_X (atom nil))
(def jsv_MOVE_Y (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_BUTTONS [] (JR/ensure-init jclinit-state jclinit) @jsv_BUTTONS)
(defn jstatic_set_BUTTONS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BUTTONS v))
(defn jstatic_MOVE [] (JR/ensure-init jclinit-state jclinit) @jsv_MOVE)
(defn jstatic_set_MOVE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOVE v))
(defn jstatic_MOVE_X [] (JR/ensure-init jclinit-state jclinit) @jsv_MOVE_X)
(defn jstatic_set_MOVE_X [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOVE_X v))
(defn jstatic_MOVE_Y [] (JR/ensure-init jclinit-state jclinit) @jsv_MOVE_Y)
(defn jstatic_set_MOVE_Y [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOVE_Y v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "MOUSE_ACTION_INPUT_NAME")
    (reset! jsv_BUTTONS "MOUSE_ACTION_INPUT_BUTTONS")
    (reset! jsv_MOVE "MOUSE_ACTION_INPUT_MOVE")
    (reset! jsv_MOVE_X "MOUSE_ACTION_INPUT_MOVE_X")
    (reset! jsv_MOVE_Y "MOUSE_ACTION_INPUT_MOVE_Y")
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
  (let [o (JR/alloc 'MouseActionScriptInputData)] (jinit_0 o) o))



