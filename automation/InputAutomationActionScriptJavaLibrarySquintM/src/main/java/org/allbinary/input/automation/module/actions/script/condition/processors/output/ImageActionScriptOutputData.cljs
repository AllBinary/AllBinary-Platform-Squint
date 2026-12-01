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
;; package org.allbinary.input.automation.module.actions.script.condition.processors.output

(ns ImageActionScriptOutputData (:require-macros [JR]))

(JR/register 'ImageActionScriptOutputData nil '[])

(def jsv_NAME (atom nil))
(def jsv_SAVE (atom nil))
(def jsv_DISPLAY (atom nil))
(def jsv_TYPE (atom nil))
(def jsv_TYPES (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_SAVE [] (JR/ensure-init jclinit-state jclinit) @jsv_SAVE)
(defn jstatic_set_SAVE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SAVE v))
(defn jstatic_DISPLAY [] (JR/ensure-init jclinit-state jclinit) @jsv_DISPLAY)
(defn jstatic_set_DISPLAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DISPLAY v))
(defn jstatic_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE)
(defn jstatic_set_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE v))
(defn jstatic_TYPES [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPES)
(defn jstatic_set_TYPES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPES v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "IMAGE_ACTION_OUTPUT_NAME")
    (reset! jsv_SAVE "SAVE_IMAGE_ACTION_OUTPUT_NAME")
    (reset! jsv_DISPLAY "DISPLAY_IMAGE_ACTION_OUTPUT_NAME")
    (reset! jsv_TYPE "TYPE_IMAGE_ACTION_OUTPUT_NAME")
    (reset! jsv_TYPES "TYPES_IMAGE_ACTION_OUTPUT_NAME")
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
  (let [o (JR/alloc 'ImageActionScriptOutputData)] (jinit_0 o) o))



