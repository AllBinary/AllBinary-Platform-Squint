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

(ns Waypoint (:require-macros [JR]))

(JR/register 'Waypoint 'WaypointBase '[BuildingEventListenerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicArrayListUtil nil)
  (JR/fdefault this :ownerLayer nil)
  (JR/fdefault this :endList nil)
  (JR/fdefault this :paths nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
    (JR/fset this :endList (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))
    (JR/fset this :paths (JR/fget (JR/fget this :basicArrayListUtil) :NULL_ARRAY_OF_ARRAY))
  this)

    
(defn jinit_2 [this p_ownerLayer p_sound]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_sound (volatile! p_sound)]
        (WaypointBase/jinit_1 this @l_sound) (jinitfields this)
        (JR/fset this :ownerLayer @l_ownerLayer))
  this)

(defn jnew_2 [p_ownerLayer p_sound ]
  (let [o (JR/alloc 'Waypoint)] (jinit_2 o p_ownerLayer p_sound) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_tiledLayer (volatile! nil)]
        (JR/invoke-super 'WaypointBase this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (if (not (JR/eq (JR/fget this :paths) (JR/fget (JR/fget this :basicArrayListUtil) :NULL_ARRAY_OF_ARRAY)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
        (JR/fset this :endList (JR/invoke (JR/fget this :ownerLayer) :jm_getEndGeographicMapCellPositionList_0))
        (JR/fset this :paths (JR/anew "Object" 2 (JR/invoke @l_tiledLayer :jm_getColumns_0) (JR/invoke @l_tiledLayer :jm_getRows_0)))
        (JR/invoke this :jm_clearPaths_0)))
(JR/signature 'Waypoint :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_releaseCachedPaths_0 [this]
  (let [ l_pathsList (volatile! nil) l_rowIndex (volatile! nil) l_columnIndex (volatile! nil)]
        (do (vreset! l_columnIndex (JR/alen (JR/fget this :paths)))
            (JR/jfor false false (>= (JR/vinc l_columnIndex -1 :int false) 0) (do )
            (do (vreset! l_rowIndex (JR/alen (JR/fget this :paths)))
                (JR/jfor false false (>= (JR/vinc l_rowIndex -1 :int false) 0) (do )
                (vreset! l_pathsList (JR/aget* (JR/aget* (JR/fget this :paths) @l_columnIndex) @l_rowIndex))
                (if (not (JR/eq @l_pathsList (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0)))
                    (do
                    (JR/invoke (JR/scall 'BasicGeographicMapExtractedPathsCacheFactory :jm_getInstance_0) :jm_release_1 @l_pathsList)))))))))

    
(defn jm_getPathsListFromCacheOnly_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/aget* (JR/aget* (JR/fget this :paths) (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0)) (JR/invoke @l_geographicMapCellPosition :jm_getRow_0))))
(JR/signature 'Waypoint :jm_getPathsListFromCacheOnly_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getPathsListFromCacheOnly_1)

    
(defn jm_getPathsListRunnable_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_pathsList (volatile! nil)]
        (vreset! l_pathsList (JR/aget* (JR/aget* (JR/fget this :paths) (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0)) (JR/invoke @l_geographicMapCellPosition :jm_getRow_0)))
        (if (JR/eq @l_pathsList (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))
            (do
            (vreset! l_pathsList (JR/invoke this :jm_createPaths_1 @l_geographicMapCellPosition))
            (JR/aset* (JR/aget* (JR/fget this :paths) (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0)) (JR/invoke @l_geographicMapCellPosition :jm_getRow_0) @l_pathsList)))
        @l_pathsList))
(JR/signature 'Waypoint :jm_getPathsListRunnable_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getPathsListRunnable_1)

    
(defn jm_getEndGeographicMapCellPosition_1 [this p_startGeographicMapCellPosition]
  (let [ l_startGeographicMapCellPosition (volatile! p_startGeographicMapCellPosition) l_endGeographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (vreset! l_endGeographicMapCellPosition (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getRandom_1 (JR/fget this :endList)))
        (if (JR/eq @l_startGeographicMapCellPosition @l_endGeographicMapCellPosition)
            (do
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :endList) :jm_size_0) 1)))
                (JR/jfor true false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_endGeographicMapCellPosition (JR/invoke (JR/fget this :endList) :jm_get_1 @l_index))
                (if (not (JR/eq @l_startGeographicMapCellPosition @l_endGeographicMapCellPosition))
                    (do
                    (JR/jbreak)))))))
        @l_endGeographicMapCellPosition))
(JR/signature 'Waypoint :jm_getEndGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getEndGeographicMapCellPosition_1)

    
(defn jm_createPaths_1 [this p_startGeographicMapCellPosition]
  (let [ l_startGeographicMapCellPosition (volatile! p_startGeographicMapCellPosition) l_endGeographicMapCellPosition (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_raceTrackGeographicMap (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil) l_customMapGenerator (volatile! nil) l_customMapArray (volatile! nil) l_pathFindingInfo (volatile! nil) l_list (volatile! nil)](JR/method
        (if (== (JR/invoke (JR/fget this :endList) :jm_size_0) 0)
            (do
            (JR/jreturn (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))))
        (vreset! l_endGeographicMapCellPosition (JR/invoke this :jm_getEndGeographicMapCellPosition_1 @l_startGeographicMapCellPosition))
        (if (nil? @l_endGeographicMapCellPosition)
            (do
            (JR/jreturn (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))))
        (if (JR/eq @l_startGeographicMapCellPosition @l_endGeographicMapCellPosition)
            (do
            (if (JR/invoke (JR/fget this :ownerLayer) :jm_shouldHandleStartSameAsEnd_0)
                (do
                (JR/jreturn (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Start should not be End: ") (JR/s (JR/invoke (JR/fget this :endList) :jm_size_0)))))))))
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
        (vreset! l_list (JR/invoke (JR/scall 'PathGenerator :jm_getInstance_0) :jm_getInstanceNoCache_3 @l_geographicMapInterface @l_pathFindingInfo 2))
        (if (< (JR/invoke @l_list :jm_size_0) 1)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Path may have been cleared by clearing caching"))))
        @l_list)))
(JR/signature 'Waypoint :jm_createPaths_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_createPaths_1)

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'Waypoint :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onBuildingEvent_1 [this p_event]
  (let [ l_event (volatile! p_event)]
        (JR/invoke this :jm_clearPaths_0)))
(JR/signature 'Waypoint :jm_onBuildingEvent_1 "Lorg/allbinary/game/layer/RTSLayerEvent;" 'jm_onBuildingEvent_1)

    
(defn jm_clearPaths_0 [this]
  (let [ l_rowIndex (volatile! nil) l_columnIndex (volatile! nil)]
        (do (vreset! l_columnIndex (JR/alen (JR/fget this :paths)))
            (JR/jfor false false (>= (JR/vinc l_columnIndex -1 :int false) 0) (do )
            (do (vreset! l_rowIndex (JR/alen (JR/fget this :paths)))
                (JR/jfor false false (>= (JR/vinc l_rowIndex -1 :int false) 0) (do )
                (JR/aset* (JR/aget* (JR/fget this :paths) @l_columnIndex) @l_rowIndex (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))))))))

    
(defn jm_reset_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_clear_0)
        (JR/invoke this :jm_releaseCachedPaths_0)))

    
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
(JR/signature 'Waypoint :jm_visit_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_visit_1)



