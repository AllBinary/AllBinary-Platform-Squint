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
;; package org.allbinary.game.score.remote

(ns RemoteHighScoresData (:require-macros [JR]))

(JR/register 'RemoteHighScoresData nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (RemoteHighScoresData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :HIGH_SCORES nil)
  (JR/fdefault this :CUSTOMER_USER_NAME nil)
  (JR/fdefault this :DISPLAY_NAME nil)
  (JR/fdefault this :SCORE nil)
  (JR/fdefault this :GAME_INFO nil)
  (JR/fdefault this :GAME_CONFIGURATION nil)
    (JR/fset this :HIGH_SCORES "HIGH_SCORES")
    (JR/fset this :CUSTOMER_USER_NAME "CUSTOMER_USER_NAME")
    (JR/fset this :DISPLAY_NAME "DISPLAY_NAME")
    (JR/fset this :SCORE "SCORE")
    (JR/fset this :GAME_INFO "GAME_INFO")
    (JR/fset this :GAME_CONFIGURATION "GAME_CONFIGURATION")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RemoteHighScoresData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RemoteHighScoresData/jstatic_SINGLETON)))



