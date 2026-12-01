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
;; package org.allbinary.media.graphics.geography.map.racetrack

(ns BasePathFindingInfoFactory (:require-macros [JR]))

(JR/register 'BasePathFindingInfoFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BasePathFindingInfoFactory)] (jinit_0 o) o))

    
(defn jm_init_3 [this p_geographicMapInterface p_pathFindingInfo p_mapArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_mapArray (volatile! p_mapArray)]
        nil
        (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0) :jm_visit_1 (let [jlocal (BasePathFindingInfoFactory_RaceTrackGeographicMapCellPositionFactoryInitVisitor/jnew_4 this @l_geographicMapInterface @l_pathFindingInfo @l_mapArray)] (JR/fset jlocal :jcap_geographicMapInterface @l_geographicMapInterface) (JR/fset jlocal :jcap_pathFindingInfo @l_pathFindingInfo) (JR/fset jlocal :jcap_mapArray @l_mapArray) jlocal))))
(JR/signature 'BasePathFindingInfoFactory :jm_init_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;[[I" 'jm_init_3)

    
(defn jm_addStartPathFindingNode_2 [this p_pathFindingInfo p_startGeographicMapCellPosition]
  (let [ l_pathFindingInfo (volatile! p_pathFindingInfo) l_startGeographicMapCellPosition (volatile! p_startGeographicMapCellPosition)]
        (JR/invoke @l_pathFindingInfo :jm_addStartPathFindingNode_1 (PathFindingNode/jnew_2 (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT) @l_startGeographicMapCellPosition))))
