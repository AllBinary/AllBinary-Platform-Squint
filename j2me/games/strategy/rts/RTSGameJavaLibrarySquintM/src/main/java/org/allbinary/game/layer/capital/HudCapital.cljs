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

(ns HudCapital (:require-macros [JR]))

(JR/register 'HudCapital 'Capital '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :capitalGraphic nil)
  this)

    
(defn jinit_1 [this p_moneyGraphic]
  (let [ l_moneyGraphic (volatile! p_moneyGraphic)]
    (Capital/jinit_0 this) (jinitfields this)
        (JR/fset this :capitalGraphic @l_moneyGraphic))
  this)

(defn jnew_1 [p_moneyGraphic ]
  (let [o (JR/alloc 'HudCapital)] (jinit_1 o p_moneyGraphic) o))

    
(defn jm_removeMoney_1 [this p_points]
  (let [ l_points (volatile! p_points)]
        (JR/invoke-super 'Capital this :jm_removeMoney_1 @l_points)
        (JR/invoke (JR/fget this :capitalGraphic) :jm_reduce_1 @l_points)))
(JR/signature 'HudCapital :jm_removeMoney_1 "I" 'jm_removeMoney_1)

    
(defn jm_getTotalMoney_0 [this]
  (let []
        (JR/invoke (JR/fget this :capitalGraphic) :jm_get_0)))

    
(defn jm_addMoney_1 [this p_points]
  (let [ l_points (volatile! p_points)]
        (JR/invoke-super 'Capital this :jm_addMoney_1 @l_points)
        (JR/invoke (JR/fget this :capitalGraphic) :jm_add_1 @l_points)))
(JR/signature 'HudCapital :jm_addMoney_1 "I" 'jm_addMoney_1)



