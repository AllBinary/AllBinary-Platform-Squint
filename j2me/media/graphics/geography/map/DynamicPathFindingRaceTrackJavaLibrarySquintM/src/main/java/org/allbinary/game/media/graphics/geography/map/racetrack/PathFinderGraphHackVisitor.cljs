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

(ns PathFinderGraphHackVisitor (:require-macros [JR]))

(JR/register 'PathFinderGraphHackVisitor 'BasePathFinderGraphVisitor '[])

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

    
(defn jinit_4 [this p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_edgeMinimum (volatile! p_edgeMinimum) l_minPathWeight (volatile! p_minPathWeight) l_maxPathWeight (volatile! p_maxPathWeight)]
        (BasePathFinderGraphVisitor/jinit_4 this @l_geographicMapInterface @l_edgeMinimum @l_minPathWeight @l_maxPathWeight) (jinitfields this))
  this)

(defn jnew_4 [p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight ]
  (let [o (JR/alloc 'PathFinderGraphHackVisitor)] (jinit_4 o p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight) o))

    
(defn jm_visit_3 [this p_graph p_startPathFindingNodeList p_endPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList)]
        (JR/invoke this :jm_fixStart_2 @l_graph @l_startPathFindingNodeList)
        (JR/invoke this :jm_fixEnd_2 @l_graph @l_endPathFindingNodeList)
        (JR/invoke this :jm_fixOverPassEdges_1 @l_graph)))
(JR/signature 'PathFinderGraphHackVisitor :jm_visit_3 "Lorg/jgrapht/graph/SimpleWeightedGraph;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_visit_3)

    
(defn jm_fixStart_2 [this p_graph p_startPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_geographicMapCellPositionFactory (volatile! nil) l_tiledLayer (volatile! nil) l_startPathFindingNode (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_column (volatile! nil) l_row (volatile! nil) l_nextRow (volatile! nil) l_geographicMapCellPositionNeighbor (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapCellPositionFactory (JR/invoke (JR/fget this :geographicMapInterface) :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_tiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_startPathFindingNodeList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_startPathFindingNode (JR/invoke @l_startPathFindingNodeList :jm_get_1 @l_index))
            (vreset! l_geographicMapCellPosition (JR/fget @l_startPathFindingNode :geographicMapCellPosition))
            (vreset! l_column (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0))
            (vreset! l_row (JR/invoke @l_geographicMapCellPosition :jm_getRow_0))
            (vreset! l_nextRow (int (JR/unchecked-add @l_row 1)))
            (if (JR/invoke @l_tiledLayer :jm_isOnTileLayer_2 @l_column @l_nextRow)
                (do
                (vreset! l_geographicMapCellPositionNeighbor (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column @l_nextRow))
                (JR/invoke @l_graph :jm_removeEdge_2 @l_geographicMapCellPosition @l_geographicMapCellPositionNeighbor)))))))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixStart_2 "Lorg/jgrapht/graph/SimpleWeightedGraph;Lorg/allbinary/util/BasicArrayList;" 'jm_fixStart_2)

    
(defn jm_fixEnd_2 [this p_graph p_endPathFindingNodeList]
  (let [ l_graph (volatile! p_graph) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_geographicMapCellPositionFactory (volatile! nil) l_tiledLayer (volatile! nil) l_endPathFindingNode (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_column (volatile! nil) l_row (volatile! nil) l_nextRow (volatile! nil) l_geographicMapCellPositionNeighbor (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapCellPositionFactory (JR/invoke (JR/fget this :geographicMapInterface) :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_tiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_endPathFindingNodeList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_endPathFindingNode (JR/invoke @l_endPathFindingNodeList :jm_get_1 @l_index))
            (vreset! l_geographicMapCellPosition (JR/fget @l_endPathFindingNode :geographicMapCellPosition))
            (JR/invoke @l_graph :jm_addVertex_1 @l_geographicMapCellPosition)
            (vreset! l_column (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0))
            (vreset! l_row (JR/invoke @l_geographicMapCellPosition :jm_getRow_0))
            (vreset! l_nextRow (int (JR/unchecked-add @l_row 1)))
            (if (JR/invoke @l_tiledLayer :jm_isOnTileLayer_2 @l_column @l_nextRow)
                (do
                (vreset! l_geographicMapCellPositionNeighbor (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column @l_nextRow))
                (JR/invoke @l_graph :jm_addEdge_2 @l_geographicMapCellPosition @l_geographicMapCellPositionNeighbor)))))))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixEnd_2 "Lorg/jgrapht/graph/SimpleWeightedGraph;Lorg/allbinary/util/BasicArrayList;" 'jm_fixEnd_2)

    
(defn jm_fixOverPassEdges_1 [this p_graph]
  (let [ l_graph (volatile! p_graph) l_geographicMapCellPositionFactory (volatile! nil) l_raceTrackGeographicMap (volatile! nil) l_CellPositionArray (volatile! nil) l_overPassGeographicMapCellPosition (volatile! nil) l_underPassGeographicMapCellPosition (volatile! nil) l_rightUnderPassGeographicMapCellPosition (volatile! nil) l_leftUnderPassGeographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapCellPositionFactory (JR/invoke (JR/fget this :geographicMapInterface) :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_raceTrackGeographicMap (JR/fget this :geographicMapInterface))
        (vreset! l_CellPositionArray (JR/invoke (JR/invoke @l_raceTrackGeographicMap :jm_getRaceTrackData_0) :jm_getOverPassGeographicMapCellPositionArray_0))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen @l_CellPositionArray) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_overPassGeographicMapCellPosition (JR/aget* @l_CellPositionArray @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Fixing Over Pass: ") (JR/s (JR/invoke @l_overPassGeographicMapCellPosition :jm_getColumn_0)))) (JR/s ", "))) (JR/s (JR/invoke @l_overPassGeographicMapCellPosition :jm_getRow_0))) this "fixOverPassEdges")
            (vreset! l_underPassGeographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (JR/invoke @l_overPassGeographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_overPassGeographicMapCellPosition :jm_getRow_0)))
            (vreset! l_rightUnderPassGeographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (int (JR/unchecked-add (JR/invoke @l_overPassGeographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_overPassGeographicMapCellPosition :jm_getRow_0)))
            (vreset! l_leftUnderPassGeographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (int (JR/unchecked-subtract (JR/invoke @l_overPassGeographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_overPassGeographicMapCellPosition :jm_getRow_0)))
            (JR/invoke @l_graph :jm_removeEdge_2 @l_underPassGeographicMapCellPosition @l_rightUnderPassGeographicMapCellPosition)
            (JR/invoke @l_graph :jm_removeEdge_2 @l_underPassGeographicMapCellPosition @l_leftUnderPassGeographicMapCellPosition)
            (JR/invoke @l_graph :jm_addVertex_1 @l_overPassGeographicMapCellPosition)
            (JR/invoke @l_graph :jm_addEdge_2 @l_overPassGeographicMapCellPosition @l_rightUnderPassGeographicMapCellPosition)
            (JR/invoke @l_graph :jm_addEdge_2 @l_overPassGeographicMapCellPosition @l_leftUnderPassGeographicMapCellPosition)))))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixOverPassEdges_1 "Lorg/jgrapht/graph/SimpleWeightedGraph;" 'jm_fixOverPassEdges_1)

    
(defn jm_fixPath_3 [this p_startPathFindingNodeList p_endPathFindingNodeList p_pathList]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_pathList (volatile! p_pathList) l_endPathFindingNode (volatile! nil) l_startPathFindingNode (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_startPathFindingNodeList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_endPathFindingNode (JR/invoke @l_endPathFindingNodeList :jm_get_1 @l_index))
            (vreset! l_startPathFindingNode (JR/invoke @l_startPathFindingNodeList :jm_get_1 @l_index))
            (if (JR/invoke (JR/scall 'BasicGeographicMapUtil :jm_getInstance_0) :jm_isSameCellPosition_2 (JR/fget @l_startPathFindingNode :geographicMapCellPosition) (JR/fget @l_endPathFindingNode :geographicMapCellPosition))
                (do
                (if (JR/invoke @l_pathList :jm_remove_1 (JR/fget @l_endPathFindingNode :geographicMapCellPosition))
                    (do
                    (JR/invoke @l_pathList :jm_remove_1 (JR/fget @l_startPathFindingNode :geographicMapCellPosition))
                    (JR/invoke @l_pathList :jm_addAt_2 0 (JR/fget @l_startPathFindingNode :geographicMapCellPosition))))))))
        (JR/invoke this :jm_removeOverPassEdges_1 @l_pathList)))
(JR/signature 'PathFinderGraphHackVisitor :jm_fixPath_3 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_fixPath_3)

    
(defn jm_removeOverPassEdges_1 [this p_pathList]
  (let [ l_pathList (volatile! p_pathList) l_geographicMapCellPositionFactory (volatile! nil) l_raceTrackGeographicMap (volatile! nil) l_CellPositionArray (volatile! nil) l_overPassGeographicMapCellPosition (volatile! nil) l_underPassGeographicMapCellPosition (volatile! nil) l_indexOf (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapCellPositionFactory (JR/invoke (JR/fget this :geographicMapInterface) :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_raceTrackGeographicMap (JR/fget this :geographicMapInterface))
        (vreset! l_CellPositionArray (JR/invoke (JR/invoke @l_raceTrackGeographicMap :jm_getRaceTrackData_0) :jm_getOverPassGeographicMapCellPositionArray_0))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen @l_CellPositionArray) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_overPassGeographicMapCellPosition (JR/aget* @l_CellPositionArray @l_index))
            (vreset! l_underPassGeographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (JR/invoke @l_overPassGeographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_overPassGeographicMapCellPosition :jm_getRow_0)))
            (vreset! l_indexOf (JR/invoke @l_pathList :jm_indexOf_1 @l_overPassGeographicMapCellPosition))
            (if (not (== @l_indexOf (int (JR/unchecked-negate (JR/c2i 1)))))
                (do
                (JR/invoke @l_pathList :jm_set_2 @l_indexOf @l_underPassGeographicMapCellPosition)))))))
(JR/signature 'PathFinderGraphHackVisitor :jm_removeOverPassEdges_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_removeOverPassEdges_1)

    
(defn jm_isValid_1 [this p_graphPath]
  (let [ l_graphPath (volatile! p_graphPath)]
        (if (and (and (> (JR/invoke (JR/invoke @l_graphPath :jm_getEdgeList_0) :jm_size_0) (JR/fget this :edgeMinimum)) (< (JR/invoke @l_graphPath :jm_getWeight_0) (JR/fget this :maxPathWeight))) (> (JR/invoke @l_graphPath :jm_getWeight_0) (JR/fget this :minPathWeight)))
            (do
            true)
            (do
            false))))
(JR/signature 'PathFinderGraphHackVisitor :jm_isValid_1 "Lorg/jgrapht/GraphPath;" 'jm_isValid_1)



