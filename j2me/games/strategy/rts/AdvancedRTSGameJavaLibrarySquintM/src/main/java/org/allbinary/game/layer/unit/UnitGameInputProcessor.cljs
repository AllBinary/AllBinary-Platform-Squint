;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer.unit

(ns UnitGameInputProcessor (:require-macros [JR]))

(JR/register 'UnitGameInputProcessor 'GameInputProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :unitLayer nil)
  this)

    
(defn jinit_1 [this p_unitLayer]
  (let [ l_unitLayer (volatile! p_unitLayer)]
    (GameInputProcessor/jinit_0 this) (jinitfields this)
        (JR/fset this :unitLayer @l_unitLayer))
  this)

(defn jnew_1 [p_unitLayer ]
  (let [o (JR/alloc 'UnitGameInputProcessor)] (jinit_1 o p_unitLayer) o))



