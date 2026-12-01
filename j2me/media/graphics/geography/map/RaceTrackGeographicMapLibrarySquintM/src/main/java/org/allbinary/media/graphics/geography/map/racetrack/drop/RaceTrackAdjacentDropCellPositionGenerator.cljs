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

(ns RaceTrackAdjacentDropCellPositionGenerator (:require-macros [JR]))

(JR/register 'RaceTrackAdjacentDropCellPositionGenerator 'RaceTrackDropCellPositionGenerator '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (RaceTrackAdjacentDropCellPositionGenerator/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :layerCoveringCellPositionsUtil nil)
  (JR/fdefault this :groupCommonFactory nil)
  (JR/fdefault this :surroundingCellPositions nil)
  (JR/fdefault this :hashtable nil)
  (JR/fdefault this :geographicMapDirectionUtil nil)
    (JR/fset this :layerCoveringCellPositionsUtil (JR/scall 'LayerCoveringCellPositionsUtil :jm_getInstance_0))
    (JR/fset this :groupCommonFactory (JR/scall 'GroupCommonFactory :jm_getInstance_0))
    (JR/fset this :surroundingCellPositions (JR/anew "Object" 1 4))
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
    (JR/fset this :geographicMapDirectionUtil (JR/scall 'GeographicMapDirectionUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RaceTrackAdjacentDropCellPositionGenerator/jstatic_SINGLETON)))

    
(defn jinit_0 [this]
  (let []
    (RaceTrackDropCellPositionGenerator/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackAdjacentDropCellPositionGenerator)] (jinit_0 o) o))

    
(defn jm_getFirstNonRoadAdjacentCellPosition_2 [this p_column p_row]
  (let [ l_column (volatile! p_column) l_row (volatile! p_row) l_nonRoadGeographicMapCellPosition (volatile! nil) l_geographicMapCellPositionFactory (volatile! nil) l_baseRaceTrackGeographicMap (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_raceTrackGeographicMapCellType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_nonRoadGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
        (vreset! l_geographicMapCellPositionFactory (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getGeographicMapCellPositionFactory_0))
        (JR/aset* (JR/fget this :surroundingCellPositions) 0 (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column (int (JR/unchecked-subtract @l_row 1))))
        (JR/aset* (JR/fget this :surroundingCellPositions) 1 (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column (int (JR/unchecked-add @l_row 1))))
        (JR/aset* (JR/fget this :surroundingCellPositions) 2 (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (int (JR/unchecked-subtract @l_column 1)) @l_row))
        (JR/aset* (JR/fget this :surroundingCellPositions) 3 (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (int (JR/unchecked-add @l_column 1)) @l_row))
        (vreset! l_baseRaceTrackGeographicMap (JR/fget this :raceTrackGeographicMap))
        (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/invoke @l_baseRaceTrackGeographicMap :jm_getGeographicMapCellTypeFactory_0))
        (vreset! l_geographicMapCellPosition nil)
        (vreset! l_raceTrackGeographicMapCellType nil)
        (do (vreset! l_index (JR/alen (JR/fget this :surroundingCellPositions)))
            (JR/jfor true false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_geographicMapCellPosition (JR/aget* (JR/fget this :surroundingCellPositions) @l_index))
            (vreset! l_raceTrackGeographicMapCellType (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getCellTypeAt_1 @l_geographicMapCellPosition))
            (if (not (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_isPath_1 @l_raceTrackGeographicMapCellType))
                (do
                (vreset! l_nonRoadGeographicMapCellPosition @l_geographicMapCellPosition)
                (JR/jbreak)))))
        @l_nonRoadGeographicMapCellPosition))
(JR/signature 'RaceTrackAdjacentDropCellPositionGenerator :jm_getFirstNonRoadAdjacentCellPosition_2 "II" 'jm_getFirstNonRoadAdjacentCellPosition_2)

    
(defn jm_update_2 [this p_allBinaryGameLayerManager p_geographicMapInterface]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapInterface (volatile! p_geographicMapInterface)]
        (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/sget 'AllBinaryGameLayerManager "ID") @l_allBinaryGameLayerManager)
        (JR/invoke-super 'RaceTrackDropCellPositionGenerator this :jm_update_2 @l_allBinaryGameLayerManager @l_geographicMapInterface)))
(JR/signature 'RaceTrackAdjacentDropCellPositionGenerator :jm_update_2 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_update_2)

    
(defn jm_drop_2 [this p_allBinaryLayerManager p_index]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_index (volatile! p_index) l_geographicMapCellPosition (volatile! nil) l_randomGeographicMapCellPosition (volatile! nil) l_dropCellPositionHistory (volatile! nil) l_direction (volatile! nil) l_objectCanBeNull (volatile! nil) l_point (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_z (volatile! nil) l_layerInterface (volatile! nil) l_baseRaceTrackGeographicMap (volatile! nil) l_list (volatile! nil) l_geographicMapCellType (volatile! nil) l_index2 (volatile! nil)](JR/method
        (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
        (vreset! l_randomGeographicMapCellPosition (JR/invoke this :jm_getFirstNonRoadAdjacentCellPosition_2 (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_geographicMapCellPosition :jm_getRow_0)))
        (if (nil? @l_randomGeographicMapCellPosition)
            (do
            (JR/jreturn)))
        (vreset! l_dropCellPositionHistory (JR/scall 'DropCellPositionHistory :jm_getInstance_0))
        (if (not (JR/invoke @l_dropCellPositionHistory :jm_isCellPositionWithDrop_1 @l_geographicMapCellPosition))
            (do
            (vreset! l_direction (JR/invoke (JR/fget this :geographicMapDirectionUtil) :jm_getDirectionFromCellPositionToAdjacentCellPosition_2 @l_randomGeographicMapCellPosition @l_geographicMapCellPosition))
            (vreset! l_objectCanBeNull (JR/invoke (JR/fget this :hashtable) :jm_get_1 (JR/fget (JR/fget this :groupCommonFactory) :ID)))
            (if (some? @l_objectCanBeNull)
                (do
                nil)
                (do
                (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/fget (JR/fget this :groupCommonFactory) :ID) (JR/fget (JR/scall 'BasicGroupFactory :jm_getInstance_0) :NONE_ARRAY))))
            (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :NAME) @l_direction)
            (vreset! l_point (JR/invoke @l_randomGeographicMapCellPosition :jm_getPoint_0))
            (vreset! l_x (JR/invoke @l_point :jm_getX_0))
            (vreset! l_y (JR/invoke @l_point :jm_getY_0))
            (vreset! l_z (JR/invoke @l_point :jm_getZ_0))
            (vreset! l_layerInterface (JR/invoke (JR/invoke (JR/scall 'RaceTrackAdjacentDropLayerFactory :jm_getInstance_0) :jm_getRandomInstance_0) :jm_getNextInstance_4 (JR/fget this :hashtable) @l_x @l_y @l_z))
            (vreset! l_baseRaceTrackGeographicMap (JR/fget this :raceTrackGeographicMap))
            (vreset! l_list (JR/invoke (JR/fget this :layerCoveringCellPositionsUtil) :jm_getAll_4 @l_baseRaceTrackGeographicMap @l_randomGeographicMapCellPosition @l_layerInterface (BasicArrayListD/jnew_0)))
            (if (JR/invoke @l_dropCellPositionHistory :jm_anyCellPositionWithDrop_1 @l_list)
                (do
                (JR/jreturn)))
            (vreset! l_geographicMapCellType nil)
            (do (vreset! l_index2 (JR/invoke @l_list :jm_size_0))
                (JR/jfor false false (>= (JR/vinc l_index2 -1 :int false) 0) (do )
                (vreset! l_geographicMapCellType (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getCellTypeAt_1 (JR/invoke @l_list :jm_get_1 @l_index2)))
                (if (JR/invoke (JR/fget this :raceTrackGeographicMapCellTypeFactory) :jm_isPath_1 @l_geographicMapCellType)
                    (do
                    (JR/jreturn)))))
            (JR/invoke @l_dropCellPositionHistory :jm_addAll_2 @l_list @l_layerInterface)
            (JR/invoke @l_allBinaryLayerManager :jm_append_1 @l_layerInterface))))))
(JR/signature 'RaceTrackAdjacentDropCellPositionGenerator :jm_drop_2 "Lorg/allbinary/layer/AllBinaryLayerManager;I" 'jm_drop_2)



