;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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

(ns WaypointRTSFormInput (:require-macros [JR]))

(JR/register 'WaypointRTSFormInput 'RTSFormInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :WAYPOINT_EVENT nil)
  (JR/fdefault this :dragToSpotGameNotificationEvent nil)
  (JR/fdefault this :spotTakenGameNotificationEvent nil)
  (JR/fdefault this :buildingCollisionGameNotificationEvent nil)
  (JR/fdefault this :roadCollisionGameNotificationEvent nil)
  (JR/fdefault this :newWaypointGameNotificationEvent nil)
  (JR/fdefault this :noMoneyGameNotificationEvent nil)
  (JR/fdefault this :isPrimaryWaypointCreator false)
  (JR/fdefault this :stickyAssociatedRtsLayer nil)
    (JR/fset this :WAYPOINT_EVENT (RTSLayerEvent/jnew_1 (JR/sget 'NullRTSLayer "NULL_RTS_LAYER")))
    (JR/fset this :stickyAssociatedRtsLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
  this)

    
(defn jinit_2 [this p_groupInterface p_isPrimaryWaypointCreator]
  (let [ l_groupInterface (volatile! p_groupInterface) l_isPrimaryWaypointCreator (volatile! p_isPrimaryWaypointCreator) l_smallIntegerSingletonFactory (volatile! nil) l_basicColorFactory (volatile! nil)]
        (RTSFormInput/jinit_1 this @l_groupInterface) (jinitfields this)
        (JR/fset this :isPrimaryWaypointCreator @l_isPrimaryWaypointCreator)
        (vreset! l_smallIntegerSingletonFactory (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0))
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (JR/fset this :dragToSpotGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :DRAG_TO_SPOT) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :spotTakenGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :SPOT_TAKEN) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :buildingCollisionGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :BUILDING_COLLISION) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :roadCollisionGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :ROAD_COLLISION) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :newWaypointGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NEW_WAYPOINT) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :noMoneyGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NO_MONEY) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE))))
  this)

