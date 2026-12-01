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
;; package org.allbinary.game.layer

(ns CollidableVehicleBehavior (:require-macros [JR]))

(JR/register 'CollidableVehicleBehavior 'CollidableDestroyableDamageableBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :totalImpactVelocity 0)
  (JR/fdefault this :halfImpactVelocityX 0)
  (JR/fdefault this :halfImpactVelocityY 0)
    (JR/fset this :totalImpactVelocity 0)
  this)

    
(defn jinit_1 [this p_collidable]
  (let [ l_collidable (volatile! p_collidable)]
        (CollidableDestroyableDamageableBehavior/jinit_1 this @l_collidable) (jinitfields this))
  this)

(defn jnew_1 [p_collidable ]
  (let [o (JR/alloc 'CollidableVehicleBehavior)] (jinit_1 o p_collidable) o))

    
(defn jm_collide_2 [this p_ownerLayer p_collidableInterfaceCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterfaceCompositeInterface (volatile! p_collidableInterfaceCompositeInterface) l_collisionTypeFactory (volatile! nil) l_collisionType (volatile! nil) l_collidableDestroyableDamageableLayer (volatile! nil)]
        (vreset! l_collisionTypeFactory (JR/scall 'CollisionTypeFactory :jm_getInstance_0))
        (vreset! l_collisionType (JR/invoke (JR/invoke @l_collidableInterfaceCompositeInterface :jm_getCollidableInferface_0) :jm_getCollisionTypeWith_1 @l_ownerLayer))
        (if (JR/eq @l_collisionType (JR/fget @l_collisionTypeFactory :PICKUP))
            (do
            (vreset! l_collidableDestroyableDamageableLayer @l_ownerLayer)
            (JR/invoke (JR/invoke @l_collidableDestroyableDamageableLayer :jm_getPickupBehavior_0) :jm_doPickupLayer_1 @l_collidableInterfaceCompositeInterface))
            (if (JR/eq @l_collisionType (JR/fget @l_collisionTypeFactory :COLLISION))
            (do
            (JR/invoke-super 'CollidableDestroyableDamageableBehavior this :jm_collide_2 @l_ownerLayer @l_collidableInterfaceCompositeInterface))
            (do
            (JR/invoke this :jm_collideVehicle_2 @l_ownerLayer @l_collidableInterfaceCompositeInterface))))))
(JR/signature 'CollidableVehicleBehavior :jm_collide_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_collide_2)

    
(defn jm_collideInterface_2 [this p_ownerLayer p_collidableInterfaceCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterfaceCompositeInterface (volatile! p_collidableInterfaceCompositeInterface)]
        (JR/scall 'ForcedLogUtil :jm_log_2 "Don't Use Interface Version It Is Slower" this)))
(JR/signature 'CollidableVehicleBehavior :jm_collideInterface_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/collision/CollidableInterfaceCompositeInterface;" 'jm_collideInterface_2)

    
(defn jm_collideVehicle_2 [this p_ownerLayer p_vehiclePropertiesCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_vehiclePropertiesCompositeInterface (volatile! p_vehiclePropertiesCompositeInterface) l_ownerVehicleLayerInterface (volatile! nil) l_ownerVehicleProperties (volatile! nil) l_vehicleProperties (volatile! nil) l_impactVelocityX (volatile! nil) l_impactVelocityY (volatile! nil)]
        (vreset! l_ownerVehicleLayerInterface @l_ownerLayer)
        (vreset! l_ownerVehicleProperties (JR/invoke @l_ownerVehicleLayerInterface :jm_getVehicleProperties_0))
        (vreset! l_vehicleProperties (JR/invoke @l_vehiclePropertiesCompositeInterface :jm_getVehicleProperties_0))
        (vreset! l_impactVelocityX (- (JR/invoke (JR/invoke (JR/invoke @l_ownerVehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityXBasicDecimalP_0) :jm_getUnscaled_0) (JR/invoke (JR/invoke (JR/invoke @l_vehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityXBasicDecimalP_0) :jm_getUnscaled_0)))
        (vreset! l_impactVelocityY (- (JR/invoke (JR/invoke (JR/invoke @l_ownerVehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityYBasicDecimalP_0) :jm_getUnscaled_0) (JR/invoke (JR/invoke (JR/invoke @l_vehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityYBasicDecimalP_0) :jm_getUnscaled_0)))
        (if (not (== @l_impactVelocityX 0))
            (do
            (JR/fset this :halfImpactVelocityX (JR/lshr @l_impactVelocityX 1))
            (JR/invoke (JR/invoke (JR/invoke @l_ownerVehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityXBasicDecimalP_0) :jm_addlong_1 (JR/fget this :halfImpactVelocityX))
            (JR/invoke (JR/invoke (JR/invoke @l_vehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityXBasicDecimalP_0) :jm_addlong_1 (JR/fget this :halfImpactVelocityX)))
            (do
            nil))
        (if (not (== @l_impactVelocityY 0))
            (do
            (JR/fset this :halfImpactVelocityY (JR/lshr @l_impactVelocityY 1))
            (JR/invoke (JR/invoke (JR/invoke @l_ownerVehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityYBasicDecimalP_0) :jm_addlong_1 (JR/fget this :halfImpactVelocityY))
            (JR/invoke (JR/invoke (JR/invoke @l_vehicleProperties :jm_getVelocityProperties_0) :jm_getVelocityXBasicDecimalP_0) :jm_addlong_1 (JR/fget this :halfImpactVelocityY)))
            (do
            nil))
        (JR/invoke this :jm_collideFriction_1 @l_ownerVehicleLayerInterface)
        (JR/invoke this :jm_collideFriction_1 @l_vehiclePropertiesCompositeInterface)
        (JR/fset this :totalImpactVelocity (JR/unchecked-add @l_impactVelocityX @l_impactVelocityY))))
(JR/signature 'CollidableVehicleBehavior :jm_collideVehicle_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/VehiclePropertiesCompositeInterface;" 'jm_collideVehicle_2)

    
(defn jm_collideFriction_1 [this p_vehiclePropertiesCompositeInterface]
  (let [ l_vehiclePropertiesCompositeInterface (volatile! p_vehiclePropertiesCompositeInterface) l_vehicleFrictionProperties (volatile! nil)]
        (vreset! l_vehicleFrictionProperties (JR/invoke (JR/invoke @l_vehiclePropertiesCompositeInterface :jm_getVehicleProperties_0) :jm_getVehicleFrictionProperties_0))
        (JR/invoke (JR/invoke (JR/invoke @l_vehiclePropertiesCompositeInterface :jm_getVehicleProperties_0) :jm_getVehicleFrictionProperties_0) :jm_friction_2 (JR/invoke (JR/invoke @l_vehiclePropertiesCompositeInterface :jm_getVehicleProperties_0) :jm_getVelocityProperties_0) (JR/invoke @l_vehicleFrictionProperties :jm_getCrashFrictionNominator_0))))
(JR/signature 'CollidableVehicleBehavior :jm_collideFriction_1 "Lorg/allbinary/game/layer/VehiclePropertiesCompositeInterface;" 'jm_collideFriction_1)



