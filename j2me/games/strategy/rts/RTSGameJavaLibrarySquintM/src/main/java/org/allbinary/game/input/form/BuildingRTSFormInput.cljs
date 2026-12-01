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
;; package org.allbinary.game.input.form

(ns BuildingRTSFormInput (:require-macros [JR]))

(JR/register 'BuildingRTSFormInput 'RTSFormInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :isUnitProducer false)
  (JR/fdefault this :buildOnPathGameNotificationEvent nil)
  (JR/fdefault this :spotTakenGameNotificationEvent nil)
  (JR/fdefault this :selectBuildSpotGameNotificationEvent nil)
  (JR/fdefault this :roadCollisionGameNotificationEvent nil)
  (JR/fdefault this :noMoneyGameNotificationEvent nil)
  (JR/fdefault this :buildingCollisionGameNotificationEvent nil)
  (JR/fdefault this :structureToCloseCollisionGameNotificationEvent nil)
  (JR/fdefault this :buildingGameNotificationEvent nil)
  (JR/fdefault this :mapEdgeGameNotificationEvent nil)
  (JR/fdefault this :dropCellPositionHistory nil)
    (JR/fset this :dropCellPositionHistory (JR/scall 'DropCellPositionHistory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_groupInterface p_isUnitProducer]
  (let [ l_groupInterface (volatile! p_groupInterface) l_isUnitProducer (volatile! p_isUnitProducer) l_smallIntegerSingletonFactory (volatile! nil) l_basicColorFactory (volatile! nil)]
        (RTSFormInput/jinit_1 this @l_groupInterface) (jinitfields this)
        (JR/fset this :isUnitProducer @l_isUnitProducer)
        (vreset! l_smallIntegerSingletonFactory (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0))
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (JR/fset this :buildOnPathGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :BUILD_ON_PATH) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :spotTakenGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :SPOT_TAKEN) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :selectBuildSpotGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :SELECT_BUILD_SPOT) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :roadCollisionGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :ROAD_COLLISION) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :noMoneyGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NO_MONEY) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :buildingCollisionGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :BUILDING_COLLISION) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :structureToCloseCollisionGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :STRUCTURE_TO_CLOSE) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :buildingGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :BUILDING) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :mapEdgeGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :MAP_EDGE) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE))))
  this)

