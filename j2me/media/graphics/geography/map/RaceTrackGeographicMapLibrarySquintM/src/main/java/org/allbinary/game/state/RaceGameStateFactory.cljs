;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.game.state

(ns RaceGameStateFactory (:require-macros [JR]))

(JR/register 'RaceGameStateFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :START_GAME_STATE nil)
  (JR/fdefault this :YELLOW_LIGHT_GAME_STATE nil)
  (JR/fdefault this :RED_LIGHT_GAME_STATE nil)
    (JR/fset this :START_GAME_STATE (JR/invoke (JR/scall 'GameStateFactory :jm_getInstance_0) :jm_createGameState_1 "START_GAME_STATE"))
    (JR/fset this :YELLOW_LIGHT_GAME_STATE (JR/invoke (JR/scall 'GameStateFactory :jm_getInstance_0) :jm_createGameState_1 "YELLOW_LIGHT_GAME_STATE"))
    (JR/fset this :RED_LIGHT_GAME_STATE (JR/invoke (JR/scall 'GameStateFactory :jm_getInstance_0) :jm_createGameState_1 "RED_LIGHT_GAME_STATE"))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RaceGameStateFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (RaceGameStateFactory/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (RaceGameStateFactory/jstatic_set_instance (RaceGameStateFactory/jnew_0))))
        (RaceGameStateFactory/jstatic_instance)))



