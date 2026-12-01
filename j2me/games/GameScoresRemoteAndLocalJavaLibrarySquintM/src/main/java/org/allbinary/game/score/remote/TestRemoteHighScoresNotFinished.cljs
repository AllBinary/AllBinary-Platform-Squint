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

(ns TestRemoteHighScoresNotFinished (:require-macros [JR]))

(JR/register 'TestRemoteHighScoresNotFinished nil '[])

(def jsv_PATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_PATH)
(defn jstatic_set_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_PATH "G:\\mnt\\bc\\mydev\\work\\allbinary_src\\licensing\\data\\")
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
  (let [o (JR/alloc 'TestRemoteHighScoresNotFinished)] (jinit_0 o) o))

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args)]
        (TestRemoteHighScoresNotFinished/jnew_0)))



