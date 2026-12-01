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
;; package org.allbinary.game.media.graphics.geography.map.racetrack

(ns PathFindingInfoFactory (:require-macros [JR]))

(JR/register 'PathFindingInfoFactory 'BasePathFindingInfoFactory '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MAX_DIRECTIONS 0)
  (JR/fdefault this :pathFindingInfo nil)
  (JR/fdefault this :basicGeographicMapGraph nil)
  (JR/fdefault this :basicGeographicMapPathFinder nil)
  (JR/fdefault this :pathFinderGraphVisitorFactoryInterface nil)
    (JR/fset this :MAX_DIRECTIONS 4)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PathFindingInfoFactory/jstatic_instance)))

    
(defn jm_initMax_1 [p_max]
  (let [this nil l_max (volatile! p_max)]
        (PathFindingInfoFactory/jstatic_set_instance (PathFindingInfoFactory/jnew_2 (SimplePathFinderGraphVisitorFactory/jnew_3 1 1 java.lang.Integer/MAX_VALUE) @l_max))))

    
(defn jinit_2 [this p_pathFinderGraphVisitorFactoryInterface p_max]
  (let [ l_pathFinderGraphVisitorFactoryInterface (volatile! p_pathFinderGraphVisitorFactoryInterface) l_max (volatile! p_max) l_commonStrings (volatile! nil)]
    (BasePathFindingInfoFactory/jinit_0 this) (jinitfields this)
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/scall 'PreLogUtil :jm_put_3 "Using Dynamic Path Finding" this (JR/fget @l_commonStrings :GET_INSTANCE))
        (JR/fset this :basicGeographicMapPathFinder (BasicGeographicMapPathFinder/jnew_1 @l_max))
        (JR/fset this :pathFindingInfo (PathFindingInfo/jnew_3 (PathFindingNodeCostInfoFactory/jnew_1 @l_max) (BasicArrayListS/jnew_1 1) (BasicArrayListS/jnew_1 1)))
        (JR/fset this :basicGeographicMapGraph (BasicGeographicMapGraph/jnew_1 (JR/invoke (JR/fget this :pathFindingInfo) :jm_getPathFindingNodeCostInfoFactoryInterface_0)))
        (JR/fset this :pathFinderGraphVisitorFactoryInterface @l_pathFinderGraphVisitorFactoryInterface))
  this)

