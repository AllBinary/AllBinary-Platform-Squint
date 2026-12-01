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
;; package org.allbinary.emulator

(ns InitEmulatorFactory (:require-macros [JR]))

(JR/register 'InitEmulatorFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InitEmulatorFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :initEmulator false)
    (JR/fset this :initEmulator false)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InitEmulatorFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InitEmulatorFactory/jstatic_instance)))

    
(defn jm_setInitEmulator_1 [this p_initEmulator]
  (let [ l_initEmulator (volatile! p_initEmulator)]
        (JR/fset this :initEmulator @l_initEmulator)))
(JR/signature 'InitEmulatorFactory :jm_setInitEmulator_1 "Z" 'jm_setInitEmulator_1)

    
(defn jm_isInitEmulator_0 [this]
  (let []
        (JR/fget this :initEmulator)))