(defn jnew_2 [p_groupInterface p_isUnitProducer ]
  (let [o (JR/alloc 'BuildingRTSFormInput)] (jinit_2 o p_groupInterface p_isUnitProducer) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :buildOnPathGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :spotTakenGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :selectBuildSpotGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :roadCollisionGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :noMoneyGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :buildingCollisionGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :structureToCloseCollisionGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :buildingGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :mapEdgeGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))))
(JR/signature 'BuildingRTSFormInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_processGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_itemIndex (volatile! p_itemIndex)]
        (JR/invoke-super 'RTSFormInput this :jm_process_1 @l_layerManager)
        (JR/invoke this :jm_buildFromMotionInput_4 @l_rtsPlayerLayerInterface @l_layerManager @l_item @l_itemIndex)))
(JR/signature 'BuildingRTSFormInput :jm_processGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processGameSpecific_5)

    
(defn jm_isPositionBlocked_0 [this]
  (let []
        (JR/invoke (JR/fget this :dropCellPositionHistory) :jm_isCellPositionWithDrop_1 (JR/invoke this :jm_getSelectedGeographicCellPosition_0))))

    
(defn jm_isDemoLocked_1 [this p_item]
  (let [ l_item (volatile! p_item) l_factoryItem (volatile! nil) l_layerInterfaceFactoryInterface (volatile! nil)]
        (vreset! l_factoryItem @l_item)
        (vreset! l_layerInterfaceFactoryInterface (JR/invoke @l_factoryItem :jm_getLayerInterfaceFactoryInterface_0))
        (if (and (JR/invoke (JR/scall 'LockedUtil :jm_getInstance_0) :jm_isLocked_0) (JR/invoke @l_layerInterfaceFactoryInterface :jm_isDemoLocked_0))
            (do
            true)
            (do
            false))))
(JR/signature 'BuildingRTSFormInput :jm_isDemoLocked_1 "Lorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_isDemoLocked_1)

    
(defn jm_buildFromMotionInput_4 [this p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_itemIndex (volatile! p_itemIndex) l_commonStrings (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_geographicMapCellType (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil) l_positionedLayer (volatile! nil) l_cellPoint (volatile! nil) l_rtsLayer (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this "buildFromMotionInput")
        (if (nil? @l_layerManager)
            (do
            (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
        (vreset! l_geographicMapCompositeInterface @l_layerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (if (JR/invoke this :jm_isDemoLocked_1 @l_item)
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (JR/invoke (JR/scall 'LockedFeatureNotificationUtil :jm_getInstance_0) :jm_fireWithColor_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
            (JR/jreturn)))
        (vreset! l_geographicMapCellPosition (JR/invoke this :jm_getSelectedGeographicCellPosition_0))
        (if (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
            (do
            (if (not (JR/invoke this :jm_isPositionBlocked_0))
                (do
                (vreset! l_geographicMapCellType (JR/invoke @l_geographicMapInterface :jm_getCellTypeAt_1 @l_geographicMapCellPosition))
                (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellTypeFactory_0))
                (if (not (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_isPath_1 @l_geographicMapCellType))
                    (do
                    (if (JR/eq (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
                        (do
                        (JR/aset* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex (JR/invoke this :jm_getInstance_3 @l_layerManager @l_item @l_geographicMapCellPosition)))
                        (do
                        (vreset! l_positionedLayer (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex))
                        (vreset! l_cellPoint (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
                        (JR/invoke @l_positionedLayer :jm_setPosition_3 (JR/invoke @l_cellPoint :jm_getX_0) (JR/invoke @l_cellPoint :jm_getY_0) (JR/invoke @l_cellPoint :jm_getZ_0))
                        (JR/invoke (JR/fget @l_positionedLayer :geographicMapCellPositionAreaBase) :jm_update_1 @l_geographicMapInterface)))
                    (vreset! l_rtsLayer (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex))
                    (JR/invoke this :jm_attemptBuild_4 @l_rtsPlayerLayerInterface @l_layerManager @l_rtsLayer @l_itemIndex))
                    (do
                    (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
                    (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                        (do
                        (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :buildOnPathGameNotificationEvent)))))))
                (do
                (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
                (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                    (do
                    (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :spotTakenGameNotificationEvent)))))))
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :selectBuildSpotGameNotificationEvent)))))))))
(JR/signature 'BuildingRTSFormInput :jm_buildFromMotionInput_4 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_buildFromMotionInput_4)

    
(defn jm_attemptBuild_4 [this p_rtsPlayerLayerInterface p_layerManager p_layerInterface p_itemIndex]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_layerInterface (volatile! p_layerInterface) l_itemIndex (volatile! p_itemIndex) l_geographicMapCellPositionArea (volatile! nil) l_occupyList (volatile! nil) l_geographicMapCellType (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil) l_index (volatile! nil) l_cost (volatile! nil) l_capital (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Layer: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_layerInterface))) this "attemptBuild")
        (vreset! l_geographicMapCellPositionArea (JR/fget @l_layerInterface :geographicMapCellPositionAreaBase))
        (vreset! l_occupyList (JR/invoke @l_geographicMapCellPositionArea :jm_getOccupyingGeographicMapCellPositionList_0))
        (if (not (JR/invoke this :jm_isBuildAttemptValid_2 @l_rtsPlayerLayerInterface @l_layerInterface))
            (do
            (JR/jreturn false)))
        (vreset! l_geographicMapCellType nil)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_occupyList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_geographicMapCompositeInterface @l_layerManager)
            (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
            (vreset! l_geographicMapCellType (JR/invoke @l_geographicMapInterface :jm_getCellTypeAt_1 (JR/invoke @l_occupyList :jm_get_1 @l_index)))
            (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellTypeFactory_0))
            (if (JR/invoke @l_raceTrackGeographicMapCellTypeFactory :jm_isPath_1 @l_geographicMapCellType)
                (do
                (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
                (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                    (do
                    (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :roadCollisionGameNotificationEvent))))
                (JR/jreturn false)))))
        (vreset! l_cost (JR/invoke @l_layerInterface :jm_getCost_0))
        (vreset! l_capital (JR/invoke @l_rtsPlayerLayerInterface :jm_getCapital_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Trying to Build: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_layerInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " for: $")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_cost)
        (JR/invoke @l_stringBuffer :jm_append_1 " with ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_capital :jm_getTotalMoney_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "attemptBuild")
        (if (<= @l_cost (JR/invoke @l_capital :jm_getTotalMoney_0))
            (do
            (JR/invoke @l_layerInterface :jm_construct_1 @l_rtsPlayerLayerInterface)
            (JR/aset* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
            (JR/invoke @l_capital :jm_removeMoney_1 @l_cost)
            (JR/invoke this :jm_add_3 @l_rtsPlayerLayerInterface @l_layerManager @l_layerInterface)
            true)
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :noMoneyGameNotificationEvent))))
            false)))))
(JR/signature 'BuildingRTSFormInput :jm_attemptBuild_4 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/layer/RTSLayer;I" 'jm_attemptBuild_4)

    
(defn jm_isBuildAttemptValid_2 [this p_rtsPlayerLayerInterface p_layerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerInterface (volatile! p_layerInterface) l_geographicMapCellPositionArea (volatile! nil) l_occupyList (volatile! nil)](JR/method
        (vreset! l_geographicMapCellPositionArea (JR/fget @l_layerInterface :geographicMapCellPositionAreaBase))
        (vreset! l_occupyList (JR/invoke @l_geographicMapCellPositionArea :jm_getOccupyingGeographicMapCellPositionList_0))
        (if (JR/invoke (JR/fget this :dropCellPositionHistory) :jm_anyCellPositionWithDrop_1 @l_occupyList)
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :buildingCollisionGameNotificationEvent))))
            (JR/jreturn false)))
        (if (and (JR/fget this :isUnitProducer) (JR/invoke (JR/fget this :dropCellPositionHistory) :jm_anyCellPositionWithDrop_1 (JR/invoke @l_geographicMapCellPositionArea :jm_getSurroundingGeographicMapCellPositionList_0)))
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :structureToCloseCollisionGameNotificationEvent))))
            (JR/jreturn false))
            (do
            (if (JR/invoke this :jm_isSurroundingCellsOffMap_1 @l_layerInterface)
                (do
                (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
                (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                    (do
                    (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :mapEdgeGameNotificationEvent))))
                (JR/jreturn false)))))
        true)))
