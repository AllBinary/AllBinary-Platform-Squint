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
;; package org.allbinary.media.graphics.geography.map

(ns CellPositionsUtil (:require-macros [JR]))

(JR/register 'CellPositionsUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CellPositionsUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :reusableSingleThreadedSurroundingList nil)
  (JR/fdefault this :surroundArray nil)
    (JR/fset this :reusableSingleThreadedSurroundingList (BasicArrayListS/jnew_1 8))
    (JR/fset this :surroundArray (JR/afrom "INT" 2 [(JR/afrom "INT" 1 [(int (JR/unchecked-negate (JR/c2i 1))) (int (JR/unchecked-negate (JR/c2i 1)))]) (JR/afrom "INT" 1 [0 (int (JR/unchecked-negate (JR/c2i 1)))]) (JR/afrom "INT" 1 [1 (int (JR/unchecked-negate (JR/c2i 1)))]) (JR/afrom "INT" 1 [(int (JR/unchecked-negate (JR/c2i 1))) 1]) (JR/afrom "INT" 1 [0 1]) (JR/afrom "INT" 1 [1 1]) (JR/afrom "INT" 1 [1 0]) (JR/afrom "INT" 1 [(int (JR/unchecked-negate (JR/c2i 1))) 0])]))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CellPositionsUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CellPositionsUtil/jstatic_instance)))

    
(defn jm_getAll_5 [this p_geographicMapInterface p_topRightGeographicMapCellPosition p_columns p_rows p_reusableList]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_topRightGeographicMapCellPosition (volatile! p_topRightGeographicMapCellPosition) l_columns (volatile! p_columns) l_rows (volatile! p_rows) l_reusableList (volatile! p_reusableList) l_geographicMapCellPositionFactory (volatile! nil) l_lastColumn (volatile! nil) l_lastRow (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_columnIndex (volatile! nil) l_rowIndex (volatile! nil)](JR/method
        (JR/invoke @l_reusableList :jm_clear_0)
        (vreset! l_geographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_lastColumn (int (JR/unchecked-add (JR/invoke @l_topRightGeographicMapCellPosition :jm_getColumn_0) @l_columns)))
        (vreset! l_lastRow (int (JR/unchecked-add (JR/invoke @l_topRightGeographicMapCellPosition :jm_getRow_0) @l_rows)))
        (if (or (and (> @l_columns 1) (> @l_lastColumn (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getColumns_0))) (and (> @l_rows 1) (> @l_lastRow (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getRows_0))))
            (do
            (JR/jreturn @l_reusableList)))
        (do (vreset! l_rowIndex 0)
            (JR/jfor false false (< @l_rowIndex @l_rows) (do (JR/vinc l_rowIndex 1 :int false))
            (do (vreset! l_columnIndex 0)
                (JR/jfor false false (< @l_columnIndex @l_columns) (do (JR/vinc l_columnIndex 1 :int false))
                (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (int (JR/unchecked-add (JR/invoke @l_topRightGeographicMapCellPosition :jm_getColumn_0) @l_columnIndex)) (int (JR/unchecked-add (JR/invoke @l_topRightGeographicMapCellPosition :jm_getRow_0) @l_rowIndex))))
                (JR/invoke @l_reusableList :jm_add_1 @l_geographicMapCellPosition)))))
        @l_reusableList)))
(JR/signature 'CellPositionsUtil :jm_getAll_5 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;IILorg/allbinary/util/BasicArrayList;" 'jm_getAll_5)

    
(defn jm_getAllSurrounding_3 [this p_geographicMapInterface p_occupyList p_reusableList]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_occupyList (volatile! p_occupyList) l_reusableList (volatile! p_reusableList) l_layerGeographicMapCellPosition (volatile! nil) l_surroundingGeographicMapCellPositionList (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (JR/invoke @l_reusableList :jm_clear_0)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_occupyList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_layerGeographicMapCellPosition (JR/invoke @l_occupyList :jm_get_1 @l_index))
            (vreset! l_surroundingGeographicMapCellPositionList (JR/invoke this :jm_getAllSurroundingAt_3 @l_geographicMapInterface @l_layerGeographicMapCellPosition (JR/fget this :reusableSingleThreadedSurroundingList)))
            (do (vreset! l_index2 (int (JR/unchecked-subtract (JR/invoke @l_surroundingGeographicMapCellPositionList :jm_size_0) 1)))
                (JR/jfor false false (>= @l_index2 0) (do (JR/vinc l_index2 -1 :int false))
                (vreset! l_geographicMapCellPosition (JR/invoke @l_surroundingGeographicMapCellPositionList :jm_get_1 @l_index2))
                (if (and (not (JR/invoke @l_reusableList :jm_contains_1 @l_geographicMapCellPosition)) (not (JR/invoke @l_occupyList :jm_contains_1 @l_geographicMapCellPosition)))
                    (do
                    (JR/invoke @l_reusableList :jm_add_1 @l_geographicMapCellPosition)))))))
        @l_reusableList))
(JR/signature 'CellPositionsUtil :jm_getAllSurrounding_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/util/BasicArrayList;" 'jm_getAllSurrounding_3)

    
(defn jm_getAllSurroundingAt_3 [this p_geographicMapInterface p_layerGeographicMapCellPosition p_reusableSurroundingList]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_layerGeographicMapCellPosition (volatile! p_layerGeographicMapCellPosition) l_reusableSurroundingList (volatile! p_reusableSurroundingList) l_geographicMapCellPositionFactory (volatile! nil) l_tiledLayer (volatile! nil) l_row (volatile! nil) l_column (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (JR/invoke @l_reusableSurroundingList :jm_clear_0)
        (vreset! l_geographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_row 0)
        (vreset! l_column 0)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index 8) (do (JR/vinc l_index 1 :int false))
            (vreset! l_column (JR/add (JR/invoke @l_layerGeographicMapCellPosition :jm_getColumn_0) (JR/aget* (JR/aget* (JR/fget this :surroundArray) @l_index) 0)))
            (vreset! l_row (JR/add (JR/invoke @l_layerGeographicMapCellPosition :jm_getRow_0) (JR/aget* (JR/aget* (JR/fget this :surroundArray) @l_index) 1)))
            (if (JR/invoke @l_tiledLayer :jm_isOnTileLayer_2 @l_column @l_row)
                (do
                (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row))
                (JR/invoke @l_reusableSurroundingList :jm_add_1 @l_geographicMapCellPosition)))))
        @l_reusableSurroundingList))
(JR/signature 'CellPositionsUtil :jm_getAllSurroundingAt_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/util/BasicArrayList;" 'jm_getAllSurroundingAt_3)



