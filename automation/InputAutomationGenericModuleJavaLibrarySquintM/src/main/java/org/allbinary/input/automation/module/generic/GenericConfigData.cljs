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
;; package org.allbinary.input.automation.module.generic

(ns GenericConfigData (:require-macros [JR]))

(JR/register 'GenericConfigData nil '[])

(def jsv_RELATIVE_PATH (atom nil))
(def jsv_CONFIG_PATH (atom nil))
(def jsv_MODULE_RELATIVE_PATH (atom nil))
(def jsv_GAME_MODULE_RELATIVE_PATH (atom nil))
(def jsv_MMO_GAME_MODULE_RELATIVE_PATH (atom nil))
(def jsv_FREE_MMO_GAME_MODULE_RELATIVE_PATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_RELATIVE_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_RELATIVE_PATH)
(defn jstatic_set_RELATIVE_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_RELATIVE_PATH v))
(defn jstatic_CONFIG_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_CONFIG_PATH)
(defn jstatic_set_CONFIG_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CONFIG_PATH v))
(defn jstatic_MODULE_RELATIVE_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_MODULE_RELATIVE_PATH)
(defn jstatic_set_MODULE_RELATIVE_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MODULE_RELATIVE_PATH v))
(defn jstatic_GAME_MODULE_RELATIVE_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_GAME_MODULE_RELATIVE_PATH)
(defn jstatic_set_GAME_MODULE_RELATIVE_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GAME_MODULE_RELATIVE_PATH v))
(defn jstatic_MMO_GAME_MODULE_RELATIVE_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_MMO_GAME_MODULE_RELATIVE_PATH)
(defn jstatic_set_MMO_GAME_MODULE_RELATIVE_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MMO_GAME_MODULE_RELATIVE_PATH v))
(defn jstatic_FREE_MMO_GAME_MODULE_RELATIVE_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_FREE_MMO_GAME_MODULE_RELATIVE_PATH)
(defn jstatic_set_FREE_MMO_GAME_MODULE_RELATIVE_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FREE_MMO_GAME_MODULE_RELATIVE_PATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_RELATIVE_PATH "./")
    (reset! jsv_CONFIG_PATH "modules/configs/")
    (reset! jsv_MODULE_RELATIVE_PATH (str (JR/s (str (JR/s (GenericConfigData/jstatic_RELATIVE_PATH)) (JR/s (GenericConfigData/jstatic_CONFIG_PATH)))) (JR/s "allbinary/input/automation/module/")))
    (reset! jsv_GAME_MODULE_RELATIVE_PATH (str (JR/s (GenericConfigData/jstatic_MODULE_RELATIVE_PATH)) (JR/s "game/")))
    (reset! jsv_MMO_GAME_MODULE_RELATIVE_PATH (str (JR/s (GenericConfigData/jstatic_GAME_MODULE_RELATIVE_PATH)) (JR/s "mmog/")))
    (reset! jsv_FREE_MMO_GAME_MODULE_RELATIVE_PATH "free/")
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
  (let [o (JR/alloc 'GenericConfigData)] (jinit_0 o) o))



