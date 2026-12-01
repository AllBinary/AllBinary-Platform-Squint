;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.behavior.topview

(ns NonPlayerTopViewCharacterBehavior (:require-macros [JR]))

(JR/register 'NonPlayerTopViewCharacterBehavior 'TopViewCharacterBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :geographicMapBehavior nil)
  (JR/fdefault this :CLIFF nil)
    (JR/fset this :geographicMapBehavior (MultiGeographicMapBehavior/jnew_0))
    (JR/fset this :CLIFF (BasicTerrainInfo/jnew_1 (JR/fget (JR/scall 'AngleFactory :jm_getInstance_0) :DOWN)))
  this)

(defn jinit_0 [this]
  (TopViewCharacterBehavior/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NonPlayerTopViewCharacterBehavior)] (jinit_0 o) o))

    
(defn jm_terrainEvent_7 [this p_layer p_direction p_x p_y p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition]
  (let [ l_layer (volatile! p_layer) l_direction (volatile! p_direction) l_x (volatile! p_x) l_y (volatile! p_y) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_maxColumns (volatile! nil) l_nextTerrainGeographicMapCellPosition (volatile! nil) l_geographicMapCellPositionFactory (volatile! nil) l_hasSolidBlock (volatile! nil) l_terrainEvent (volatile! nil)]
        (vreset! l_maxColumns (JR/invoke (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getAllBinaryTiledLayer_0) :jm_getColumns_0))
        (if (and (> (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) 0) (< (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) @l_maxColumns))
            (do
            (vreset! l_nextTerrainGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
            (vreset! l_geographicMapCellPositionFactory (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getGeographicMapCellPositionFactory_0))
            (if (JR/eq @l_direction (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :LEFT))
                (do
                (vreset! l_nextTerrainGeographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (int (JR/unchecked-subtract (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_geographicMapCellPosition :jm_getRow_0))))
                (if (JR/eq @l_direction (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :RIGHT))
                (do
                (vreset! l_nextTerrainGeographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 (int (JR/unchecked-add (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) 1)) (JR/invoke @l_geographicMapCellPosition :jm_getRow_0))))))
            (JR/invoke (JR/fget this :geographicMapBehavior) :jm_getCellTypeAt_3 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_nextTerrainGeographicMapCellPosition)
            (vreset! l_hasSolidBlock (JR/invoke this :jm_hasSolidBlock_2 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray))
            (if (not @l_hasSolidBlock)
                (do
                (vreset! l_terrainEvent (JR/invoke (JR/scall 'TerrainEventCircularStaticPool :jm_getInstance_0) :jm_getNext_1 (JR/fget this :CLIFF)))
                (JR/invoke (JR/scall 'TerrainEventHandler :jm_getInstance_1 @l_layer) :jm_fireEvent_1 @l_terrainEvent)))))))
(JR/signature 'NonPlayerTopViewCharacterBehavior :jm_terrainEvent_7 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/direction/Direction;II[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_terrainEvent_7)

    
(defn jm_terrainMove_4 [this p_layer p_geographicMapInterfaceArray p_x p_y]
  (let [ l_layer (volatile! p_layer) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke @l_layer :jm_moveDXY_2 @l_x @l_y)))
(JR/signature 'NonPlayerTopViewCharacterBehavior :jm_terrainMove_4 "Lorg/allbinary/layer/AllBinaryLayer;[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;II" 'jm_terrainMove_4)



