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
;; package org.allbinary.input.automation.module.game.test

(ns TestModuleFactory (:require-macros [JR]))

(JR/register 'TestModuleFactory 'AbstractInputAutomationFactory '[])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME (str (JR/s "Test New Game") (JR/s (JR/sget 'InputAutomationModuleData "MODULE_NAME_END"))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :blankModuleConfigurationJPanel nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (AbstractInputAutomationFactory/jinit_2 this (TestModuleFactory/jstatic_NAME) (BlankModuleConfigurationJPanel/jnew_0)) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TestModuleFactory)] (jinit_0 o) o))

    
(defn jm_getName_0 [this]
  (let []
        (TestModuleFactory/jstatic_NAME)))

    
(defn jm_getConfigurationJPanel_0 [this]
  (let []
        (JR/fget this :blankModuleConfigurationJPanel)))

    
(defn jm_getInstance_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn nil)))))



