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
;; package org.allbinary.input.automation

(ns InputAutomationData (:require-macros [JR]))

(JR/register 'InputAutomationData nil '[])

(def jsv_NAME (atom nil))
(def jsv_INSTALLATION (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_INSTALLATION [] (JR/ensure-init jclinit-state jclinit) @jsv_INSTALLATION)
(defn jstatic_set_INSTALLATION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INSTALLATION v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "INPUT_AUTOMATION")
    (reset! jsv_INSTALLATION "INPUT_AUTOMATION_INSTALLATION")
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
  (let [o (JR/alloc 'InputAutomationData)] (jinit_0 o) o))



