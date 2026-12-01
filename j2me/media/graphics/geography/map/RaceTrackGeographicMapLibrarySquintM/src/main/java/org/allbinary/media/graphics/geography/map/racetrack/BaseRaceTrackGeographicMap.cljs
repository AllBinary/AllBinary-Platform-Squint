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

(ns BaseRaceTrackGeographicMap (:require-macros [JR]))

(JR/register 'BaseRaceTrackGeographicMap 'BasicGeographicMap '[RaceTrackGeographicMapInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :raceTrackInfo nil)
  (JR/fdefault this :raceTrackData nil)
  (JR/fdefault this :miniGeographicMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_7 [this p_raceTrackInfo p_raceTrackData p_tiledLayer p_miniGeographicMap p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory]
  (let [ l_raceTrackInfo (volatile! p_raceTrackInfo) l_raceTrackData (volatile! p_raceTrackData) l_tiledLayer (volatile! p_tiledLayer) l_miniGeographicMap (volatile! p_miniGeographicMap) l_geographicMapCellPositionFactoryInterface (volatile! p_geographicMapCellPositionFactoryInterface) l_geographicMapCellPositionBaseFactory (volatile! p_geographicMapCellPositionBaseFactory) l_geographicMapCellTypeFactory (volatile! p_geographicMapCellTypeFactory) l_miniTiledLayer (volatile! nil) l_error (volatile! nil) l_commonStrings (volatile! nil)]
        (BasicGeographicMap/jinit_9 this (JR/invoke @l_raceTrackInfo :jm_getId_0) (JR/invoke @l_raceTrackInfo :jm_getName_0) (JR/invoke @l_raceTrackData :jm_getCellTypeIdToGeographicMapCellTypeArray_0) @l_tiledLayer (JR/invoke @l_raceTrackInfo :jm_getForegroundBasicColor_0) (JR/invoke @l_raceTrackInfo :jm_getBackgroundBasicColor_0) @l_geographicMapCellPositionFactoryInterface @l_geographicMapCellPositionBaseFactory @l_geographicMapCellTypeFactory) (jinitfields this)
        (JR/fset this :raceTrackInfo @l_raceTrackInfo)
        (JR/fset this :raceTrackData @l_raceTrackData)
        (JR/fset this :miniGeographicMap @l_miniGeographicMap)
        (vreset! l_miniTiledLayer (JR/invoke (JR/fget this :miniGeographicMap) :jm_getAllBinaryTiledLayer_0))
        (if (not (== (JR/invoke @l_miniTiledLayer :jm_getColumns_0) (JR/invoke (JR/invoke this :jm_getGeographicMapCellPositionFactory_0) :jm_getColumns_0)))
            (do
            (vreset! l_error (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "RaceTrackMap has incorrect Mini Map columns: ") :jm_appendint_1 (JR/invoke @l_miniTiledLayer :jm_getColumns_0)) :jm_append_1 " != ") :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getGeographicMapCellPositionFactory_0) :jm_getColumns_0))))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :CONSTRUCTOR))
            (JR/jthrow (JR/jvm-new java.lang.Exception @l_error))))
        (if (not (== (JR/invoke @l_miniTiledLayer :jm_getRows_0) (JR/invoke (JR/invoke this :jm_getGeographicMapCellPositionFactory_0) :jm_getRows_0)))
            (do
            (vreset! l_error "RaceTrackMap has incorrect Mini Map rows")
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :CONSTRUCTOR))
            (JR/jthrow (JR/jvm-new java.lang.Exception @l_error)))))
  this)

(defn jnew_7 [p_raceTrackInfo p_raceTrackData p_tiledLayer p_miniGeographicMap p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory ]
  (let [o (JR/alloc 'BaseRaceTrackGeographicMap)] (jinit_7 o p_raceTrackInfo p_raceTrackData p_tiledLayer p_miniGeographicMap p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory) o))

    
(defn jm_getRaceTrackInfo_0 [this]
  (let []
        (JR/fget this :raceTrackInfo)))

    
(defn jm_setRaceTrackInfo_1 [this p_aRaceTrackInfo]
  (let [ l_aRaceTrackInfo (volatile! p_aRaceTrackInfo)]
        (JR/fset this :raceTrackInfo @l_aRaceTrackInfo)))
(JR/signature 'BaseRaceTrackGeographicMap :jm_setRaceTrackInfo_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackInfo;" 'jm_setRaceTrackInfo_1)

    
(defn jm_setMiniBasicGeographicMap_1 [this p_miniBasicGeographicMap]
  (let [ l_miniBasicGeographicMap (volatile! p_miniBasicGeographicMap)]
        (JR/fset this :miniGeographicMap @l_miniBasicGeographicMap)))
(JR/signature 'BaseRaceTrackGeographicMap :jm_setMiniBasicGeographicMap_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_setMiniBasicGeographicMap_1)

    
(defn jm_getMiniBasicGeographicMap_0 [this]
  (let []
        (JR/fget this :miniGeographicMap)))

    
(defn jm_getRaceTrackData_0 [this]
  (let []
        (JR/fget this :raceTrackData)))

    
(defn jm_setRaceTrackData_1 [this p_raceTrackData]
  (let [ l_raceTrackData (volatile! p_raceTrackData)]
        (JR/fset this :raceTrackData @l_raceTrackData)))
(JR/signature 'BaseRaceTrackGeographicMap :jm_setRaceTrackData_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;" 'jm_setRaceTrackData_1)

    
(defn jm_getId_0 [this]
  (let []
        (JR/invoke-super 'BasicGeographicMap this :jm_getId_0)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/invoke-super 'BasicGeographicMap this :jm_getName_0)))

    
(defn jm_reset_0 [this]
  (let []
        (JR/invoke-super 'BasicGeographicMap this :jm_reset_0)))

    
(defn jm_getAllBinaryTiledLayer_0 [this]
  (let []
        (JR/invoke-super 'BasicGeographicMap this :jm_getAllBinaryTiledLayer_0)))

    
(defn jm_getCellTypeFromMapCellTypeInt_1 [this p_cellTypeId]
  (let [ l_cellTypeId (volatile! p_cellTypeId)]
        (JR/invoke-super 'BasicGeographicMap this :jm_getCellTypeFromMapCellTypeInt_1 @l_cellTypeId)))
(JR/signature 'BaseRaceTrackGeographicMap :jm_getCellTypeFromMapCellTypeInt_1 "I" 'jm_getCellTypeFromMapCellTypeInt_1)

    
(defn jm_getCellTypeAt_1 [this p_cellPosition]
  (let [ l_cellPosition (volatile! p_cellPosition)]
        (JR/invoke-super 'BasicGeographicMap this :jm_getCellTypeAt_1 @l_cellPosition)))
(JR/signature 'BaseRaceTrackGeographicMap :jm_getCellTypeAt_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellTypeAt_1)

    
(defn jm_getForegroundBasicColor_0 [this]
  (let []
        (JR/invoke-super 'BasicGeographicMap this :jm_getForegroundBasicColor_0)))

    
(defn jm_getBackgroundBasicColor_0 [this]
  (let []
        (JR/invoke-super 'BasicGeographicMap this :jm_getBackgroundBasicColor_0)))



