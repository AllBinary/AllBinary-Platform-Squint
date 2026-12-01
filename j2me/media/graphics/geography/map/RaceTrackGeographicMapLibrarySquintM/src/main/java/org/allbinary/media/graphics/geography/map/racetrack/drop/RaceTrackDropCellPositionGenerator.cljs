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
;; package org.allbinary.media.graphics.geography.map.racetrack.drop

(ns RaceTrackDropCellPositionGenerator (:require-macros [JR]))

(JR/register 'RaceTrackDropCellPositionGenerator 'BaseDropCellPositionGenerator '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :list nil)
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :STRAIGHTAWAY 0)
  (JR/fdefault this :raceTrackGeographicMap nil)
  (JR/fdefault this :raceTrackGeographicMapCellTypeFactory nil)
  (JR/fdefault this :basicArrayListUtil nil)
    (JR/fset this :list (BasicArrayListD/jnew_0))
    (JR/fset this :STRAIGHTAWAY 4)
    (JR/fset this :raceTrackGeographicMap (JR/sget 'NullRaceTrackGeographicMap "NULL_RACE_TRACK_GEOGRAPHIC_MAP"))
    (JR/fset this :raceTrackGeographicMapCellTypeFactory (JR/scall 'GeographicMapCellTypeFactory :jm_getInstance_0))
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (BaseDropCellPositionGenerator/jinit_0 this) (jinitfields this)
        (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 10000)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackDropCellPositionGenerator)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke (JR/fget this :list) :jm_clear_0)))

    
(defn jm_isDropAllowedAt_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_raceTrackGeographicMapCellType (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil)](JR/method
        (vreset! l_raceTrackGeographicMapCellType (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getCellTypeAt_1 @l_geographicMapCellPosition))
        (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/fget this :raceTrackGeographicMapCellTypeFactory))
        (if (or (JR/eq @l_raceTrackGeographicMapCellType (JR/fget @l_raceTrackGeographicMapCellTypeFactory :HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE)) (JR/eq @l_raceTrackGeographicMapCellType (JR/fget @l_raceTrackGeographicMapCellTypeFactory :VERTICAL_STRAIGHT_ROAD_CELL_TYPE)))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'RaceTrackDropCellPositionGenerator :jm_isDropAllowedAt_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_isDropAllowedAt_1)

    
(defn jm_update_2 [this p_allBinaryGameLayerManager p_geographicMapInterface]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapInterface (volatile! p_geographicMapInterface) l_baseRaceTrackGeographicMap (volatile! nil) l_roadGeographicMapCellHistory (volatile! nil) l_trackedList (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_lastIndex (volatile! nil) l_total (volatile! nil) l_ahead (volatile! nil) l_index (volatile! nil) l_size (volatile! nil)]
        (JR/invoke this :jm_init_0)
        (vreset! l_baseRaceTrackGeographicMap @l_geographicMapInterface)
        (JR/fset this :raceTrackGeographicMap @l_baseRaceTrackGeographicMap)
        (JR/fset this :raceTrackGeographicMapCellTypeFactory (JR/invoke @l_baseRaceTrackGeographicMap :jm_getGeographicMapCellTypeFactory_0))
        (vreset! l_roadGeographicMapCellHistory (JR/scall 'RaceTrackRoadsGeographicMapCellHistoryFactory :jm_getInstance_0))
        (vreset! l_trackedList (JR/invoke @l_roadGeographicMapCellHistory :jm_getTracked_0))
        (vreset! l_geographicMapCellPosition nil)
        (vreset! l_lastIndex (int (JR/unchecked-subtract (JR/invoke @l_trackedList :jm_size_0) 1)))
        (vreset! l_total 0)
        (vreset! l_ahead 0)
        (do (vreset! l_index @l_lastIndex)
            (JR/jfor false false (> @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_geographicMapCellPosition (JR/invoke @l_trackedList :jm_get_1 @l_index))
            (vreset! l_total 0)
            (vreset! l_ahead @l_index)
            (JR/jwhile true false (JR/invoke this :jm_isDropAllowedAt_1 (JR/invoke @l_trackedList :jm_get_1 @l_ahead))
                (JR/vinc l_total 1 :int false)
                (if (> @l_total (JR/fget this :STRAIGHTAWAY))
                    (do
                    (JR/invoke (JR/fget this :list) :jm_add_1 @l_geographicMapCellPosition)
                    (JR/jbreak)))
                (JR/vinc l_ahead 1 :int false)
                (if (> @l_ahead @l_lastIndex)
                    (do
                    (JR/jbreak))))))
        (vreset! l_size (JR/invoke (JR/fget this :list) :jm_size_0))
        (do (vreset! l_index (int (JR/unchecked-subtract @l_size 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke this :jm_drop_2 @l_allBinaryGameLayerManager @l_index)))))
(JR/signature 'RaceTrackDropCellPositionGenerator :jm_update_2 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_update_2)

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_index (volatile! nil)]
        (if (JR/invoke (JR/fget this :timeDelayHelper) :jm_isTime_1 (JR/fget (JR/scall 'GameTickTimeDelayHelperFactory :jm_getInstance_0) :startTime))
            (do
            (vreset! l_index (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getRandomIndex_1 (JR/fget this :list)))
            (JR/invoke this :jm_drop_2 @l_allBinaryLayerManager @l_index)))))
(JR/signature 'RaceTrackDropCellPositionGenerator :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)

    
(defn jm_drop_2 [this p_allBinaryLayerManager p_index]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_index (volatile! p_index)]
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :NOT_IMPLEMENTED)))))
(JR/signature 'RaceTrackDropCellPositionGenerator :jm_drop_2 "Lorg/allbinary/layer/AllBinaryLayerManager;I" 'jm_drop_2)



