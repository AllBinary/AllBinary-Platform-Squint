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
;; package org.allbinary.game.layer.geographic.map

(ns LayerPartialCellPositionsUtil (:require-macros [JR]))

(JR/register 'LayerPartialCellPositionsUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LayerPartialCellPositionsUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LayerPartialCellPositionsUtil)] (jinit_0 o) o))

    
(defn jm_getAll_3 [this p_geographicMapInterface p_layerInterface p_reusableList]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_layerInterface (volatile! p_layerInterface) l_reusableList (volatile! p_reusableList) l_topLeftGeographicMapCellPosition (volatile! nil) l_topRightGeographicMapCellPosition (volatile! nil) l_bottomLeftGeographicMapCellPosition (volatile! nil) l_bottomRightGeographicMapCellPosition (volatile! nil)]
        (JR/invoke @l_reusableList :jm_clear_0)
        (vreset! l_topLeftGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (JR/invoke @l_layerInterface :jm_getXP_0) (JR/invoke @l_layerInterface :jm_getYP_0)))
        (vreset! l_topRightGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getXP_0) (JR/invoke @l_layerInterface :jm_getWidth_0))) (JR/invoke @l_layerInterface :jm_getYP_0)))
        (vreset! l_bottomLeftGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (JR/invoke @l_layerInterface :jm_getXP_0) (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getYP_0) (JR/invoke @l_layerInterface :jm_getHeight_0)))))
        (vreset! l_bottomRightGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getXP_0) (JR/invoke @l_layerInterface :jm_getWidth_0))) (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getYP_0) (JR/invoke @l_layerInterface :jm_getHeight_0)))))
        (if (not (JR/eq @l_topLeftGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_topLeftGeographicMapCellPosition)))
        (if (and (not (JR/eq @l_topRightGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) (not (JR/eq @l_topLeftGeographicMapCellPosition @l_topRightGeographicMapCellPosition)))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_topRightGeographicMapCellPosition)))
        (if (and (not (JR/eq @l_bottomLeftGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) (not (JR/invoke @l_reusableList :jm_contains_1 @l_bottomLeftGeographicMapCellPosition)))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_bottomLeftGeographicMapCellPosition)))
        (if (and (not (JR/eq @l_bottomRightGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) (not (JR/invoke @l_reusableList :jm_contains_1 @l_bottomRightGeographicMapCellPosition)))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_bottomRightGeographicMapCellPosition)))
        @l_reusableList))
(JR/signature 'LayerPartialCellPositionsUtil :jm_getAll_3 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/util/BasicArrayList;" 'jm_getAll_3)

    
(defn jm_getAllDXY_5 [this p_geographicMapInterface p_layerInterface p_dx p_dy p_reusableList]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_layerInterface (volatile! p_layerInterface) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_reusableList (volatile! p_reusableList) l_topLeftGeographicMapCellPosition (volatile! nil) l_topRightGeographicMapCellPosition (volatile! nil) l_bottomLeftGeographicMapCellPosition (volatile! nil) l_bottomRightGeographicMapCellPosition (volatile! nil)]
        (JR/invoke @l_reusableList :jm_clear_0)
        (vreset! l_topLeftGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getXP_0) @l_dx)) (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getYP_0) @l_dy))))
        (vreset! l_topRightGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getXP_0) (JR/invoke @l_layerInterface :jm_getWidth_0))) @l_dx)) (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getYP_0) @l_dy))))
        (vreset! l_bottomLeftGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getXP_0) @l_dx)) (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getYP_0) (JR/invoke @l_layerInterface :jm_getHeight_0))) @l_dy))))
        (vreset! l_bottomRightGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getXP_0) (JR/invoke @l_layerInterface :jm_getWidth_0))) @l_dx)) (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_layerInterface :jm_getYP_0) (JR/invoke @l_layerInterface :jm_getHeight_0))) @l_dy))))
        (if (not (JR/eq @l_topLeftGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_topLeftGeographicMapCellPosition)))
        (if (and (not (JR/eq @l_topRightGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) (not (JR/eq @l_topLeftGeographicMapCellPosition @l_topRightGeographicMapCellPosition)))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_topRightGeographicMapCellPosition)))
        (if (and (not (JR/eq @l_bottomLeftGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) (not (JR/invoke @l_reusableList :jm_contains_1 @l_bottomLeftGeographicMapCellPosition)))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_bottomLeftGeographicMapCellPosition)))
        (if (and (not (JR/eq @l_bottomRightGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) (not (JR/invoke @l_reusableList :jm_contains_1 @l_bottomRightGeographicMapCellPosition)))
            (do
            (JR/invoke @l_reusableList :jm_add_1 @l_bottomRightGeographicMapCellPosition)))
        @l_reusableList))
(JR/signature 'LayerPartialCellPositionsUtil :jm_getAllDXY_5 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/layer/AllBinaryLayer;IILorg/allbinary/util/BasicArrayList;" 'jm_getAllDXY_5)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LayerPartialCellPositionsUtil/jstatic_instance)))



