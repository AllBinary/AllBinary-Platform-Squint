;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.input

(ns RTSPlayerGameInputProcessor (:require-macros [JR]))

(JR/register 'RTSPlayerGameInputProcessor 'GameInputProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rtsPlayerGameInput nil)
  this)

    
(defn jinit_1 [this p_rtsPlayerGameInput]
  (let [ l_rtsPlayerGameInput (volatile! p_rtsPlayerGameInput)]
    (GameInputProcessor/jinit_0 this) (jinitfields this)
        (JR/fset this :rtsPlayerGameInput @l_rtsPlayerGameInput))
  this)

(defn jnew_1 [p_rtsPlayerGameInput ]
  (let [o (JR/alloc 'RTSPlayerGameInputProcessor)] (jinit_1 o p_rtsPlayerGameInput) o))



