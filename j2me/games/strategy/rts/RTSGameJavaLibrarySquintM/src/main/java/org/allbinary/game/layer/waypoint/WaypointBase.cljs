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

(ns WaypointBase (:require-macros [JR]))

(JR/register 'WaypointBase nil '[EventListenerInterface])

(def jsv_NULL_WAYPOINT_BASE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_WAYPOINT_BASE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_WAYPOINT_BASE)
(defn jstatic_set_NULL_WAYPOINT_BASE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_WAYPOINT_BASE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_WAYPOINT_BASE (WaypointBase/jnew_1 (JR/scall 'NoSound :jm_getInstance_0)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :connectedWaypointList nil)
  (JR/fdefault this :sound nil)
  (JR/fdefault this :allBinaryGameLayerManagerP nil)
    (JR/fset this :connectedWaypointList (BasicArrayListD/jnew_0))
    (JR/fset this :allBinaryGameLayerManagerP (JR/scall 'AllBinaryGameLayerManager :jm_getNullInstance_0))
  this)

    
(defn jinit_1 [this p_sound]
  (let [ l_sound (volatile! p_sound)]
    nil (jinitfields this)
        (JR/fset this :sound @l_sound))
  this)

(defn jnew_1 [p_sound ]
  (let [o (JR/alloc 'WaypointBase)] (jinit_1 o p_sound) o))

    
(defn jm_getSound_0 [this]
  (let []
        (JR/fget this :sound)))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager)]
        (JR/fset this :allBinaryGameLayerManagerP @l_allBinaryGameLayerManager)))
(JR/signature 'WaypointBase :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_getConnectedWaypointList_0 [this]
  (let []
        (JR/fget this :connectedWaypointList)))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'WaypointBase :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_getPathFindingInfo_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBase :jm_getPathFindingInfo_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getPathFindingInfo_1)

    
(defn jm_getPathsList_3 [this p_geographicMapCellPosition p_pathFindingInfo p_multipassState]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_pathFindingInfo (volatile! p_pathFindingInfo) l_multipassState (volatile! p_multipassState)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBase :jm_getPathsList_3 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;Lorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_getPathsList_3)

    
(defn jm_getPathsListRunnable_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBase :jm_getPathsListRunnable_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getPathsListRunnable_1)

    
(defn jm_getPathsListFromCacheOnly_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'WaypointBase :jm_getPathsListFromCacheOnly_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getPathsListFromCacheOnly_1)

    
(defn jm_visit_1 [this p_unitLayer]
  (let [ l_unitLayer (volatile! p_unitLayer)]
        nil))
(JR/signature 'WaypointBase :jm_visit_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_visit_1)

    
(defn jm_reset_0 [this]
  (let []
        nil))

    
(defn jm_getType_0 [this]
  (let []
        0))



