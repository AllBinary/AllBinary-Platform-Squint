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
;; package org.allbinary.media.graphics.geography.pathfinding

(ns PathFinder (:require-macros [JR]))

(JR/register 'PathFinder 'GeographicPathFinderBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicArrayListUtil nil)
  (JR/fdefault this :mathUtil nil)
  (JR/fdefault this :openPriorityQueue nil)
  (JR/fdefault this :closedSet nil)
  (JR/fdefault this :geographicMapInterface nil)
  (JR/fdefault this :costArray nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
    (JR/fset this :mathUtil (JR/scall 'MathUtil :jm_getInstance_0))
    (JR/fset this :openPriorityQueue (ABPriorityQueue/jnew_0))
    (JR/fset this :closedSet (ABHashSet/jnew_0))
    (JR/fset this :geographicMapInterface (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    (JR/fset this :costArray (JR/sget 'PathFindingNodeCost "NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY"))
  this)

(defn jinit_0 [this]
  (GeographicPathFinderBase/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PathFinder)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_tiledLayer (volatile! nil) l_basicGeographicMapCellPositionFactory (volatile! nil) l_node (volatile! nil) l_sizeX (volatile! nil) l_sizeY (volatile! nil) l_geographicMapCellType (volatile! nil) l_raceTrackGeographicMapCellType (volatile! nil) l_row (volatile! nil) l_column (volatile! nil)]
        (JR/fset this :geographicMapInterface @l_geographicMapInterface)
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (JR/fset this :costArray (JR/anew "Object" 2 (JR/invoke @l_tiledLayer :jm_getColumns_0) (JR/invoke @l_tiledLayer :jm_getRows_0)))
        (vreset! l_basicGeographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_node nil)
        (vreset! l_sizeX (JR/alen (JR/fget this :costArray)))
        (vreset! l_sizeY (JR/alen (JR/aget* (JR/fget this :costArray) 0)))
        (do (vreset! l_column 0)
            (JR/jfor false false (< @l_column @l_sizeX) (do (JR/vinc l_column 1 :int false))
            (do (vreset! l_row 0)
                (JR/jfor false false (< @l_row @l_sizeY) (do (JR/vinc l_row 1 :int false))
                (vreset! l_geographicMapCellType (JR/invoke @l_geographicMapInterface :jm_getCellTypeAt_1 (JR/invoke @l_basicGeographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row)))
                (vreset! l_raceTrackGeographicMapCellType @l_geographicMapCellType)
                (vreset! l_node (PathFindingNodeCost/jnew_3 (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT) (JR/invoke @l_basicGeographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row) (PathFindingNodeCostInfo/jnew_2 (JR/invoke @l_raceTrackGeographicMapCellType :jm_getTravelCost_0) (int (JR/unchecked-negate (JR/c2i 1))))))
                (JR/aset* (JR/aget* (JR/fget this :costArray) @l_column) @l_row @l_node)))))))
(JR/signature 'PathFinder :jm_init_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_init_1)

    
(defn jm_searchTotalPath_3 [this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_totalPaths (volatile! p_totalPaths) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke this :jm_search_2 (JR/invoke @l_startPathFindingNodeList :jm_get_1 0) (JR/invoke @l_endPathFindingNodeList :jm_get_1 0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "search" @l_e)
            (JR/jreturn (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))) :else (throw jt))))))))
(JR/signature 'PathFinder :jm_searchTotalPath_3 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;I" 'jm_searchTotalPath_3)

    
(defn jm_searchTotalPathN_4 [this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths p_multipassState]
  (let [ l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList) l_totalPaths (volatile! p_totalPaths) l_multipassState (volatile! p_multipassState)](JR/method
        (if (== (JR/fget @l_multipassState :step) 0)
            (do
            (JR/finc @l_multipassState :step 1 :int false))
            (if (== (JR/fget @l_multipassState :step) 1)
            (do
            (JR/invoke this :jm_searchStart_3 (JR/invoke @l_startPathFindingNodeList :jm_get_1 0) (JR/invoke @l_endPathFindingNodeList :jm_get_1 0) @l_multipassState))
            (if (== (JR/fget @l_multipassState :step) 2)
            (do
            (JR/jreturn (JR/invoke this :jm_searchN_3 (JR/invoke @l_startPathFindingNodeList :jm_get_1 0) (JR/invoke @l_endPathFindingNodeList :jm_get_1 0) @l_multipassState))))))
        (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))))
