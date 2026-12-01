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
;; package org.allbinary.game.behavior.topview

(ns CharacterFrictionProperties (:require-macros [JR]))

(JR/register 'CharacterFrictionProperties 'FrictionProperties '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :WATER_FRICTION_NOMINATOR 0)
  (JR/fdefault this :AIR_FRICTION_NOMINATOR 0)
  (JR/fdefault this :COLLISION_FRICTION_NOMINATOR 0)
  this)

    
(defn jinit_3 [this p_airFriction p_waterFriction p_collisionFriction]
  (let [ l_airFriction (volatile! p_airFriction) l_waterFriction (volatile! p_waterFriction) l_collisionFriction (volatile! p_collisionFriction)]
    (FrictionProperties/jinit_0 this) (jinitfields this)
        (JR/fset this :AIR_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_airFriction)))
        (JR/fset this :COLLISION_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_collisionFriction)))
        (JR/fset this :WATER_FRICTION_NOMINATOR (int (JR/unchecked-subtract (JR/scall 'FrictionData :jm_getFrictionDenominator_0) @l_waterFriction))))
  this)

(defn jnew_3 [p_airFriction p_waterFriction p_collisionFriction ]
  (let [o (JR/alloc 'CharacterFrictionProperties)] (jinit_3 o p_airFriction p_waterFriction p_collisionFriction) o))

    
(defn jm_getWATER_FRICTION_NOMINATOR_0 [this]
  (let []
        (JR/fget this :WATER_FRICTION_NOMINATOR)))

    
(defn jm_getAIR_FRICTION_NOMINATOR_0 [this]
  (let []
        (JR/fget this :AIR_FRICTION_NOMINATOR)))

    
(defn jm_getCOLLISION_FRICTION_NOMINATOR_0 [this]
  (let []
        (JR/fget this :COLLISION_FRICTION_NOMINATOR)))



