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
;; package org.allbinary.game.layer

(ns AdvancedRTSGameLayer (:require-macros [JR]))

(JR/register 'AdvancedRTSGameLayer 'RTSLayer '[DestroyedEventListenerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :shakeListener nil)
  (JR/fdefault this :vibration nil)
  (JR/fdefault this :duration 0)
  (JR/fdefault this :parentLayer nil)
  (JR/fdefault this :waypointBehaviorBase nil)
    (JR/fset this :parentLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
    (JR/fset this :waypointBehaviorBase (JR/scall 'NullTickable :jm_getInstance_0))
  this)

    
(defn jm_createSimulated_0 []
  (let [this nil l_nullAnimationInterfaceFactoryInterface (volatile! nil) l_nullIndexedAnimationInterfaceFactoryInterface (volatile! nil)]
        (vreset! l_nullAnimationInterfaceFactoryInterface (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0))
        (vreset! l_nullIndexedAnimationInterfaceFactoryInterface (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0))
        (AdvancedRTSGameLayer/jnew_18 (JR/sget 'RemoteInfo "REMOTE_INFO") (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER") (JR/scall 'AdvancedRTSProperties :jm_createPropertiesSimulated_0) (JR/fget (JR/scall 'GroupFactory :jm_getInstance_0) :NULL_GROUP_ARRAY) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/sget 'Health "NULL_HEALTH") (JR/scall 'NullRTSFormInputFactory :jm_getInstance_0) @l_nullAnimationInterfaceFactoryInterface @l_nullIndexedAnimationInterfaceFactoryInterface @l_nullAnimationInterfaceFactoryInterface @l_nullAnimationInterfaceFactoryInterface @l_nullIndexedAnimationInterfaceFactoryInterface (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0) (JR/sget 'RectangleFactory "SINGLETON") 0 0 (TileLayerPositionIntoViewPosition/jnew_0))))

    
(defn jinit_18 [this p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition]
  (let [ l_remoteInfo (volatile! p_remoteInfo) l_parentLayer (volatile! p_parentLayer) l_advancedRTSProperties (volatile! p_advancedRTSProperties) l_groupInterface (volatile! p_groupInterface) l_rootName (volatile! p_rootName) l_name (volatile! p_name) l_healthInterface (volatile! p_healthInterface) l_rtsFormInput (volatile! p_rtsFormInput) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface) l_emptyAnimationInterfaceFactoryInterface (volatile! p_emptyAnimationInterfaceFactoryInterface) l_baseAnimationInterfaceFactoryInterface (volatile! p_baseAnimationInterfaceFactoryInterface) l_buildAnimationInterfaceFactoryInterface (volatile! p_buildAnimationInterfaceFactoryInterface) l_verticleBuildAnimationInterfaceFactoryInterface (volatile! p_verticleBuildAnimationInterfaceFactoryInterface) l_proceduralAnimationInterfaceFactoryInterface (volatile! p_proceduralAnimationInterfaceFactoryInterface) l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y) l_viewPosition (volatile! p_viewPosition)]
        (RTSLayer/jinit_16 this @l_remoteInfo @l_groupInterface @l_rootName @l_name @l_healthInterface @l_rtsFormInput @l_animationInterfaceFactoryInterface @l_emptyAnimationInterfaceFactoryInterface @l_baseAnimationInterfaceFactoryInterface @l_buildAnimationInterfaceFactoryInterface @l_verticleBuildAnimationInterfaceFactoryInterface @l_proceduralAnimationInterfaceFactoryInterface @l_rectangle @l_x @l_y @l_viewPosition) (jinitfields this)
        (JR/invoke this :jm_setVisible_1 false)
        (JR/invoke this :jm_setWaypointBehavior_1 (WaypointBehaviorBase/jnew_0))
        (JR/fset this :shakeListener (JR/fget @l_advancedRTSProperties :shakeListener))
        (JR/fset this :vibration (JR/fget @l_advancedRTSProperties :vibration))
        (JR/fset this :duration (JR/fget @l_advancedRTSProperties :duration))
        (JR/invoke this :jm_setParentLayer_1 @l_parentLayer))
  this)

(defn jnew_18 [p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition ]
  (let [o (JR/alloc 'AdvancedRTSGameLayer)] (jinit_18 o p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition) o))

    
(defn jm_updateWaypointBehavior_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface)]
        (JR/invoke-super 'RTSLayer this :jm_updateWaypointBehavior_1 @l_geographicMapInterface)
        (JR/invoke (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_setAllBinaryGameLayerManager_1 (JR/fget this :allBinaryGameLayerManagerP))))
(JR/signature 'AdvancedRTSGameLayer :jm_updateWaypointBehavior_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_updateWaypointBehavior_1)

    
(defn jm_initVisibility_1 [this p_rtsPlayerLayerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_advancedRTSPlayerLayerInterface (volatile! nil)]
        (vreset! l_advancedRTSPlayerLayerInterface @l_rtsPlayerLayerInterface)
        (if (or (JR/invoke @l_advancedRTSPlayerLayerInterface :jm_isLocalPlayer_0) (JR/eq (JR/invoke @l_advancedRTSPlayerLayerInterface :jm_getGameType_0) (JR/fget (JR/scall 'GameTypeFactory :jm_getInstance_0) :BOT)))
            (do
            (JR/invoke this :jm_setVisible_1 true))
            (do
            (JR/invoke this :jm_setVisible_1 false)))))
(JR/signature 'AdvancedRTSGameLayer :jm_initVisibility_1 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;" 'jm_initVisibility_1)

    
(defn jm_construct_1 [this p_rtsPlayerLayerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface)]
        (JR/invoke-super 'RTSLayer this :jm_construct_1 @l_rtsPlayerLayerInterface)
        (JR/invoke this :jm_initVisibility_1 @l_rtsPlayerLayerInterface)
        (JR/invoke (JR/scall 'BuildingEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_getWaypoint_0))))
(JR/signature 'AdvancedRTSGameLayer :jm_construct_1 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;" 'jm_construct_1)

    
(defn jm_setDestroyed_1 [this p_destroyed]
  (let [ l_destroyed (volatile! p_destroyed)]
        (JR/invoke-super 'RTSLayer this :jm_setDestroyed_1 @l_destroyed)
        (if (JR/invoke this :jm_isDestroyed_0)
            (do
            (JR/invoke (JR/scall 'BuildingEventHandler :jm_getInstance_0) :jm_removeListener_1 (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_getWaypoint_0))
            (JR/invoke (JR/scall 'BuildingEventHandler :jm_getInstance_0) :jm_removeListener_1 this)
            (JR/invoke (JR/scall 'DestroyedEventHandler :jm_getInstance_0) :jm_addListener_1 this)
            (JR/invoke (JR/scall 'RTSLayerUtil :jm_getInstance_0) :jm_destroyAndClear_1 (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_getOwnedWaypointList_0))))))
(JR/signature 'AdvancedRTSGameLayer :jm_setDestroyed_1 "Z" 'jm_setDestroyed_1)

    
(defn jm_getParentLayer_0 [this]
  (let []
        (JR/fget this :parentLayer)))

    
(defn jm_setParentLayer_1 [this p_parentLayer]
  (let [ l_parentLayer (volatile! p_parentLayer)]
        (JR/fset this :parentLayer @l_parentLayer)))
(JR/signature 'AdvancedRTSGameLayer :jm_setParentLayer_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setParentLayer_1)

    
(defn jm_getWaypointBehavior_0 [this]
  (let []
        (JR/fget this :waypointBehaviorBase)))

    
(defn jm_setWaypointBehavior_1 [this p_unitWaypointHelper]
  (let [ l_unitWaypointHelper (volatile! p_unitWaypointHelper)]
        (JR/fset this :waypointBehaviorBase @l_unitWaypointHelper)))
(JR/signature 'AdvancedRTSGameLayer :jm_setWaypointBehavior_1 "Lorg/allbinary/game/layer/WaypointBehaviorBase;" 'jm_setWaypointBehavior_1)

    
(defn jm_getWaypointLogHelper_0 [this]
  (let []
        (JR/fget this :waypointLogHelperP)))

    
(defn jm_getWaypoint2LogHelper_0 [this]
  (let []
        (JR/fget this :waypoint2LogHelperP)))

    
(defn jm_getWaypointRunnableLogHelper_0 [this]
  (let []
        (JR/fget this :waypointRunnableLogHelperP)))

    
(defn jm_shouldAddWaypointFromBuilding_0 [this]
  (let [ l_parentAdvancedRTSGameLayer (volatile! nil)](JR/method
        (if (not (JR/eq (JR/fget this :parentLayer) (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER")))
            (do
            (vreset! l_parentAdvancedRTSGameLayer (JR/fget this :parentLayer))
            (if (not (JR/eq (JR/invoke @l_parentAdvancedRTSGameLayer :jm_getType_0) 1))
                (do
                (JR/jreturn true)))))
        false)))

    
(defn jm_isWaypointListEmptyOrOnlyTargets_0 [this]
  (let [](JR/method
        (if (not (== (JR/invoke this :jm_getType_0) 1))
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_buildingChase_2 [this p_allbinaryLayer p_cellPosition]
  (let [ l_allbinaryLayer (volatile! p_allbinaryLayer) l_cellPosition (volatile! p_cellPosition) l_geographicMapCellPosition (volatile! nil) l_buildingDirection (volatile! nil) l_angleInfo (volatile! nil) l_angle (volatile! nil) l_gameKeyEventFactory (volatile! nil)](JR/method
        (vreset! l_geographicMapCellPosition (JR/invoke this :jm_getCurrentGeographicMapCellPosition_0))
        (vreset! l_buildingDirection (JR/invoke (JR/scall 'GeographicMapDirectionUtil :jm_getInstance_0) :jm_getDirectionFromCellPositionToAdjacentCellPosition_2 @l_geographicMapCellPosition @l_cellPosition))
        (vreset! l_angleInfo (JR/invoke (JR/invoke this :jm_getRotationAnimationInterface_0) :jm_getAngleInfoP_0))
        (vreset! l_angle (JR/invoke (JR/scall 'FrameUtil :jm_getInstance_0) :jm_adjustAngleToFrameAngle_1 (int (JR/unchecked-add (JR/invoke @l_angleInfo :jm_getAngle_0) 90))))
        (vreset! l_gameKeyEventFactory (JR/scall 'GameKeyEventFactory :jm_getInstance_0))
        (if (JR/eq @l_buildingDirection (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :UP))
            (do
            (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingAbove_1 this)
            (if (and (> @l_angle 180) (< @l_angle 360))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseLeft_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "LEFT")))
                (if (<= @l_angle 190)
                    (do
                    (JR/jreturn true))))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseRight_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "RIGHT")))
                (if (>= @l_angle 170)
                    (do
                    (JR/jreturn true))))))
            (if (JR/eq @l_buildingDirection (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :DOWN))
            (do
            (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingDown_1 this)
            (if (and (> @l_angle 180) (< @l_angle 360))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseLeft_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "RIGHT")))
                (if (> @l_angle 315)
                    (do
                    (JR/jreturn true))))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseRight_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "LEFT")))
                (if (< @l_angle 45)
                    (do
                    (JR/jreturn true))))))
            (if (JR/eq @l_buildingDirection (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :LEFT))
            (do
            (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingLeft_0)
            (if (and (> @l_angle 90) (< @l_angle 270))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseDown_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "LEFT")))
                (if (< @l_angle 135)
                    (do
                    (JR/jreturn true))))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseUp_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "RIGHT")))
                (if (> @l_angle 45)
                    (do
                    (JR/jreturn true))))))
            (if (JR/eq @l_buildingDirection (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :RIGHT))
            (do
            (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingRight_0)
            (if (and (> @l_angle 90) (< @l_angle 270))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseDown_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "RIGHT")))
                (if (> @l_angle 225)
                    (do
                    (JR/jreturn true))))
                (do
                (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_buildingChaseUp_2 this @l_angle)
                (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "LEFT")))
                (if (and (< @l_angle 315) (> @l_angle 180))
                    (do
                    (JR/jreturn true))))))
            (do
            (JR/jreturn true))))))
        false)))
(JR/signature 'AdvancedRTSGameLayer :jm_buildingChase_2 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_buildingChase_2)

    
(defn jm_getSurroundingGeographicMapCellPositionList_0 [this]
  (let [ l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_update_1 @l_geographicMapInterface)
        (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_getSurroundingGeographicMapCellPositionList_0)))

    
(defn jm_setSelected_1 [this p_selected]
  (let [ l_selected (volatile! p_selected)]
        (JR/invoke-super 'RTSLayer this :jm_setSelected_1 @l_selected)
        (if (JR/fget this :debug)
            (do
            (if @l_selected
                (do
                (JR/fset this :waypointLogHelperP (JR/scall 'WaypointSelectedLogHelper :jm_getInstance_0))
                (JR/fset this :waypoint2LogHelperP (JR/scall 'Waypoint2SelectedLogHelper :jm_getInstance_0))
                (JR/fset this :waypointRunnableLogHelperP (JR/scall 'WaypointRunnableSelectedLogHelper :jm_getInstance_0)))
                (do
                (JR/fset this :waypointLogHelperP (JR/scall 'WaypointLogHelper :jm_getInstance_0))
                (JR/fset this :waypoint2LogHelperP (JR/scall 'Waypoint2LogHelper :jm_getInstance_0))
                (JR/fset this :waypointRunnableLogHelperP (JR/scall 'WaypointRunnableLogHelper :jm_getInstance_0))))))))
(JR/signature 'AdvancedRTSGameLayer :jm_setSelected_1 "Z" 'jm_setSelected_1)

    
(defn jm_onDestroyed_1 [this p_destroyedEvent]
  (let [ l_destroyedEvent (volatile! p_destroyedEvent) l_layerInterface (volatile! nil) l_waypoint (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_layerInterface (JR/invoke @l_destroyedEvent :jm_getLayerInterface_0))
            (if (JR/eq @l_layerInterface this)
                (do
                (JR/invoke (JR/scall 'DestroyedEventHandler :jm_getInstance_0) :jm_removeListener_1 this)
                (vreset! l_waypoint (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_getWaypoint_0))
                (JR/invoke @l_waypoint :jm_reset_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onDestroyed" @l_e)) :else (throw jt)))))))
(JR/signature 'AdvancedRTSGameLayer :jm_onDestroyed_1 "Lorg/allbinary/game/combat/destroy/event/DestroyedEvent;" 'jm_onDestroyed_1)



