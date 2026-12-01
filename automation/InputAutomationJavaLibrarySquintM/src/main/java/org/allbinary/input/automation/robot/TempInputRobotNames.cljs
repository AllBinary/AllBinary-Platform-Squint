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
;; package org.allbinary.input.automation.robot

(ns TempInputRobotNames (:require-macros [JR]))

(JR/register 'TempInputRobotNames nil '[])

(def jsv_LOW_NAME (atom nil))
(def jsv_SYS_NAME (atom nil))
(def jsv_DX_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_LOW_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_LOW_NAME)
(defn jstatic_set_LOW_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOW_NAME v))
(defn jstatic_SYS_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_SYS_NAME)
(defn jstatic_set_SYS_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SYS_NAME v))
(defn jstatic_DX_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_DX_NAME)
(defn jstatic_set_DX_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DX_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_LOW_NAME "Low Level")
    (reset! jsv_SYS_NAME "System Drivers")
    (reset! jsv_DX_NAME "DirectX")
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
  (let [o (JR/alloc 'TempInputRobotNames)] (jinit_0 o) o))



