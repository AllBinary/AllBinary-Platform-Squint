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

(ns RaceTrackStartPointUtil (:require-macros [JR]))

(JR/register 'RaceTrackStartPointUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackStartPointUtil)] (jinit_0 o) o))

    
(defn jm_get_3 [p_geographicMapInterface p_pathFindingInfo p_index]
  (let [this nil l_geographicMapInterface (volatile! p_geographicMapInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_index (volatile! p_index) l_list (volatile! nil) l_startPathFindingNode (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_point (volatile! nil)]
        (vreset! l_list (JR/invoke @l_pathFindingInfo :jm_getStartPathFindingNodeList_0))
        (vreset! l_startPathFindingNode (JR/invoke @l_list :jm_get_1 @l_index))
        (vreset! l_geographicMapCellPosition (JR/fget @l_startPathFindingNode :geographicMapCellPosition))
        (vreset! l_point (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
        (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke @l_point :jm_getX_0) (int (JR/unchecked-add (JR/invoke @l_point :jm_getY_0) (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getHalfCellHeight_0))))))