(JR/signature 'BasePathFindingInfoFactory :jm_addStartPathFindingNode_2 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_addStartPathFindingNode_2)

    
(defn jm_addEndPathFindingNode_2 [this p_pathFindingInfo p_endGeographicMapCellPosition]
  (let [ l_pathFindingInfo (volatile! p_pathFindingInfo) l_endGeographicMapCellPosition (volatile! p_endGeographicMapCellPosition)]
        (JR/invoke @l_pathFindingInfo :jm_addEndPathFindingNode_1 (PathFindingNode/jnew_2 (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT) @l_endGeographicMapCellPosition))))
(JR/signature 'BasePathFindingInfoFactory :jm_addEndPathFindingNode_2 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_addEndPathFindingNode_2)

    
(defn jm_getInstancePathFindingInfo_2 [this p_geographicMapInterface p_graphArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_graphArray (volatile! p_graphArray)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'BasePathFindingInfoFactory :jm_getInstancePathFindingInfo_2 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[[I" 'jm_getInstancePathFindingInfo_2)



(ns BasePathFindingInfoFactory_RaceTrackGeographicMapCellPositionFactoryInitVisitor (:require-macros [JR]))

(JR/register 'BasePathFindingInfoFactory_RaceTrackGeographicMapCellPositionFactoryInitVisitor nil '[GeographicMapCellPositionFactoryInitVisitorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :startLineId 0)
  (JR/fdefault this :finishLineId 0)
  (JR/fdefault this :pathFindingInfoFactory nil)
  (JR/fdefault this :geographicMapInterface nil)
  (JR/fdefault this :pathFindingInfo nil)
  (JR/fdefault this :mapArray nil)
  this)

            
(defn jinit_4 [this p_pathFindingInfoFactory p_geographicMapInterface p_pathFindingInfo p_mapArray]
  (let [ l_pathFindingInfoFactory (volatile! p_pathFindingInfoFactory) l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_mapArray (volatile! p_mapArray) l_raceTrackGeographicMapCellTypeFactory (volatile! nil)]
    nil (jinitfields this)
                (JR/fset this :pathFindingInfoFactory @l_pathFindingInfoFactory)
                (JR/fset this :geographicMapInterface @l_geographicMapInterface)
                (JR/fset this :pathFindingInfo @l_pathFindingInfo)
                (JR/fset this :mapArray @l_mapArray)
                (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellTypeFactory_0))
                (JR/fset this :startLineId (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_getStartType_0))
                (JR/fset this :finishLineId (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_getEndType_0)))
  this)

(defn jnew_4 [p_pathFindingInfoFactory p_geographicMapInterface p_pathFindingInfo p_mapArray ]
  (let [o (JR/alloc 'BasePathFindingInfoFactory_RaceTrackGeographicMapCellPositionFactoryInitVisitor)] (jinit_4 o p_pathFindingInfoFactory p_geographicMapInterface p_pathFindingInfo p_mapArray) o))

            
(defn jm_visit_2 [this p_tiledLayer p_cellPosition]
  (let [ l_tiledLayer (volatile! p_tiledLayer) l_cellPosition (volatile! p_cellPosition) l_row (volatile! nil) l_column (volatile! nil) l_cellTypeId (volatile! nil) l_geographicCellType (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil) l_geographicMapCellTypeFactory (volatile! nil) l_commonSeps (volatile! nil) l_e (volatile! nil)]
                (vreset! l_row (JR/invoke @l_cellPosition :jm_getRow_0))
                (vreset! l_column (JR/invoke @l_cellPosition :jm_getColumn_0))
                (try (do
                    (vreset! l_cellTypeId (JR/aget* (JR/aget* (JR/fget this :mapArray) @l_row) @l_column))
                    (vreset! l_geographicCellType (JR/invoke (JR/fget this :geographicMapInterface) :jm_getCellTypeFromMapCellTypeInt_1 @l_cellTypeId))
                    (if (== @l_geographicCellType (JR/fget this :startLineId))
                        (do
                        (JR/invoke (JR/fget this :pathFindingInfoFactory) :jm_addStartPathFindingNode_2 (JR/fget this :pathFindingInfo) @l_cellPosition)))
                    (if (== @l_geographicCellType (JR/fget this :finishLineId))
                        (do
                        (if (== @l_geographicCellType (JR/fget this :startLineId))
                            (do
                            (JR/invoke (JR/fget this :pathFindingInfoFactory) :jm_addEndPathFindingNode_2 (JR/fget this :pathFindingInfo) (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getGeographicMapCellPositionFactoryInterface_0) :jm_getInstance_7 (JR/fget this :geographicMapInterface) (JR/invoke @l_cellPosition :jm_getColumn_0) (JR/invoke @l_cellPosition :jm_getRow_0) (JR/invoke @l_tiledLayer :jm_getColumns_0) (JR/invoke @l_tiledLayer :jm_getRows_0) (JR/invoke @l_tiledLayer :jm_getCellWidth_0) (JR/invoke @l_tiledLayer :jm_getCellHeight_0))))
                            (do
                            (JR/invoke (JR/fget this :pathFindingInfoFactory) :jm_addEndPathFindingNode_2 (JR/fget this :pathFindingInfo) @l_cellPosition)))))
                    (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/invoke (JR/fget this :geographicMapInterface) :jm_getGeographicMapCellTypeFactory_0))
                    (vreset! l_geographicMapCellTypeFactory (JR/scall 'GeographicMapCellTypeFactory :jm_getInstance_0))
                    (if (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_isPath_1 (JR/invoke @l_geographicMapCellTypeFactory :jm_get_1 @l_geographicCellType))
                        (do
                        (JR/invoke (JR/scall 'RaceTrackRoadsGeographicMapCellHistoryFactory :jm_getInstance_0) :jm_track_1 @l_cellPosition))
                        (do
                        nil)))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
                    (JR/invoke (JR/fget (JR/fget this :pathFindingInfoFactory) :logUtil) :jm_put_4 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_OPEN)) :jm_appendint_1 @l_row) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_CLOSE)) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_OPEN)) :jm_appendint_1 @l_column) :jm_append_1 "] in [") :jm_appendint_1 (JR/alen (JR/fget this :mapArray))) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_CLOSE)) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_OPEN)) :jm_appendint_1 (JR/alen (JR/aget* (JR/fget this :mapArray) 0))) :jm_append_1 (JR/fget @l_commonSeps :BRACKET_CLOSE))) this "visit" @l_e)
                    (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'BasePathFindingInfoFactory_RaceTrackGeographicMapCellPositionFactoryInitVisitor :jm_visit_2 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_visit_2)



