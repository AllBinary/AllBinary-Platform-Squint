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

(ns GeographicMapTopViewGameLayerBehavior1 (:require-macros [JR]))

(JR/register 'GeographicMapTopViewGameLayerBehavior1 'GeographicMapTopViewLayerBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :gravityUtil nil)
  (JR/fdefault this :geographicMapBehavior nil)
  (JR/fdefault this :autoStepBlocks false)
  (JR/fdefault this :offsetY 0)
  (JR/fdefault this :previousGeographicMapCellPosition nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :gravityUtil (JR/scall 'GravityUtil :jm_getInstance_0))
    (JR/fset this :geographicMapBehavior (MultiGeographicMapBehavior/jnew_0))
    (JR/fset this :previousGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
  this)

    
(defn jinit_3 [this p_maxGravityActionIndex p_autoStepBlocks p_offsetY]
  (let [ l_maxGravityActionIndex (volatile! p_maxGravityActionIndex) l_autoStepBlocks (volatile! p_autoStepBlocks) l_offsetY (volatile! p_offsetY)]
        (GeographicMapTopViewLayerBehavior/jinit_1 this @l_maxGravityActionIndex) (jinitfields this)
        (JR/fset this :autoStepBlocks @l_autoStepBlocks)
        (JR/fset this :offsetY @l_offsetY))
  this)

(defn jnew_3 [p_maxGravityActionIndex p_autoStepBlocks p_offsetY ]
  (let [o (JR/alloc 'GeographicMapTopViewGameLayerBehavior1)] (jinit_3 o p_maxGravityActionIndex p_autoStepBlocks p_offsetY) o))

    
(defn jm_gravity_4 [this p_velocityProperties p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition]
  (let [ l_velocityProperties (volatile! p_velocityProperties) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_hasSolidBlock (volatile! nil)]
        (if (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (JR/invoke (JR/fget this :geographicMapBehavior) :jm_getCellTypeAt_3 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_geographicMapCellPosition)
            (vreset! l_hasSolidBlock (JR/invoke this :jm_hasSolidBlock_2 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray))
            (if (not @l_hasSolidBlock)
                (do
                (JR/invoke (JR/fget this :gravityUtil) :jm_process_2 @l_velocityProperties (JR/fget (JR/fget this :gravityUtil) :GAME_GRAVITY_VELOCITY))
                (JR/invoke @l_velocityProperties :jm_limitXYToForwardAndReverseMaxVelocity_0)
                (JR/invoke this :jm_gravity_0))
                (do
                nil))))))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_gravity_4 "Lorg/allbinary/game/physics/velocity/VelocityProperties;[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_gravity_4)

    
(defn jm_getPosition_4 [this p_geographicMapInterfaceArray p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y) l_xCellPosition (volatile! nil) l_yCellPosition (volatile! nil)]
        (vreset! l_xCellPosition (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_layer :jm_getXP_0) (int (JR/unchecked-negate (JR/c2i @l_x))))) (JR/invoke @l_layer :jm_getWidth_0))))
        (vreset! l_yCellPosition (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_layer :jm_getYP_0) (int (JR/unchecked-negate (JR/c2i @l_y))))) (JR/invoke @l_layer :jm_getHeight_0))))
        (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getCellPositionAtXYNoThrow_2 @l_xCellPosition @l_yCellPosition)))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_getPosition_4 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_getPosition_4)

    
(defn jm_getLeftPosition_2 [this p_geographicMapInterfaceArray p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_layer (volatile! p_layer) l_xCellPosition (volatile! nil) l_yCellPosition (volatile! nil)]
        (vreset! l_xCellPosition (JR/invoke @l_layer :jm_getXP_0))
        (vreset! l_yCellPosition (int (JR/unchecked-add (JR/invoke @l_layer :jm_getYP_0) (JR/invoke @l_layer :jm_getHeight_0))))
        (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getCellPositionAtXYNoThrow_2 @l_xCellPosition @l_yCellPosition)))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_getLeftPosition_2 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_getLeftPosition_2)

    
(defn jm_getRightPosition_2 [this p_geographicMapInterfaceArray p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_layer (volatile! p_layer) l_xCellPosition (volatile! nil) l_yCellPosition (volatile! nil)]
        (vreset! l_xCellPosition (int (JR/unchecked-add (JR/invoke @l_layer :jm_getXP_0) (JR/invoke @l_layer :jm_getWidth_0))))
        (vreset! l_yCellPosition (int (JR/unchecked-add (JR/invoke @l_layer :jm_getYP_0) (JR/invoke @l_layer :jm_getHeight_0))))
        (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getCellPositionAtXYNoThrow_2 @l_xCellPosition @l_yCellPosition)))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_getRightPosition_2 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_getRightPosition_2)

    
