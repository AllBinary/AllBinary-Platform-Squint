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

(ns LayerCoveringCellPositionsUtil (:require-macros [JR]))

(JR/register 'LayerCoveringCellPositionsUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LayerCoveringCellPositionsUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :cellPositionsUtil nil)
    (JR/fset this :cellPositionsUtil (JR/scall 'CellPositionsUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LayerCoveringCellPositionsUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LayerCoveringCellPositionsUtil/jstatic_instance)))

    
(defn jm_getAllXY_5 [this p_geographicMapInterface p_layerInterface p_x p_y p_reusableList]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_layerInterface (volatile! p_layerInterface) l_x (volatile! p_x) l_y (volatile! p_y) l_reusableList (volatile! p_reusableList) l_topLeftGeographicMapCellPosition (volatile! nil)]
        (vreset! l_topLeftGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXY_2 @l_x @l_y))
        (JR/invoke this :jm_getAll_4 @l_geographicMapInterface @l_topLeftGeographicMapCellPosition @l_layerInterface @l_reusableList)))
(JR/signature 'LayerCoveringCellPositionsUtil :jm_getAllXY_5 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/layer/AllBinaryLayer;IILorg/allbinary/util/BasicArrayList;" 'jm_getAllXY_5)

    
(defn jm_getAll_4 [this p_geographicMapInterface p_topLeftGeographicMapCellPosition p_layerInterface p_reusableList]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_topLeftGeographicMapCellPosition (volatile! p_topLeftGeographicMapCellPosition) l_layerInterface (volatile! p_layerInterface) l_reusableList (volatile! p_reusableList) l_columns (volatile! nil) l_rows (volatile! nil)]
        (JR/invoke @l_reusableList :jm_clear_0)
        (vreset! l_columns (JR/idiv (JR/invoke @l_layerInterface :jm_getWidth_0) (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getCellWidth_0)))
        (vreset! l_rows (JR/idiv (JR/invoke @l_layerInterface :jm_getHeight_0) (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getCellHeight_0)))
        (if (== @l_columns 0)
            (do
            (vreset! l_columns 1)))
        (if (== @l_rows 0)
            (do
            (vreset! l_rows 1)))
        (JR/invoke (JR/fget this :cellPositionsUtil) :jm_getAll_5 @l_geographicMapInterface @l_topLeftGeographicMapCellPosition @l_columns @l_rows @l_reusableList)))
(JR/signature 'LayerCoveringCellPositionsUtil :jm_getAll_4 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/util/BasicArrayList;" 'jm_getAll_4)



