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
;; package org.allbinary.game.layer

(ns CollidableRTSBehavior (:require-macros [JR]))

(JR/register 'CollidableRTSBehavior 'CollidableDestroyableDamageableBehavior '[])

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
        (CollidableDestroyableDamageableBehavior/jinit_1 this @l_collidable) (jinitfields this))
  this)

(defn jnew_1 [p_collidable ]
  (let [o (JR/alloc 'CollidableRTSBehavior)] (jinit_1 o p_collidable) o))

    
(defn jm_isCollision_2 [this p_ownerLayer p_collidableInterfaceCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterfaceCompositeInterface (volatile! p_collidableInterfaceCompositeInterface) l_collisionTypeFactory (volatile! nil) l_collisionType (volatile! nil)](JR/method
        (vreset! l_collisionTypeFactory (JR/scall 'CollisionTypeFactory :jm_getInstance_0))
        (vreset! l_collisionType (JR/invoke (JR/invoke @l_collidableInterfaceCompositeInterface :jm_getCollidableInferface_0) :jm_getCollisionTypeWith_1 @l_ownerLayer))
        (if (JR/eq @l_collisionType (JR/fget @l_collisionTypeFactory :PICKUP))
            (do
            nil)
            (if (JR/eq @l_collisionType (JR/fget @l_collisionTypeFactory :COLLISION))
            (do
            (JR/jreturn (JR/invoke-super 'CollidableDestroyableDamageableBehavior this :jm_isCollision_2 @l_ownerLayer @l_collidableInterfaceCompositeInterface)))
            (do
            (if (or (or (or (<= (JR/invoke @l_collidableInterfaceCompositeInterface :jm_getX2_0) (JR/invoke @l_ownerLayer :jm_getXP_0)) (<= (JR/invoke @l_collidableInterfaceCompositeInterface :jm_getY2_0) (JR/invoke @l_ownerLayer :jm_getYP_0))) (>= (JR/invoke @l_collidableInterfaceCompositeInterface :jm_getYP_0) (JR/invoke @l_ownerLayer :jm_getY2_0))) (>= (JR/invoke @l_collidableInterfaceCompositeInterface :jm_getXP_0) (JR/invoke @l_ownerLayer :jm_getX2_0)))
                (do
                (JR/jreturn false))
                (do
                (JR/jreturn true))))))
        false)))
(JR/signature 'CollidableRTSBehavior :jm_isCollision_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_isCollision_2)

    
(defn jm_collide_2 [this p_ownerLayer p_collidableInterfaceCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterfaceCompositeInterface (volatile! p_collidableInterfaceCompositeInterface) l_collisionTypeFactory (volatile! nil) l_collisionType (volatile! nil)]
        (vreset! l_collisionTypeFactory (JR/scall 'CollisionTypeFactory :jm_getInstance_0))
        (vreset! l_collisionType (JR/invoke (JR/invoke @l_collidableInterfaceCompositeInterface :jm_getCollidableInferface_0) :jm_getCollisionTypeWith_1 @l_ownerLayer))
        (if (JR/eq @l_collisionType (JR/fget @l_collisionTypeFactory :PICKUP))
            (do
            nil)
            (if (JR/eq @l_collisionType (JR/fget @l_collisionTypeFactory :COLLISION))
            (do
            (JR/invoke-super 'CollidableDestroyableDamageableBehavior this :jm_collide_2 @l_ownerLayer @l_collidableInterfaceCompositeInterface))
            (do
            (JR/invoke this :jm_collideNone_2 @l_ownerLayer @l_collidableInterfaceCompositeInterface))))))
(JR/signature 'CollidableRTSBehavior :jm_collide_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_collide_2)

    
(defn jm_collideNone_2 [this p_ownerLayer p_collidableInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterface (volatile! p_collidableInterface)]
        nil))
(JR/signature 'CollidableRTSBehavior :jm_collideNone_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_collideNone_2)



