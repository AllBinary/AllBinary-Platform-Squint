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

(ns GeographicMapCellPositionTracking (:require-macros [JR]))

(JR/register 'GeographicMapCellPositionTracking nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :currentGeographicMapCellPosition nil)
  (JR/fdefault this :previousGeographicMapCellPosition nil)
  (JR/fdefault this :newGeographicMapCellPosition nil)
  (JR/fdefault this :currentCellType nil)
    (JR/fset this :currentGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :previousGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :newGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :currentCellType (JR/sget 'GeographicMapCellType "NULL_GEOGRAPHIC_MAP_CELL_TYPE"))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapCellPositionTracking)] (jinit_0 o) o))

    
(defn jm_getCurrentOverCellType_1 [this p_geographicMap]
  (let [ l_geographicMap (volatile! p_geographicMap) l_geographicMapCellPosition (volatile! nil)]
        (vreset! l_geographicMapCellPosition (JR/fget this :currentGeographicMapCellPosition))
        (if (not (JR/eq @l_geographicMapCellPosition (JR/fget this :previousGeographicMapCellPosition)))
            (do
            (JR/fset this :currentCellType (JR/invoke @l_geographicMap :jm_getCellTypeAt_1 @l_geographicMapCellPosition))))
        (JR/fget this :currentCellType)))
(JR/signature 'GeographicMapCellPositionTracking :jm_getCurrentOverCellType_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_getCurrentOverCellType_1)

    
(defn jm_updateStart_2 [this p_gameCanvasInterface p_layer]
  (let [ l_gameCanvasInterface (volatile! p_gameCanvasInterface) l_layer (volatile! p_layer) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)](JR/method
        (if (not (JR/eq @l_gameCanvasInterface (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (vreset! l_geographicMapCompositeInterface (JR/invoke @l_gameCanvasInterface :jm_getLayerManager_0))
            (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
            (JR/fset this :newGeographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXY_2 (int (JR/unchecked-add (JR/invoke @l_layer :jm_getXP_0) (JR/invoke @l_layer :jm_getHalfWidth_0))) (int (JR/unchecked-add (JR/invoke @l_layer :jm_getYP_0) (JR/invoke @l_layer :jm_getHalfHeight_0)))))
            (if (not (JR/eq (JR/fget this :newGeographicMapCellPosition) (JR/fget this :currentGeographicMapCellPosition)))
                (do
                (JR/fset this :currentGeographicMapCellPosition (JR/fget this :newGeographicMapCellPosition))
                (JR/jreturn true)))))
        false)))
(JR/signature 'GeographicMapCellPositionTracking :jm_updateStart_2 "Lorg/allbinary/game/displayable/canvas/AllBinaryGameCanvasInterface;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_updateStart_2)

    
(defn jm_updateEnd_0 [this]
  (let [](JR/method
        (if (not (JR/eq (JR/fget this :currentGeographicMapCellPosition) (JR/fget this :previousGeographicMapCellPosition)))
            (do
            (JR/fset this :previousGeographicMapCellPosition (JR/fget this :currentGeographicMapCellPosition))
            (JR/jreturn true)))
        false)))

    
(defn jm_getPreviousGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :previousGeographicMapCellPosition)))

    
(defn jm_getCurrentGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :currentGeographicMapCellPosition)))



