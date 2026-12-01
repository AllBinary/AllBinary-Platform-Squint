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

(ns WaypointLogHelper (:require-macros [JR]))

(JR/register 'WaypointLogHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (WaypointLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WaypointLogHelper/jstatic_instance)))

    
(defn jm_onWaypointEvent_2 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer)]
        nil))
(JR/signature 'WaypointLogHelper :jm_onWaypointEvent_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_onWaypointEvent_2)

    
(defn jm_addWaypointFromBuilding_2 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer)]
        nil))
(JR/signature 'WaypointLogHelper :jm_addWaypointFromBuilding_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_addWaypointFromBuilding_2)

    
(defn jm_addWaypointFromBuildingList_3 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer p_list]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer) l_list (volatile! p_list)]
        nil))
(JR/signature 'WaypointLogHelper :jm_addWaypointFromBuildingList_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/util/BasicArrayList;" 'jm_addWaypointFromBuildingList_3)

    
(defn jm_insertWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_index (volatile! p_index) l_rtsLayer (volatile! p_rtsLayer) l_waypointName (volatile! p_waypointName)]
        nil))
(JR/signature 'WaypointLogHelper :jm_insertWaypoint_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;ILorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Ljava/lang/String;" 'jm_insertWaypoint_4)

    
(defn jm_insertWaypointList_5 [this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName p_list]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_index (volatile! p_index) l_rtsLayer (volatile! p_rtsLayer) l_waypointName (volatile! p_waypointName) l_list (volatile! p_list)]
        nil))
(JR/signature 'WaypointLogHelper :jm_insertWaypointList_5 "Lorg/allbinary/game/layer/PathFindingLayerInterface;ILorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" 'jm_insertWaypointList_5)

    
(defn jm_setRandomGeographicMapCellHistoryList_2 [this p_associatedAdvancedRTSGameLayer p_pathsList]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_pathsList (volatile! p_pathsList)]
        nil))
(JR/signature 'WaypointLogHelper :jm_setRandomGeographicMapCellHistoryList_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/util/BasicArrayList;" 'jm_setRandomGeographicMapCellHistoryList_2)

    
(defn jm_moveAwayFromBuilding_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'WaypointLogHelper :jm_moveAwayFromBuilding_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_moveAwayFromBuilding_1)

    
(defn jm_needToMove_2 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior (volatile! p_unitWaypointBehavior)]
        nil))
(JR/signature 'WaypointLogHelper :jm_needToMove_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;" 'jm_needToMove_2)

    
(defn jm_setRandomGeographicMapCellHistory_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'WaypointLogHelper :jm_setRandomGeographicMapCellHistory_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setRandomGeographicMapCellHistory_1)

    
(defn jm_setCurrentPathGeographicMapCellPosition_3 [this p_associatedAdvancedRTSGameLayer p_existingCurrentPathGeographicMapCellPosition p_currentPathGeographicMapCellPosition]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_existingCurrentPathGeographicMapCellPosition (volatile! p_existingCurrentPathGeographicMapCellPosition) l_currentPathGeographicMapCellPosition (volatile! p_currentPathGeographicMapCellPosition)]
        nil))
(JR/signature 'WaypointLogHelper :jm_setCurrentPathGeographicMapCellPosition_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setCurrentPathGeographicMapCellPosition_3)

    
(defn jm_setNextUnvisitedPathGeographicMapCellPosition_3 [this p_associatedAdvancedRTSGameLayer p_existingNextUnvisitedPathGeographicMapCellPosition p_nextUnvisitedPathGeographicMapCellPosition]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_existingNextUnvisitedPathGeographicMapCellPosition (volatile! p_existingNextUnvisitedPathGeographicMapCellPosition) l_nextUnvisitedPathGeographicMapCellPosition (volatile! p_nextUnvisitedPathGeographicMapCellPosition)]
        nil))
(JR/signature 'WaypointLogHelper :jm_setNextUnvisitedPathGeographicMapCellPosition_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setNextUnvisitedPathGeographicMapCellPosition_3)



