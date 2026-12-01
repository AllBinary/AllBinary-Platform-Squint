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
;; package org.allbinary.game.physics

(ns FrictionProperties (:require-macros [JR]))

(JR/register 'FrictionProperties nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'FrictionProperties)] (jinit_0 o) o))

    
(defn jm_friction_2 [this p_velocityProperties p_nominator]
  (let [ l_velocityProperties (volatile! p_velocityProperties) l_nominator (volatile! p_nominator)]
        (JR/invoke (JR/sget 'DragVelocityBehavior "instance") :jm_reduce_3 @l_velocityProperties @l_nominator (JR/scall 'FrictionData :jm_getFrictionDenominator_0))))
(JR/signature 'FrictionProperties :jm_friction_2 "Lorg/allbinary/game/physics/velocity/VelocityProperties;I" 'jm_friction_2)



