;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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

(ns NullRaceTrackGeographicMap (:require-macros [JR]))

(JR/register 'NullRaceTrackGeographicMap nil '[RaceTrackGeographicMapInterface])

(def jsv_NULL_RACE_TRACK_GEOGRAPHIC_MAP (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_RACE_TRACK_GEOGRAPHIC_MAP [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_RACE_TRACK_GEOGRAPHIC_MAP)
(defn jstatic_set_NULL_RACE_TRACK_GEOGRAPHIC_MAP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_RACE_TRACK_GEOGRAPHIC_MAP v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_RACE_TRACK_GEOGRAPHIC_MAP (NullRaceTrackGeographicMap/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullRaceTrackGeographicMap)] (jinit_0 o) o))

    
(defn jm_getId_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getName_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_reset_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getAllBinaryTiledLayer_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getCellPositionsAt_3 [this p_layer p_currentCellPositionArray p_cellPositionArray]
  (let [ l_layer (volatile! p_layer) l_currentCellPositionArray (volatile! p_currentCellPositionArray) l_cellPositionArray (volatile! p_cellPositionArray)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_getCellPositionsAt_3 "Lorg/allbinary/layer/Layer;[[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;[[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellPositionsAt_3)

    
(defn jm_getCellPositionAtXY_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_getCellPositionAtXY_2 "II" 'jm_getCellPositionAtXY_2)

    
(defn jm_getCellPositionAtXYNoThrow_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_getCellPositionAtXYNoThrow_2 "II" 'jm_getCellPositionAtXYNoThrow_2)

    
(defn jm_getCellTypeFromMapCellTypeInt_1 [this p_cellTypeId]
  (let [ l_cellTypeId (volatile! p_cellTypeId)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_getCellTypeFromMapCellTypeInt_1 "I" 'jm_getCellTypeFromMapCellTypeInt_1)

    
(defn jm_getCellTypeAtXY_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_getCellTypeAtXY_2 "II" 'jm_getCellTypeAtXY_2)

    
(defn jm_getCellTypeAt_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_getCellTypeAt_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellTypeAt_1)

    
(defn jm_getGeographicMapCellPositionFactory_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getGeographicMapCellPositionFactoryInterface_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getForegroundBasicColor_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getBackgroundBasicColor_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getRaceTrackInfo_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setRaceTrackInfo_1 [this p_aRaceTrackInfo]
  (let [ l_aRaceTrackInfo (volatile! p_aRaceTrackInfo)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_setRaceTrackInfo_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackInfo;" 'jm_setRaceTrackInfo_1)

    
(defn jm_getRaceTrackData_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setRaceTrackData_1 [this p_raceTrackData]
  (let [ l_raceTrackData (volatile! p_raceTrackData)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRaceTrackGeographicMap :jm_setRaceTrackData_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;" 'jm_setRaceTrackData_1)



