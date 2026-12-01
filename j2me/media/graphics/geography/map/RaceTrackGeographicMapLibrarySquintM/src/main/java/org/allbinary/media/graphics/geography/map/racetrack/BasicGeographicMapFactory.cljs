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

(ns BasicGeographicMapFactory (:require-macros [JR]))

(JR/register 'BasicGeographicMapFactory nil '[])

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
  (let [o (JR/alloc 'BasicGeographicMapFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_5 [this p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellTypeFactory]
  (let [ l_raceTrackInfo (volatile! p_raceTrackInfo) l_raceTrackData (volatile! p_raceTrackData) l_tiledLayerFactoryInterface (volatile! p_tiledLayerFactoryInterface) l_geographicMapCellPositionFactoryInterface (volatile! p_geographicMapCellPositionFactoryInterface) l_geographicMapCellTypeFactory (volatile! p_geographicMapCellTypeFactory)]
        (BasicGeographicMap/jnew_9 (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke (JR/invoke @l_raceTrackInfo :jm_getId_0) :jm_intValue_0) 100)) 1))) (JR/invoke @l_raceTrackInfo :jm_getName_0) (JR/invoke @l_raceTrackData :jm_getCellTypeIdToGeographicMapCellTypeArray_0) (JR/invoke @l_tiledLayerFactoryInterface :jm_getMiniInstance_1 @l_raceTrackData) (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :CLEAR_COLOR) (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :CLEAR_COLOR) @l_geographicMapCellPositionFactoryInterface (GeographicMapCellPositionBaseFactory/jnew_0) @l_geographicMapCellTypeFactory)))
(JR/signature 'BasicGeographicMapFactory :jm_getInstance_5 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackInfo;Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;Lorg/allbinary/media/graphics/geography/map/racetrack/AllBinaryTiledLayerFactoryInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPositionFactoryInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellTypeFactory;" 'jm_getInstance_5)