(defn jnew_2 [p_groupInterface p_isPrimaryWaypointCreator ]
  (let [o (JR/alloc 'WaypointRTSFormInput)] (jinit_2 o p_groupInterface p_isPrimaryWaypointCreator) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :dragToSpotGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :spotTakenGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :buildingCollisionGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :roadCollisionGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :newWaypointGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :noMoneyGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))))
(JR/signature 'WaypointRTSFormInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_processAtPoint_4 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_point (volatile! p_point) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_allBinaryTiledLayer (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_geographicMapCellPosition (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_process_1 @l_layerManager)
        (if (or (JR/invoke this :jm_isStickyItemSelected_0) (JR/eq @l_associatedRtsLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (if (and (JR/invoke this :jm_isStickyItemSelected_0) (JR/eq @l_associatedRtsLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
                (do
                (vreset! l_geographicMapCompositeInterface @l_layerManager)
                (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
                (vreset! l_allBinaryTiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
                (vreset! l_x (int (JR/unchecked-add (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_allBinaryTiledLayer :jm_getXP_0))))
                (vreset! l_y (int (JR/unchecked-add (JR/invoke @l_point :jm_getY_0) (JR/invoke @l_allBinaryTiledLayer :jm_getYP_0))))
                (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXY_2 @l_x @l_y))
                (JR/invoke this :jm_processCellPosition_3 @l_rtsPlayerLayerInterface @l_layerManager @l_geographicMapCellPosition))
                (do
                (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                    (do
                    (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :dragToSpotGameNotificationEvent)))))))
            (do
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :spotTakenGameNotificationEvent))))))))
(JR/signature 'WaypointRTSFormInput :jm_processAtPoint_4 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/GPoint;" 'jm_processAtPoint_4)

    
(defn jm_processCellPosition_3 [this p_rtsPlayerLayerInterface p_layerManager p_geographicMapCellPosition]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_itemIndex (volatile! nil) l_cellPoint (volatile! nil) l_rtsLayer (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (vreset! l_itemIndex (JR/invoke this :jm_getSelectedStickyItemIndex_0))
        (if (JR/eq (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
            (do
            (JR/aset* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex (JR/invoke this :jm_getInstance_3 @l_layerManager (JR/invoke this :jm_getSelectedStickyItem_0) @l_geographicMapCellPosition)))
            (do
            (vreset! l_cellPoint (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
            (vreset! l_rtsLayer (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex))
            (JR/invoke @l_rtsLayer :jm_setPosition_3 (JR/invoke @l_cellPoint :jm_getX_0) (JR/invoke @l_cellPoint :jm_getY_0) (JR/invoke @l_rtsLayer :jm_getZP_0))
            (vreset! l_geographicMapCompositeInterface (JR/fget @l_rtsLayer :allBinaryGameLayerManagerP))
            (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
            (JR/invoke (JR/fget @l_rtsLayer :geographicMapCellPositionAreaBase) :jm_update_1 @l_geographicMapInterface)))
        (JR/invoke this :jm_attemptBuild_4 @l_rtsPlayerLayerInterface @l_layerManager (JR/aget* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_itemIndex) @l_itemIndex)))
(JR/signature 'WaypointRTSFormInput :jm_processCellPosition_3 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_processCellPosition_3)

    
(defn jm_processStickyGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Set Sticking Item: ") (JR/s @l_item)) this "processSticky")
        (JR/invoke this :jm_setSelectedStickyItem_1 @l_item)
        (JR/invoke this :jm_setSelectedStickyItemIndex_1 @l_index)
        (JR/invoke this :jm_setStickyItemSelected_1 true)
        (JR/fset this :stickyAssociatedRtsLayer @l_associatedRtsLayer)
        (JR/invoke (JR/invoke this :jm_getHashtable_0) :jm_put_2 (JR/sget 'Layer "ID") @l_associatedRtsLayer)))
(JR/signature 'WaypointRTSFormInput :jm_processStickyGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processStickyGameSpecific_5)

    
(defn jm_attemptBuild_4 [this p_rtsPlayerLayerInterface p_layerManager p_layerInterface p_itemIndex]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_layerInterface (volatile! p_layerInterface) l_itemIndex (volatile! p_itemIndex) l_geographicMapCellPositionArea (volatile! nil) l_list (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_raceTrackGeographicMapCellTypeFactory (volatile! nil) l_geographicMapCellType (volatile! nil) l_index (volatile! nil) l_cost (volatile! nil) l_capital (volatile! nil) l_stringBuffer (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_waypointLayer (volatile! nil) l_rtsPlayerGameInput (volatile! nil) l_advancedRTSPlayerLayerInterface (volatile! nil) l_waypointAvancedRTSGameLayer (volatile! nil)](JR/method
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Layer: ") (JR/s @l_layerInterface)) this "attemptBuild")
        (if (nil? @l_layerInterface)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Layer was null" this "attemptBuild" (JR/jvm-new java.lang.Exception))
            (JR/jreturn false)))
        (vreset! l_geographicMapCellPositionArea (JR/fget @l_layerInterface :geographicMapCellPositionAreaBase))
        (vreset! l_list (JR/invoke @l_geographicMapCellPositionArea :jm_getOccupyingGeographicMapCellPositionList_0))
        (if (or (JR/invoke (JR/scall 'DropCellPositionHistory :jm_getInstance_0) :jm_anyCellPositionWithDrop_1 @l_list) (JR/invoke (JR/scall 'WaypointCellPositionHistory :jm_getInstance_0) :jm_anyCellPositionWithDrop_1 @l_list))
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :buildingCollisionGameNotificationEvent))))
            (JR/jreturn false)))
        (vreset! l_geographicMapCompositeInterface @l_layerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_raceTrackGeographicMapCellTypeFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellTypeFactory_0))
        (vreset! l_geographicMapCellType nil)
        (do (vreset! l_index (JR/invoke @l_list :jm_size_0))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_geographicMapCellType (JR/invoke @l_geographicMapInterface :jm_getCellTypeAt_1 (JR/invoke @l_list :jm_get_1 @l_index)))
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
            (JR/invoke (JR/scall 'WaypointCellPositionHistory :jm_getInstance_0) :jm_addList_2 @l_list @l_layerInterface)
            (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXY_2 (JR/invoke @l_layerInterface :jm_getXP_0) (JR/invoke @l_layerInterface :jm_getYP_0)))
            (vreset! l_waypointLayer @l_layerInterface)
            (JR/invoke this :jm_addWayPoint_1 @l_waypointLayer)
            (vreset! l_rtsPlayerGameInput (JR/invoke @l_rtsPlayerLayerInterface :jm_getPlayerGameInput_0))
            (JR/invoke @l_rtsPlayerGameInput :jm_setSelectedRTSLayer_2 @l_layerInterface @l_geographicMapCellPosition)
            (vreset! l_advancedRTSPlayerLayerInterface @l_rtsPlayerLayerInterface)
            (JR/invoke (JR/invoke @l_advancedRTSPlayerLayerInterface :jm_getAdvancedPlayerOwnedRTSLayers_0) :jm_addWaypoint_1 @l_layerInterface)
            (JR/invoke @l_layerManager :jm_append_1 @l_layerInterface)
            (vreset! l_waypointAvancedRTSGameLayer @l_waypointLayer)
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_waypointAvancedRTSGameLayer :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_getSound_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :newWaypointGameNotificationEvent))))
            true)
            (do
            (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
            (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                (do
                (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :noMoneyGameNotificationEvent))))
            false)))))
(JR/signature 'WaypointRTSFormInput :jm_attemptBuild_4 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/layer/RTSLayer;I" 'jm_attemptBuild_4)

    
(defn jm_addWayPoint_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface) l_stickyAssociatedAdvandedRtsLayer (volatile! nil) l_list (volatile! nil)]
        (vreset! l_stickyAssociatedAdvandedRtsLayer (JR/fget this :stickyAssociatedRtsLayer))
        (vreset! l_list (JR/invoke (JR/invoke @l_stickyAssociatedAdvandedRtsLayer :jm_getWaypointBehavior_0) :jm_getOwnedWaypointList_0))
        (JR/invoke (JR/scall 'RTSLayerUtil :jm_getInstance_0) :jm_destroyAndClear_1 @l_list)
        (JR/invoke @l_list :jm_add_1 @l_layerInterface)
        (if (JR/fget this :isPrimaryWaypointCreator)
            (do
            (JR/invoke (JR/scall 'PrimaryWaypointHelper :jm_getInstance_0) :jm_setWaypointLayer_1 @l_layerInterface)))
        (JR/invoke (JR/fget this :WAYPOINT_EVENT) :jm_setRtsLayer_1 @l_layerInterface)
        (JR/invoke (JR/scall 'WaypointEventHandlerFactory :jm_getInstance_1 (JR/aget* (JR/invoke @l_layerInterface :jm_getGroupInterface_0) 0)) :jm_fireEvent_1 (JR/fget this :WAYPOINT_EVENT))))
(JR/signature 'WaypointRTSFormInput :jm_addWayPoint_1 "Lorg/allbinary/game/layer/waypoint/WaypointLayer;" 'jm_addWayPoint_1)



