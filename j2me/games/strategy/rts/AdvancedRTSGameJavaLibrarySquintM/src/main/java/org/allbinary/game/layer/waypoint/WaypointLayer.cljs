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

(ns WaypointLayer (:require-macros [JR]))

(JR/register 'WaypointLayer 'AdvancedRTSGameLayer '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_10 [this p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y]
  (let [ l_remoteInfo (volatile! p_remoteInfo) l_parentLayer (volatile! p_parentLayer) l_groupInterface (volatile! p_groupInterface) l_rootName (volatile! p_rootName) l_name (volatile! p_name) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface) l_proceduralAnimationInterfaceFactoryInterface (volatile! p_proceduralAnimationInterfaceFactoryInterface) l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y)]
        (AdvancedRTSGameLayer/jinit_18 this @l_remoteInfo @l_parentLayer (JR/scall 'AdvancedRTSProperties :jm_createProperties_0) @l_groupInterface @l_rootName @l_name (Health/jnew_1 1000) (JR/scall 'NullRTSFormInputFactory :jm_getInstance_0) @l_animationInterfaceFactoryInterface @l_animationInterfaceFactoryInterface @l_animationInterfaceFactoryInterface @l_animationInterfaceFactoryInterface @l_animationInterfaceFactoryInterface @l_proceduralAnimationInterfaceFactoryInterface @l_rectangle @l_x @l_y (TileLayerPositionIntoViewPosition/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setCollidableInferface_1 (CollidableWaypointBehavior/jnew_1 true))
        (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_setWaypoint_1 (Waypoint/jnew_2 this (JR/scall 'AttackSound :jm_getInstance_0)))
        (JR/invoke this :jm_setAnimationInterface_1 (JR/fget this :indexedButShouldBeRotationAnimationInterface)))
  this)

(defn jnew_10 [p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y ]
  (let [o (JR/alloc 'WaypointLayer)] (jinit_10 o p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y) o))

    
(defn jm_construct_1 [this p_rtsPlayerLayerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface)]
        (JR/fset this :percentCompleteP 100)
        (JR/invoke this :jm_initVisibility_1 @l_rtsPlayerLayerInterface)))
(JR/signature 'WaypointLayer :jm_construct_1 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;" 'jm_construct_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (if (JR/invoke this :jm_isVisible_0)
            (do
            (JR/invoke-super 'AdvancedRTSGameLayer this :jm_paint_1 @l_graphics)))))
(JR/signature 'WaypointLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :indexedButShouldBeRotationAnimationInterface) :jm_nextFrame_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processTick" @l_e)) :else (throw jt)))))))
(JR/signature 'WaypointLayer :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)

    
(defn jm_damage_2 [this p_damage p_damageType]
  (let [ l_damage (volatile! p_damage) l_damageType (volatile! p_damageType)]
        nil))
(JR/signature 'WaypointLayer :jm_damage_2 "II" 'jm_damage_2)

    
(defn jm_getDamage_1 [this p_damageType]
  (let [ l_damageType (volatile! p_damageType)]
        0))
(JR/signature 'WaypointLayer :jm_getDamage_1 "I" 'jm_getDamage_1)

    
(defn jm_setDestroyed_1 [this p_destroyed]
  (let [ l_destroyed (volatile! p_destroyed)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_setDestroyed_1 @l_destroyed)
        (if (JR/invoke this :jm_isDestroyed_0)
            (do
            (JR/invoke (JR/scall 'WaypointCellPositionHistory :jm_getInstance_0) :jm_removeLayer_1 this)))))
(JR/signature 'WaypointLayer :jm_setDestroyed_1 "Z" 'jm_setDestroyed_1)

    
(defn jm_getType_0 [this]
  (let []
        (WaypointLayer/jm_getStaticType_0)))

    
(defn jm_getStaticType_0 []
  (let [this nil]
        4))

    
(defn jm_isSelfUpgradeable_0 [this]
  (let []
        false))



