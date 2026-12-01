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

(ns UnitRTSFormInput (:require-macros [JR]))

(JR/register 'UnitRTSFormInput 'RTSFormInput '[])

(def jsv_DECAL_ID (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DECAL_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_DECAL_ID)
(defn jstatic_set_DECAL_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DECAL_ID v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DECAL_ID (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 23))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :noMoneyGameNotificationEvent nil)
  (JR/fdefault this :newUnitGameNotificationEvent nil)
  this)

    
(defn jinit_1 [this p_groupInterface]
  (let [ l_groupInterface (volatile! p_groupInterface) l_smallIntegerSingletonFactory (volatile! nil) l_basicColorFactory (volatile! nil)]
        (RTSFormInput/jinit_1 this @l_groupInterface) (jinitfields this)
        (vreset! l_smallIntegerSingletonFactory (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0))
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (JR/fset this :noMoneyGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NO_MONEY) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :newUnitGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NEW_UNIT) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/invoke (JR/invoke this :jm_getHashtable_0) :jm_put_2 (JR/sget 'WorkWaypoint "ID") (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 50)))
  this)

(defn jnew_1 [p_groupInterface ]
  (let [o (JR/alloc 'UnitRTSFormInput)] (jinit_1 o p_groupInterface) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :noMoneyGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :newUnitGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))))
(JR/signature 'UnitRTSFormInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_processGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_itemIndex (volatile! p_itemIndex) l_associatedRtsLayer2 (volatile! nil) l_geographicMapCellPositionArea (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_selectedCellPoint (volatile! nil) l_positionedLayer (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_cellPoint (volatile! nil) l_rtsLayer (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_process_1 @l_layerManager)
        (vreset! l_associatedRtsLayer2 @l_associatedRtsLayer)
        (vreset! l_geographicMapCellPositionArea (JR/fget @l_associatedRtsLayer2 :geographicMapCellPositionAreaBase))
        (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapCellPositionArea :jm_getNextSurroundingGeographicMapCellPosition_0))
        (JR/invoke (JR/invoke this :jm_getHashtable_0) :jm_put_2 (JR/sget 'Layer "ID") @l_associatedRtsLayer)
        (JR/invoke (JR/invoke this :jm_getHashtable_0) :jm_put_2 (UnitRTSFormInput/jstatic_DECAL_ID) (JR/invoke @l_rtsPlayerLayerInterface :jm_getDecalBasicColor_0))
        (if (JR/eq (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
            (do
            (JR/aset* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex (JR/invoke this :jm_getInstance_3 @l_layerManager @l_item @l_geographicMapCellPosition)))
            (do
            (vreset! l_selectedCellPoint (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
            (vreset! l_positionedLayer (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex))
            (JR/invoke @l_positionedLayer :jm_setPosition_3 (JR/invoke @l_selectedCellPoint :jm_getX_0) (JR/invoke @l_selectedCellPoint :jm_getY_0) (JR/invoke @l_positionedLayer :jm_getZP_0))
            (vreset! l_geographicMapCompositeInterface (JR/fget @l_positionedLayer :allBinaryGameLayerManagerP))
            (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
            (JR/invoke (JR/fget @l_positionedLayer :geographicMapCellPositionAreaBase) :jm_update_1 @l_geographicMapInterface)))
        (vreset! l_cellPoint (JR/invoke @l_geographicMapCellPosition :jm_getMidPoint_0))
        (vreset! l_rtsLayer (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex))
        (JR/invoke @l_rtsLayer :jm_setPosition_3 (int (JR/unchecked-subtract (JR/invoke @l_cellPoint :jm_getX_0) (JR/invoke @l_rtsLayer :jm_getHalfWidth_0))) (int (JR/unchecked-subtract (JR/invoke @l_cellPoint :jm_getY_0) (JR/invoke @l_rtsLayer :jm_getHalfHeight_0))) (JR/invoke @l_rtsLayer :jm_getZP_0))
        (JR/invoke this :jm_attemptBuild_5 @l_associatedRtsLayer2 @l_rtsPlayerLayerInterface @l_layerManager @l_rtsLayer @l_itemIndex)))
(JR/signature 'UnitRTSFormInput :jm_processGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processGameSpecific_5)

    
(defn jm_attemptBuild_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_layerInterface p_itemIndex]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_layerInterface (volatile! p_layerInterface) l_itemIndex (volatile! p_itemIndex) l_cost (volatile! nil) l_capital (volatile! nil) l_stringBuffer (volatile! nil) l_advancedRTSPlayerLayerInterface (volatile! nil) l_advancedPlayerOwnedRTSLayers (volatile! nil)]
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
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'BuildingSound :jm_getInstance_0))
            (JR/invoke @l_capital :jm_removeMoney_1 @l_cost)
            (JR/invoke (JR/scall 'AssignWaypointsUtil :jm_getInstance_0) :jm_set_2 @l_layerInterface @l_associatedRtsLayer)
            (JR/invoke @l_layerManager :jm_appendAt_2 @l_layerInterface (JR/sget 'PlayersSingletonFactory "total"))
            (vreset! l_advancedRTSPlayerLayerInterface @l_rtsPlayerLayerInterface)
            (vreset! l_advancedPlayerOwnedRTSLayers (JR/invoke @l_advancedRTSPlayerLayerInterface :jm_getAdvancedPlayerOwnedRTSLayers_0))
            (JR/invoke @l_advancedPlayerOwnedRTSLayers :jm_addUnit_1 @l_layerInterface)
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :newUnitGameNotificationEvent)))))
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :noMoneyGameNotificationEvent))))))))
(JR/signature 'UnitRTSFormInput :jm_attemptBuild_5 "Lorg/allbinary/game/layer/RTSLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/layer/RTSLayer;I" 'jm_attemptBuild_5)



