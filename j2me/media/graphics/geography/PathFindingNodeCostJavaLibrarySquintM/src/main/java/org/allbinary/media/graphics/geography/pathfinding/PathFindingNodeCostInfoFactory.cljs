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

(ns PathFindingNodeCostInfoFactory (:require-macros [JR]))

(JR/register 'PathFindingNodeCostInfoFactory 'PathFindingNodeCostInfoFactoryBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :pathFindingNodeCostInfoAdjacencyList nil)
  this)

    
(defn jinit_1 [this p_max]
  (let [ l_max (volatile! p_max)]
    (PathFindingNodeCostInfoFactoryBase/jinit_0 this) (jinitfields this)
        (JR/fset this :pathFindingNodeCostInfoAdjacencyList (JR/anew "Object" 2 @l_max @l_max)))
  this)

(defn jnew_1 [p_max ]
  (let [o (JR/alloc 'PathFindingNodeCostInfoFactory)] (jinit_1 o p_max) o))

    
(defn jm_create_5 [this p_geographicMapInterface p_goingToGeographicMapCellPosition p_geographicMapCellPosition p_costFromStart p_costToEnd]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_goingToGeographicMapCellPosition (volatile! p_goingToGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_costFromStart (volatile! p_costFromStart) l_costToEnd (volatile! p_costToEnd)]
        (JR/invoke this :jm_getInstance_4 @l_goingToGeographicMapCellPosition @l_geographicMapCellPosition @l_costFromStart @l_costToEnd)))
(JR/signature 'PathFindingNodeCostInfoFactory :jm_create_5 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;JJ" 'jm_create_5)

    
(defn jm_getInstance_4 [this p_goingToGeographicMapCellPosition p_geographicMapCellPosition p_costFromStart p_costToEnd]
  (let [ l_goingToGeographicMapCellPosition (volatile! p_goingToGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_costFromStart (volatile! p_costFromStart) l_costToEnd (volatile! p_costToEnd) l_pathFindingNodeCostInfo (volatile! nil)]
        (vreset! l_pathFindingNodeCostInfo (JR/invoke this :jm_getInstance_2 @l_goingToGeographicMapCellPosition @l_geographicMapCellPosition))
        (if (nil? @l_pathFindingNodeCostInfo)
            (do
            (vreset! l_pathFindingNodeCostInfo (PathFindingNodeCostInfo/jnew_2 @l_costFromStart @l_costToEnd))
            (JR/invoke @l_pathFindingNodeCostInfo :jm_setCalculatedTotalCost_0)
            (JR/aset* (JR/aget* (JR/fget this :pathFindingNodeCostInfoAdjacencyList) (JR/invoke @l_geographicMapCellPosition :jm_getId_0)) (JR/invoke @l_goingToGeographicMapCellPosition :jm_getId_0) @l_pathFindingNodeCostInfo))
            (do
            (JR/invoke @l_pathFindingNodeCostInfo :jm_setCostFromStart_1 @l_costFromStart)
            (JR/invoke @l_pathFindingNodeCostInfo :jm_setCostToEnd_1 @l_costToEnd)
            (JR/invoke @l_pathFindingNodeCostInfo :jm_setCalculatedTotalCost_0)))
        @l_pathFindingNodeCostInfo))
(JR/signature 'PathFindingNodeCostInfoFactory :jm_getInstance_4 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;JJ" 'jm_getInstance_4)

    
(defn jm_getInstance_2 [this p_goingToFromGeographicMapCellPosition p_geographicMapCellPosition]
  (let [ l_goingToFromGeographicMapCellPosition (volatile! p_goingToFromGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/aget* (JR/aget* (JR/fget this :pathFindingNodeCostInfoAdjacencyList) (JR/invoke @l_geographicMapCellPosition :jm_getId_0)) (JR/invoke @l_goingToFromGeographicMapCellPosition :jm_getId_0))))
(JR/signature 'PathFindingNodeCostInfoFactory :jm_getInstance_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getInstance_2)

    
(defn jm_getTotalCost_3 [this p_geographicMapInterface p_comingFromGeographicMapCellPosition p_geographicMapCellPosition]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_comingFromGeographicMapCellPosition (volatile! p_comingFromGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/fget (JR/invoke this :jm_getInstance_2 @l_comingFromGeographicMapCellPosition @l_geographicMapCellPosition) :totalCostP)))
(JR/signature 'PathFindingNodeCostInfoFactory :jm_getTotalCost_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getTotalCost_3)



