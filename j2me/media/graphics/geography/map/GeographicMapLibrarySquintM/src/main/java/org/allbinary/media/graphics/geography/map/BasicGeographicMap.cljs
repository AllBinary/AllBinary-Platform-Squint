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

(ns BasicGeographicMap (:require-macros [JR]))

(JR/register 'BasicGeographicMap 'SimpleGeographicMap '[GeographicMapInterface])

(def jsv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY)
(defn jstatic_set_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY (JR/anew "Object" 1 0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :mathUtil nil)
  (JR/fdefault this :geographicMapCellPositionFactory nil)
  (JR/fdefault this :geographicMapCellPositionFactoryInterface nil)
  (JR/fdefault this :geographicMapCellTypeFactory nil)
    (JR/fset this :mathUtil (JR/scall 'MathUtil :jm_getInstance_0))
  this)

    
(defn jinit_9 [this p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory]
  (let [ l_id (volatile! p_id) l_name (volatile! p_name) l_cellTypeIdToGeographicMapCellType (volatile! p_cellTypeIdToGeographicMapCellType) l_tiledLayer (volatile! p_tiledLayer) l_foregroundBasicColor (volatile! p_foregroundBasicColor) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_geographicMapCellPositionFactoryInterface (volatile! p_geographicMapCellPositionFactoryInterface) l_geographicMapCellPositionBaseFactory (volatile! p_geographicMapCellPositionBaseFactory) l_geographicMapCellTypeFactory (volatile! p_geographicMapCellTypeFactory)]
        (SimpleGeographicMap/jinit_6 this @l_id @l_name @l_cellTypeIdToGeographicMapCellType @l_tiledLayer @l_foregroundBasicColor @l_backgroundBasicColor) (jinitfields this)
        (JR/fset this :geographicMapCellPositionFactoryInterface @l_geographicMapCellPositionFactoryInterface)
        (JR/fset this :geographicMapCellPositionFactory (JR/invoke @l_geographicMapCellPositionBaseFactory :jm_getInstance_1 this))
        (JR/fset this :geographicMapCellTypeFactory @l_geographicMapCellTypeFactory))
  this)

(defn jnew_9 [p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory ]
  (let [o (JR/alloc 'BasicGeographicMap)] (jinit_9 o p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory) o))

    
(defn jm_getCellPosition_2 [this p_direction p_oldGeographicMapCellPosition]
  (let [ l_direction (volatile! p_direction) l_oldGeographicMapCellPosition (volatile! p_oldGeographicMapCellPosition)](JR/method
        (let [jswitch @l_direction]
            (cond
            (or (JR/case-eq jswitch 0)) (do
                (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0))))
            (or (JR/case-eq jswitch 1)) (do
                (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0))))
            (or (JR/case-eq jswitch 2)) (do
                (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) 1)))))
            (or (JR/case-eq jswitch 3)) (do
                (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) 1)))))
            :else (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Only Four Directions"))))))))
(JR/signature 'BasicGeographicMap :jm_getCellPosition_2 "ILorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellPosition_2)

    
(defn jm_getCellPositionNoThrow_2 [this p_direction p_oldGeographicMapCellPosition]
  (let [ l_direction (volatile! p_direction) l_oldGeographicMapCellPosition (volatile! p_oldGeographicMapCellPosition)](JR/method
        (let [jswitch @l_direction]
            (cond
            (or (JR/case-eq jswitch 0)) (do
                (if (>= (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) 1)) 0)
                    (do
                    (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0))))
                    (do
                    (JR/jreturn (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))))
            (or (JR/case-eq jswitch 1)) (do
                (if (< (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke (JR/invoke this :jm_getAllBinaryTiledLayer_0) :jm_getColumns_0))
                    (do
                    (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0))))
                    (do
                    (JR/jreturn (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))))
            (or (JR/case-eq jswitch 2)) (do
                (if (>= (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) 1)) 0)
                    (do
                    (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) 1)))))
                    (do
                    (JR/jreturn (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))))
            (or (JR/case-eq jswitch 3)) (do
                (if (< (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) 1)) (JR/invoke (JR/invoke this :jm_getAllBinaryTiledLayer_0) :jm_getRows_0))
                    (do
                    (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) 1)))))
                    (do
                    (JR/jreturn (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))))
            :else (do
                (JR/jreturn (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))))))))
