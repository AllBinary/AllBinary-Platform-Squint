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

(ns TiledLayerFactory (:require-macros [JR]))

(JR/register 'TiledLayerFactory nil '[])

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
  (let [o (JR/alloc 'TiledLayerFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_raceTrackData]
  (let [ l_raceTrackData (volatile! p_raceTrackData) l_mapArray (volatile! nil)]
        (vreset! l_mapArray (JR/invoke @l_raceTrackData :jm_getMapArray_0))
        (TiledLayer/jnew_5 (JR/alen (JR/aget* @l_mapArray 0)) (JR/alen @l_mapArray) (JR/invoke @l_raceTrackData :jm_getTileSetImage_0) (JR/invoke @l_raceTrackData :jm_getCellWidth_0) (JR/invoke @l_raceTrackData :jm_getCellHeight_0))))
(JR/signature 'TiledLayerFactory :jm_getInstance_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;" 'jm_getInstance_1)

    
(defn jm_getMiniInstance_1 [this p_raceTrackData]
  (let [ l_raceTrackData (volatile! p_raceTrackData) l_mapArray (volatile! nil)]
        (vreset! l_mapArray (JR/invoke @l_raceTrackData :jm_getMapArray_0))
        (TiledLayer/jnew_5 (JR/alen (JR/aget* @l_mapArray 0)) (JR/alen @l_mapArray) (JR/invoke @l_raceTrackData :jm_getMiniTileSetImage_0) (JR/invoke @l_raceTrackData :jm_getMiniCellWidth_0) (JR/invoke @l_raceTrackData :jm_getMiniCellHeight_0))))
(JR/signature 'TiledLayerFactory :jm_getMiniInstance_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;" 'jm_getMiniInstance_1)



