;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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

(ns PathFindingNodeCostInfoFactoryBase (:require-macros [JR]))

(JR/register 'PathFindingNodeCostInfoFactoryBase nil '[PathFindingNodeCostInfoFactoryBaseInterface])

(def jsv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE)
(defn jstatic_set_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE (PathFindingNodeCostInfoFactoryBase/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PathFindingNodeCostInfoFactoryBase)] (jinit_0 o) o))

    
(defn jm_create_5 [this p_geographicMapInterface p_comingFromGeographicMapCellPosition p_geographicMapCellPosition p_costFromStart p_costToEnd]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_comingFromGeographicMapCellPosition (volatile! p_comingFromGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_costFromStart (volatile! p_costFromStart) l_costToEnd (volatile! p_costToEnd)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathFindingNodeCostInfoFactoryBase :jm_create_5 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;JJ" 'jm_create_5)

    
(defn jm_getTotalCost_3 [this p_geographicMapInterface p_comingFromGeographicMapCellPosition p_geographicMapCellPosition]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_comingFromGeographicMapCellPosition (volatile! p_comingFromGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'PathFindingNodeCostInfoFactoryBase :jm_getTotalCost_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getTotalCost_3)



