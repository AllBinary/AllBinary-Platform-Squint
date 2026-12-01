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

(ns WaypointBehaviorBase (:require-macros [JR]))

(JR/register 'WaypointBehaviorBase nil '[TickableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ownedWaypointList nil)
  (JR/fdefault this :waypointOverridesAttacking false)
  (JR/fdefault this :waypoint nil)
  (JR/fdefault this :steeringVisitorList nil)
    (JR/fset this :waypointOverridesAttacking true)
    (JR/fset this :waypoint (JR/sget 'WaypointBase "NULL_WAYPOINT_BASE"))
    (JR/fset this :steeringVisitorList (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :ownedWaypointList (BasicArrayListS/jnew_1 1)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointBehaviorBase)] (jinit_0 o) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/class-name this)))

    
(defn jm_isRunning_0 [this]
  (let []
        false))

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager)]
        nil))
(JR/signature 'WaypointBehaviorBase :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)

    
(defn jm_getOwnedWaypointList_0 [this]
  (let []
        (JR/fget this :ownedWaypointList)))

    
(defn jm_getWaypoint_0 [this]
  (let []
        (JR/fget this :waypoint)))

    
(defn jm_setWaypoint_1 [this p_waypoint]
  (let [ l_waypoint (volatile! p_waypoint)]
        (JR/fset this :waypoint @l_waypoint)))
(JR/signature 'WaypointBehaviorBase :jm_setWaypoint_1 "Lorg/allbinary/game/layer/waypoint/WaypointBase;" 'jm_setWaypoint_1)

    
(defn jm_getSteeringVisitorList_0 [this]
  (let []
        (JR/fget this :steeringVisitorList)))

    
(defn jm_getMovementLogicAsString_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isWaypointListEmptyOrOnlyTargets_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isInSensorRange_2 [this p_layerInterface p_targetDistance]
  (let [ l_layerInterface (volatile! p_layerInterface) l_targetDistance (volatile! p_targetDistance)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBehaviorBase :jm_isInSensorRange_2 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;I" 'jm_isInSensorRange_2)

    
(defn jm_getCurrentTargetLayerInterface_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getCurrentTargetingStateString_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isTrackingWaypoint_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getCurrentPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getCurrentGeographicMapCellHistory_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isWaypointOverridesAttacking_0 [this]
  (let []
        (JR/fget this :waypointOverridesAttacking)))

    
(defn jm_getNextUnvisitedPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_needToMove_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setWaypointPathsList_1 [this p_waypointPathsList]
  (let [ l_waypointPathsList (volatile! p_waypointPathsList)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBehaviorBase :jm_setWaypointPathsList_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setWaypointPathsList_1)

    
(defn jm_getWaypointPathsList_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setTarget_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBehaviorBase :jm_setTarget_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setTarget_1)

    
(defn jm_setTargetWithDistance_2 [this p_layerInterface p_anotherTargetDistance]
  (let [ l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBehaviorBase :jm_setTargetWithDistance_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_setTargetWithDistance_2)

    
(defn jm_clearTarget_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_updatePathOnTargetMove_1 [this p_reason]
  (let [ l_reason (volatile! p_reason)]
        nil))
(JR/signature 'WaypointBehaviorBase :jm_updatePathOnTargetMove_1 "Ljava/lang/String;" 'jm_updatePathOnTargetMove_1)



