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

(ns HumanRTSPlayerGameInput (:require-macros [JR]))

(JR/register 'HumanRTSPlayerGameInput 'RTSPlayerGameInput '[BaseMotionGestureEventListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :isDragging false)
  (JR/fdefault this :gameStateFactory nil)
  (JR/fdefault this :rectangleCollisionUtil nil)
  (JR/fdefault this :touchMotionGestureFactory nil)
  (JR/fdefault this :PRESSED nil)
  (JR/fdefault this :RELEASED nil)
  (JR/fdefault this :touchButtonsBuilderFactory nil)
  (JR/fdefault this :notYoursGameNotificationEvent nil)
  (JR/fdefault this :selectedRtsLayer nil)
  (JR/fdefault this :startPoint nil)
  (JR/fdefault this :endPoint nil)
  (JR/fdefault this :POSSIBLE nil)
  (JR/fdefault this :AT nil)
  (JR/fdefault this :METHOD nil)
  (JR/fdefault this :ADDING nil)
  (JR/fdefault this :SPACE nil)
  (JR/fdefault this :multiSelectPaintable nil)
    (JR/fset this :isDragging false)
    (JR/fset this :gameStateFactory (JR/scall 'GameStateFactory :jm_getInstance_0))
    (JR/fset this :rectangleCollisionUtil (JR/scall 'RectangleCollisionUtil :jm_getInstance_0))
    (JR/fset this :touchMotionGestureFactory (JR/scall 'TouchMotionGestureFactory :jm_getInstance_0))
    (JR/fset this :PRESSED (JR/fget (JR/fget this :touchMotionGestureFactory) :PRESSED))
    (JR/fset this :RELEASED (JR/fget (JR/fget this :touchMotionGestureFactory) :RELEASED))
    (JR/fset this :selectedRtsLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
    (JR/fset this :startPoint (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO))
    (JR/fset this :endPoint (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO))
    (JR/fset this :POSSIBLE "Possible: ")
    (JR/fset this :AT "At: ")
    (JR/fset this :METHOD "makeSelection")
    (JR/fset this :ADDING "Adding: ")
    (JR/fset this :SPACE (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
    (JR/fset this :multiSelectPaintable (MultiSelectPaintable/jnew_0))
  this)

    
(defn jinit_8 [this p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface p_touchButtonsBuilderFactory]
  (let [ l_gameCanvas (volatile! p_gameCanvas) l_inputList (volatile! p_inputList) l_playerInputId (volatile! p_playerInputId) l_towerInfoPaintable (volatile! p_towerInfoPaintable) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerPositionFinderInterface (volatile! p_layerPositionFinderInterface) l_selectRTSLayerVisitorFactoryInterface (volatile! p_selectRTSLayerVisitorFactoryInterface) l_touchButtonsBuilderFactory (volatile! p_touchButtonsBuilderFactory) l_basicColorFactory (volatile! nil)]
        (RTSPlayerGameInput/jinit_7 this @l_gameCanvas @l_inputList @l_playerInputId @l_towerInfoPaintable @l_rtsPlayerLayerInterface @l_layerPositionFinderInterface @l_selectRTSLayerVisitorFactoryInterface) (jinitfields this)
        (JR/fset this :touchButtonsBuilderFactory @l_touchButtonsBuilderFactory)
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (JR/fset this :notYoursGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NOT_YOURS) (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/invoke (JR/scall 'BasicMotionGesturesHandler :jm_getInstance_0) :jm_addListenerInterface_1 this))
  this)

(defn jnew_8 [p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface p_touchButtonsBuilderFactory ]
  (let [o (JR/alloc 'HumanRTSPlayerGameInput)] (jinit_8 o p_gameCanvas p_inputList p_playerInputId p_towerInfoPaintable p_rtsPlayerLayerInterface p_layerPositionFinderInterface p_selectRTSLayerVisitorFactoryInterface p_touchButtonsBuilderFactory) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :notYoursGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))))
(JR/signature 'HumanRTSPlayerGameInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_processDraggingMotionInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_motionGestureEvent (volatile! nil) l_motionGestureInput (volatile! nil) l_rtsFormInput (volatile! nil) l_point (volatile! nil) l_previousRtsFormInput (volatile! nil)](JR/method
        (vreset! l_motionGestureEvent (JR/invoke (JR/invoke this :jm_getMotionGestureInputList_0) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/invoke this :jm_getMotionGestureInputList_0) :jm_size_0) 1))))
        (vreset! l_motionGestureInput (JR/invoke @l_motionGestureEvent :jm_getMotionGesture_0))
        (vreset! l_rtsFormInput (JR/invoke this :jm_getSelectedRtsFormInput_0))
        (if (JR/eq @l_motionGestureInput (JR/fget this :PRESSED))
            (do
            (vreset! l_point (JR/invoke @l_motionGestureEvent :jm_getCurrentPoint_0))
            (if (JR/invoke (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getCurrentScrollSelectionForm_0) :jm_isInForm_1 @l_point)
                (do
                (JR/fset this :isDragging (JR/invoke @l_rtsFormInput :jm_processSticky_4 (JR/invoke this :jm_getSelectedRtsLayer_0) (JR/invoke this :jm_getRtsPlayerLayerInterface_0) @l_layerManager @l_point)))))
            (if (JR/eq @l_motionGestureInput (JR/fget this :RELEASED))
            (do
            (vreset! l_point (JR/invoke @l_motionGestureEvent :jm_getCurrentPoint_0))
            (if (JR/invoke (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getCurrentScrollSelectionForm_0) :jm_isInForm_1 @l_point)
                (do
                (JR/invoke @l_rtsFormInput :jm_processAtPoint_4 (JR/invoke this :jm_getSelectedRtsLayer_0) (JR/invoke this :jm_getRtsPlayerLayerInterface_0) @l_layerManager @l_point))
                (if (JR/invoke @l_rtsFormInput :jm_isStickyItemSelected_0)
                (do
                (vreset! l_previousRtsFormInput @l_rtsFormInput)
                (JR/invoke this :jm_select_1 @l_motionGestureEvent)
                (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_selectAllPreselected_0)
                (JR/invoke @l_previousRtsFormInput :jm_processAtPoint_4 (JR/invoke this :jm_getSelectedRtsLayer_0) (JR/invoke this :jm_getRtsPlayerLayerInterface_0) @l_layerManager @l_point)
                (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_deselectAllPreselected_0))
                (do
                (JR/invoke this :jm_select_1 @l_motionGestureEvent))))
            (JR/invoke @l_rtsFormInput :jm_setStickyItemSelected_1 false)
            (JR/invoke @l_rtsFormInput :jm_setSelectedStickyItem_1 (JR/scall 'ABCustomItem :jm_getNullInstance_0))
            (JR/invoke @l_rtsFormInput :jm_setSelectedStickyItemIndex_1 (int (JR/unchecked-negate (JR/c2i 1))))
            (JR/jreturn true))))
        false)))
(JR/signature 'HumanRTSPlayerGameInput :jm_processDraggingMotionInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processDraggingMotionInput_1)

    
(defn jm_makeSelection_0 [this]
  (let [ l_rtsLayerList (volatile! nil) l_rectX1 (volatile! nil) l_rectY1 (volatile! nil) l_rectX2 (volatile! nil) l_rectY2 (volatile! nil) l_stringBuffer (volatile! nil) l_rtsLayer (volatile! nil) l_viewPosition (volatile! nil) l_index (volatile! nil) l_gameLayer (volatile! nil) l_lastRTSLayer (volatile! nil)]
        (vreset! l_rtsLayerList (JR/fget (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getPlayerOwnedRTSLayers_0) :rtsLayerList))
        (vreset! l_rectX1 (JR/invoke (JR/fget this :startPoint) :jm_getX_0))
        (vreset! l_rectY1 (JR/invoke (JR/fget this :startPoint) :jm_getY_0))
        (vreset! l_rectX2 (JR/invoke (JR/fget this :endPoint) :jm_getX_0))
        (vreset! l_rectY2 (JR/invoke (JR/fget this :endPoint) :jm_getY_0))
        (if (> @l_rectX1 @l_rectX2)
            (do
            (vreset! l_rectX2 @l_rectX1)
            (vreset! l_rectX1 (JR/invoke (JR/fget this :endPoint) :jm_getX_0))))
        (if (> @l_rectY1 @l_rectY2)
            (do
            (vreset! l_rectY2 @l_rectY1)
            (vreset! l_rectY1 (JR/invoke (JR/fget this :endPoint) :jm_getY_0))))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :AT))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_rectX1)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SPACE))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_rectY1)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SPACE))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_rectX2)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SPACE))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_rectY2)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD))
        (vreset! l_rtsLayer nil)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_rtsLayerList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rtsLayer (JR/invoke @l_rtsLayerList :jm_get_1 @l_index))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (vreset! l_viewPosition (JR/invoke @l_rtsLayer :jm_getViewPosition_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :POSSIBLE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_rtsLayer :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SPACE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :AT))
            (JR/invoke @l_stringBuffer :jm_appendint_1 (int (JR/unchecked-add (JR/invoke @l_viewPosition :jm_getX_0) (JR/invoke @l_rtsLayer :jm_getHalfWidth_0))))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SPACE))
            (JR/invoke @l_stringBuffer :jm_appendint_1 (int (JR/unchecked-add (JR/invoke @l_viewPosition :jm_getY_0) (JR/invoke @l_rtsLayer :jm_getHalfHeight_0))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD))
            (if (JR/invoke (JR/fget this :rectangleCollisionUtil) :jm_isInside_6 @l_rectX1 @l_rectY1 @l_rectX2 @l_rectY2 (int (JR/unchecked-add (JR/invoke @l_viewPosition :jm_getX_0) (JR/invoke @l_rtsLayer :jm_getHalfWidth_0))) (int (JR/unchecked-add (JR/invoke @l_viewPosition :jm_getY_0) (JR/invoke @l_rtsLayer :jm_getHalfHeight_0))))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :ADDING)) :jm_append_1 (JR/invoke @l_rtsLayer :jm_getName_0))) this (JR/fget this :METHOD))
                (JR/invoke @l_rtsLayer :jm_select_0)
                (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_addSelectedRTSLayer_1 @l_rtsLayer)))))
        (vreset! l_gameLayer (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_getLastSelectedRtsLayer_0))
        (if (not (JR/eq @l_gameLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (vreset! l_lastRTSLayer @l_gameLayer)
            (if (not (JR/eq (JR/invoke @l_lastRTSLayer :jm_getScrollSelectionForm_0) (JR/scall 'ScrollSelectionForm :jm_getNullScrollSelectionForm_0)))
                (do
                (JR/invoke this :jm_updateForm_2 (JR/invoke @l_lastRTSLayer :jm_getScrollSelectionForm_0) (JR/invoke @l_lastRTSLayer :jm_getRTSFormInput_0))
                (JR/invoke this :jm_setSelectedRtsLayer_1 @l_lastRTSLayer)))))
        (JR/invoke this :jm_updatePaintable_0)))

    
(defn jm_processSelectionBoxMotionInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_motionGestureEvent (volatile! nil) l_motionGestureInput (volatile! nil) l_point (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/invoke this :jm_getMotionGestureInputList_0) :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_motionGestureEvent (JR/invoke (JR/invoke this :jm_getMotionGestureInputList_0) :jm_get_1 @l_index))
            (vreset! l_motionGestureInput (JR/invoke @l_motionGestureEvent :jm_getMotionGesture_0))
            (vreset! l_point (JR/invoke @l_motionGestureEvent :jm_getCurrentPoint_0))
            (if (JR/eq @l_motionGestureInput (JR/fget (JR/fget this :touchMotionGestureFactory) :PRESSED))
                (do
                (JR/fset this :startPoint @l_point)
                (JR/fset this :endPoint @l_point))
                (if (JR/eq @l_motionGestureInput (JR/fget (JR/fget this :touchMotionGestureFactory) :RELEASED))
                (do
                (JR/fset this :endPoint @l_point)
                (JR/invoke this :jm_makeSelection_0)
                (JR/fset this :startPoint (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO))
                (JR/fset this :endPoint (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO)))
                (do
                (JR/fset this :endPoint @l_point))))))))