(defn jnew_2 [p_pathFinderGraphVisitorFactoryInterface p_max ]
  (let [o (JR/alloc 'PathFindingInfoFactory)] (jinit_2 o p_pathFinderGraphVisitorFactoryInterface p_max) o))

    
(defn jm_getInstancePathFindingInfo_2 [this p_geographicMapInterface p_mapArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_mapArray (volatile! p_mapArray) l_pathFindingInfo (volatile! nil)]
        (vreset! l_pathFindingInfo (PathFindingInfo/jnew_3 (JR/invoke (JR/fget this :pathFindingInfo) :jm_getPathFindingNodeCostInfoFactoryInterface_0) (BasicArrayListS/jnew_1 1) (BasicArrayListS/jnew_1 1)))
        (JR/invoke (JR/scall 'RaceTrackRoadsGeographicMapCellHistoryFactory :jm_getInstance_0) :jm_init_0)
        (JR/invoke this :jm_init_3 @l_geographicMapInterface @l_pathFindingInfo @l_mapArray)
        (JR/invoke (JR/fget this :basicGeographicMapPathFinder) :jm_init_3 @l_geographicMapInterface (JR/fget this :basicGeographicMapGraph) (JR/invoke (JR/fget this :pathFinderGraphVisitorFactoryInterface) :jm_getInstance_1 @l_geographicMapInterface))
        (JR/invoke @l_pathFindingInfo :jm_setPathFinder_1 (JR/fget this :basicGeographicMapPathFinder))
        @l_pathFindingInfo))
(JR/signature 'PathFindingInfoFactory :jm_getInstancePathFindingInfo_2 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[[I" 'jm_getInstancePathFindingInfo_2)

    
(defn jm_init_3 [this p_geographicMapInterface p_pathFindingInfo p_mapArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_mapArray (volatile! p_mapArray)]
        (JR/invoke-super 'BasePathFindingInfoFactory this :jm_init_3 @l_geographicMapInterface @l_pathFindingInfo @l_mapArray)
        (JR/invoke this :jm_buildPathFindingNodes_3 @l_geographicMapInterface @l_pathFindingInfo @l_mapArray)))
(JR/signature 'PathFindingInfoFactory :jm_init_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;[[I" 'jm_init_3)

    
(defn jm_buildPathFindingNodesForCellPosition_4 [this p_geographicMapInterface p_pathFindingInfo p_mapArray p_cellPosition]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_mapArray (volatile! p_mapArray) l_cellPosition (volatile! p_cellPosition) l_geographicMapCellPositionFactory (volatile! nil) l_cellTypeId (volatile! nil) l_geographicMapCellType (volatile! nil) l_raceTrackGeographicMapCellType (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_pathFindingNodeCostInfoFactoryInterface (volatile! nil) l_basicGeographicMapUtil (volatile! nil) l_row (volatile! nil) l_column (volatile! nil) l_goingToGeographicMapCellPosition (volatile! nil) l_costFromStart (volatile! nil) l_costToEnd (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_cellTypeId (JR/aget* (JR/aget* @l_mapArray (JR/invoke @l_cellPosition :jm_getRow_0)) (JR/invoke @l_cellPosition :jm_getColumn_0)))
        (vreset! l_geographicMapCellType (JR/invoke (JR/scall 'GeographicMapCellTypeFactory :jm_getInstance_0) :jm_get_1 (JR/invoke @l_geographicMapInterface :jm_getCellTypeFromMapCellTypeInt_1 @l_cellTypeId)))
        (vreset! l_raceTrackGeographicMapCellType @l_geographicMapCellType)
        (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_pathFindingNodeCostInfoFactoryInterface (JR/invoke @l_pathFindingInfo :jm_getPathFindingNodeCostInfoFactoryInterface_0))
        (vreset! l_basicGeographicMapUtil (JR/scall 'BasicGeographicMapUtil :jm_getInstance_0))
        (vreset! l_row 0)
        (vreset! l_column 0)
        (vreset! l_goingToGeographicMapCellPosition nil)
        (vreset! l_costFromStart 0)
        (vreset! l_costToEnd 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :MAX_DIRECTIONS)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_row (JR/invoke @l_basicGeographicMapUtil :jm_getBorderingRow_2 @l_index @l_cellPosition))
            (vreset! l_column (JR/invoke @l_basicGeographicMapUtil :jm_getBorderingColumn_2 @l_index @l_cellPosition))
            (if (and (and (and (< @l_row (JR/invoke @l_allBinaryTiledLayer :jm_getRows_0)) (< @l_column (JR/invoke @l_allBinaryTiledLayer :jm_getColumns_0))) (>= @l_row 0)) (>= @l_column 0))
                (do
                (vreset! l_goingToGeographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row))
                (vreset! l_costFromStart (JR/invoke @l_raceTrackGeographicMapCellType :jm_getTravelCost_0))
                (vreset! l_costToEnd @l_costFromStart)
                (JR/invoke @l_pathFindingNodeCostInfoFactoryInterface :jm_create_5 @l_geographicMapInterface @l_goingToGeographicMapCellPosition @l_cellPosition @l_costFromStart @l_costToEnd)))))))
(JR/signature 'PathFindingInfoFactory :jm_buildPathFindingNodesForCellPosition_4 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;[[ILorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_buildPathFindingNodesForCellPosition_4)

    
(defn jm_buildPathFindingNodes_3 [this p_geographicMapInterface p_pathFindingInfo p_mapArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_mapArray (volatile! p_mapArray) l_geographicMapCellPositionFactory (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_totalColumns (volatile! nil) l_totalRows (volatile! nil) l_row (volatile! nil) l_column (volatile! nil)]
        (vreset! l_geographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_totalColumns (JR/invoke @l_allBinaryTiledLayer :jm_getColumns_0))
        (vreset! l_totalRows (JR/invoke @l_allBinaryTiledLayer :jm_getRows_0))
        (do (vreset! l_column 0)
            (JR/jfor false false (< @l_column @l_totalColumns) (do (JR/vinc l_column 1 :int false))
            (do (vreset! l_row 0)
                (JR/jfor false false (< @l_row @l_totalRows) (do (JR/vinc l_row 1 :int false))
                (JR/invoke this :jm_buildPathFindingNodesForCellPosition_4 @l_geographicMapInterface @l_pathFindingInfo @l_mapArray (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row))))))))
(JR/signature 'PathFindingInfoFactory :jm_buildPathFindingNodes_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;[[I" 'jm_buildPathFindingNodes_3)



