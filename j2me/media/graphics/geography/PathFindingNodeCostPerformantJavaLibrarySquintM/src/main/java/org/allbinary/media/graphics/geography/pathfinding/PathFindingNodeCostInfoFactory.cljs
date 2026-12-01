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
  this)

    
(defn jinit_1 [this p_max]
  (let [ l_max (volatile! p_max)]
    (PathFindingNodeCostInfoFactoryBase/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_max ]
  (let [o (JR/alloc 'PathFindingNodeCostInfoFactory)] (jinit_1 o p_max) o))

    
(defn jm_create_5 [this p_geographicMapInterface p_goingToGeographicMapCellPosition p_geographicMapCellPosition p_costFromStart p_costToEnd]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_goingToGeographicMapCellPosition (volatile! p_goingToGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_costFromStart (volatile! p_costFromStart) l_costToEnd (volatile! p_costToEnd)]
        nil))
(JR/signature 'PathFindingNodeCostInfoFactory :jm_create_5 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;JJ" 'jm_create_5)

    
(defn jm_getTotalCost_3 [this p_geographicMapInterface p_comingFromGeographicMapCellPosition p_geographicMapCellPosition]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_comingFromGeographicMapCellPosition (volatile! p_comingFromGeographicMapCellPosition) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_geographicMapCellType (volatile! nil) l_geographicMapCellType2 (volatile! nil) l_raceTrackGeographicMapCellType (volatile! nil) l_raceTrackGeographicMapCellType2 (volatile! nil)]
        (vreset! l_geographicMapCellType (JR/invoke @l_geographicMapInterface :jm_getCellTypeAt_1 @l_comingFromGeographicMapCellPosition))
        (vreset! l_geographicMapCellType2 (JR/invoke @l_geographicMapInterface :jm_getCellTypeAt_1 @l_geographicMapCellPosition))
        (vreset! l_raceTrackGeographicMapCellType @l_geographicMapCellType)
        (vreset! l_raceTrackGeographicMapCellType2 @l_geographicMapCellType2)
        (JR/unchecked-add (JR/invoke @l_raceTrackGeographicMapCellType :jm_getTravelCost_0) (JR/invoke @l_raceTrackGeographicMapCellType2 :jm_getTravelCost_0))))
(JR/signature 'PathFindingNodeCostInfoFactory :jm_getTotalCost_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getTotalCost_3)