(JR/signature 'HumanRTSPlayerGameInput :jm_processSelectionBoxMotionInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processSelectionBoxMotionInput_1)

    
(defn jm_processMotionInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_endDrag (volatile! nil)]
        (if (> (JR/invoke (JR/invoke this :jm_getMotionGestureInputList_0) :jm_size_0) 0)
            (do
            (vreset! l_endDrag (JR/invoke this :jm_processDraggingMotionInput_1 @l_layerManager))
            (if (not (JR/fget this :isDragging))
                (do
                (JR/invoke this :jm_processSelectionBoxMotionInput_1 @l_layerManager)))
            (if @l_endDrag
                (do
                (JR/fset this :isDragging false)))))
        (JR/invoke (JR/invoke this :jm_getMotionGestureInputList_0) :jm_clear_0)))
(JR/signature 'HumanRTSPlayerGameInput :jm_processMotionInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processMotionInput_1)

    
(defn jm_setSelectedRtsFormInput_1 [this p_selectedRtsFormInput]
  (let [ l_selectedRtsFormInput (volatile! p_selectedRtsFormInput) l_logUtil (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_selectedRtsFormInput))) this "setSelectedRtsFormInput")
        (JR/invoke-super 'RTSPlayerGameInput this :jm_setSelectedRtsFormInput_1 @l_selectedRtsFormInput)
        (JR/invoke this :jm_setSelectedRtsLayer_1 (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))))
