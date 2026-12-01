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
;; package org.allbinary.game.layer.waypoint

(ns CollidableWaypointBehavior (:require-macros [JR]))

(JR/register 'CollidableWaypointBehavior 'CollidableRTSBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_collidable]
  (let [ l_collidable (volatile! p_collidable)]
        (CollidableRTSBehavior/jinit_1 this @l_collidable) (jinitfields this))
  this)

(defn jnew_1 [p_collidable ]
  (let [o (JR/alloc 'CollidableWaypointBehavior)] (jinit_1 o p_collidable) o))

    
(defn jm_isCollision_2 [this p_ownerLayer p_collisionLayer]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collisionLayer (volatile! p_collisionLayer)]
        false))
(JR/signature 'CollidableWaypointBehavior :jm_isCollision_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_isCollision_2)

    
(defn jm_collide_2 [this p_ownerLayer p_collisionLayer]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collisionLayer (volatile! p_collisionLayer)]
        nil))
(JR/signature 'CollidableWaypointBehavior :jm_collide_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_collide_2)

    
(defn jm_isCollisionInterface_2 [this p_ownerLayer p_collidableInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterface (volatile! p_collidableInterface)]
        false))
(JR/signature 'CollidableWaypointBehavior :jm_isCollisionInterface_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/collision/CollidableInterfaceCompositeInterface;" 'jm_isCollisionInterface_2)

    
(defn jm_collideInterface_2 [this p_ownerLayer p_collidableInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterface (volatile! p_collidableInterface)]
        nil))
(JR/signature 'CollidableWaypointBehavior :jm_collideInterface_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/collision/CollidableInterfaceCompositeInterface;" 'jm_collideInterface_2)



