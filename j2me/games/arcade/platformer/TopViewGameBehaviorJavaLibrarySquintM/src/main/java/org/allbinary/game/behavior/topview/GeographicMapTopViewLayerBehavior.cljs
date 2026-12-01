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

(ns GeographicMapTopViewLayerBehavior (:require-macros [JR]))

(JR/register 'GeographicMapTopViewLayerBehavior 'TopViewGameLayerBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_maxGravityActionIndex]
  (let [ l_maxGravityActionIndex (volatile! p_maxGravityActionIndex)]
        (TopViewGameLayerBehavior/jinit_1 this @l_maxGravityActionIndex) (jinitfields this))
  this)

(defn jnew_1 [p_maxGravityActionIndex ]
  (let [o (JR/alloc 'GeographicMapTopViewLayerBehavior)] (jinit_1 o p_maxGravityActionIndex) o))

    
(defn jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6)

    
(defn jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5)

    
(defn jm_getGeographicMapCellPositionFromListIfNotSolidBlockOrOffMap_5 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPositionList p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPositionList (volatile! p_geographicMapCellPositionList) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_getGeographicMapCellPositionFromListIfNotSolidBlockOrOffMap_5 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_getGeographicMapCellPositionFromListIfNotSolidBlockOrOffMap_5)

    
(defn jm_gravity_4 [this p_velocityProperties p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition]
  (let [ l_velocityProperties (volatile! p_velocityProperties) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        nil))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_gravity_4 "Lorg/allbinary/game/physics/velocity/VelocityProperties;[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_gravity_4)

    
(defn jm_left_4 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        nil))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_left_4 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_left_4)

    
(defn jm_move_6 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y)]
        false))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_move_6 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_move_6)

    
(defn jm_moveAndLand_7 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_moveAndLand_7 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_moveAndLand_7)

    
(defn jm_right_4 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer)]
        nil))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_right_4 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_right_4)

    
(defn jm_hasSolidBlock_2 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_size (volatile! nil) l_basicTopViewGeographicMapCellTypeFactory (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (vreset! l_basicTopViewGeographicMapCellTypeFactory nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_basicTopViewGeographicMapCellTypeFactory (JR/invoke (JR/aget* @l_geographicMapInterfaceArray @l_index) :jm_getGeographicMapCellTypeFactory_0))
            (if (JR/invoke (JR/fget @l_basicTopViewGeographicMapCellTypeFactory :BLOCK_CELL_TYPE) :jm_isType_1 (JR/aget* @l_geographicMapCellTypeArray @l_index))
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_hasSolidBlock_2 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_hasSolidBlock_2)

    
(defn jm_isOffMap_2 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_size (volatile! nil) l_basicTopViewGeographicMapCellTypeFactory (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (vreset! l_basicTopViewGeographicMapCellTypeFactory nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_basicTopViewGeographicMapCellTypeFactory (JR/invoke (JR/aget* @l_geographicMapInterfaceArray @l_index) :jm_getGeographicMapCellTypeFactory_0))
            (if (JR/invoke (JR/fget @l_basicTopViewGeographicMapCellTypeFactory :OFF_MAP_CELL_TYPE) :jm_isType_1 (JR/aget* @l_geographicMapCellTypeArray @l_index))
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'GeographicMapTopViewLayerBehavior :jm_isOffMap_2 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_isOffMap_2)



