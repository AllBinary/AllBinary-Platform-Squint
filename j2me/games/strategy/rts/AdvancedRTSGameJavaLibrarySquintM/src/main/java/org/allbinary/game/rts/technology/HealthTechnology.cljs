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
;; package org.allbinary.game.rts.technology

(ns HealthTechnology (:require-macros [JR]))

(JR/register 'HealthTechnology nil '[RTSInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :level 0)
  (JR/fdefault this :maxLevel 0)
  this)

    
(defn jinit_1 [this p_maxLevel]
  (let [ l_maxLevel (volatile! p_maxLevel)]
    nil (jinitfields this)
        (JR/fset this :maxLevel @l_maxLevel))
  this)

(defn jnew_1 [p_maxLevel ]
  (let [o (JR/alloc 'HealthTechnology)] (jinit_1 o p_maxLevel) o))

    
(defn jm_isCompleted_0 [this]
  (let []
        false))

    
(defn jm_getPercentComplete_0 [this]
  (let []
        0))

    
(defn jm_getLevel_0 [this]
  (let []
        (JR/fget this :level)))

    
(defn jm_getMaxLevel_0 [this]
  (let []
        (JR/fget this :maxLevel)))

    
(defn jm_getCost_0 [this]
  (let []
        0))

    
(defn jm_downgrade_0 [this]
  (let []
        nil))

    
(defn jm_getDowngradeCost_0 [this]
  (let []
        0))

    
(defn jm_isDowngradeable_0 [this]
  (let []
        false))

    
(defn jm_getUpgradeCost_0 [this]
  (let []
        (JR/imul (JR/imul (JR/invoke this :jm_getLevel_0) (JR/invoke this :jm_getLevel_0)) 1000)))

    
(defn jm_isUpgradeable_0 [this]
  (let []
        (if (< (JR/invoke this :jm_getLevel_0) (JR/invoke this :jm_getMaxLevel_0))
            (do
            true)
            (do
            false))))

    
(defn jm_upgrade_0 [this]
  (let [ l_unitTechnologySingletonFactory (volatile! nil)]
        (JR/finc this :level 1 :int false)
        (vreset! l_unitTechnologySingletonFactory (JR/scall 'UnitTechnologySingletonFactory :jm_getInstance_0))
        (JR/invoke @l_unitTechnologySingletonFactory :jm_setHealth_1 (int (JR/unchecked-add (JR/invoke @l_unitTechnologySingletonFactory :jm_getHealth_0) (JR/imul (JR/invoke this :jm_getLevel_0) 100))))))

    
(defn jm_isSelfUpgradeable_0 [this]
  (let []
        false))



