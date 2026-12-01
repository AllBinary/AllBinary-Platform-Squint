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
;; package org.allbinary.media.graphics.geography.pathfinding

(ns PathFindingNodeCost (:require-macros [JR]))

(JR/register 'PathFindingNodeCost 'PathFindingNode '[java.lang.Comparable])

(def jsv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY)
(defn jstatic_set_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY (JR/anew "Object" 2 0 0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :pathFindingNodeCostInfoP nil)
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_parent p_geographicMapCellPosition p_pathFindingNodeCostInfo]
  (let [ l_parent (volatile! p_parent) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_pathFindingNodeCostInfo (volatile! p_pathFindingNodeCostInfo)]
        (PathFindingNode/jinit_2 this @l_parent @l_geographicMapCellPosition) (jinitfields this)
        (JR/fset this :pathFindingNodeCostInfoP @l_pathFindingNodeCostInfo)
        (if (nil? (JR/fget this :geographicMapCellPosition))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No GeographicMapCellPosition"))))
        (if (nil? (JR/invoke this :jm_getPathFindingNodeCostInfo_0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No PathFindingNodeCostInfo")))))
  this)

(defn jnew_3 [p_parent p_geographicMapCellPosition p_pathFindingNodeCostInfo ]
  (let [o (JR/alloc 'PathFindingNodeCost)] (jinit_3 o p_parent p_geographicMapCellPosition p_pathFindingNodeCostInfo) o))

    
(defn jm_getPathFindingNodeCostInfo_0 [this]
  (let []
        (JR/fget this :pathFindingNodeCostInfoP)))

    
(defn jm_setPathFindingNodeCostInfo_1 [this p_pathFindingNodeCostInfo]
  (let [ l_pathFindingNodeCostInfo (volatile! p_pathFindingNodeCostInfo)]
        (JR/fset this :pathFindingNodeCostInfoP @l_pathFindingNodeCostInfo)))
(JR/signature 'PathFindingNodeCost :jm_setPathFindingNodeCostInfo_1 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNodeCostInfo;" 'jm_setPathFindingNodeCostInfo_1)

    
(defn jm_compareTo_1 [this p_pathFindingNodeCost]
  (let [ l_pathFindingNodeCost (volatile! p_pathFindingNodeCost)]
        (JR/invoke (JR/fget this :pathFindingNodeCostInfoP) :jm_compareTo_1 (JR/fget @l_pathFindingNodeCost :pathFindingNodeCostInfoP))))
(JR/signature 'PathFindingNodeCost :jm_compareTo_1 "Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingNodeCost;" 'jm_compareTo_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_pathFindingNode (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :COLON_SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getPathFindingNodeCostInfo_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " Path: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :geographicMapCellPosition)))
        (vreset! l_pathFindingNode (JR/fget this :parent))
        (JR/jwhile false false (some? @l_pathFindingNode)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_pathFindingNode :geographicMapCellPosition)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
            (vreset! l_pathFindingNode (JR/fget @l_pathFindingNode :parent)))
        (JR/to-string-of @l_stringBuffer)))