(JR/signature 'HumanRTSPlayerGameInput :jm_setSelectedRtsFormInput_1 "Lorg/allbinary/game/input/form/RTSFormInput;" 'jm_setSelectedRtsFormInput_1)

    
(defn jm_updateFormForLayer_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer) l_scrollSelectionForm (volatile! nil)]
        (vreset! l_scrollSelectionForm (JR/invoke @l_rtsLayer :jm_getScrollSelectionForm_0))
        (if (and (not (JR/eq @l_scrollSelectionForm (JR/scall 'ScrollSelectionForm :jm_getNullScrollSelectionForm_0))) (JR/eq (JR/aget* (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getGroupInterface_0) 0) (JR/aget* (JR/invoke @l_rtsLayer :jm_getGroupInterface_0) 0)))
            (do
            (JR/invoke this :jm_updateForm_2 @l_scrollSelectionForm (JR/invoke @l_rtsLayer :jm_getRTSFormInput_0))
            (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_setSelectedRTSLayer_1 (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
            (JR/invoke this :jm_setSelectedRtsLayer_1 @l_rtsLayer))
            (do
            (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_setCurrentScrollSelectionForm_1 (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getBuildingScrollSelectionForm_0))
            (JR/invoke this :jm_setSelectedRtsFormInput_1 (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getRTSFormInput_0))
            (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_setSelectedRTSLayer_1 (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))))))
(JR/signature 'HumanRTSPlayerGameInput :jm_updateFormForLayer_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_updateFormForLayer_1)

    
(defn jm_updateForm_2 [this p_scrollSelectionForm p_rtfFormInput]
  (let [ l_scrollSelectionForm (volatile! p_scrollSelectionForm) l_rtfFormInput (volatile! p_rtfFormInput)]
        (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_setCurrentScrollSelectionForm_1 @l_scrollSelectionForm)
        (JR/invoke this :jm_setSelectedRtsFormInput_1 @l_rtfFormInput)))
(JR/signature 'HumanRTSPlayerGameInput :jm_updateForm_2 "Lorg/allbinary/graphics/form/ScrollSelectionForm;Lorg/allbinary/game/input/form/RTSFormInput;" 'jm_updateForm_2)

    
(defn jm_setSelectedRTSLayer_2 [this p_rtSLayer p_geographicMapCellPosition]
  (let [ l_rtSLayer (volatile! p_rtSLayer) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_gameCanvas (volatile! nil) l_endLevelNoBuildingSelectedTouchButtonsBuilder (volatile! nil) l_rtsLayer (volatile! nil) l_endLevelTouchButtonsBuilder (volatile! nil)](JR/method
        (if (and (not (JR/eq @l_rtSLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))) (not (JR/eq (JR/aget* (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getGroupInterface_0) 0) (JR/aget* (JR/invoke @l_rtSLayer :jm_getGroupInterface_0) 0))))
            (do
            (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :notYoursGameNotificationEvent))
            (JR/jreturn)))
        (vreset! l_gameCanvas (JR/invoke this :jm_getGameCanvas_0))
        (if (not (JR/eq @l_rtSLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_add_1 (JR/scall 'SelectBuildingSound :jm_getInstance_0))
            (vreset! l_rtsLayer @l_rtSLayer)
            (JR/invoke @l_rtsLayer :jm_select_0)
            (JR/invoke this :jm_updateFormForLayer_1 @l_rtsLayer)
            (if (JR/eq (JR/invoke @l_gameCanvas :jm_getGameState_0) (JR/fget (JR/fget this :gameStateFactory) :PLAYING_GAME_STATE))
                (do
                (if (JR/invoke @l_rtsLayer :jm_isSelfUpgradeable_0)
                    (do
                    (JR/invoke @l_gameCanvas :jm_updateCurrentTouchInputFactory_1 (RTSTouchButtonsBuilder/jnew_0)))
                    (do
                    (JR/invoke @l_gameCanvas :jm_updateCurrentTouchInputFactory_1 (NoBuildingSelectedTouchButtonsBuilder/jnew_0)))))
                (do
                (vreset! l_endLevelTouchButtonsBuilder (EndLevelTouchButtonsBuilder/jnew_0))
                (if (some? (JR/fget this :touchButtonsBuilderFactory))
                    (do
                    (JR/invoke @l_endLevelTouchButtonsBuilder :jm_add_1 (JR/invoke (JR/fget this :touchButtonsBuilderFactory) :jm_getInstance_0))))
                (JR/invoke @l_gameCanvas :jm_updateCurrentTouchInputFactory_1 @l_endLevelTouchButtonsBuilder))))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Set Player Default Form" this "setSelectedRTSLayer")
            (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_setCurrentScrollSelectionForm_1 (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getBuildingScrollSelectionForm_0))
            (JR/invoke this :jm_setSelectedRtsFormInput_1 (JR/invoke (JR/invoke this :jm_getRtsPlayerLayerInterface_0) :jm_getRTSFormInput_0))
            (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_setSelectedRTSLayer_1 (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
            (if (JR/eq (JR/invoke @l_gameCanvas :jm_getGameState_0) (JR/fget (JR/fget this :gameStateFactory) :PLAYING_GAME_STATE))
                (do
                (JR/invoke @l_gameCanvas :jm_updateCurrentTouchInputFactory_1 (NoBuildingSelectedTouchButtonsBuilder/jnew_0)))
                (do
                (vreset! l_endLevelNoBuildingSelectedTouchButtonsBuilder (EndLevelNoBuildingSelectedTouchButtonsBuilder/jnew_0))
                (if (some? (JR/fget this :touchButtonsBuilderFactory))
                    (do
                    (JR/invoke @l_endLevelNoBuildingSelectedTouchButtonsBuilder :jm_add_1 (JR/invoke (JR/fget this :touchButtonsBuilderFactory) :jm_getInstance_0))))
                (JR/invoke @l_gameCanvas :jm_updateCurrentTouchInputFactory_1 @l_endLevelNoBuildingSelectedTouchButtonsBuilder)))))
        (JR/invoke (JR/invoke this :jm_getSelectedRtsFormInput_0) :jm_setSelectedGeographicCellPosition_1 @l_geographicMapCellPosition)
        (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_setSelectedRTSLayer_1 @l_rtSLayer)
        (JR/invoke this :jm_updatePaintable_0))))
(JR/signature 'HumanRTSPlayerGameInput :jm_setSelectedRTSLayer_2 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setSelectedRTSLayer_2)

    
(defn jm_updatePaintable_0 [this]
  (let [ l_list (volatile! nil) l_rtsLayer (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (vreset! l_list (JR/invoke (JR/invoke this :jm_getSelectedBuildingPlayerGameInput_0) :jm_getSelectedBasicArrayList_0))
        (if (> (JR/invoke @l_list :jm_size_0) 1)
            (do
            (vreset! l_geographicMapCompositeInterface (JR/invoke this :jm_getGameCanvas_0))
            (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
            (JR/invoke (JR/fget this :multiSelectPaintable) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
            (JR/invoke (JR/fget this :multiSelectPaintable) :jm_update_1 @l_list)
            (JR/invoke (JR/invoke this :jm_getRTSLayerInfoPaintable_0) :jm_updateRTSLayerInfoSelection_1 (JR/fget this :multiSelectPaintable)))
            (if (== (JR/invoke @l_list :jm_size_0) 1)
            (do
            (vreset! l_rtsLayer (JR/invoke @l_list :jm_get_1 0))
            (JR/invoke (JR/invoke this :jm_getRTSLayerInfoPaintable_0) :jm_updateRTSLayerInfoSelection_1 (JR/invoke @l_rtsLayer :jm_createHudPaintable_0)))
            (do
            (JR/invoke (JR/invoke this :jm_getRTSLayerInfoPaintable_0) :jm_updateRTSLayerInfoInit_1 (JR/scall 'NullInitUpdatePaintable :jm_getInstance_0)))))))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_rectX1 (volatile! nil) l_rectY1 (volatile! nil) l_rectX2 (volatile! nil) l_rectY2 (volatile! nil)]
        (JR/invoke-super 'RTSPlayerGameInput this :jm_paint_1 @l_graphics)
        (if (and (not (JR/eq (JR/fget this :startPoint) (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO))) (not (JR/eq (JR/fget this :endPoint) (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO))))
            (do
            (JR/invoke @l_graphics :jm_setColor_1 (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :RED) :jm_intValue_0))
            (vreset! l_rectX1 (JR/invoke (JR/fget this :startPoint) :jm_getX_0))
            (vreset! l_rectY1 (JR/invoke (JR/fget this :startPoint) :jm_getY_0))
            (vreset! l_rectX2 (JR/invoke (JR/fget this :endPoint) :jm_getX_0))
            (vreset! l_rectY2 (JR/invoke (JR/fget this :endPoint) :jm_getY_0))
            (if (> @l_rectX1 @l_rectX2)
                (do
                (vreset! l_rectX2 @l_rectX1)
                (vreset! l_rectX1 (JR/invoke (JR/fget this :endPoint) :jm_getX_0))))
            (if (> @l_rectY1 @l_rectY2)
                (do
                (vreset! l_rectY2 @l_rectY1)
                (vreset! l_rectY1 (JR/invoke (JR/fget this :endPoint) :jm_getY_0))))
            (JR/invoke @l_graphics :jm_drawRect_4 @l_rectX1 @l_rectY1 (int (JR/unchecked-subtract @l_rectX2 @l_rectX1)) (int (JR/unchecked-subtract @l_rectY2 @l_rectY1)))))))
(JR/signature 'HumanRTSPlayerGameInput :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_onMotionGestureEvent_1 [this p_motionGestureEvent]
  (let [ l_motionGestureEvent (volatile! p_motionGestureEvent)]
        (JR/invoke (JR/invoke this :jm_getMotionGestureInputList_0) :jm_add_1 @l_motionGestureEvent)))
(JR/signature 'HumanRTSPlayerGameInput :jm_onMotionGestureEvent_1 "Lorg/allbinary/input/motion/gesture/observer/MotionGestureEvent;" 'jm_onMotionGestureEvent_1)

    
(defn jm_onScrolledMotionGestureEvent_1 [this p_motionGestureEvent]
  (let [ l_motionGestureEvent (volatile! p_motionGestureEvent)]
        nil))
(JR/signature 'HumanRTSPlayerGameInput :jm_onScrolledMotionGestureEvent_1 "Lorg/allbinary/input/motion/gesture/observer/MotionGestureEvent;" 'jm_onScrolledMotionGestureEvent_1)

    
(defn jm_getSelectedRtsLayer_0 [this]
  (let []
        (JR/fget this :selectedRtsLayer)))

    
(defn jm_setSelectedRtsLayer_1 [this p_selectedRtsLayer]
  (let [ l_selectedRtsLayer (volatile! p_selectedRtsLayer)]
        (JR/fset this :selectedRtsLayer @l_selectedRtsLayer)))
(JR/signature 'HumanRTSPlayerGameInput :jm_setSelectedRtsLayer_1 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;" 'jm_setSelectedRtsLayer_1)