(JR/signature 'BasicGeographicMap :jm_getCellPositionNoThrow_2 "ILorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellPositionNoThrow_2)

    
(defn jm_isOfFourDirections_2 [this p_oldGeographicMapCellPosition p_newGeographicMapCellPosition]
  (let [ l_oldGeographicMapCellPosition (volatile! p_oldGeographicMapCellPosition) l_newGeographicMapCellPosition (volatile! p_newGeographicMapCellPosition) l_index (volatile! nil)](JR/method
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index 4) (do (JR/vinc l_index 1 :int false))
            (if (JR/eq @l_newGeographicMapCellPosition (JR/invoke this :jm_getCellPositionNoThrow_2 @l_index @l_oldGeographicMapCellPosition))
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'BasicGeographicMap :jm_isOfFourDirections_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_isOfFourDirections_2)

    
(defn jm_getCellPositionAtXY_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y) l_allBinaryTiledLayer (volatile! nil) l_i_column (volatile! nil) l_i_row (volatile! nil)]
        (vreset! l_allBinaryTiledLayer (JR/invoke this :jm_getAllBinaryTiledLayer_0))
        (vreset! l_i_column (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_x (JR/invoke @l_allBinaryTiledLayer :jm_getCellHeight_0))))
        (vreset! l_i_row (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_y (JR/invoke @l_allBinaryTiledLayer :jm_getCellWidth_0))))
        (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 @l_i_column @l_i_row)))
(JR/signature 'BasicGeographicMap :jm_getCellPositionAtXY_2 "II" 'jm_getCellPositionAtXY_2)

    
(defn jm_getCellPositionAtXYNoThrow_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y) l_allBinaryTiledLayer (volatile! nil) l_i_column (volatile! nil) l_i_row (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_allBinaryTiledLayer (JR/invoke this :jm_getAllBinaryTiledLayer_0))
        (vreset! l_i_column (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_x (JR/invoke @l_allBinaryTiledLayer :jm_getCellHeight_0))))
        (vreset! l_i_row (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_y (JR/invoke @l_allBinaryTiledLayer :jm_getCellWidth_0))))
        (if (and (> (JR/invoke @l_allBinaryTiledLayer :jm_getColumns_0) @l_i_column) (> (JR/invoke @l_allBinaryTiledLayer :jm_getRows_0) @l_i_row))
            (do
            (try (do
                (JR/jreturn (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 @l_i_column @l_i_row)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/jreturn (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) :else (throw jt))))))
            (do
            (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))))))
(JR/signature 'BasicGeographicMap :jm_getCellPositionAtXYNoThrow_2 "II" 'jm_getCellPositionAtXYNoThrow_2)

    
(defn jm_isOnMap_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_allBinaryTiledLayer (volatile! nil) l_i_column (volatile! nil) l_i_row (volatile! nil)]
        (vreset! l_allBinaryTiledLayer (JR/invoke this :jm_getAllBinaryTiledLayer_0))
        (vreset! l_i_column (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0))
        (vreset! l_i_row (JR/invoke @l_geographicMapCellPosition :jm_getRow_0))
        (if (and (> (JR/invoke @l_allBinaryTiledLayer :jm_getColumns_0) @l_i_column) (> (JR/invoke @l_allBinaryTiledLayer :jm_getRows_0) @l_i_row))
            (do
            true)
            (do
            false))))
(JR/signature 'BasicGeographicMap :jm_isOnMap_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_isOnMap_1)

    
(defn jm_getCellPositionAtNoThrow_5 [this p_x p_y p_x2 p_y2 p_geographicMapCellPositionList]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y) l_x2 (volatile! p_x2) l_y2 (volatile! p_y2) l_geographicMapCellPositionList (volatile! p_geographicMapCellPositionList) l_allBinaryTiledLayer (volatile! nil) l_i_columnMin (volatile! nil) l_i_rowMin (volatile! nil) l_i_columnMax (volatile! nil) l_i_rowMax (volatile! nil) l_rowIndex (volatile! nil) l_columnIndex (volatile! nil)]
        (JR/invoke @l_geographicMapCellPositionList :jm_clear_0)
        (vreset! l_allBinaryTiledLayer (JR/invoke this :jm_getAllBinaryTiledLayer_0))
        (vreset! l_i_columnMin (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_x (JR/invoke @l_allBinaryTiledLayer :jm_getCellHeight_0))))
        (vreset! l_i_rowMin (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_y (JR/invoke @l_allBinaryTiledLayer :jm_getCellWidth_0))))
        (vreset! l_i_columnMax (int (JR/unchecked-add (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_x2 (JR/invoke @l_allBinaryTiledLayer :jm_getCellHeight_0))) 1)))
        (vreset! l_i_rowMax (int (JR/unchecked-add (JR/invoke (JR/fget this :mathUtil) :jm_abs_1 (JR/idiv @l_y2 (JR/invoke @l_allBinaryTiledLayer :jm_getCellWidth_0))) 1)))
        (do (vreset! l_columnIndex @l_i_columnMin)
            (JR/jfor false false (< @l_columnIndex @l_i_columnMax) (do (JR/vinc l_columnIndex 1 :int false))
            (do (vreset! l_rowIndex @l_i_rowMin)
                (JR/jfor false false (< @l_rowIndex @l_i_rowMax) (do (JR/vinc l_rowIndex 1 :int false))
                (if (and (> (JR/invoke @l_allBinaryTiledLayer :jm_getColumns_0) @l_columnIndex) (> (JR/invoke @l_allBinaryTiledLayer :jm_getRows_0) @l_rowIndex))
                    (do
                    (JR/invoke @l_geographicMapCellPositionList :jm_add_1 (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getAt_2 @l_columnIndex @l_rowIndex))))))))
        @l_geographicMapCellPositionList))
