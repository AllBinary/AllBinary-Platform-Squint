;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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

(ns TopViewGameLayerBehavior (:require-macros [JR]))

(JR/register 'TopViewGameLayerBehavior 'GameLayerBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :maxGravityActionIndex 0)
  (JR/fdefault this :isJumpAction false)
  (JR/fdefault this :isJumpOver false)
  (JR/fdefault this :isFallingWithoutJumpAttempt false)
  (JR/fdefault this :gravityActionIndex 0)
    (JR/fset this :isJumpAction true)
    (JR/fset this :isJumpOver false)
    (JR/fset this :isFallingWithoutJumpAttempt false)
    (JR/fset this :gravityActionIndex 0)
  this)

    
(defn jinit_1 [this p_maxGravityActionIndex]
  (let [ l_maxGravityActionIndex (volatile! p_maxGravityActionIndex)]
    (GameLayerBehavior/jinit_0 this) (jinitfields this)
        (JR/fset this :maxGravityActionIndex @l_maxGravityActionIndex))
  this)

(defn jnew_1 [p_maxGravityActionIndex ]
  (let [o (JR/alloc 'TopViewGameLayerBehavior)] (jinit_1 o p_maxGravityActionIndex) o))

    
(defn jm_gravity_0 [this]
  (let []
        (if (== (JR/fget this :gravityActionIndex) 0)
            (do
            (JR/finc this :gravityActionIndex 1 :int false)
            (JR/fset this :isFallingWithoutJumpAttempt true)))))

    
(defn jm_land_1 [this p_velocityProperties]
  (let [ l_velocityProperties (volatile! p_velocityProperties)]
        (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityYBasicDecimalP_0) :jm_setint_1 0)
        (JR/invoke this :jm_landReset_0)))
(JR/signature 'TopViewGameLayerBehavior :jm_land_1 "Lorg/allbinary/game/physics/velocity/VelocityProperties;" 'jm_land_1)

    
(defn jm_landReset_0 [this]
  (let []
        (JR/fset this :gravityActionIndex 0)
        (JR/fset this :isFallingWithoutJumpAttempt false)
        (JR/fset this :isJumpAction true)
        (JR/fset this :isJumpOver false)))

    
(defn jm_up_4 [this p_velocityProperties p_acceleration p_jumpBehavior p_accelerationMultiplier]
  (let [ l_velocityProperties (volatile! p_velocityProperties) l_acceleration (volatile! p_acceleration) l_jumpBehavior (volatile! p_jumpBehavior) l_accelerationMultiplier (volatile! p_accelerationMultiplier) l_acceleration2 (volatile! nil)]
        (if (not (JR/fget this :isJumpOver))
            (do
            (if (< (JR/fget this :gravityActionIndex) (JR/fget this :maxGravityActionIndex))
                (do
                (vreset! l_acceleration2 (JR/imul (int (JR/unchecked-negate (JR/c2i (JR/invoke @l_acceleration :jm_getForward_0)))) @l_accelerationMultiplier))
                (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityYBasicDecimalP_0) :jm_addint_1 @l_acceleration2)
                (JR/invoke @l_velocityProperties :jm_limitXYToForwardAndReverseMaxVelocity_0)
                (JR/finc this :gravityActionIndex 1 :int false))
                (do
                nil)))
            (do
            nil))
        (if (JR/fget this :isJumpAction)
            (do
            (JR/invoke @l_jumpBehavior :jm_process_0)
            (JR/fset this :isJumpAction false)))))
(JR/signature 'TopViewGameLayerBehavior :jm_up_4 "Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/game/physics/acceleration/BasicAccelerationProperties;Lorg/allbinary/game/behavior/topview/InitialJumpBehavior;I" 'jm_up_4)

    
(defn jm_inputFrames_1 [this p_velocityProperties]
  (let [ l_velocityProperties (volatile! p_velocityProperties)]
        (if (and (> (JR/fget this :gravityActionIndex) 0) (> (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityYBasicDecimalP_0) :jm_getUnscaled_0) 0))
            (do
            (JR/fset this :isJumpOver true)))))
(JR/signature 'TopViewGameLayerBehavior :jm_inputFrames_1 "Lorg/allbinary/game/physics/velocity/VelocityProperties;" 'jm_inputFrames_1)