(JR/signature 'PathFinder :jm_searchTotalPathN_4 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;ILorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_searchTotalPathN_4)

    
(defn jm_search_2 [this p_startPathFindingNode p_endPathFindingNode]
  (let [ l_startPathFindingNode (volatile! p_startPathFindingNode) l_endPathFindingNode (volatile! p_endPathFindingNode) l_list (volatile! nil) l_pathList (volatile! nil)]
        (vreset! l_list (JR/invoke this :jm_findPath_2 (JR/fget @l_startPathFindingNode :geographicMapCellPosition) (JR/fget @l_endPathFindingNode :geographicMapCellPosition)))
        (vreset! l_pathList (BasicArrayListD/jnew_0))
        (JR/invoke @l_pathList :jm_add_1 @l_list)
        @l_pathList))
(JR/signature 'PathFinder :jm_search_2 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;" 'jm_search_2)

    
(defn jm_searchStart_3 [this p_startPathFindingNode p_endPathFindingNode p_multipassState]
  (let [ l_startPathFindingNode (volatile! p_startPathFindingNode) l_endPathFindingNode (volatile! p_endPathFindingNode) l_multipassState (volatile! p_multipassState)]
        (JR/invoke this :jm_findPathStart_3 (JR/fget @l_startPathFindingNode :geographicMapCellPosition) (JR/fget @l_endPathFindingNode :geographicMapCellPosition) @l_multipassState)))
(JR/signature 'PathFinder :jm_searchStart_3 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;Lorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_searchStart_3)

    
(defn jm_searchN_3 [this p_startPathFindingNode p_endPathFindingNode p_multipassState]
  (let [ l_startPathFindingNode (volatile! p_startPathFindingNode) l_endPathFindingNode (volatile! p_endPathFindingNode) l_multipassState (volatile! p_multipassState) l_list (volatile! nil) l_pathList (volatile! nil)](JR/method
        (vreset! l_list (JR/invoke this :jm_findPathEnd_3 (JR/fget @l_startPathFindingNode :geographicMapCellPosition) (JR/fget @l_endPathFindingNode :geographicMapCellPosition) @l_multipassState))
        (if (nil? @l_list)
            (do
            (JR/jreturn (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))))
        (vreset! l_pathList (BasicArrayListD/jnew_0))
        (JR/invoke @l_pathList :jm_add_1 @l_list)
        (JR/fset @l_multipassState :iteration 0)
        (JR/fset @l_multipassState :step 0)
        @l_pathList)))
(JR/signature 'PathFinder :jm_searchN_3 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;Lorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_searchN_3)

    
(defn jm_findPath_2 [this p_start p_target]
  (let [ l_start (volatile! p_start) l_target (volatile! p_target) l_discoveryCalculation (volatile! nil) l_node (volatile! nil) l_targetColumn (volatile! nil) l_targetRow (volatile! nil) l_sizeX (volatile! nil) l_sizeY (volatile! nil) l_row (volatile! nil) l_column (volatile! nil) l_startNode (volatile! nil) l_geographicMapInterface (volatile! nil) l_basicGeographicMapCellPositionFactory (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_targetNode (volatile! nil) l_current (volatile! nil) l_neighbor (volatile! nil) l_neighborInfo (volatile! nil) l_calculatedCost (volatile! nil)](JR/method
        (JR/invoke (JR/fget this :openPriorityQueue) :jm_clear_0)
        (JR/invoke (JR/fget this :closedSet) :jm_clear_0)
        (vreset! l_discoveryCalculation 0)
        (vreset! l_node nil)
        (vreset! l_targetColumn (JR/invoke @l_target :jm_getColumn_0))
        (vreset! l_targetRow (JR/invoke @l_target :jm_getRow_0))
        (vreset! l_sizeX (JR/alen (JR/fget this :costArray)))
        (vreset! l_sizeY (JR/alen (JR/aget* (JR/fget this :costArray) 0)))
        (do (vreset! l_column 0)
            (JR/jfor false false (< @l_column @l_sizeX) (do (JR/vinc l_column 1 :int false))
            (do (vreset! l_row 0)
                (JR/jfor false false (< @l_row @l_sizeY) (do (JR/vinc l_row 1 :int false))
                (vreset! l_discoveryCalculation (JR/unchecked-add (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (int (JR/unchecked-subtract @l_column @l_targetColumn))) (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (int (JR/unchecked-subtract @l_row @l_targetRow)))))
                (vreset! l_node (JR/aget* (JR/aget* (JR/fget this :costArray) @l_column) @l_row))
                (JR/fset (JR/fget @l_node :pathFindingNodeCostInfoP) :totalCostP 0)
                (JR/fset (JR/fget @l_node :pathFindingNodeCostInfoP) :costToEndP @l_discoveryCalculation)))))
        (vreset! l_startNode (JR/aget* (JR/aget* (JR/fget this :costArray) (JR/invoke @l_start :jm_getColumn_0)) (JR/invoke @l_start :jm_getRow_0)))
        (JR/invoke (JR/fget this :openPriorityQueue) :jm_add_1 @l_startNode)
        (vreset! l_geographicMapInterface (JR/fget this :geographicMapInterface))
        (vreset! l_basicGeographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_targetNode (JR/aget* (JR/aget* (JR/fget this :costArray) (JR/invoke @l_target :jm_getColumn_0)) (JR/invoke @l_target :jm_getRow_0)))
        (vreset! l_current nil)
        (JR/jdo false false (not (JR/invoke (JR/fget this :openPriorityQueue) :jm_isEmpty_0))
            (vreset! l_current (JR/invoke (JR/fget this :openPriorityQueue) :jm_poll_0))
            (JR/invoke (JR/fget this :closedSet) :jm_add_1 @l_current)
            (if (JR/invoke @l_current :jm_equals_1 @l_targetNode)
                (do
                (JR/jreturn (JR/invoke this :jm_extractPath_2 @l_start @l_current))))
            (vreset! l_neighbor nil)
            (vreset! l_neighborInfo nil)
            (vreset! l_calculatedCost 0)
            (do (vreset! l_column (int (JR/unchecked-subtract (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getColumn_0) 1)))
                (JR/jfor false false (< @l_column (int (JR/unchecked-add (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getColumn_0) 2))) (do (JR/vinc l_column 1 :int false))
                (do (vreset! l_row (int (JR/unchecked-subtract (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getRow_0) 1)))
                    (JR/jfor false true (< @l_row (int (JR/unchecked-add (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getRow_0) 2))) (do (JR/vinc l_row 1 :int false))
                    (if (and (and (and (and (> @l_column 0) (> @l_row 0)) (< @l_column (JR/invoke @l_allBinaryTiledLayer :jm_getColumns_0))) (< @l_row (JR/invoke @l_allBinaryTiledLayer :jm_getRows_0))) (JR/invoke @l_geographicMapInterface :jm_isOnMap_1 (JR/invoke @l_basicGeographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row)))
                        (do
                        (vreset! l_neighbor (JR/aget* (JR/aget* (JR/fget this :costArray) @l_column) @l_row))
                        (if (JR/invoke (JR/fget this :closedSet) :jm_contains_1 @l_neighbor)
                            (do
                            (JR/jcontinue)))
                        (vreset! l_neighborInfo (JR/fget @l_neighbor :pathFindingNodeCostInfoP))
                        (vreset! l_calculatedCost (JR/unchecked-add (JR/unchecked-add (JR/fget @l_neighborInfo :costToEndP) (JR/fget @l_neighborInfo :costFromStartP)) (JR/fget (JR/fget @l_current :pathFindingNodeCostInfoP) :totalCostP)))
                        (if (or (< @l_calculatedCost (JR/fget @l_neighborInfo :totalCostP)) (not (JR/invoke (JR/fget this :openPriorityQueue) :jm_contains_1 @l_neighbor)))
                            (do
                            (JR/fset @l_neighborInfo :totalCostP @l_calculatedCost)
                            (JR/fset @l_neighbor :parent @l_current)
                            (if (not (JR/invoke (JR/fget this :openPriorityQueue) :jm_contains_1 @l_neighbor))
                                (do
                                (if (JR/invoke @l_geographicMapInterface :jm_isOfFourDirections_2 (JR/fget @l_current :geographicMapCellPosition) (JR/fget @l_neighbor :geographicMapCellPosition))
                                    (do
                                    (JR/invoke (JR/fget this :openPriorityQueue) :jm_add_1 @l_neighbor))))))))))))))
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException)))))
(JR/signature 'PathFinder :jm_findPath_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_findPath_2)

    
(defn jm_findPathStart_3 [this p_start p_target p_multipassState]
  (let [ l_start (volatile! p_start) l_target (volatile! p_target) l_multipassState (volatile! p_multipassState) l_discoveryCalculation (volatile! nil) l_node (volatile! nil) l_targetColumn (volatile! nil) l_targetRow (volatile! nil) l_sizeX (volatile! nil) l_sizeY (volatile! nil) l_row (volatile! nil) l_column (volatile! nil) l_startNode (volatile! nil)]
        (JR/invoke (JR/fget this :openPriorityQueue) :jm_clear_0)
        (JR/invoke (JR/fget this :closedSet) :jm_clear_0)
        (vreset! l_discoveryCalculation 0)
        (vreset! l_node nil)
        (vreset! l_targetColumn (JR/invoke @l_target :jm_getColumn_0))
        (vreset! l_targetRow (JR/invoke @l_target :jm_getRow_0))
        (vreset! l_sizeX (JR/alen (JR/fget this :costArray)))
        (vreset! l_sizeY (JR/alen (JR/aget* (JR/fget this :costArray) 0)))
        (do (vreset! l_column 0)
            (JR/jfor false false (< @l_column @l_sizeX) (do (JR/vinc l_column 1 :int false))
            (do (vreset! l_row 0)
                (JR/jfor false false (< @l_row @l_sizeY) (do (JR/vinc l_row 1 :int false))
                (vreset! l_discoveryCalculation (JR/unchecked-add (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (int (JR/unchecked-subtract @l_column @l_targetColumn))) (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (int (JR/unchecked-subtract @l_row @l_targetRow)))))
                (vreset! l_node (JR/aget* (JR/aget* (JR/fget this :costArray) @l_column) @l_row))
                (JR/fset (JR/fget @l_node :pathFindingNodeCostInfoP) :totalCostP 0)
                (JR/fset (JR/fget @l_node :pathFindingNodeCostInfoP) :costToEndP @l_discoveryCalculation)))))
        (vreset! l_startNode (JR/aget* (JR/aget* (JR/fget this :costArray) (JR/invoke @l_start :jm_getColumn_0)) (JR/invoke @l_start :jm_getRow_0)))
        (JR/invoke (JR/fget this :openPriorityQueue) :jm_add_1 @l_startNode)
        (JR/finc @l_multipassState :step 1 :int false)))
(JR/signature 'PathFinder :jm_findPathStart_3 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_findPathStart_3)

    
(defn jm_findPathEnd_3 [this p_start p_target p_multipassState]
  (let [ l_start (volatile! p_start) l_target (volatile! p_target) l_multipassState (volatile! p_multipassState) l_geographicMapInterface (volatile! nil) l_basicGeographicMapCellPositionFactory (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_targetNode (volatile! nil) l_current (volatile! nil) l_total (volatile! nil) l_neighbor (volatile! nil) l_neighborInfo (volatile! nil) l_calculatedCost (volatile! nil) l_row (volatile! nil) l_column (volatile! nil)](JR/method
        (vreset! l_geographicMapInterface (JR/fget this :geographicMapInterface))
        (vreset! l_basicGeographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_targetNode (JR/aget* (JR/aget* (JR/fget this :costArray) (JR/invoke @l_target :jm_getColumn_0)) (JR/invoke @l_target :jm_getRow_0)))
        (vreset! l_current nil)
        (vreset! l_total 0)
        (JR/jdo false false (not (JR/invoke (JR/fget this :openPriorityQueue) :jm_isEmpty_0))
            (vreset! l_current (JR/invoke (JR/fget this :openPriorityQueue) :jm_poll_0))
            (JR/invoke (JR/fget this :closedSet) :jm_add_1 @l_current)
            (if (JR/invoke @l_current :jm_equals_1 @l_targetNode)
                (do
                (JR/jreturn (JR/invoke this :jm_extractPath_2 @l_start @l_current))))
            (vreset! l_neighbor nil)
            (vreset! l_neighborInfo nil)
            (vreset! l_calculatedCost 0)
            (do (vreset! l_column (int (JR/unchecked-subtract (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getColumn_0) 1)))
                (JR/jfor false false (< @l_column (int (JR/unchecked-add (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getColumn_0) 2))) (do (JR/vinc l_column 1 :int false))
                (do (vreset! l_row (int (JR/unchecked-subtract (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getRow_0) 1)))
                    (JR/jfor false true (< @l_row (int (JR/unchecked-add (JR/invoke (JR/fget @l_current :geographicMapCellPosition) :jm_getRow_0) 2))) (do (JR/vinc l_row 1 :int false))
                    (if (and (and (and (and (> @l_column 0) (> @l_row 0)) (< @l_column (JR/invoke @l_allBinaryTiledLayer :jm_getColumns_0))) (< @l_row (JR/invoke @l_allBinaryTiledLayer :jm_getRows_0))) (JR/invoke @l_geographicMapInterface :jm_isOnMap_1 (JR/invoke @l_basicGeographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row)))
                        (do
                        (vreset! l_neighbor (JR/aget* (JR/aget* (JR/fget this :costArray) @l_column) @l_row))
                        (if (JR/invoke (JR/fget this :closedSet) :jm_contains_1 @l_neighbor)
                            (do
                            (JR/jcontinue)))
                        (vreset! l_neighborInfo (JR/fget @l_neighbor :pathFindingNodeCostInfoP))
                        (vreset! l_calculatedCost (JR/unchecked-add (JR/unchecked-add (JR/fget @l_neighborInfo :costToEndP) (JR/fget @l_neighborInfo :costFromStartP)) (JR/fget (JR/fget @l_current :pathFindingNodeCostInfoP) :totalCostP)))
                        (if (or (< @l_calculatedCost (JR/fget @l_neighborInfo :totalCostP)) (not (JR/invoke (JR/fget this :openPriorityQueue) :jm_contains_1 @l_neighbor)))
                            (do
                            (JR/fset @l_neighborInfo :totalCostP @l_calculatedCost)
                            (JR/fset @l_neighbor :parent @l_current)
                            (if (not (JR/invoke (JR/fget this :openPriorityQueue) :jm_contains_1 @l_neighbor))
                                (do
                                (if (JR/invoke @l_geographicMapInterface :jm_isOfFourDirections_2 (JR/fget @l_current :geographicMapCellPosition) (JR/fget @l_neighbor :geographicMapCellPosition))
                                    (do
                                    (JR/invoke (JR/fget this :openPriorityQueue) :jm_add_1 @l_neighbor)))))))))))))
            (JR/vinc l_total 1 :int false)
            (if (> @l_total 10)
                (do
                (JR/jreturn (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0)))))
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException)))))
(JR/signature 'PathFinder :jm_findPathEnd_3 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_findPathEnd_3)

    
(defn jm_extractPath_2 [this p_start p_current]
  (let [ l_start (volatile! p_start) l_current (volatile! p_current) l_path (volatile! nil)]
        (vreset! l_path (BasicArrayListD/jnew_0))
        (JR/jwhile false false (not (JR/eq (JR/fget @l_current :parent) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT)))
            (JR/invoke @l_path :jm_add_1 (JR/fget @l_current :geographicMapCellPosition))
            (vreset! l_current (JR/fget @l_current :parent)))
        (JR/invoke @l_path :jm_add_1 @l_start)
        (JR/invoke (JR/fget this :basicArrayListUtil) :jm_reverse_1 @l_path)
        @l_path))
(JR/signature 'PathFinder :jm_extractPath_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNodeCost;" 'jm_extractPath_2)



