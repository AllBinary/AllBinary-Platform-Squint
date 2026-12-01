;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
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
;; package org.allbinary.game.layer.capital

(ns Capital (:require-macros [JR]))

(JR/register 'Capital nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :value 0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Capital)] (jinit_0 o) o))

    
(defn jm_getTotalMoney_0 [this]
  (let []
        (JR/fget this :value)))

    
(defn jm_removeMoney_1 [this p_points]
  (let [ l_points (volatile! p_points)]
        (JR/fset this :value (int (JR/unchecked-subtract (JR/fget this :value) @l_points)))))
(JR/signature 'Capital :jm_removeMoney_1 "I" 'jm_removeMoney_1)

    
(defn jm_addMoney_1 [this p_points]
  (let [ l_points (volatile! p_points)]
        (JR/fset this :value (int (JR/unchecked-add (JR/fget this :value) @l_points)))))
(JR/signature 'Capital :jm_addMoney_1 "I" 'jm_addMoney_1)



