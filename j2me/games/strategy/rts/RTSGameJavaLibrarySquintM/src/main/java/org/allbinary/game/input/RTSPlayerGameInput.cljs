;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.input

(ns RTSPlayerGameInput (:require-macros [JR]))

(JR/register 'RTSPlayerGameInput 'PlayerGameInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputProcessorArray nil)
  (JR/fdefault this :removeInputProcessorArray nil)
  (JR/fdefault this :inputList nil)
  (JR/fdefault this :isSingleKeyProcessing false)
  (JR/fdefault this :gameCanvas nil)
  (JR/fdefault this :motionGestureInputList nil)
  (JR/fdefault this :scrollPlayerGameInput nil)
  (JR/fdefault this :selectedRTSLayerPlayerGameInput nil)
  (JR/fdefault this :towerInfoPaintable nil)
  (JR/fdefault this :rtsPlayerLayerInterface nil)
  (JR/fdefault this :layerPositionFinderInterface nil)
  (JR/fdefault this :selectedRtsFormInput nil)
    (JR/fset this :inputProcessorArray (JR/anew "Object" 1 (JR/fget (JR/scall 'InputFactory :jm_getInstance_0) :MAX)))
    (JR/fset this :removeInputProcessorArray (JR/anew "Object" 1 (JR/fget (JR/scall 'InputFactory :jm_getInstance_0) :MAX)))
    (JR/fset this :isSingleKeyProcessing (or (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'InputFeatureFactory :jm_getInstance_0) :SINGLE_KEY_REPEAT_PRESS)) (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'InputFeatureFactory :jm_getInstance_0) :SINGLE_KEY_PRESS))))
    (JR/fset this :motionGestureInputList (BasicArrayListD/jnew_0))
    (JR/fset this :selectedRtsFormInput (JR/scall 'NullRTSFormInputFactory :jm_getInstance_0))
  this)

    
(defn jinit_7 [this p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface]
  (let [ l_gameCanvas (volatile! p_gameCanvas) l_inputList (volatile! p_inputList) l_playerInputId (volatile! p_playerInputId) l_towerInfoPaintable (volatile! p_towerInfoPaintable) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerPositionFinderInterface (volatile! p_layerPositionFinderInterface) l_selectRTSLayerVisitorFactoryInterface (volatile! p_selectRTSLayerVisitorFactoryInterface) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (PlayerGameInput/jinit_3 this @l_inputList (BasicArrayListD/jnew_0) @l_playerInputId) (jinitfields this)
        (JR/invoke this :jm_initInputProcessors_0)
        (JR/fset this :gameCanvas @l_gameCanvas)
        (JR/fset this :inputList @l_inputList)
        (JR/fset this :towerInfoPaintable @l_towerInfoPaintable)
        (JR/fset this :rtsPlayerLayerInterface @l_rtsPlayerLayerInterface)
        (JR/fset this :selectedRTSLayerPlayerGameInput (SelectedRTSLayersPlayerGameInput/jnew_5 (JR/invoke this :jm_getRTSLayerInfoPaintable_0) (JR/invoke this :jm_getRtsPlayerLayerInterface_0) (JR/fget this :inputList) @l_playerInputId @l_selectRTSLayerVisitorFactoryInterface))
        (if (not (JR/eq (JR/fget this :rtsPlayerLayerInterface) (JR/sget 'NullRTSLayer "NULL_RTS_LAYER")))
            (do
            (JR/invoke this :jm_setSelectedRtsFormInput_1 (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_getRTSFormInput_0))))
        (vreset! l_geographicMapCompositeInterface (JR/invoke (JR/fget this :gameCanvas) :jm_getLayerManager_0))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/fset this :scrollPlayerGameInput (ScrollMapPlayerGameInput/jnew_3 @l_geographicMapInterface (JR/fget this :inputList) @l_playerInputId))
        (JR/fset this :layerPositionFinderInterface @l_layerPositionFinderInterface))
  this)

(defn jnew_7 [p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface ]
  (let [o (JR/alloc 'RTSPlayerGameInput)] (jinit_7 o p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager)]
        (JR/invoke (JR/fget this :selectedRTSLayerPlayerGameInput) :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (if (not (JR/eq (JR/fget this :selectedRtsFormInput) (JR/scall 'NullRTSFormInputFactory :jm_getInstance_0)))
            (do
            (JR/invoke (JR/fget this :selectedRtsFormInput) :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)))))
(JR/signature 'RTSPlayerGameInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_onDisplayChangeEvent_1 [this p_displayChangeEvent]
  (let [ l_displayChangeEvent (volatile! p_displayChangeEvent) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "onDisplayChangeEvent")
            (JR/invoke (JR/invoke this :jm_getRTSLayerInfoPaintable_0) :jm_update_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onDisplayChangeEvent" @l_e)) :else (throw jt)))))))
(JR/signature 'RTSPlayerGameInput :jm_onDisplayChangeEvent_1 "Lorg/allbinary/graphics/displayable/event/DisplayChangeEvent;" 'jm_onDisplayChangeEvent_1)

    
(defn jm_left_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_getCurrentScrollSelectionForm_0) :jm_processInputKey_1 (JR/sget 'Canvas "LEFT"))))

    
(defn jm_right_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_getCurrentScrollSelectionForm_0) :jm_processInputKey_1 (JR/sget 'Canvas "RIGHT"))))

    
(defn jm_initInputProcessors_0 [this]
  (let []
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "LEFT") (RTSPlayerLeftGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_NUM0") (JR/aget* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "LEFT")))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "RIGHT") (RTSPlayerRightGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_POUND") (JR/aget* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "RIGHT")))
        (JR/aset* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM1") (RTSPlayerFireGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM3") (JR/aget* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM1")))
        (JR/aset* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM3") (JR/aget* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM1")))
        (JR/aset* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "LEFT") (JR/aget* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM1")))
        (JR/aset* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "RIGHT") (JR/aget* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM1")))
        (JR/aset* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM0") (JR/aget* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM1")))
        (JR/aset* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_POUND") (JR/aget* (JR/fget this :removeInputProcessorArray) (JR/sget 'Canvas "KEY_NUM1")))
        (JR/scall 'GameInputProcessorUtil :jm_init_1 (JR/fget this :inputProcessorArray))
        (JR/scall 'GameInputProcessorUtil :jm_init_1 (JR/fget this :removeInputProcessorArray))))

    
(defn jm_processInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_size (volatile! nil) l_key (volatile! nil) l_gameKeyEvent (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke this :jm_processMotionInput_1 @l_layerManager)
            (vreset! l_size (JR/invoke (JR/fget this :inputList) :jm_size_0))
            (vreset! l_key 0)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_gameKeyEvent (JR/invoke (JR/fget this :inputList) :jm_get_1 @l_index))
                (vreset! l_key (JR/invoke @l_gameKeyEvent :jm_getKey_0))
                (JR/invoke (JR/invoke this :jm_getScrollPlayerGameInput_0) :jm_processInputKey_1 @l_key)
                (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_processInputKey_1 @l_key)
                (JR/invoke (JR/aget* (JR/fget this :inputProcessorArray) @l_key) :jm_processEvent_2 @l_layerManager @l_gameKeyEvent)
                (JR/invoke (JR/aget* (JR/fget this :removeInputProcessorArray) @l_key) :jm_processEvent_2 @l_layerManager @l_gameKeyEvent)))
            (if (JR/invoke this :jm_isIsSingleKeyProcessing_0)
                (do
                (JR/invoke this :jm_clear_0))
                (do
                (JR/invoke this :jm_update_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :gameInputStrings) :PROCESS_INPUT) @l_e)) :else (throw jt)))))))
(JR/signature 'RTSPlayerGameInput :jm_processInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processInput_1)

    
(defn jm_processMotionInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager)]
        nil))
(JR/signature 'RTSPlayerGameInput :jm_processMotionInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processMotionInput_1)

    
(defn jm_select_1 [this p_motionGestureEvent]
  (let [ l_motionGestureEvent (volatile! p_motionGestureEvent) l_point (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_commonLabels (volatile! nil) l_layer (volatile! nil) l_foundRTSLayer (volatile! nil)]
        (vreset! l_point (JR/invoke @l_motionGestureEvent :jm_getCurrentPoint_0))
        (vreset! l_geographicMapCompositeInterface (JR/invoke (JR/fget this :gameCanvas) :jm_getLayerManager_0))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_x (int (JR/unchecked-add (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_allBinaryTiledLayer :jm_getXP_0))))
        (vreset! l_y (int (JR/unchecked-add (JR/invoke @l_point :jm_getY_0) (JR/invoke @l_allBinaryTiledLayer :jm_getYP_0))))
        (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXYNoThrow_2 @l_x @l_y))
        (if (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (JR/invoke (JR/scall 'SecondaryPlayerQueueFactory :jm_getInstance_0) :jm_add_1 (JR/scall 'SelectSound :jm_getInstance_0))
            (vreset! l_layer (JR/invoke (JR/fget this :layerPositionFinderInterface) :jm_getLayerInterface_1 @l_geographicMapCellPosition))
            (if (JR/eq @l_layer (JR/sget 'AllBinaryLayer "NULL_ALLBINARY_LAYER"))
                (do
                (vreset! l_layer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
                (do
                (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXY_2 (JR/invoke @l_layer :jm_getXP_0) (JR/invoke @l_layer :jm_getYP_0)))))
            (vreset! l_foundRTSLayer @l_layer)
            (JR/invoke this :jm_setSelectedRTSLayer_2 @l_foundRTSLayer @l_geographicMapCellPosition))
            (do
            (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Off Of Map -") :jm_append_1 (JR/fget @l_commonLabels :WIDTH_LABEL)) :jm_appendint_1 (JR/invoke @l_allBinaryTiledLayer :jm_getWidth_0)) :jm_append_1 (JR/fget @l_commonLabels :HEIGHT_LABEL)) :jm_appendint_1 (JR/invoke @l_allBinaryTiledLayer :jm_getHeight_0))) this "select")))))
(JR/signature 'RTSPlayerGameInput :jm_select_1 "Lorg/allbinary/input/motion/gesture/observer/MotionGestureEvent;" 'jm_select_1)

    
(defn jm_setSelectedRTSLayer_2 [this p_rtsLayer p_geographicMapCellPosition]
  (let [ l_rtsLayer (volatile! p_rtsLayer) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_setSelectedRTSLayer_1 @l_rtsLayer)))
(JR/signature 'RTSPlayerGameInput :jm_setSelectedRTSLayer_2 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setSelectedRTSLayer_2)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_geographicMapCellPosition (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_list (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_point (volatile! nil) l_rtsLayer (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapCellPosition (JR/invoke (JR/invoke this :jm_getSelectedRtsFormInput_0) :jm_getSelectedGeographicCellPosition_0))
        (vreset! l_geographicMapCompositeInterface (JR/invoke (JR/fget this :gameCanvas) :jm_getLayerManager_0))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (JR/invoke @l_graphics :jm_setColor_1 (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :GREEN) :jm_intValue_0))
        (vreset! l_list (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_getPaintSelectedRTSLayersList_0))
        (vreset! l_width 0)
        (vreset! l_height 0)
        (if (> (JR/invoke @l_list :jm_size_0) 0)
            (do
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_rtsLayer (JR/invoke @l_list :jm_get_1 @l_index))
                (vreset! l_width (JR/invoke @l_rtsLayer :jm_getWidth_0))
                (vreset! l_height (JR/invoke @l_rtsLayer :jm_getHeight_0))
                (JR/invoke @l_graphics :jm_drawRect_4 (int (JR/unchecked-subtract (JR/invoke @l_rtsLayer :jm_getXP_0) (JR/invoke @l_allBinaryTiledLayer :jm_getXP_0))) (int (JR/unchecked-subtract (JR/invoke @l_rtsLayer :jm_getYP_0) (JR/invoke @l_allBinaryTiledLayer :jm_getYP_0))) @l_width @l_height))))
            (if (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (vreset! l_point (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
            (vreset! l_width (JR/invoke @l_allBinaryTiledLayer :jm_getCellWidth_0))
            (vreset! l_height (JR/invoke @l_allBinaryTiledLayer :jm_getCellHeight_0))
            (JR/invoke @l_graphics :jm_drawRect_4 (int (JR/unchecked-subtract (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_allBinaryTiledLayer :jm_getXP_0))) (int (JR/unchecked-subtract (JR/invoke @l_point :jm_getY_0) (JR/invoke @l_allBinaryTiledLayer :jm_getYP_0))) @l_width @l_height))))))
(JR/signature 'RTSPlayerGameInput :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_updatePaintable_0 [this]
  (let []
        nil))

    
(defn jm_getSelectedBuildingPlayerGameInput_0 [this]
  (let []
        (JR/fget this :selectedRTSLayerPlayerGameInput)))

    
(defn jm_getSelectedRtsFormInput_0 [this]
  (let []
        (JR/fget this :selectedRtsFormInput)))

    
(defn jm_setSelectedRtsFormInput_1 [this p_selectedRtsFormInput]
  (let [ l_selectedRtsFormInput (volatile! p_selectedRtsFormInput)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "RTSFormInput: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_selectedRtsFormInput))) this "setSelectedRtsFormInput")
        (JR/fset this :selectedRtsFormInput @l_selectedRtsFormInput)))
(JR/signature 'RTSPlayerGameInput :jm_setSelectedRtsFormInput_1 "Lorg/allbinary/game/input/form/RTSFormInput;" 'jm_setSelectedRtsFormInput_1)

    
(defn jm_getRtsPlayerLayerInterface_0 [this]
  (let []
        (JR/fget this :rtsPlayerLayerInterface)))

    
(defn jm_getRTSLayerInfoPaintable_0 [this]
  (let []
        (JR/fget this :towerInfoPaintable)))

    
(defn jm_getMotionGestureInputList_0 [this]
  (let []
        (JR/fget this :motionGestureInputList)))

    
(defn jm_getGameCanvas_0 [this]
  (let []
        (JR/fget this :gameCanvas)))

    
(defn jm_isIsSingleKeyProcessing_0 [this]
  (let []
        (JR/fget this :isSingleKeyProcessing)))

    
(defn jm_getScrollPlayerGameInput_0 [this]
  (let []
        (JR/fget this :scrollPlayerGameInput)))