(JR/signature 'BasicGeographicMap :jm_getCellPositionAtNoThrow_5 "IIIILorg/allbinary/util/BasicArrayList;" 'jm_getCellPositionAtNoThrow_5)

    
(defn jm_getCellPositionsAt_3 [this p_layer p_currentCellPositionArray p_cellPositionArray]
  (let [ l_layer (volatile! p_layer) l_currentCellPositionArray (volatile! p_currentCellPositionArray) l_cellPositionArray (volatile! p_cellPositionArray) l_hasChanged (volatile! nil) l_size (volatile! nil) l_size2 (volatile! nil) l_xPortion (volatile! nil) l_yPortion (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_hasChanged false)
        (vreset! l_size (JR/alen @l_cellPositionArray))
        (vreset! l_size2 (JR/alen (JR/aget* @l_cellPositionArray 0)))
        (vreset! l_xPortion (JR/idiv (JR/invoke @l_layer :jm_getXP_0) (int (JR/unchecked-subtract @l_size 1))))
        (vreset! l_yPortion (JR/idiv (JR/invoke @l_layer :jm_getYP_0) (int (JR/unchecked-subtract @l_size 1))))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_size2) (do (JR/vinc l_index2 1 :int false))
                (vreset! l_x (JR/imul @l_xPortion @l_index))
                (vreset! l_y (JR/imul @l_yPortion @l_index))
                (JR/aset* (JR/aget* @l_cellPositionArray @l_index) @l_index2 (JR/invoke this :jm_getCellPositionAtXY_2 @l_x @l_y))
                (if (not (JR/eq (JR/aget* (JR/aget* @l_currentCellPositionArray @l_index) @l_index2) (JR/aget* (JR/aget* @l_cellPositionArray @l_index) @l_index2)))
                    (do
                    (vreset! l_hasChanged true)))))))
        @l_hasChanged))
(JR/signature 'BasicGeographicMap :jm_getCellPositionsAt_3 "Lorg/allbinary/layer/Layer;[[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;[[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellPositionsAt_3)

    
(defn jm_getCellTypeAtXY_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y) l_cellPosition (volatile! nil)]
        (vreset! l_cellPosition (JR/invoke this :jm_getCellPositionAtXY_2 @l_x @l_y))
        (JR/invoke this :jm_getCellTypeAt_1 @l_cellPosition)))
(JR/signature 'BasicGeographicMap :jm_getCellTypeAtXY_2 "II" 'jm_getCellTypeAtXY_2)

    
(defn jm_getGeographicMapCellPositionFactory_0 [this]
  (let []
        (JR/fget this :geographicMapCellPositionFactory)))

    
(defn jm_getGeographicMapCellPositionFactoryInterface_0 [this]
  (let []
        (JR/fget this :geographicMapCellPositionFactoryInterface)))

    
(defn jm_getGeographicMapCellTypeFactory_0 [this]
  (let []
        (JR/fget this :geographicMapCellTypeFactory)))

    
(defn jm_getId_0 [this]
  (let []
        (JR/invoke-super 'SimpleGeographicMap this :jm_getId_0)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/invoke-super 'SimpleGeographicMap this :jm_getName_0)))

    
(defn jm_reset_0 [this]
  (let []
        (JR/invoke-super 'SimpleGeographicMap this :jm_reset_0)))

    
(defn jm_getAllBinaryTiledLayer_0 [this]
  (let []
        (JR/invoke-super 'SimpleGeographicMap this :jm_getAllBinaryTiledLayer_0)))

    
(defn jm_getCellTypeFromMapCellTypeInt_1 [this p_cellTypeId]
  (let [ l_cellTypeId (volatile! p_cellTypeId)]
        (JR/invoke-super 'SimpleGeographicMap this :jm_getCellTypeFromMapCellTypeInt_1 @l_cellTypeId)))
(JR/signature 'BasicGeographicMap :jm_getCellTypeFromMapCellTypeInt_1 "I" 'jm_getCellTypeFromMapCellTypeInt_1)

    
(defn jm_getCellTypeAt_1 [this p_cellPosition]
  (let [ l_cellPosition (volatile! p_cellPosition)]
        (JR/invoke-super 'SimpleGeographicMap this :jm_getCellTypeAt_1 @l_cellPosition)))
(JR/signature 'BasicGeographicMap :jm_getCellTypeAt_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellTypeAt_1)

    
(defn jm_getForegroundBasicColor_0 [this]
  (let []
        (JR/invoke-super 'SimpleGeographicMap this :jm_getForegroundBasicColor_0)))

    
(defn jm_getBackgroundBasicColor_0 [this]
  (let []
        (JR/invoke-super 'SimpleGeographicMap this :jm_getBackgroundBasicColor_0)))



