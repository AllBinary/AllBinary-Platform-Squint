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

(ns PathGenerator (:require-macros [JR]))

(JR/register 'PathGenerator nil '[PathGeneratorInterface])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (PathGenerator/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PathGenerator/jstatic_SINGLETON)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PathGenerator)] (jinit_0 o) o))

    
(defn jm_init_2 [this p_geographicMapInterface p_totalPaths]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_totalPaths (volatile! p_totalPaths)]
        nil))
(JR/signature 'PathGenerator :jm_init_2 "Ljava/lang/Object;I" 'jm_init_2)

    
(defn jm_getInstanceNoCache_3 [this p_geographicMapInterface p_pathFindingInfo p_totalPaths]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_totalPaths (volatile! p_totalPaths) l_geographicMapCellPositionBasicArrayList (volatile! nil)]
        (vreset! l_geographicMapCellPositionBasicArrayList (JR/invoke this :jm_create_3 @l_geographicMapInterface @l_pathFindingInfo @l_totalPaths))
        @l_geographicMapCellPositionBasicArrayList))
(JR/signature 'PathGenerator :jm_getInstanceNoCache_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;I" 'jm_getInstanceNoCache_3)

    
(defn jm_createList_4 [this p_geographicMapInterface p_geographicMapCellHistory p_pathFindingInfo p_totalPaths]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_pathFindingInfo (volatile! p_pathFindingInfo) l_totalPaths (volatile! p_totalPaths)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathGenerator :jm_createList_4 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;I" 'jm_createList_4)

    
(defn jm_create_3 [this p_geographicMapInterface p_pathFindingInfo p_totalPaths]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_totalPaths (volatile! p_totalPaths) l_startPathFindingNodeList (volatile! nil) l_endPathFindingNodeList (volatile! nil) l_geographicPathFinderInterface (volatile! nil) l_geographicMapCellPositionBasicArrayList (volatile! nil)]
        (vreset! l_startPathFindingNodeList (JR/invoke @l_pathFindingInfo :jm_getStartPathFindingNodeList_0))
        (vreset! l_endPathFindingNodeList (JR/invoke @l_pathFindingInfo :jm_getEndPathFindingNodeList_0))
        (vreset! l_geographicPathFinderInterface (JR/invoke @l_pathFindingInfo :jm_getPathFinder_0))
        (vreset! l_geographicMapCellPositionBasicArrayList (JR/invoke @l_geographicPathFinderInterface :jm_searchTotalPath_3 @l_startPathFindingNodeList @l_endPathFindingNodeList @l_totalPaths))
        @l_geographicMapCellPositionBasicArrayList))
(JR/signature 'PathGenerator :jm_create_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;I" 'jm_create_3)

    
(defn jm_createN_4 [this p_geographicMapInterface p_pathFindingInfo p_totalPaths p_multipassState]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_totalPaths (volatile! p_totalPaths) l_multipassState (volatile! p_multipassState) l_startPathFindingNodeList (volatile! nil) l_endPathFindingNodeList (volatile! nil) l_geographicPathFinderInterface (volatile! nil) l_geographicMapCellPositionBasicArrayList (volatile! nil)]
        (vreset! l_startPathFindingNodeList (JR/invoke @l_pathFindingInfo :jm_getStartPathFindingNodeList_0))
        (vreset! l_endPathFindingNodeList (JR/invoke @l_pathFindingInfo :jm_getEndPathFindingNodeList_0))
        (vreset! l_geographicPathFinderInterface (JR/invoke @l_pathFindingInfo :jm_getPathFinder_0))
        (vreset! l_geographicMapCellPositionBasicArrayList (JR/invoke @l_geographicPathFinderInterface :jm_searchTotalPathN_4 @l_startPathFindingNodeList @l_endPathFindingNodeList @l_totalPaths @l_multipassState))
        @l_geographicMapCellPositionBasicArrayList))
(JR/signature 'PathGenerator :jm_createN_4 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;ILorg/allbinary/media/graphics/geography/pathfinding/MultipassState;" 'jm_createN_4)

    
(defn jm_isValid_2 [this p_pathList p_geographicMapCellHistory]
  (let [ l_pathList (volatile! p_pathList) l_geographicMapCellHistory (volatile! p_geographicMapCellHistory)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathGenerator :jm_isValid_2 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;" 'jm_isValid_2)