(JR/signature 'BuildingRTSFormInput :jm_isBuildAttemptValid_2 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/game/layer/RTSLayer;" 'jm_isBuildAttemptValid_2)

    
(defn jm_add_3 [this p_rtsPlayerLayerInterface p_layerManager p_layerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_layerInterface (volatile! p_layerInterface) l_geographicMapCellPositionArea (volatile! nil) l_occupyList (volatile! nil) l_rtsPlayerGameInput (volatile! nil)]
        (vreset! l_geographicMapCellPositionArea (JR/fget @l_layerInterface :geographicMapCellPositionAreaBase))
        (vreset! l_occupyList (JR/invoke @l_geographicMapCellPositionArea :jm_getOccupyingGeographicMapCellPositionList_0))
        (JR/invoke (JR/fget this :dropCellPositionHistory) :jm_addAll_2 @l_occupyList @l_layerInterface)
        (vreset! l_rtsPlayerGameInput (JR/invoke @l_rtsPlayerLayerInterface :jm_getPlayerGameInput_0))
        (JR/invoke @l_rtsPlayerGameInput :jm_setSelectedRTSLayer_2 @l_layerInterface (JR/invoke this :jm_getSelectedGeographicCellPosition_0))
        (JR/invoke @l_layerManager :jm_append_1 @l_layerInterface)
        (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'BuildingSound :jm_getInstance_0))
        (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
            (do
            (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :buildingGameNotificationEvent))))))
(JR/signature 'BuildingRTSFormInput :jm_add_3 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/layer/RTSLayer;" 'jm_add_3)

    
(defn jm_isSurroundingCellsOffMap_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface) l_geographicMapCellPositionArea (volatile! nil) l_occupyList (volatile! nil) l_surroundList (volatile! nil) l_occupySize (volatile! nil) l_surroundSize (volatile! nil) l_stringBuffer (volatile! nil) l_isSurroundOffMap (volatile! nil)]
        (vreset! l_geographicMapCellPositionArea (JR/fget @l_layerInterface :geographicMapCellPositionAreaBase))
        (vreset! l_occupyList (JR/invoke @l_geographicMapCellPositionArea :jm_getOccupyingGeographicMapCellPositionList_0))
        (vreset! l_surroundList (JR/invoke @l_geographicMapCellPositionArea :jm_getSurroundingGeographicMapCellPositionList_0))
        (vreset! l_occupySize (JR/invoke @l_occupyList :jm_size_0))
        (vreset! l_surroundSize (JR/invoke @l_surroundList :jm_size_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "occupySize: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_occupySize)
        (JR/invoke @l_stringBuffer :jm_append_1 " surroundSize: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_surroundSize)
        (JR/invoke @l_stringBuffer :jm_append_1 " surroundList: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_surroundList))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "isSurroundingCellsOffMap")
        (vreset! l_isSurroundOffMap false)
        (if (and (== @l_occupySize 1) (not (== @l_surroundSize 8)))
            (do
            (vreset! l_isSurroundOffMap true))
            (if (and (== @l_occupySize 4) (not (== @l_surroundSize 12)))
            (do
            (vreset! l_isSurroundOffMap true))))
        (if (or (== @l_occupySize 0) @l_isSurroundOffMap)
            (do
            true)
            (do
            false))))
(JR/signature 'BuildingRTSFormInput :jm_isSurroundingCellsOffMap_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_isSurroundingCellsOffMap_1)



