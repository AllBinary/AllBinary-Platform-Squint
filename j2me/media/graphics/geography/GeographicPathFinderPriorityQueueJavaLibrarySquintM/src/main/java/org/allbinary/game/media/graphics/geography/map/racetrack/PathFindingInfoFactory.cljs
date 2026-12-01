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

;;1.4.2
(ns PathFindingInfoFactory (:require-macros [JR]))

(JR/register 'PathFindingInfoFactory 'BasePathFindingInfoFactory '[])

(def jsv_instance (atom nil))
(def jsv_MAX (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))
(defn jstatic_MAX [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX)
(defn jstatic_set_MAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PathFindingInfoFactory/jnew_0))
    (reset! jsv_MAX 32768)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :pathFindingInfo nil)
  (JR/fdefault this :pathFinder nil)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PathFindingInfoFactory/jstatic_instance)))

    
(defn jm_initMax_1 [p_max]
  (let [this nil l_max (volatile! p_max)]
        (PathFindingInfoFactory/jstatic_set_MAX @l_max)))

    
(defn jinit_0 [this]
  (let []
    (BasePathFindingInfoFactory/jinit_0 this) (jinitfields this)
        (JR/fset this :pathFindingInfo (PathFindingInfo/jnew_3 (PathFindingNodeCostInfoFactory/jnew_1 (PathFindingInfoFactory/jstatic_MAX)) (BasicArrayListS/jnew_1 1) (BasicArrayListS/jnew_1 1)))
        (JR/fset this :pathFinder (PathFinder/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PathFindingInfoFactory)] (jinit_0 o) o))

    
(defn jm_getInstancePathFindingInfo_2 [this p_geographicMapInterface p_mapArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_mapArray (volatile! p_mapArray) l_pathFindingInfo (volatile! nil)]
        (vreset! l_pathFindingInfo (PathFindingInfo/jnew_3 (JR/invoke (JR/fget this :pathFindingInfo) :jm_getPathFindingNodeCostInfoFactoryInterface_0) (BasicArrayListS/jnew_1 1) (BasicArrayListS/jnew_1 1)))
        (JR/invoke (JR/scall 'RaceTrackRoadsGeographicMapCellHistoryFactory :jm_getInstance_0) :jm_init_0)
        (JR/invoke this :jm_init_3 @l_geographicMapInterface @l_pathFindingInfo @l_mapArray)
        (JR/invoke (JR/fget this :pathFinder) :jm_init_1 @l_geographicMapInterface)
        (JR/invoke @l_pathFindingInfo :jm_setPathFinder_1 (JR/fget this :pathFinder))
        @l_pathFindingInfo))
(JR/signature 'PathFindingInfoFactory :jm_getInstancePathFindingInfo_2 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[[I" 'jm_getInstancePathFindingInfo_2)

    
(defn jm_init_3 [this p_geographicMapInterface p_pathFindingInfo p_mapArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_mapArray (volatile! p_mapArray)]
        (JR/invoke-super 'BasePathFindingInfoFactory this :jm_init_3 @l_geographicMapInterface @l_pathFindingInfo @l_mapArray)
        (JR/invoke this :jm_buildPathFindingNodes_3 @l_geographicMapInterface @l_pathFindingInfo @l_mapArray)))
(JR/signature 'PathFindingInfoFactory :jm_init_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;[[I" 'jm_init_3)

    
(defn jm_buildPathFindingNodesForCellPosition_4 [this p_geographicMapInterface p_pathFindingInfo p_mapArray p_cellPosition]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_mapArray (volatile! p_mapArray) l_cellPosition (volatile! p_cellPosition)]
        nil))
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



