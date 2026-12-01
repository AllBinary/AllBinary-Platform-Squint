;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot  
;; Generated Code Do Not Modify
;; package org.allbinary.game.input.form

(ns BuildingAdvancedRTSFormInput (:require-macros [JR]))

(JR/register 'BuildingAdvancedRTSFormInput 'BuildingRTSFormInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :atLeastOneHouseGameNotificationEvent nil)
  (JR/fdefault this :BUILD_BUILDING_RTS_LAYER_EVENT nil)
    (JR/fset this :BUILD_BUILDING_RTS_LAYER_EVENT (RTSLayerEvent/jnew_1 (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER")))
  this)

    
(defn jinit_2 [this p_groupInterface p_isUnitProducer]
  (let [ l_groupInterface (volatile! p_groupInterface) l_isUnitProducer (volatile! p_isUnitProducer) l_basicColorFactory (volatile! nil)]
        (BuildingRTSFormInput/jinit_2 this @l_groupInterface @l_isUnitProducer) (jinitfields this)
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (JR/fset this :atLeastOneHouseGameNotificationEvent (GameNotificationEvent/jnew_5 this "Build At Least One House First" (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE))))
  this)

(defn jnew_2 [p_groupInterface p_isUnitProducer ]
  (let [o (JR/alloc 'BuildingAdvancedRTSFormInput)] (jinit_2 o p_groupInterface p_isUnitProducer) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (JR/invoke-super 'BuildingRTSFormInput this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :atLeastOneHouseGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))))
(JR/signature 'BuildingAdvancedRTSFormInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_isPositionBlocked_0 [this]
  (let []
        (if (or (JR/invoke (JR/scall 'DropCellPositionHistory :jm_getInstance_0) :jm_isCellPositionWithDrop_1 (JR/invoke this :jm_getSelectedGeographicCellPosition_0)) (JR/invoke (JR/scall 'WaypointCellPositionHistory :jm_getInstance_0) :jm_isCellPositionWithDrop_1 (JR/invoke this :jm_getSelectedGeographicCellPosition_0)))
            (do
            true)
            (do
            false))))

    
(defn jm_isBuildAttemptValid_2 [this p_rtsPlayerLayerInterface p_layerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerInterface (volatile! p_layerInterface) l_advancedRTSPlayerLayerInterface (volatile! nil) l_advancedPlayerOwnedRTSLayers (volatile! nil) l_totalHouses (volatile! nil)](JR/method
        (vreset! l_advancedRTSPlayerLayerInterface @l_rtsPlayerLayerInterface)
        (vreset! l_advancedPlayerOwnedRTSLayers (JR/invoke @l_advancedRTSPlayerLayerInterface :jm_getAdvancedPlayerOwnedRTSLayers_0))
        (vreset! l_totalHouses (JR/invoke (JR/invoke @l_advancedPlayerOwnedRTSLayers :jm_getHouseList_0) :jm_size_0))
        (if (and (< @l_totalHouses 1) (< (JR/invoke (JR/invoke @l_layerInterface :jm_getName_0) :jm_indexOf_1 " House") 0))
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :atLeastOneHouseGameNotificationEvent))))
            (JR/jreturn false)))
        (JR/invoke-super 'BuildingRTSFormInput this :jm_isBuildAttemptValid_2 @l_rtsPlayerLayerInterface @l_layerInterface))))
(JR/signature 'BuildingAdvancedRTSFormInput :jm_isBuildAttemptValid_2 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/game/layer/RTSLayer;" 'jm_isBuildAttemptValid_2)

    
(defn jm_add_3 [this p_rtsPlayerLayerInterface p_layerManager p_layerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_layerInterface (volatile! p_layerInterface)]
        (JR/invoke (JR/fget this :BUILD_BUILDING_RTS_LAYER_EVENT) :jm_setRtsLayer_1 @l_layerInterface)
        (JR/invoke (JR/scall 'BuildingEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :BUILD_BUILDING_RTS_LAYER_EVENT))
        (if (JR/invoke @l_rtsPlayerLayerInterface :jm_isLocalPlayer_0)
            (do
            (JR/invoke (JR/scall 'LocalPlayerBuildingEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :BUILD_BUILDING_RTS_LAYER_EVENT))))
        (JR/invoke-super 'BuildingRTSFormInput this :jm_add_3 @l_rtsPlayerLayerInterface @l_layerManager @l_layerInterface)))
(JR/signature 'BuildingAdvancedRTSFormInput :jm_add_3 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/layer/RTSLayer;" 'jm_add_3)



