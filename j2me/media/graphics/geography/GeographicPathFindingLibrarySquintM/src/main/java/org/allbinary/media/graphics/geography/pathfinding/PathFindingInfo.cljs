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

(ns PathFindingInfo (:require-macros [JR]))

(JR/register 'PathFindingInfo nil '[PathFindingInfoInterface])

(def jsv_NULL_PATH_FINDING_INFO (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_PATH_FINDING_INFO [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_PATH_FINDING_INFO)
(defn jstatic_set_NULL_PATH_FINDING_INFO [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_PATH_FINDING_INFO v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_PATH_FINDING_INFO (PathFindingInfo/jnew_3 (JR/sget 'PathFindingNodeCostInfoFactoryBase "NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE") (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0) (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :pathFinder nil)
  (JR/fdefault this :startPathFindingNodeList nil)
  (JR/fdefault this :endPathFindingNodeList nil)
  (JR/fdefault this :pathFindingNodeCostInfoFactoryInterface nil)
    (JR/fset this :pathFinder (JR/sget 'GeographicPathFinderBase "NULL_GEOGRAPHIC_PATH_FINDER_BASE"))
  this)

    
(defn jinit_3 [this p_pathFindingNodeCostInfoFactoryInterface p_startPathFindingNodeList p_endPathFindingNodeList]
  (let [ l_pathFindingNodeCostInfoFactoryInterface (volatile! p_pathFindingNodeCostInfoFactoryInterface) l_startPathFindingNodeList (volatile! p_startPathFindingNodeList) l_endPathFindingNodeList (volatile! p_endPathFindingNodeList)]
    nil (jinitfields this)
        (JR/fset this :pathFindingNodeCostInfoFactoryInterface @l_pathFindingNodeCostInfoFactoryInterface)
        (JR/fset this :startPathFindingNodeList @l_startPathFindingNodeList)
        (JR/fset this :endPathFindingNodeList @l_endPathFindingNodeList))
  this)

(defn jnew_3 [p_pathFindingNodeCostInfoFactoryInterface p_startPathFindingNodeList p_endPathFindingNodeList ]
  (let [o (JR/alloc 'PathFindingInfo)] (jinit_3 o p_pathFindingNodeCostInfoFactoryInterface p_startPathFindingNodeList p_endPathFindingNodeList) o))

    
(defn jm_getStartPathFindingNodeList_0 [this]
  (let []
        (JR/fget this :startPathFindingNodeList)))

    
(defn jm_getEndPathFindingNodeList_0 [this]
  (let []
        (JR/fget this :endPathFindingNodeList)))

    
(defn jm_getPathFinder_0 [this]
  (let []
        (JR/fget this :pathFinder)))

    
(defn jm_addStartPathFindingNode_1 [this p_startPathFindingNode]
  (let [ l_startPathFindingNode (volatile! p_startPathFindingNode)]
        (JR/invoke (JR/fget this :startPathFindingNodeList) :jm_add_1 @l_startPathFindingNode)))
(JR/signature 'PathFindingInfo :jm_addStartPathFindingNode_1 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;" 'jm_addStartPathFindingNode_1)

    
(defn jm_addEndPathFindingNode_1 [this p_endPathFindingNode]
  (let [ l_endPathFindingNode (volatile! p_endPathFindingNode)]
        (JR/invoke (JR/fget this :endPathFindingNodeList) :jm_add_1 @l_endPathFindingNode)))
(JR/signature 'PathFindingInfo :jm_addEndPathFindingNode_1 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNode;" 'jm_addEndPathFindingNode_1)

    
(defn jm_setPathFinder_1 [this p_pathFinder]
  (let [ l_pathFinder (volatile! p_pathFinder)]
        (JR/fset this :pathFinder @l_pathFinder)))
(JR/signature 'PathFindingInfo :jm_setPathFinder_1 "Lorg/allbinary/media/graphics/geography/pathfinding/GeographicPathFinderBase;" 'jm_setPathFinder_1)

    
(defn jm_getPathFindingNodeCostInfoFactoryInterface_0 [this]
  (let []
        (JR/fget this :pathFindingNodeCostInfoFactoryInterface)))



