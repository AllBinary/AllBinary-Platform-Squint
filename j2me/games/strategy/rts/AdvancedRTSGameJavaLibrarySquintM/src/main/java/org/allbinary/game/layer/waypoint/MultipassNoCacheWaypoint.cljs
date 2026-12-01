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

(ns MultipassNoCacheWaypoint (:require-macros [JR]))

(JR/register 'MultipassNoCacheWaypoint 'WaypointBase '[BuildingEventListenerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :ownerLayer nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_ownerLayer p_sound]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_sound (volatile! p_sound)]
        (WaypointBase/jinit_1 this @l_sound) (jinitfields this)
        (JR/fset this :ownerLayer @l_ownerLayer))
  this)

(defn jnew_2 [p_ownerLayer p_sound ]
  (let [o (JR/alloc 'MultipassNoCacheWaypoint)] (jinit_2 o p_ownerLayer p_sound) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager)]
        (JR/invoke-super 'WaypointBase this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)))
(JR/signature 'MultipassNoCacheWaypoint :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_releaseCachedPaths_0 [this]
  (let []
        nil))

    
(defn jm_getPathFindingInfo_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_startGeographicMapCellPosition (volatile! nil) l_endGeographicMapCellPosition (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_raceTrackGeographicMap (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil) l_customMapGenerator (volatile! nil) l_customMapArray (volatile! nil) l_pathFindingInfo (volatile! nil)](JR/method
        (vreset! l_startGeographicMapCellPosition @l_geographicMapCellPosition)
        (vreset! l_endGeographicMapCellPosition (JR/invoke this :jm_getEndGeographicMapCellPosition_1 @l_startGeographicMapCellPosition))
        (if (nil? @l_endGeographicMapCellPosition)
            (do
            (JR/jreturn (JR/sget 'PathFindingInfo "NULL_PATH_FINDING_INFO"))))
        (if (JR/eq @l_startGeographicMapCellPosition @l_endGeographicMapCellPosition)
            (do
            (if (JR/invoke (JR/fget this :ownerLayer) :jm_shouldHandleStartSameAsEnd_0)
                (do
                (JR/jreturn (JR/sget 'PathFindingInfo "NULL_PATH_FINDING_INFO")))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Start should not be End: ") (JR/s @l_endGeographicMapCellPosition))))))))
        (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_raceTrackGeographicMap @l_geographicMapInterface)
        (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/invoke @l_raceTrackGeographicMap :jm_getGeographicMapCellTypeFactory_0))
        (vreset! l_customMapGenerator (JR/invoke @l_raceTrackGeographicMap :jm_getCustomMapGenerator_0))
        (JR/invoke @l_customMapGenerator :jm_copyMapIntoCustomMap_0)
        (vreset! l_customMapArray (JR/invoke @l_customMapGenerator :jm_getCustomMapArray_0))
        (JR/aset* (JR/aget* @l_customMapArray (JR/invoke @l_startGeographicMapCellPosition :jm_getRow_0)) (JR/invoke @l_startGeographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_getStartType_0))
        (JR/aset* (JR/aget* @l_customMapArray (JR/invoke @l_endGeographicMapCellPosition :jm_getRow_0)) (JR/invoke @l_endGeographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_getEndType_0))
        (vreset! l_pathFindingInfo (JR/invoke (JR/scall 'PathFindingInfoFactory :jm_getInstance_0) :jm_getInstancePathFindingInfo_2 @l_raceTrackGeographicMap @l_customMapArray))
        @l_pathFindingInfo)))
(JR/signature 'MultipassNoCacheWaypoint :jm_getPathFindingInfo_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getPathFindingInfo_1)

    
(defn jm_getPathsList_3 [this p_geographicMapCellPosition p_pathFindingInfo p_multipassState]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_pathFindingInfo (volatile! p_pathFindingInfo) l_multipassState (volatile! p_multipassState) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_list (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (nil? @l_pathFindingInfo)
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "pathFindingInfo: ") (JR/s @l_pathFindingInfo)) this "getPathsList")
                (JR/jreturn (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))))
            (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
            (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
            (vreset! l_list (JR/invoke (JR/scall 'PathGenerator :jm_getInstance_0) :jm_createN_4 @l_geographicMapInterface @l_pathFindingInfo 2 @l_multipassState))
            (if (and (some? @l_list) (not (JR/eq @l_list (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))))
                (do
                (if (< (JR/invoke @l_list :jm_size_0) 1)
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Path may have been cleared by clearing caching"))))
                (JR/jreturn @l_list)))
            (JR/jreturn (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "getPathsList" @l_e)
            (JR/jreturn (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))) :else (throw jt))))))))
(JR/signature 'MultipassNoCacheWaypoint :jm_getPathsList_3 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;Lorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_getPathsList_3)

    
(defn jm_getEndGeographicMapCellPosition_1 [this p_startGeographicMapCellPosition]
  (let [ l_startGeographicMapCellPosition (volatile! p_startGeographicMapCellPosition) l_endList (volatile! nil) l_endGeographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (vreset! l_endList (JR/invoke (JR/fget this :ownerLayer) :jm_getEndGeographicMapCellPositionList_0))
        (vreset! l_endGeographicMapCellPosition (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getRandom_1 @l_endList))
        (if (JR/eq @l_startGeographicMapCellPosition @l_endGeographicMapCellPosition)
            (do
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_endList :jm_size_0) 1)))
                (JR/jfor true false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_endGeographicMapCellPosition (JR/invoke @l_endList :jm_get_1 @l_index))
                (if (not (JR/eq @l_startGeographicMapCellPosition @l_endGeographicMapCellPosition))
                    (do
                    (JR/jbreak)))))))
        @l_endGeographicMapCellPosition))
(JR/signature 'MultipassNoCacheWaypoint :jm_getEndGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getEndGeographicMapCellPosition_1)

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'MultipassNoCacheWaypoint :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onBuildingEvent_1 [this p_event]
  (let [ l_event (volatile! p_event)]
        nil))
(JR/signature 'MultipassNoCacheWaypoint :jm_onBuildingEvent_1 "Lorg/allbinary/game/layer/RTSLayerEvent;" 'jm_onBuildingEvent_1)

    
(defn jm_reset_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_clear_0)))

    
(defn jm_visit_1 [this p_unitLayer]
  (let [ l_unitLayer (volatile! p_unitLayer) l_size (volatile! nil) l_unitWaypointBehavior (volatile! nil) l_rtsLayer (volatile! nil)](JR/method
        (if (not (JR/eq (JR/aget* (JR/invoke @l_unitLayer :jm_getGroupInterface_0) 0) (JR/aget* (JR/invoke (JR/fget this :ownerLayer) :jm_getGroupInterface_0) 0)))
            (do
            (JR/jreturn)))
        (vreset! l_size (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_size_0))
        (if (> @l_size 0)
            (do
            (vreset! l_unitWaypointBehavior (JR/invoke @l_unitLayer :jm_getWaypointBehavior_0))
            (JR/jwhile true false (> (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_size_0) 0)
                (vreset! l_rtsLayer (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_get_1 0))
                (if (JR/invoke @l_rtsLayer :jm_isDestroyed_0)
                    (do
                    (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_remove_1 @l_rtsLayer))
                    (do
                    (JR/invoke @l_unitLayer :jm_handleCost_1 (JR/fget this :ownerLayer))
                    (JR/invoke @l_unitWaypointBehavior :jm_insertWaypoint_2 0 @l_rtsLayer)
                    (JR/jbreak)))))))))
(JR/signature 'MultipassNoCacheWaypoint :jm_visit_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_visit_1)



