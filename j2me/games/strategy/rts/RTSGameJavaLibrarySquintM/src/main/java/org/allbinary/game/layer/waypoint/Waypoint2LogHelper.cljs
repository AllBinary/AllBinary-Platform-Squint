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
;; package org.allbinary.game.layer.waypoint

(ns Waypoint2LogHelper (:require-macros [JR]))

(JR/register 'Waypoint2LogHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (Waypoint2LogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'Waypoint2LogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (Waypoint2LogHelper/jstatic_instance)))

    
(defn jm_initRange_3 [this p_associatedAdvancedRTSGameLayer p_closeRange p_sensorRange]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_closeRange (volatile! p_closeRange) l_sensorRange (volatile! p_sensorRange)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_initRange_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;II" 'jm_initRange_3)

    
(defn jm_processPossibleTarget_6 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance p_isShorterThanCurrentTargetDistance p_isCurrentTargetDestroyed]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_isShorterThanCurrentTargetDistance (volatile! p_isShorterThanCurrentTargetDistance) l_isCurrentTargetDestroyed (volatile! p_isCurrentTargetDestroyed)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processPossibleTarget_6 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;Lorg/allbinary/game/layer/PathFindingLayerInterface;IZZ" 'jm_processPossibleTarget_6)

    
(defn jm_processSetTarget_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processSetTarget_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_processSetTarget_4)

    
(defn jm_processPossibleTargetCloser_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processPossibleTargetCloser_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_processPossibleTargetCloser_4)

    
(defn jm_setTarget_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_setTarget_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_setTarget_4)

    
(defn jm_setTargetPath_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_setTargetPath_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setTargetPath_1)

    
(defn jm_setTargetPathIgnoreNewPath_2 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_setTargetPathIgnoreNewPath_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;" 'jm_setTargetPathIgnoreNewPath_2)

    
(defn jm_processWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_targetLayer p_size]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_targetLayer (volatile! p_targetLayer) l_size (volatile! p_size)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processWaypoint_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_processWaypoint_4)

    
(defn jm_processWaypointTracked_2 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processWaypointTracked_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;" 'jm_processWaypointTracked_2)

    
(defn jm_processWaypointTrackedVisit_2 [this p_associatedAdvancedRTSGameLayer p_geographicMapCellPosition]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processWaypointTrackedVisit_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_processWaypointTrackedVisit_2)

    
(defn jm_processWaypointTrackedWithoutProgress_2 [this p_associatedAdvancedRTSGameLayer p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_reason (volatile! p_reason)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processWaypointTrackedWithoutProgress_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Ljava/lang/String;" 'jm_processWaypointTrackedWithoutProgress_2)

    
(defn jm_wander_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_wander_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_wander_1)

    
(defn jm_targetDestroyed_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_targetDestroyed_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_targetDestroyed_1)

    
(defn jm_processTargeting_3 [this p_associatedAdvancedRTSGameLayer p_dx p_dy]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processTargeting_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;II" 'jm_processTargeting_3)

    
(defn jm_processTargetingNonWayPoint_3 [this p_associatedAdvancedRTSGameLayer p_dx p_dy]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_processTargetingNonWayPoint_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;II" 'jm_processTargetingNonWayPoint_3)

    
(defn jm_removeWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_waypointLayer p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_waypointLayer (volatile! p_waypointLayer) l_reason (volatile! p_reason)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_removeWaypoint_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;Lorg/allbinary/game/layer/PathFindingLayerInterface;Ljava/lang/String;" 'jm_removeWaypoint_4)

    
(defn jm_removeWaypointList_3 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_list]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior2 (volatile! p_unitWaypointBehavior2) l_list (volatile! p_list)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_removeWaypointList_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;Lorg/allbinary/util/BasicArrayList;" 'jm_removeWaypointList_3)

    
(defn jm_removeWaypointClear_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_removeWaypointClear_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_removeWaypointClear_1)

    
(defn jm_clearTarget_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_clearTarget_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_clearTarget_1)

    
(defn jm_addWaypointFromUser_2 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_addWaypointFromUser_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_addWaypointFromUser_2)

    
(defn jm_targetMovedSoRetarget_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'Waypoint2LogHelper :jm_targetMovedSoRetarget_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_targetMovedSoRetarget_1)



