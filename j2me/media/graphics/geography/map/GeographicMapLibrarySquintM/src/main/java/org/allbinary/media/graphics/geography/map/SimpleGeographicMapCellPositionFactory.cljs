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

(ns SimpleGeographicMapCellPositionFactory (:require-macros [JR]))

(JR/register 'SimpleGeographicMapCellPositionFactory nil '[GeographicMapCellPositionFactoryInterface])

(def jsv_NULL_GEOGRAPHIC_MAP_CELL_POSITION (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_GEOGRAPHIC_MAP_CELL_POSITION [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
(defn jstatic_set_NULL_GEOGRAPHIC_MAP_CELL_POSITION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_GEOGRAPHIC_MAP_CELL_POSITION v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_GEOGRAPHIC_MAP_CELL_POSITION (GeographicMapCellPosition/jnew_6 (int (JR/unchecked-negate (JR/c2i 1))) (int (JR/unchecked-negate (JR/c2i 1))) (int (JR/unchecked-negate (JR/c2i 1))) (int (JR/unchecked-negate (JR/c2i 1))) (int (JR/unchecked-negate (JR/c2i 1))) (int (JR/unchecked-negate (JR/c2i 1)))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SimpleGeographicMapCellPositionFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_7 [this p_geographicMapInterface p_i_column p_i_row p_columns p_rows p_width p_height]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_i_column (volatile! p_i_column) l_i_row (volatile! p_i_row) l_columns (volatile! p_columns) l_rows (volatile! p_rows) l_width (volatile! p_width) l_height (volatile! p_height)]
        (GeographicMapCellPosition/jnew_6 @l_i_column @l_i_row @l_columns @l_rows @l_width @l_height)))
(JR/signature 'SimpleGeographicMapCellPositionFactory :jm_getInstance_7 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;IIIIII" 'jm_getInstance_7)



