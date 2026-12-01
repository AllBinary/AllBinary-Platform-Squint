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

(ns RaceTrackGeographicMap (:require-macros [JR]))

(JR/register 'RaceTrackGeographicMap 'BaseRaceTrackGeographicMap '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :customMapGenerator nil)
  this)

    
(defn jinit_7 [this p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory p_customMapGeneratorBaseFactory]
  (let [ l_raceTrackInfo (volatile! p_raceTrackInfo) l_raceTrackData (volatile! p_raceTrackData) l_tiledLayerFactoryInterface (volatile! p_tiledLayerFactoryInterface) l_geographicMapCellPositionFactoryInterface (volatile! p_geographicMapCellPositionFactoryInterface) l_geographicMapCellPositionBaseFactory (volatile! p_geographicMapCellPositionBaseFactory) l_geographicMapCellTypeFactory (volatile! p_geographicMapCellTypeFactory) l_customMapGeneratorBaseFactory (volatile! p_customMapGeneratorBaseFactory)]
        (BaseRaceTrackGeographicMap/jinit_7 this @l_raceTrackInfo @l_raceTrackData (JR/invoke @l_tiledLayerFactoryInterface :jm_getInstance_2 @l_raceTrackInfo @l_raceTrackData) (JR/invoke (BasicGeographicMapFactory/jnew_0) :jm_getInstance_5 @l_raceTrackInfo @l_raceTrackData @l_tiledLayerFactoryInterface @l_geographicMapCellPositionFactoryInterface @l_geographicMapCellTypeFactory) @l_geographicMapCellPositionFactoryInterface @l_geographicMapCellPositionBaseFactory @l_geographicMapCellTypeFactory) (jinitfields this)
        (JR/fset this :customMapGenerator (JR/invoke @l_customMapGeneratorBaseFactory :jm_create_1 this)))
  this)

(defn jnew_7 [p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory p_customMapGeneratorBaseFactory ]
  (let [o (JR/alloc 'RaceTrackGeographicMap)] (jinit_7 o p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory p_customMapGeneratorBaseFactory) o))

    
(defn jm_getCustomMapGenerator_0 [this]
  (let []
        (JR/fget this :customMapGenerator)))

    
(defn jm_isValid_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_customMapArray (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (vreset! l_customMapArray (JR/invoke (JR/fget this :customMapGenerator) :jm_getCustomMapArray_0))
        (if (>= (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) (JR/alen (JR/aget* @l_customMapArray 0)))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Column: ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " not in: ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/alen (JR/aget* @l_customMapArray 0)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))
            (if (== (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) (JR/alen (JR/aget* @l_customMapArray 0)))
                (do
                (JR/jreturn true))
                (do
                (JR/jreturn false))))
            (if (> (JR/invoke @l_geographicMapCellPosition :jm_getRow_0) (JR/alen @l_customMapArray))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Row: ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_geographicMapCellPosition :jm_getRow_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " not in: ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/alen @l_customMapArray))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))
            (if (== (JR/invoke @l_geographicMapCellPosition :jm_getRow_0) (JR/alen @l_customMapArray))
                (do
                (JR/jreturn true))
                (do
                (JR/jreturn false))))))
        true)))
(JR/signature 'RaceTrackGeographicMap :jm_isValid_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_isValid_1)