(defn jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y) l_geographicMapCellPosition (volatile! nil) l_possibleStepGeographicMapCellPosition (volatile! nil) l_tiledLayer (volatile! nil) l_hasSolidBlock (volatile! nil)](JR/method
        (vreset! l_geographicMapCellPosition (JR/invoke this :jm_getPosition_4 @l_geographicMapInterfaceArray @l_layer @l_x @l_y))
        (if (and (not (JR/eq (JR/fget this :previousGeographicMapCellPosition) @l_geographicMapCellPosition)) (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))))
            (do
            (vreset! l_possibleStepGeographicMapCellPosition @l_geographicMapCellPosition)
            (vreset! l_tiledLayer (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getAllBinaryTiledLayer_0))
            (if (and (and (and (> (JR/invoke @l_possibleStepGeographicMapCellPosition :jm_getColumn_0) 0) (> (JR/invoke @l_possibleStepGeographicMapCellPosition :jm_getRow_0) 0)) (< (JR/invoke @l_possibleStepGeographicMapCellPosition :jm_getColumn_0) (JR/invoke @l_tiledLayer :jm_getColumns_0))) (< (JR/invoke @l_possibleStepGeographicMapCellPosition :jm_getRow_0) (JR/invoke @l_tiledLayer :jm_getRows_0)))
                (do
                (JR/invoke (JR/fget this :geographicMapBehavior) :jm_getCellTypeAt_3 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_possibleStepGeographicMapCellPosition)
                (vreset! l_hasSolidBlock (JR/invoke this :jm_hasSolidBlock_2 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray))
                (if @l_hasSolidBlock
                    (do
                    (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityXBasicDecimalP_0) :jm_setint_1 0)
                    (JR/fset this :previousGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
                    (JR/jreturn (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
                    (do
                    (JR/fset this :previousGeographicMapCellPosition @l_possibleStepGeographicMapCellPosition)
                    (JR/jreturn @l_possibleStepGeographicMapCellPosition)))))))
        (JR/fset this :previousGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
        (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6)

    
(defn jm_moveAndLand_7 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y) l_topViewCharacterInterface (volatile! nil)]
        (if (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (vreset! l_topViewCharacterInterface @l_layer)
            (JR/invoke @l_topViewCharacterInterface :jm_terrainMove_4 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_x @l_y))
            (do
            nil))))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_moveAndLand_7 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_moveAndLand_7)

    
(defn jm_move_6 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_x (volatile! p_x) l_y (volatile! p_y) l_geographicMapCellPosition (volatile! nil)]
        (vreset! l_geographicMapCellPosition (JR/invoke this :jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_velocityProperties @l_layer @l_x @l_y))
        (JR/invoke this :jm_moveAndLand_7 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_geographicMapCellPosition @l_velocityProperties @l_layer @l_x @l_y)
        (if (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
            (do
            false)
            (do
            true))))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_move_6 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_move_6)

    
(defn jm_left_4 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_geographicMapCellPosition (volatile! nil) l_possibleStepGeographicMapCellPosition (volatile! nil) l_hasSolidBlock (volatile! nil) l_topViewCharacterInterface (volatile! nil)]
        (vreset! l_geographicMapCellPosition (JR/invoke this :jm_getLeftPosition_2 @l_geographicMapInterfaceArray @l_layer))
        (if (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (vreset! l_possibleStepGeographicMapCellPosition (JR/invoke (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getGeographicMapCellPositionFactory_0) :jm_getAt_2 (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) (int (JR/unchecked-subtract (JR/invoke @l_geographicMapCellPosition :jm_getRow_0) 1))))
            (JR/invoke (JR/fget this :geographicMapBehavior) :jm_getCellTypeAt_3 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_possibleStepGeographicMapCellPosition)
            (vreset! l_hasSolidBlock (JR/invoke this :jm_hasSolidBlock_2 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray))
            (if @l_hasSolidBlock
                (do
                (if (JR/fget this :autoStepBlocks)
                    (do
                    (vreset! l_topViewCharacterInterface @l_layer)
                    (JR/invoke @l_topViewCharacterInterface :jm_leftp_0))
                    (do
                    (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityXBasicDecimalP_0) :jm_setint_1 0))))
                (do
                (vreset! l_topViewCharacterInterface @l_layer)
                (JR/invoke @l_topViewCharacterInterface :jm_leftp_0)))))))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_left_4 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_left_4)

    
(defn jm_right_4 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_velocityProperties p_layer]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_velocityProperties (volatile! p_velocityProperties) l_layer (volatile! p_layer) l_geographicMapCellPosition (volatile! nil) l_possibleStepGeographicMapCellPosition (volatile! nil) l_hasSolidBlock (volatile! nil) l_topViewCharacterInterface (volatile! nil)]
        (vreset! l_geographicMapCellPosition (JR/invoke this :jm_getRightPosition_2 @l_geographicMapInterfaceArray @l_layer))
        (if (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (vreset! l_possibleStepGeographicMapCellPosition (JR/invoke (JR/invoke (JR/aget* @l_geographicMapInterfaceArray 0) :jm_getGeographicMapCellPositionFactory_0) :jm_getAt_2 (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) (int (JR/unchecked-subtract (JR/invoke @l_geographicMapCellPosition :jm_getRow_0) 1))))
            (JR/invoke (JR/fget this :geographicMapBehavior) :jm_getCellTypeAt_3 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray @l_possibleStepGeographicMapCellPosition)
            (vreset! l_hasSolidBlock (JR/invoke this :jm_hasSolidBlock_2 @l_geographicMapInterfaceArray @l_geographicMapCellTypeArray))
            (if @l_hasSolidBlock
                (do
                (if (JR/fget this :autoStepBlocks)
                    (do
                    (vreset! l_topViewCharacterInterface @l_layer)
                    (JR/invoke @l_topViewCharacterInterface :jm_rightp_0))
                    (do
                    (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityXBasicDecimalP_0) :jm_setint_1 0))))
                (do
                (vreset! l_topViewCharacterInterface @l_layer)
                (JR/invoke @l_topViewCharacterInterface :jm_rightp_0)))))))
(JR/signature 'GeographicMapTopViewGameLayerBehavior1 :jm_right_4 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/game/physics/velocity/VelocityProperties;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_right_4)



