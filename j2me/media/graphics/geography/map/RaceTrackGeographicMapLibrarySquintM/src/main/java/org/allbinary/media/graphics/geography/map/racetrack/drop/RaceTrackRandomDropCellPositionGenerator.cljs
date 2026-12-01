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

(ns RaceTrackRandomDropCellPositionGenerator (:require-macros [JR]))

(JR/register 'RaceTrackRandomDropCellPositionGenerator 'RaceTrackDropCellPositionGenerator '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (RaceTrackRandomDropCellPositionGenerator/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :myRandomFactory nil)
  (JR/fdefault this :cellsPerRowOrColumn 0)
  (JR/fdefault this :totalCells 0)
  (JR/fdefault this :rowArray nil)
  (JR/fdefault this :columnArray nil)
  (JR/fdefault this :cellWidth 0)
  (JR/fdefault this :cellHeight 0)
    (JR/fset this :myRandomFactory (JR/scall 'MyRandomFactory :jm_getInstance_0))
    (JR/fset this :cellsPerRowOrColumn 3)
    (JR/fset this :totalCells (JR/imul (JR/fget this :cellsPerRowOrColumn) (JR/fget this :cellsPerRowOrColumn)))
    (JR/fset this :rowArray (JR/afrom "INT" 1 [0 1 2 0 1 2 0 1 2]))
    (JR/fset this :columnArray (JR/afrom "INT" 1 [0 0 0 1 1 1 2 2 2]))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RaceTrackRandomDropCellPositionGenerator/jstatic_SINGLETON)))

    
(defn jinit_0 [this]
  (let []
    (RaceTrackDropCellPositionGenerator/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackRandomDropCellPositionGenerator)] (jinit_0 o) o))

    
(defn jm_update_2 [this p_allBinaryGameLayerManager p_geographicMapInterface]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapInterface (volatile! p_geographicMapInterface) l_tiledLayer (volatile! nil)]
        (JR/invoke-super 'RaceTrackDropCellPositionGenerator this :jm_update_2 @l_allBinaryGameLayerManager @l_geographicMapInterface)
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (JR/fset this :cellWidth (JR/idiv (JR/invoke @l_tiledLayer :jm_getCellWidth_0) (JR/fget this :cellsPerRowOrColumn)))
        (JR/fset this :cellHeight (JR/idiv (JR/invoke @l_tiledLayer :jm_getCellHeight_0) (JR/fget this :cellsPerRowOrColumn)))))
(JR/signature 'RaceTrackRandomDropCellPositionGenerator :jm_update_2 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_update_2)

    
(defn jm_drop_2 [this p_allBinaryLayerManager p_index]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_index (volatile! p_index) l_geographicMapCellPosition (volatile! nil) l_point (volatile! nil) l_randomCell (volatile! nil) l_row (volatile! nil) l_column (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_pickedUpLayerInterfaceFactory (volatile! nil) l_tiledLayer (volatile! nil) l_pickupLayer (volatile! nil)]
        (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
        (vreset! l_point (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
        (vreset! l_randomCell (JR/invoke (JR/fget this :myRandomFactory) :jm_getAbsoluteNextInt_1 (JR/fget this :totalCells)))
        (vreset! l_row (JR/aget* (JR/fget this :rowArray) @l_randomCell))
        (vreset! l_column (JR/aget* (JR/fget this :columnArray) @l_randomCell))
        (vreset! l_x (int (JR/unchecked-add (JR/invoke @l_point :jm_getX_0) (JR/imul @l_row (JR/fget this :cellWidth)))))
        (vreset! l_y (int (JR/unchecked-add (JR/invoke @l_point :jm_getY_0) (JR/imul @l_column (JR/fget this :cellHeight)))))
        (vreset! l_pickedUpLayerInterfaceFactory (JR/invoke (JR/scall 'DropLayerFactory :jm_getInstance_0) :jm_getRandomInstance_0))
        (vreset! l_tiledLayer (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getAllBinaryTiledLayer_0))
        (vreset! l_pickupLayer (JR/invoke (JR/scall 'PickupLayerCircularStaticPool :jm_getInstance_0) :jm_getInstanceXYZ_4 @l_pickedUpLayerInterfaceFactory @l_x @l_y (int (JR/unchecked-add (JR/invoke @l_tiledLayer :jm_getZP_0) 3))))
        (JR/invoke @l_pickupLayer :jm_setTiledLayer_1 @l_tiledLayer)
        (JR/invoke @l_allBinaryLayerManager :jm_append_1 @l_pickupLayer)))
(JR/signature 'RaceTrackRandomDropCellPositionGenerator :jm_drop_2 "Lorg/allbinary/layer/AllBinaryLayerManager;I" 'jm_drop_2)



