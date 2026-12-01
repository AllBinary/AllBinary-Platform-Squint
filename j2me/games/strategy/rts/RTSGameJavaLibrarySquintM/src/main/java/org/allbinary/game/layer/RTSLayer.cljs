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
;; package org.allbinary.game.layer

(ns RTSLayer (:require-macros [JR]))

(JR/register 'RTSLayer 'MultiPlayerGameLayer '[TickableInterface GameInputInterface GameKeyEventSourceInterface RTSInterface PathFindingLayerInterface])

(def jsv_id (atom 0))
(def jsv_MAIN_INDEX (atom 0))
(def jsv_SECONDARY_INDEX (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_id [] (JR/ensure-init jclinit-state jclinit) @jsv_id)
(defn jstatic_set_id [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_id v))
(defn jstatic_MAIN_INDEX [] (JR/ensure-init jclinit-state jclinit) @jsv_MAIN_INDEX)
(defn jstatic_set_MAIN_INDEX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAIN_INDEX v))
(defn jstatic_SECONDARY_INDEX [] (JR/ensure-init jclinit-state jclinit) @jsv_SECONDARY_INDEX)
(defn jstatic_set_SECONDARY_INDEX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SECONDARY_INDEX v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_id 0)
    (reset! jsv_MAIN_INDEX 0)
    (reset! jsv_SECONDARY_INDEX 1)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :debug false)
  (JR/fdefault this :showMoreCaptionStates false)
  (JR/fdefault this :inputProcessorArray nil)
  (JR/fdefault this :rtsLayer2LogHelper nil)
  (JR/fdefault this :waypointLogHelperP nil)
  (JR/fdefault this :waypoint2LogHelperP nil)
  (JR/fdefault this :waypointRunnableLogHelperP nil)
  (JR/fdefault this :rtsFormInput nil)
  (JR/fdefault this :verticleBuildAnimationInterface nil)
  (JR/fdefault this :rangeAnimation nil)
  (JR/fdefault this :initRangeAnimation nil)
  (JR/fdefault this :sensorRangeAnimation nil)
  (JR/fdefault this :initSensorRangeAnimation nil)
  (JR/fdefault this :baseAnimationInterface nil)
  (JR/fdefault this :buildFrameTimeHelper nil)
  (JR/fdefault this :buildAnimationInterface nil)
  (JR/fdefault this :animationInterface nil)
  (JR/fdefault this :initAnimationInterface nil)
  (JR/fdefault this :indexedButShouldBeRotationAnimationInterface nil)
  (JR/fdefault this :emptyAnimationInterface nil)
  (JR/fdefault this :destroyAnimationInterface nil)
  (JR/fdefault this :fireTimeHelper nil)
  (JR/fdefault this :rootName nil)
  (JR/fdefault this :hashtable nil)
  (JR/fdefault this :BUILD_VALUE 0)
  (JR/fdefault this :geographicMapCellPositionAreaBase nil)
  (JR/fdefault this :healthInterface nil)
  (JR/fdefault this :level 0)
  (JR/fdefault this :maxLevel 0)
  (JR/fdefault this :hackVerticleBuild 0)
  (JR/fdefault this :slightAngle 0)
  (JR/fdefault this :percentCompleteP 0)
  (JR/fdefault this :destroyed false)
  (JR/fdefault this :selected false)
  (JR/fdefault this :rtsLayerUtil nil)
  (JR/fdefault this :layerDistanceUtil nil)
    (JR/fset this :debug true)
    (JR/fset this :showMoreCaptionStates (JR/fget this :debug))
    (JR/fset this :inputProcessorArray (JR/anew "Object" 1 (JR/fget (JR/scall 'InputFactory :jm_getInstance_0) :MAX)))
    (JR/fset this :rtsLayer2LogHelper (JR/scall 'RTSLayer2LogHelper :jm_getInstance_0))
    (JR/fset this :waypointLogHelperP (JR/scall 'WaypointLogHelper :jm_getInstance_0))
    (JR/fset this :waypoint2LogHelperP (JR/scall 'Waypoint2LogHelper :jm_getInstance_0))
    (JR/fset this :waypointRunnableLogHelperP (JR/scall 'WaypointRunnableLogHelper :jm_getInstance_0))
    (JR/fset this :buildFrameTimeHelper (TimeDelayHelper/jnew_1 50))
    (JR/fset this :fireTimeHelper (TimeDelayHelper/jnew_1 700))
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
    (JR/fset this :BUILD_VALUE 63)
    (JR/fset this :healthInterface (JR/sget 'Health "NULL_HEALTH"))
    (JR/fset this :level 1)
    (JR/fset this :maxLevel 1)
    (JR/fset this :hackVerticleBuild (JR/fget this :BUILD_VALUE))
    (JR/fset this :slightAngle 0)
    (JR/fset this :destroyed false)
    (JR/fset this :selected false)
    (JR/fset this :rtsLayerUtil (JR/scall 'RTSLayerUtil :jm_getInstance_0))
    (JR/fset this :layerDistanceUtil (JR/scall 'LayerDistanceUtil :jm_getInstance_0))
  this)

    
(defn jm_createSimulatedInstance_1 [p_remoteInfo]
  (let [this nil l_remoteInfo (volatile! p_remoteInfo) l_nullAnimationInterfaceFactoryInterface (volatile! nil) l_nullIndexedAnimationInterfaceFactoryInterface (volatile! nil)]
        (vreset! l_nullAnimationInterfaceFactoryInterface (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0))
        (vreset! l_nullIndexedAnimationInterfaceFactoryInterface (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0))
        (RTSLayer/jnew_16 (JR/sget 'RemoteInfo "REMOTE_INFO") (JR/fget (JR/scall 'GroupFactory :jm_getInstance_0) :NULL_GROUP_ARRAY) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/sget 'Health "NULL_HEALTH") (JR/scall 'NullRTSFormInputFactory :jm_getInstance_0) @l_nullAnimationInterfaceFactoryInterface @l_nullIndexedAnimationInterfaceFactoryInterface @l_nullAnimationInterfaceFactoryInterface @l_nullAnimationInterfaceFactoryInterface @l_nullIndexedAnimationInterfaceFactoryInterface (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0) (JR/sget 'RectangleFactory "SINGLETON") 0 0 (TileLayerPositionIntoViewPosition/jnew_0))))

    
(defn jinit_16 [this p_remoteInfo p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition]
  (let [ l_remoteInfo (volatile! p_remoteInfo) l_groupInterface (volatile! p_groupInterface) l_rootName (volatile! p_rootName) l_name (volatile! p_name) l_healthInterface (volatile! p_healthInterface) l_rtsFormInput (volatile! p_rtsFormInput) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface) l_emptyAnimationInterfaceFactoryInterface (volatile! p_emptyAnimationInterfaceFactoryInterface) l_baseAnimationInterfaceFactoryInterface (volatile! p_baseAnimationInterfaceFactoryInterface) l_buildAnimationInterfaceFactoryInterface (volatile! p_buildAnimationInterfaceFactoryInterface) l_verticleBuildAnimationInterfaceFactoryInterface (volatile! p_verticleBuildAnimationInterfaceFactoryInterface) l_proceduralAnimationInterfaceFactoryInterface (volatile! p_proceduralAnimationInterfaceFactoryInterface) l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y) l_viewPosition (volatile! p_viewPosition) l_animation (volatile! nil)]
        (MultiPlayerGameLayer/jinit_5 this @l_remoteInfo @l_groupInterface @l_name @l_rectangle @l_viewPosition) (jinitfields this)
        (JR/invoke this :jm_initInputProcessors_0)
        (JR/fset this :rootName @l_rootName)
        (JR/fset this :healthInterface @l_healthInterface)
        (JR/fset this :rtsFormInput @l_rtsFormInput)
        (JR/invoke this :jm_setPosition_3 @l_x @l_y (JR/fget this :z))
        (JR/fset this :verticleBuildAnimationInterface (JR/invoke @l_verticleBuildAnimationInterfaceFactoryInterface :jm_getInstance_1 0))
        (JR/fset this :buildAnimationInterface (JR/invoke @l_buildAnimationInterfaceFactoryInterface :jm_getInstance_1 0))
        (JR/fset this :baseAnimationInterface (JR/invoke @l_baseAnimationInterfaceFactoryInterface :jm_getInstance_1 0))
        (JR/fset this :emptyAnimationInterface (JR/invoke @l_emptyAnimationInterfaceFactoryInterface :jm_getInstance_1 0))
        (JR/fset this :indexedButShouldBeRotationAnimationInterface (JR/invoke @l_animationInterfaceFactoryInterface :jm_getInstance_1 0))
        (JR/fset this :initAnimationInterface (JR/fget this :indexedButShouldBeRotationAnimationInterface))
        (JR/fset this :destroyAnimationInterface (JR/invoke @l_proceduralAnimationInterfaceFactoryInterface :jm_getInstanceAnimation_1 (JR/fget this :indexedButShouldBeRotationAnimationInterface)))
        (vreset! l_animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
        (JR/fset this :rangeAnimation @l_animation)
        (JR/fset this :initRangeAnimation @l_animation)
        (JR/fset this :sensorRangeAnimation @l_animation)
        (JR/fset this :initSensorRangeAnimation @l_animation)
        (JR/fset this :animationInterface (JR/fget this :initAnimationInterface))
        (JR/fset this :geographicMapCellPositionAreaBase (GeographicMapCellPositionArea/jnew_1 this)))
  this)

(defn jnew_16 [p_remoteInfo p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition ]
  (let [o (JR/alloc 'RTSLayer)] (jinit_16 o p_remoteInfo p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y p_viewPosition) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_tiledLayer (volatile! nil) l_viewPosition2 (volatile! nil)]
        (JR/invoke-super 'MultiPlayerGameLayer this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_viewPosition2 (JR/invoke this :jm_getViewPosition_0))
        (JR/invoke @l_viewPosition2 :jm_setTiledLayer_1 @l_tiledLayer)
        (JR/invoke this :jm_updateWaypointBehavior_1 @l_geographicMapInterface)))
(JR/signature 'RTSLayer :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_updateWaypointBehavior_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface)]
        (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_update_1 @l_geographicMapInterface)))
(JR/signature 'RTSLayer :jm_updateWaypointBehavior_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_updateWaypointBehavior_1)

    
(defn jm_construct_1 [this p_rtsPlayerLayerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface)]
        (JR/invoke (JR/scall 'ViewPositionEventHandler :jm_getInstance_0) :jm_addListener_1 this)
        (JR/fset this :animationInterface (JR/fget this :buildAnimationInterface))
        (JR/fset this :hackVerticleBuild 0)))
(JR/signature 'RTSLayer :jm_construct_1 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;" 'jm_construct_1)

    
(defn jm_select_0 [this]
  (let []
        (JR/fset this :rangeAnimation (JR/fget this :initRangeAnimation))
        (JR/fset this :sensorRangeAnimation (JR/fget this :initSensorRangeAnimation))
        (JR/invoke this :jm_setSelected_1 true)))

    
(defn jm_deselect_0 [this]
  (let [ l_animation (volatile! nil)]
        (vreset! l_animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
        (JR/fset this :rangeAnimation @l_animation)
        (JR/fset this :sensorRangeAnimation @l_animation)
        (JR/invoke this :jm_setSelected_1 false)))

    
(defn jm_setSelected_1 [this p_selected]
  (let [ l_selected (volatile! p_selected)]
        (JR/fset this :selected @l_selected)))
(JR/signature 'RTSLayer :jm_setSelected_1 "Z" 'jm_setSelected_1)

    
(defn jm_isSelected_0 [this]
  (let []
        (JR/fget this :selected)))

    
(defn jm_getPercentComplete_0 [this]
  (let []
        (JR/fget this :percentCompleteP)))

    
(defn jm_getScrollSelectionForm_0 [this]
  (let []
        (JR/scall 'ScrollSelectionForm :jm_getNullScrollSelectionForm_0)))

    
(defn jm_initInputProcessors_0 [this]
  (let []
        (JR/scall 'GameInputProcessorUtil :jm_init_1 (JR/fget this :inputProcessorArray))))

    
(defn jm_processBuiltTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager)]
        (JR/fset this :animationInterface (JR/fget this :indexedButShouldBeRotationAnimationInterface))))
(JR/signature 'RTSLayer :jm_processBuiltTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processBuiltTick_1)

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke this :jm_isCompleted_0)
                (do
                (JR/invoke this :jm_processBuiltTick_1 @l_allBinaryLayerManager))
                (do
                (JR/invoke this :jm_build_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processTick" @l_e)) :else (throw jt)))))))
(JR/signature 'RTSLayer :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)

    
(defn jm_processInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager)]
        nil))
(JR/signature 'RTSLayer :jm_processInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processInput_1)

    
(defn jm_reload_0 [this]
  (let []
        nil))

    
(defn jm_onMovement_1 [this p_trackingEvent]
  (let [ l_trackingEvent (volatile! p_trackingEvent)]
        nil))
(JR/signature 'RTSLayer :jm_onMovement_1 "Lorg/allbinary/game/tracking/TrackingEvent;" 'jm_onMovement_1)

    
(defn jm_onMovementFound_1 [this p_trackingEvent]
  (let [ l_trackingEvent (volatile! p_trackingEvent)]
        nil))
(JR/signature 'RTSLayer :jm_onMovementFound_1 "Lorg/allbinary/game/tracking/TrackingEvent;" 'jm_onMovementFound_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_viewPosition (volatile! nil) l_viewX (volatile! nil) l_viewY (volatile! nil)]
        (JR/invoke-super 'MultiPlayerGameLayer this :jm_paintFirst_1 @l_graphics)
        (vreset! l_viewPosition (JR/invoke this :jm_getViewPosition_0))
        (vreset! l_viewX (JR/invoke @l_viewPosition :jm_getX_0))
        (vreset! l_viewY (JR/invoke @l_viewPosition :jm_getY_0))
        (JR/invoke (JR/invoke this :jm_getAnimationInterface_0) :jm_paintXY_3 @l_graphics @l_viewX @l_viewY)))
(JR/signature 'RTSLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_damage_2 [this p_damage p_damageType]
  (let [ l_damage (volatile! p_damage) l_damageType (volatile! p_damageType)]
        nil))
(JR/signature 'RTSLayer :jm_damage_2 "II" 'jm_damage_2)

    
(defn jm_getSourceId_0 [this]
  (let []
        (RTSLayer/jstatic_id)))

    
(defn jm_downgrade_0 [this]
  (let []
        (JR/invoke (JR/fget this :rtsLayerUtil) :jm_downgrade_1 this)))

    
(defn jm_upgrade_0 [this]
  (let []
        (JR/invoke (JR/fget this :rtsLayerUtil) :jm_upgrade_1 this)))

    
(defn jm_isCompleted_0 [this]
  (let []
        (if (< (JR/fget this :hackVerticleBuild) (JR/fget this :BUILD_VALUE))
            (do
            false)
            (do
            true))))

    
(defn jm_build_0 [this]
  (let []
        (if (JR/invoke (JR/fget this :buildFrameTimeHelper) :jm_isTimeTNT_0)
            (do
            (JR/fset this :animationInterface (JR/fget this :buildAnimationInterface))
            (JR/invoke (JR/fget this :verticleBuildAnimationInterface) :jm_nextFrame_0)
            (JR/finc this :hackVerticleBuild 1 :int false)))
        (JR/fset this :percentCompleteP (JR/idiv (JR/imul 100 (JR/fget this :hackVerticleBuild)) (JR/fget this :BUILD_VALUE)))
        (JR/invoke (JR/invoke this :jm_getHudPaintable_0) :jm_updateInfo_0)))

    
(defn jm_isSelfUpgradeable_0 [this]
  (let []
        true))

    
(defn jm_getCost_0 [this]
  (let []
        (JR/invoke (JR/fget this :rtsLayerUtil) :jm_getCost_1 this)))

    
(defn jm_getDowngradeCost_0 [this]
  (let []
        (JR/invoke (JR/fget this :rtsLayerUtil) :jm_getDowngradeCost_1 this)))

    
(defn jm_getUpgradeCost_0 [this]
  (let []
        (JR/invoke (JR/fget this :rtsLayerUtil) :jm_getUpgradeCost_1 this)))

    
(defn jm_isUpgradeable_0 [this]
  (let []
        (if (< (JR/invoke this :jm_getLevel_0) (JR/invoke this :jm_getMaxLevel_0))
            (do
            true)
            (do
            false))))

    
(defn jm_isDowngradeable_0 [this]
  (let []
        (if (> (JR/invoke this :jm_getLevel_0) 1)
            (do
            true)
            (do
            false))))

    
(defn jm_getLevel_0 [this]
  (let []
        (JR/fget this :level)))

    
(defn jm_setLevel_1 [this p_level]
  (let [ l_level (volatile! p_level)]
        (JR/fset this :level @l_level)))
(JR/signature 'RTSLayer :jm_setLevel_1 "I" 'jm_setLevel_1)

    
(defn jm_getVerticleBuildAnimationInterface_0 [this]
  (let []
        (JR/fget this :verticleBuildAnimationInterface)))

    
(defn jm_getAnimationInterface_0 [this]
  (let []
        (JR/fget this :animationInterface)))

    
(defn jm_setAnimationInterface_1 [this p_animationInterface]
  (let [ l_animationInterface (volatile! p_animationInterface)]
        (JR/fset this :animationInterface @l_animationInterface)))
(JR/signature 'RTSLayer :jm_setAnimationInterface_1 "Lorg/allbinary/animation/Animation;" 'jm_setAnimationInterface_1)

    
(defn jm_setTarget_1 [this p_targetGameLayer]
  (let [ l_targetGameLayer (volatile! p_targetGameLayer) l_anotherTargetDistance (volatile! nil) l_waypointBehaviorBase (volatile! nil)]
        (vreset! l_anotherTargetDistance (JR/invoke (JR/fget this :layerDistanceUtil) :jm_getDistance_2 this @l_targetGameLayer))
        (vreset! l_waypointBehaviorBase (JR/invoke this :jm_getWaypointBehavior_0))
        (JR/invoke @l_waypointBehaviorBase :jm_setTargetWithDistance_2 @l_targetGameLayer @l_anotherTargetDistance)))
(JR/signature 'RTSLayer :jm_setTarget_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setTarget_1)

    
(defn jm_createHudPaintable_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getHudPaintable_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getMaxLevel_0 [this]
  (let []
        (JR/fget this :maxLevel)))

    
(defn jm_setMaxLevel_1 [this p_maxLevel]
  (let [ l_maxLevel (volatile! p_maxLevel)]
        (JR/fset this :maxLevel @l_maxLevel)))
(JR/signature 'RTSLayer :jm_setMaxLevel_1 "I" 'jm_setMaxLevel_1)

    
(defn jm_getHealthInterface_0 [this]
  (let []
        (JR/fget this :healthInterface)))

    
(defn jm_setHealthInterface_1 [this p_healthInterface]
  (let [ l_healthInterface (volatile! p_healthInterface)]
        (JR/fset this :healthInterface @l_healthInterface)))
(JR/signature 'RTSLayer :jm_setHealthInterface_1 "Lorg/allbinary/game/health/Health;" 'jm_setHealthInterface_1)

    
(defn jm_getRTSFormInput_0 [this]
  (let []
        (JR/fget this :rtsFormInput)))

    
(defn jm_isDestroyed_0 [this]
  (let []
        (JR/fget this :destroyed)))

    
(defn jm_setDestroyed_1 [this p_destroyed]
  (let [ l_destroyed (volatile! p_destroyed)]
        (JR/fset this :destroyed @l_destroyed)
        (if (JR/invoke this :jm_isDestroyed_0)
            (do
            (JR/invoke (JR/scall 'DestroyedLayerProcessor :jm_getInstance_0) :jm_add_1 this)
            (JR/invoke (JR/scall 'ViewPositionEventHandler :jm_getInstance_0) :jm_removeListener_1 this)))))
(JR/signature 'RTSLayer :jm_setDestroyed_1 "Z" 'jm_setDestroyed_1)

    
(defn jm_getEndGeographicMapCellPositionList_0 [this]
  (let []
        (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_getOccupyingGeographicMapCellPositionList_0)))

    
(defn jm_getGeographicMapCellPositionArea_0 [this]
  (let []
        (JR/fget this :geographicMapCellPositionAreaBase)))

    
(defn jm_shouldHandleStartSameAsEnd_0 [this]
  (let []
        true))

    
(defn jm_handleCost_1 [this p_ownerLayer]
  (let [ l_ownerLayer (volatile! p_ownerLayer)]
        nil))
(JR/signature 'RTSLayer :jm_handleCost_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_handleCost_1)

    
(defn jm_getWaypointBehavior_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getParentLayer_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getRTSLayer2LogHelper_0 [this]
  (let []
        (JR/fget this :rtsLayer2LogHelper)))

    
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
  (let []
        false))

    
(defn jm_getCaptionAnimationHelper_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isShowMoreCaptionStates_0 [this]
  (let []
        (JR/fget this :showMoreCaptionStates)))

    
(defn jm_init_2 [this p_geographicMapCellHistory p_geographicMapCellPositionBasicArrayList]
  (let [ l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_geographicMapCellPositionBasicArrayList (volatile! p_geographicMapCellPositionBasicArrayList)]
        nil))
(JR/signature 'RTSLayer :jm_init_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/util/BasicArrayList;" 'jm_init_2)

    
(defn jm_getCurrentGeographicMapCellPosition_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getTopLeftGeographicMapCellPosition_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getMoveOutOfBuildAreaPath_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'RTSLayer :jm_getMoveOutOfBuildAreaPath_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getMoveOutOfBuildAreaPath_1)

    
(defn jm_setClosestGeographicMapCellHistory_1 [this p_pathsList]
  (let [ l_pathsList (volatile! p_pathsList)]
        nil))
(JR/signature 'RTSLayer :jm_setClosestGeographicMapCellHistory_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setClosestGeographicMapCellHistory_1)

    
(defn jm_teleportTo_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        nil))
(JR/signature 'RTSLayer :jm_teleportTo_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_teleportTo_1)

    
(defn jm_setLoad_1 [this p_resource]
  (let [ l_resource (volatile! p_resource)]
        nil))
(JR/signature 'RTSLayer :jm_setLoad_1 "I" 'jm_setLoad_1)

    
(defn jm_getSurroundingGeographicMapCellPositionList_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_trackTo_1 [this p_reason]
  (let [ l_reason (volatile! p_reason)]
        nil))
(JR/signature 'RTSLayer :jm_trackTo_1 "Ljava/lang/String;" 'jm_trackTo_1)

    
(defn jm_trackToDXY_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        nil))
(JR/signature 'RTSLayer :jm_trackToDXY_2 "II" 'jm_trackToDXY_2)

    
(defn jm_isWaypointListEmptyOrOnlyTargets_0 [this]
  (let []
        false))

    
(defn jm_getTrackingEvent_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_buildingChase_2 [this p_allbinaryLayer p_cellPosition]
  (let [ l_allbinaryLayer (volatile! p_allbinaryLayer) l_cellPosition (volatile! p_cellPosition)]
        false))
(JR/signature 'RTSLayer :jm_buildingChase_2 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_buildingChase_2)

    
(defn jm_allStop_0 [this]
  (let []
        nil))

    
(defn jm_getMinStaticType_0 []
  (let [this nil]
        1))

    
(defn jm_getMaxStaticType_0 []
  (let [this nil]
        4))

    
(defn jm_isRTSLayer_1 [p_layerInterface]
  (let [this nil l_layerInterface (volatile! p_layerInterface)](JR/method
        (if (and (>= (JR/invoke @l_layerInterface :jm_getType_0) (RTSLayer/jm_getMinStaticType_0)) (<= (JR/invoke @l_layerInterface :jm_getType_0) (RTSLayer/jm_getMaxStaticType_0)))
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_implmentsTickableInterface_0 [this]
  (let []
        true))

    
(defn jm_implmentsGameInputInterface_0 [this]
  (let []
        true))

    
(defn jm_getRootName_0 [this]
  (let []
        (JR/fget this :rootName)))

    
(defn jm_getRotationAnimationInterface_0 [this]
  (let []
        (JR/fget this :indexedButShouldBeRotationAnimationInterface)))

    
(defn jm_setFrame_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/invoke this :jm_getRotationAnimationInterface_0) :jm_setFrame_1 @l_index)))
(JR/signature 'RTSLayer :jm_setFrame_1 "I" 'jm_setFrame_1)

    
(defn jm_setRotationAnimationInterface_1 [this p_rotationAnimationInterface]
  (let [ l_rotationAnimationInterface (volatile! p_rotationAnimationInterface)]
        (JR/fset this :indexedButShouldBeRotationAnimationInterface @l_rotationAnimationInterface)))
(JR/signature 'RTSLayer :jm_setRotationAnimationInterface_1 "Lorg/allbinary/animation/RotationAnimation;" 'jm_setRotationAnimationInterface_1)



