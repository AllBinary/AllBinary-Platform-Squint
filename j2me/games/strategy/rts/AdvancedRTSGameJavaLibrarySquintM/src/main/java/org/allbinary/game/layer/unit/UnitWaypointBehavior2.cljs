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
;; package org.allbinary.game.layer.unit

(ns UnitWaypointBehavior2 (:require-macros [JR]))

(JR/register 'UnitWaypointBehavior2 'UnitWaypointBehavior '[])

(def jsv_runningWaypointPathList (atom nil))
(def jsv_TARGET_DISTANCE (atom nil))
(def jsv_TARGET_LAYER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_runningWaypointPathList [] (JR/ensure-init jclinit-state jclinit) @jsv_runningWaypointPathList)
(defn jstatic_set_runningWaypointPathList [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_runningWaypointPathList v))
(defn jstatic_TARGET_DISTANCE [] (JR/ensure-init jclinit-state jclinit) @jsv_TARGET_DISTANCE)
(defn jstatic_set_TARGET_DISTANCE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TARGET_DISTANCE v))
(defn jstatic_TARGET_LAYER [] (JR/ensure-init jclinit-state jclinit) @jsv_TARGET_LAYER)
(defn jstatic_set_TARGET_LAYER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TARGET_LAYER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_runningWaypointPathList (BasicArrayListD/jnew_0))
    (reset! jsv_TARGET_DISTANCE "Target Distance")
    (reset! jsv_TARGET_LAYER "Target Layer")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :unitWaypointStrings nil)
  (JR/fdefault this :basicColorFactory nil)
  (JR/fdefault this :layerDistanceUtil nil)
  (JR/fdefault this :pathFindingThreadPool nil)
  (JR/fdefault this :progressTimeDelayHelper nil)
  (JR/fdefault this :wanderPathsList nil)
  (JR/fdefault this :waypointPathRunnable nil)
  (JR/fdefault this :sensorRange 0)
  (JR/fdefault this :closeRange 0)
  (JR/fdefault this :nextUnvisitedPathGeographicMapCellPosition nil)
  (JR/fdefault this :afterNextUnvisitedPathGeographicMapCellPosition nil)
  (JR/fdefault this :waitingOnTargetPath false)
  (JR/fdefault this :waitingOnWaypointPath false)
  (JR/fdefault this :targetWithoutCachedPathLayerInterface nil)
  (JR/fdefault this :buildingSteeringVisitor nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :unitWaypointStrings (JR/scall 'UnitWaypointStrings :jm_getInstance_0))
    (JR/fset this :basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
    (JR/fset this :layerDistanceUtil (JR/scall 'LayerDistanceUtil :jm_getInstance_0))
    (JR/fset this :pathFindingThreadPool (JR/scall 'PathFindingThreadPool :jm_getInstance_0))
    (JR/fset this :sensorRange 0)
    (JR/fset this :closeRange 0)
    (JR/fset this :nextUnvisitedPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :afterNextUnvisitedPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :targetWithoutCachedPathLayerInterface (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
    (JR/fset this :buildingSteeringVisitor (UnitWaypointBehavior2_BuildingSteeringVisitor/jnew_0 this))
  this)

    
(defn jinit_2 [this p_ownerAdvancedRTSGameLayer p_fakeWaypoint]
  (let [ l_ownerAdvancedRTSGameLayer (volatile! p_ownerAdvancedRTSGameLayer) l_fakeWaypoint (volatile! p_fakeWaypoint) l_features (volatile! nil)]
        (UnitWaypointBehavior/jinit_2 this @l_ownerAdvancedRTSGameLayer @l_fakeWaypoint) (jinitfields this)
        (JR/fset this :progressTimeDelayHelper (TimeDelayHelper/jnew_1 5000))
        (JR/fset this :wanderPathsList (BasicArrayListD/jnew_0))
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (JR/fset this :waypointPathRunnable (if (JR/scall 'J2MEUtil :jm_isHTML_0) (MultipassWaypointPathRunnable/jnew_0) (WaypointPathRunnable/jnew_0))))
  this)

(defn jnew_2 [p_ownerAdvancedRTSGameLayer p_fakeWaypoint ]
  (let [o (JR/alloc 'UnitWaypointBehavior2)] (jinit_2 o p_ownerAdvancedRTSGameLayer p_fakeWaypoint) o))

    
(defn jm_initRange_1 [this p_weaponRange]
  (let [ l_weaponRange (volatile! p_weaponRange)]
        (JR/invoke-super 'UnitWaypointBehavior this :jm_initRange_1 @l_weaponRange)
        (JR/fset this :closeRange @l_weaponRange)
        (JR/fset this :sensorRange (JR/imul @l_weaponRange 4))
        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_initRange_3 (JR/fget this :associatedAdvancedRTSGameLayer) (JR/fget this :closeRange) (JR/fget this :sensorRange))))
(JR/signature 'UnitWaypointBehavior2 :jm_initRange_1 "I" 'jm_initRange_1)

    
(defn jm_getNextUnvisitedPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :nextUnvisitedPathGeographicMapCellPosition)))

    
(defn jm_isRunning_0 [this]
  (let []
        (if (JR/invoke (JR/fget this :waypointPathRunnable) :jm_isRunning_0)
            (do
            true)
            (do
            false))))

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager)](JR/method
        (if (JR/invoke (JR/fget this :waypointPathRunnable) :jm_isRunning_0)
            (do
            (if (not (JR/eq (JR/fget this :waypointPathsListP) (UnitWaypointBehavior2/jstatic_runningWaypointPathList)))
                (do
                (JR/invoke (JR/fget this :waypointPathRunnable) :jm_setRunning_1 false)
                (if (JR/fget this :waitingOnTargetPath)
                    (do
                    (JR/invoke this :jm_setTargetPath_0))
                    (if (JR/fget this :waitingOnWaypointPath)
                    (do
                    (JR/invoke this :jm_setWaypointPath_1 (JR/invoke (JR/fget this :waypointPathRunnable) :jm_getTargetLayer_0)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Should not happen"))))))
                (do
                (JR/jreturn)))))
        (JR/invoke this :jm_processTargetList_0)
        (if (not (JR/invoke (JR/fget this :waypointPathRunnable) :jm_isRunning_0))
            (do
            (JR/invoke this :jm_processWaypoint_0))
            (do
            (JR/jreturn)))
        (if (not (JR/invoke (JR/fget this :waypointPathRunnable) :jm_isRunning_0))
            (do
            (JR/invoke this :jm_processTargeting_0))
            (do
            (JR/jreturn)))
        (if (not (JR/invoke (JR/fget this :waypointPathRunnable) :jm_isRunning_0))
            (do
            (JR/invoke this :jm_teleportIfNoProgress_0))
            (do
            nil)))))
(JR/signature 'UnitWaypointBehavior2 :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)

    
(defn jm_onEnemyMovement_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! nil)]
        (vreset! l_anotherTargetDistance (JR/invoke (JR/fget this :layerDistanceUtil) :jm_getDistance_2 (JR/fget this :associatedAdvancedRTSGameLayer) @l_layerInterface))
        (if (JR/eq @l_layerInterface (JR/fget this :currentTargetLayerInterfaceP))
            (do
            (JR/invoke this :jm_setCurrentTargetDistance_1 @l_anotherTargetDistance))
            (do
            (JR/invoke this :jm_processPossibleTarget_2 @l_layerInterface @l_anotherTargetDistance)))))
(JR/signature 'UnitWaypointBehavior2 :jm_onEnemyMovement_1 "Lorg/allbinary/game/layer/AdvancedRTSGameLayer;" 'jm_onEnemyMovement_1)

    
(defn jm_processPossibleTarget_2 [this p_layerInterface p_anotherTargetDistance]
  (let [ l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_isShorterThanCurrentTargetDistance (volatile! nil) l_isCurrentTargetDestroyed (volatile! nil)]
        (vreset! l_isShorterThanCurrentTargetDistance (> (JR/invoke this :jm_getCurrentTargetDistance_0) @l_anotherTargetDistance))
        (vreset! l_isCurrentTargetDestroyed (and (not (JR/eq (JR/fget this :currentTargetLayerInterfaceP) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))) (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_isDestroyed_0)))
        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processPossibleTarget_6 (JR/fget this :associatedAdvancedRTSGameLayer) this @l_layerInterface @l_anotherTargetDistance @l_isShorterThanCurrentTargetDistance @l_isCurrentTargetDestroyed)
        (if (and (and (JR/invoke this :jm_isWaypointListEmptyOrOnlyTargets_0) (JR/invoke this :jm_isInSensorRange_2 @l_layerInterface @l_anotherTargetDistance)) (or @l_isShorterThanCurrentTargetDistance @l_isCurrentTargetDestroyed))
            (do
            (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processSetTarget_4 (JR/fget this :associatedAdvancedRTSGameLayer) this @l_layerInterface @l_anotherTargetDistance)
            (JR/invoke this :jm_setTarget_2 @l_layerInterface @l_anotherTargetDistance))
            (if (and (JR/invoke this :jm_isCloseRange_2 @l_layerInterface @l_anotherTargetDistance) (or @l_isShorterThanCurrentTargetDistance @l_isCurrentTargetDestroyed))
            (do
            (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processPossibleTargetCloser_4 (JR/fget this :associatedAdvancedRTSGameLayer) this @l_layerInterface @l_anotherTargetDistance)
            (JR/invoke this :jm_setTarget_2 @l_layerInterface @l_anotherTargetDistance))))))
(JR/signature 'UnitWaypointBehavior2 :jm_processPossibleTarget_2 "Lorg/allbinary/game/layer/AdvancedRTSGameLayer;I" 'jm_processPossibleTarget_2)

    
(defn jm_teleportIfNoProgress_0 [this]
  (let [ l_geographicMapCellPosition (volatile! nil)]
        (if (or (JR/invoke this :jm_isTrackingWaypoint_0) (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getParentLayer_0) :jm_isDestroyed_0))
            (do
            (if (and (JR/invoke (JR/fget this :progressTimeDelayHelper) :jm_isTimeTNT_0) (not (JR/eq (JR/fget this :nextUnvisitedPathGeographicMapCellPosition) (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))))
                (do
                (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_teleportTo_1 (JR/fget this :nextUnvisitedPathGeographicMapCellPosition))))
            (if (JR/invoke (JR/invoke this :jm_getCompleteTimeDelayHelper_0) :jm_isTimeTNT_0)
                (do
                (vreset! l_geographicMapCellPosition (JR/invoke (JR/invoke (JR/fget this :currentGeographicMapCellHistoryP) :jm_getTracked_0) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :currentGeographicMapCellHistoryP) :jm_getSize_0) 1))))
                (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_teleportTo_1 @l_geographicMapCellPosition)))))))

    
(defn jm_setTarget_2 [this p_layerInterface p_anotherTargetDistance]
  (let [ l_layerInterface (volatile! p_layerInterface) l_anotherTargetDistance (volatile! p_anotherTargetDistance) l_geographicMapCellPosition (volatile! nil) l_pathFindingLayerInterface (volatile! nil) l_waypoint (volatile! nil) l_list (volatile! nil)]
        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_setTarget_4 (JR/fget this :associatedAdvancedRTSGameLayer) this @l_layerInterface @l_anotherTargetDistance)
        (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :TARGET) (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :GREEN))
        (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_setLoad_1 0)
        (JR/invoke this :jm_setCurrentTargetDistance_1 @l_anotherTargetDistance)
        (JR/invoke this :jm_setCurrentTargetLayerInterface_1 @l_layerInterface)
        (JR/invoke this :jm_setTrackingWaypoint_1 false)
        (JR/invoke (JR/fget this :targetList) :jm_clear_0)
        (if (and (not (JR/invoke this :jm_isCloseRange_2 @l_layerInterface @l_anotherTargetDistance)) (JR/invoke this :jm_canInsertWaypoint_2 0 (JR/fget this :currentTargetLayerInterfaceP)))
            (do
            (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCurrentGeographicMapCellPosition_0))
            (vreset! l_pathFindingLayerInterface (JR/fget this :currentTargetLayerInterfaceP))
            (vreset! l_waypoint (JR/invoke (JR/invoke @l_pathFindingLayerInterface :jm_getWaypointBehavior_0) :jm_getWaypoint_0))
            (vreset! l_list (JR/invoke @l_waypoint :jm_getPathsListFromCacheOnly_1 @l_geographicMapCellPosition))
            (JR/invoke this :jm_setWaypointPathsList_1 @l_list)
            (if (nil? (JR/fget this :waypointPathsListP))
                (do
                (JR/fset this :targetWithoutCachedPathLayerInterface (JR/fget this :currentTargetLayerInterfaceP)))
                (if (not (== (JR/invoke (JR/fget this :waypointPathsListP) :jm_size_0) 0))
                (do
                (JR/invoke this :jm_setTargetPath_0))))))))
(JR/signature 'UnitWaypointBehavior2 :jm_setTarget_2 "Lorg/allbinary/game/layer/AdvancedRTSGameLayer;I" 'jm_setTarget_2)

    
(defn jm_setTargetPath_0 [this]
  (let [](JR/method
        (if (not (JR/eq (JR/fget this :currentTargetLayerInterfaceP) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (if (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_isDestroyed_0)
                (do
                (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_setTargetPath_1 (JR/fget this :associatedAdvancedRTSGameLayer))
                (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :KILL) (JR/fget (JR/fget this :basicColorFactory) :ORANGE))
                (JR/invoke this :jm_clearTarget_0)
                (JR/jreturn)))
            (if (JR/eq (JR/fget this :currentTargetLayerInterfaceP) (JR/invoke (JR/fget this :waypointPathRunnable) :jm_getTargetLayer_0))
                (do
                (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_setTargetPathIgnoreNewPath_2 (JR/fget this :associatedAdvancedRTSGameLayer) this)
                (JR/invoke this :jm_insertWaypoint_2 0 (JR/fget this :currentTargetLayerInterfaceP))
                (JR/invoke this :jm_setRandomGeographicMapCellHistory_1 (JR/fget this :waypointPathsListP)))))))))

    
(defn jm_setGeographicMapCellHistoryPath_1 [this p_geographicMapCellPositionBasicArrayList]
  (let [ l_geographicMapCellPositionBasicArrayList (volatile! p_geographicMapCellPositionBasicArrayList)]
        (JR/invoke this :jm_setCurrentPathGeographicMapCellPosition_1 (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
        (JR/fset this :nextUnvisitedPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
        (JR/invoke-super 'UnitWaypointBehavior this :jm_setGeographicMapCellHistoryPath_1 @l_geographicMapCellPositionBasicArrayList)))
(JR/signature 'UnitWaypointBehavior2 :jm_setGeographicMapCellHistoryPath_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setGeographicMapCellHistoryPath_1)

    
(defn jm_processWaypoint_0 [this]
  (let [ l_size (volatile! nil) l_targetLayer (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_list (volatile! nil) l_oldWaypointLayer (volatile! nil)](JR/method
        (vreset! l_size (JR/invoke (JR/fget this :targetList) :jm_size_0))
        (if (> @l_size 0)
            (do
            (vreset! l_targetLayer (JR/invoke (JR/fget this :targetList) :jm_get_1 0))
            (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processWaypoint_4 (JR/fget this :associatedAdvancedRTSGameLayer) this @l_targetLayer @l_size)
            (if (JR/invoke @l_targetLayer :jm_isDestroyed_0)
                (do
                (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :WAYPOINT_DESTROYED_SHORT) (JR/fget (JR/fget this :basicColorFactory) :YELLOW))
                (JR/invoke this :jm_removeWaypoint_2 @l_targetLayer (JR/fget (JR/fget this :unitWaypointStrings) :WAYPOINT_DESTROYED)))
                (do
                (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCurrentGeographicMapCellPosition_0))
                (if (JR/invoke this :jm_isTrackingWaypoint_0)
                    (do
                    (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processWaypointTracked_2 (JR/fget this :associatedAdvancedRTSGameLayer) this)
                    (if (JR/invoke this :jm_visitIfAtMidPoint_1 @l_geographicMapCellPosition)
                        (do
                        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processWaypointTrackedVisit_2 (JR/fget this :associatedAdvancedRTSGameLayer) @l_geographicMapCellPosition)))
                    (if (and (JR/invoke (JR/fget this :currentGeographicMapCellHistoryP) :jm_isAllVisited2_0) (not (JR/eq (JR/fget this :currentTargetLayerInterfaceP) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))))
                        (do
                        (vreset! l_oldWaypointLayer (JR/fget this :currentTargetLayerInterfaceP))
                        (JR/invoke (JR/invoke (JR/invoke @l_oldWaypointLayer :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_visit_1 (JR/fget this :associatedAdvancedRTSGameLayer))
                        (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :ALL_VISITED_SHORT) (JR/fget (JR/fget this :basicColorFactory) :GREEN))
                        (JR/invoke this :jm_removeWaypoint_2 (JR/fget this :currentTargetLayerInterfaceP) (JR/fget (JR/fget this :unitWaypointStrings) :ALL_VISITED)))))
                    (if (or (nil? (JR/fget this :currentTargetLayerInterfaceP)) (JR/fget this :waypointOverridesAttacking))
                    (do
                    (vreset! l_list (JR/invoke (JR/invoke (JR/invoke @l_targetLayer :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_getPathsListFromCacheOnly_1 @l_geographicMapCellPosition))
                    (JR/invoke this :jm_setWaypointPathsList_1 @l_list)
                    (if (nil? (JR/fget this :waypointPathsListP))
                        (do
                        (JR/fset this :waitingOnWaypointPath true)
                        (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :THINKING) (JR/fget (JR/fget this :basicColorFactory) :GREEN))
                        (JR/invoke this :jm_runWaypointPathTask_1 @l_targetLayer)
                        (JR/jreturn)))
                    (JR/invoke this :jm_setWaypointPath_1 @l_targetLayer)))))))))))

    
(defn jm_wander_0 [this]
  (let []
        (if (JR/invoke (JR/fget this :currentGeographicMapCellHistoryP) :jm_isAllVisited2_0)
            (do
            (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_wander_1 (JR/fget this :associatedAdvancedRTSGameLayer))
            (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :WANDERING) (JR/fget (JR/fget this :basicColorFactory) :RED))
            (JR/invoke (JR/fget this :wanderPathsList) :jm_clear_0)
            (JR/invoke (JR/fget this :wanderPathsList) :jm_add_1 (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getSurroundingGeographicMapCellPositionList_0))
            (JR/invoke this :jm_setRandomGeographicMapCellHistory_1 (JR/fget this :wanderPathsList))))
        (JR/invoke this :jm_visitIfAtMidPoint_1 (JR/invoke this :jm_getCurrentPathGeographicMapCellPosition_0))
        (JR/invoke this :jm_updateCurrentPathGeographicMapCellPosition_0)
        (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_trackTo_1 (JR/fget (JR/fget this :unitWaypointStrings) :NEXT_PATH_NODE))))

    
(defn jm_visitIfAtMidPoint_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_unitLayer (volatile! nil) l_point (volatile! nil) l_afterNextPoint (volatile! nil) l_beyondMidPoint (volatile! nil)](JR/method
        (vreset! l_unitLayer (JR/fget this :associatedAdvancedRTSGameLayer))
        (if (and (not (JR/eq @l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))) (JR/eq (JR/fget this :nextUnvisitedPathGeographicMapCellPosition) @l_geographicMapCellPosition))
            (do
            (vreset! l_point (JR/invoke @l_geographicMapCellPosition :jm_getMidPoint_0))
            (vreset! l_afterNextPoint (JR/invoke (JR/fget this :afterNextUnvisitedPathGeographicMapCellPosition) :jm_getMidPoint_0))
            (vreset! l_beyondMidPoint true)
            (if (== (JR/invoke @l_geographicMapCellPosition :jm_getColumn_0) (JR/invoke (JR/fget this :afterNextUnvisitedPathGeographicMapCellPosition) :jm_getColumn_0))
                (do
                nil)
                (if (< (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_afterNextPoint :jm_getX_0))
                (do
                (if (< (int (JR/unchecked-add (JR/invoke @l_unitLayer :jm_getXP_0) (JR/invoke @l_unitLayer :jm_getHalfWidth_0))) (JR/invoke @l_point :jm_getX_0))
                    (do
                    (vreset! l_beyondMidPoint false))))
                (do
                (if (> (int (JR/unchecked-add (JR/invoke @l_unitLayer :jm_getXP_0) (JR/invoke @l_unitLayer :jm_getHalfWidth_0))) (JR/invoke @l_point :jm_getX_0))
                    (do
                    (vreset! l_beyondMidPoint false))))))
            (if (== (JR/invoke @l_geographicMapCellPosition :jm_getRow_0) (JR/invoke (JR/fget this :afterNextUnvisitedPathGeographicMapCellPosition) :jm_getRow_0))
                (do
                nil)
                (if (< (JR/invoke @l_point :jm_getY_0) (JR/invoke @l_afterNextPoint :jm_getY_0))
                (do
                (if (< (int (JR/unchecked-add (JR/invoke @l_unitLayer :jm_getYP_0) (JR/invoke @l_unitLayer :jm_getHalfHeight_0))) (JR/invoke @l_point :jm_getY_0))
                    (do
                    (vreset! l_beyondMidPoint false))))
                (do
                (if (> (int (JR/unchecked-add (JR/invoke @l_unitLayer :jm_getYP_0) (JR/invoke @l_unitLayer :jm_getHalfHeight_0))) (JR/invoke @l_point :jm_getY_0))
                    (do
                    (vreset! l_beyondMidPoint false))))))
            (if @l_beyondMidPoint
                (do
                (JR/jreturn (JR/invoke (JR/fget this :currentGeographicMapCellHistoryP) :jm_visit_1 @l_geographicMapCellPosition))))))
        false)))
(JR/signature 'UnitWaypointBehavior2 :jm_visitIfAtMidPoint_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_visitIfAtMidPoint_1)

    
(defn jm_processTargetList_0 [this]
  (let [ l_layerInterface (volatile! nil) l_index (volatile! nil)]
        (JR/fset this :targetWithoutCachedPathLayerInterface (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/invoke this :jm_getPossibleTargetList_0) :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_layerInterface (JR/invoke (JR/invoke this :jm_getPossibleTargetList_0) :jm_get_1 @l_index))
            (if (JR/invoke @l_layerInterface :jm_isDestroyed_0)
                (do
                (JR/invoke (JR/invoke this :jm_getPossibleTargetList_0) :jm_remove_1 @l_layerInterface))
                (do
                (JR/invoke this :jm_onEnemyMovement_1 @l_layerInterface)))))
        (if (not (JR/eq (JR/fget this :targetWithoutCachedPathLayerInterface) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (JR/fset this :waitingOnTargetPath true)
            (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :THINKING_ABOUT_TARGET) (JR/fget (JR/fget this :basicColorFactory) :GREEN))
            (JR/invoke this :jm_runWaypointPathTask_1 (JR/fget this :currentTargetLayerInterfaceP))))
        (JR/invoke (JR/invoke this :jm_getPossibleTargetList_0) :jm_clear_0)))

    
(defn jm_processTargeting_0 [this]
  (let [ l_dx (volatile! nil) l_dy (volatile! nil) l_point (volatile! nil)](JR/method
        (if (and (not (JR/eq (JR/fget this :currentTargetLayerInterfaceP) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))) (or (JR/invoke this :jm_isInSensorRange_2 (JR/fget this :currentTargetLayerInterfaceP) (JR/invoke this :jm_getCurrentTargetDistance_0)) (JR/invoke this :jm_isTrackingWaypoint_0)))
            (do
            (if (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_isDestroyed_0)
                (do
                (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_targetDestroyed_1 (JR/fget this :associatedAdvancedRTSGameLayer))
                (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :KILL) (JR/fget (JR/fget this :basicColorFactory) :ORANGE))
                (JR/invoke this :jm_clearTarget_0)
                (JR/jreturn)))
            (vreset! l_dx 0)
            (vreset! l_dy 0)
            (if (JR/invoke this :jm_isTrackingWaypoint_0)
                (do
                (JR/invoke this :jm_updateCurrentPathGeographicMapCellPosition_0)
                (vreset! l_point (JR/invoke (JR/fget this :nextUnvisitedPathGeographicMapCellPosition) :jm_getMidPoint_0))
                (vreset! l_dx (int (JR/unchecked-subtract (int (JR/unchecked-add (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getXP_0) (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getHalfWidth_0))) (JR/invoke @l_point :jm_getX_0))))
                (vreset! l_dy (int (JR/unchecked-subtract (int (JR/unchecked-add (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getYP_0) (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getHalfHeight_0))) (JR/invoke @l_point :jm_getY_0))))
                (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processTargeting_3 (JR/fget this :associatedAdvancedRTSGameLayer) @l_dx @l_dy))
                (do
                (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_processTargetingNonWayPoint_3 (JR/fget this :associatedAdvancedRTSGameLayer) @l_dx @l_dy)
                (vreset! l_dx (int (JR/unchecked-subtract (int (JR/unchecked-add (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getXP_0) (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getHalfWidth_0))) (int (JR/unchecked-add (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_getXP_0) (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_getHalfWidth_0))))))
                (vreset! l_dy (int (JR/unchecked-subtract (int (JR/unchecked-add (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getYP_0) (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getHalfHeight_0))) (int (JR/unchecked-add (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_getYP_0) (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_getHalfHeight_0))))))))
            (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_trackToDXY_2 @l_dx @l_dy))
            (do
            (if (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getParentLayer_0) :jm_isDestroyed_0)
                (do
                (JR/invoke this :jm_wander_0))
                (do
                (if (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :showMoreCaptionStates)
                    (do
                    (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :STOP) (JR/fget (JR/fget this :basicColorFactory) :YELLOW))))
                (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_allStop_0))))))))

    
(defn jm_updateCurrentPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/invoke this :jm_setLastPathGeographicMapCellPosition_1 (JR/invoke this :jm_getCurrentPathGeographicMapCellPosition_0))
        (JR/invoke this :jm_setCurrentPathGeographicMapCellPosition_1 (JR/fget this :nextUnvisitedPathGeographicMapCellPosition))
        (JR/fset this :nextUnvisitedPathGeographicMapCellPosition (JR/invoke (JR/fget this :currentGeographicMapCellHistoryP) :jm_getFirstUnvisited_0))
        (JR/fset this :afterNextUnvisitedPathGeographicMapCellPosition (JR/invoke (JR/fget this :currentGeographicMapCellHistoryP) :jm_getAfterIfNotLast_1 (JR/fget this :nextUnvisitedPathGeographicMapCellPosition)))
        (if (not (JR/eq (JR/invoke this :jm_getCurrentPathGeographicMapCellPosition_0) (JR/fget this :nextUnvisitedPathGeographicMapCellPosition)))
            (do
            (JR/invoke (JR/fget this :progressTimeDelayHelper) :jm_setStartTimeTNT_0)))))

    
(defn jm_setWaypointPath_1 [this p_waypointLayer]
  (let [ l_waypointLayer (volatile! p_waypointLayer) l_MAX (volatile! nil)]
        (if (not (== (JR/invoke (JR/fget this :waypointPathsListP) :jm_size_0) 0))
            (do
            (JR/invoke this :jm_setCurrentTargetLayerInterface_1 @l_waypointLayer)
            (vreset! l_MAX java.lang.Integer/MAX_VALUE)
            (JR/invoke this :jm_setCurrentTargetDistance_1 @l_MAX)
            (JR/invoke this :jm_setRandomGeographicMapCellHistory_1 (JR/fget this :waypointPathsListP)))
            (do
            (JR/invoke (JR/invoke (JR/invoke @l_waypointLayer :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_visit_1 (JR/fget this :associatedAdvancedRTSGameLayer))
            (JR/invoke (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getCaptionAnimationHelper_0) :jm_update_2 (JR/fget (JR/fget this :unitWaypointStrings) :ALREADY_THERE_SHORT) (JR/fget (JR/fget this :basicColorFactory) :YELLOW))
            (JR/invoke this :jm_removeWaypoint_2 @l_waypointLayer (JR/fget (JR/fget this :unitWaypointStrings) :ALREADY_THERE))))))
(JR/signature 'UnitWaypointBehavior2 :jm_setWaypointPath_1 "Lorg/allbinary/game/layer/AdvancedRTSGameLayer;" 'jm_setWaypointPath_1)

    
(defn jm_runWaypointPathTask_1 [this p_waypointLayer]
  (let [ l_waypointLayer (volatile! p_waypointLayer)]
        (JR/invoke this :jm_setWaypointPathsList_1 (UnitWaypointBehavior2/jstatic_runningWaypointPathList))
        (if (JR/invoke (JR/fget this :waypointPathRunnable) :jm_isRunning_0)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Should never be running here"))))
        (JR/invoke (JR/fget this :waypointPathRunnable) :jm_setRunning_1 true)
        (JR/invoke (JR/fget this :waypointPathRunnable) :jm_setUnitLayer_1 (JR/fget this :associatedAdvancedRTSGameLayer))
        (JR/invoke (JR/fget this :waypointPathRunnable) :jm_setTargetLayer_1 @l_waypointLayer)
        (JR/invoke (JR/fget this :pathFindingThreadPool) :jm_runTask_1 (JR/fget this :waypointPathRunnable))))
(JR/signature 'UnitWaypointBehavior2 :jm_runWaypointPathTask_1 "Lorg/allbinary/game/layer/AdvancedRTSGameLayer;" 'jm_runWaypointPathTask_1)

    
(defn jm_removeWaypoint_2 [this p_waypointLayer p_reason]
  (let [ l_waypointLayer (volatile! p_waypointLayer) l_reason (volatile! p_reason)]
        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_removeWaypoint_4 (JR/fget this :associatedAdvancedRTSGameLayer) this @l_waypointLayer @l_reason)
        (JR/invoke (JR/fget this :targetList) :jm_remove_1 @l_waypointLayer)
        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_removeWaypointList_3 (JR/fget this :associatedAdvancedRTSGameLayer) this (JR/fget this :targetList))
        (if (JR/eq (JR/fget this :currentTargetLayerInterfaceP) @l_waypointLayer)
            (do
            (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_removeWaypointClear_1 (JR/fget this :associatedAdvancedRTSGameLayer))
            (JR/invoke this :jm_clearTarget_0)))))
(JR/signature 'UnitWaypointBehavior2 :jm_removeWaypoint_2 "Lorg/allbinary/game/layer/RTSLayer;Ljava/lang/String;" 'jm_removeWaypoint_2)

    
(defn jm_clearTarget_0 [this]
  (let [ l_MAX (volatile! nil)]
        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_clearTarget_1 (JR/fget this :associatedAdvancedRTSGameLayer))
        (JR/invoke this :jm_setCurrentTargetLayerInterface_1 (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
        (JR/invoke this :jm_setTrackingWaypoint_1 false)
        (vreset! l_MAX java.lang.Integer/MAX_VALUE)
        (JR/invoke this :jm_setCurrentTargetDistance_1 @l_MAX)
        (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_getTrackingEvent_0))))

    
(defn jm_isWaypointListEmptyOrOnlyTargets_0 [this]
  (let [ l_list (volatile! nil) l_layerInterface (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_list (JR/fget this :targetList))
        (if (== (JR/invoke @l_list :jm_size_0) 0)
            (do
            (JR/jreturn true)))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_layerInterface (JR/invoke @l_list :jm_get_1 @l_index))
            (if (JR/invoke @l_layerInterface :jm_isWaypointListEmptyOrOnlyTargets_0)
                (do
                (JR/jreturn false)))))
        true)))

    
(defn jm_isCloseRange_2 [this p_layerInterface p_targetDistance]
  (let [ l_layerInterface (volatile! p_layerInterface) l_targetDistance (volatile! p_targetDistance)]
        (< @l_targetDistance (int (JR/unchecked-add (JR/fget this :closeRange) (JR/invoke @l_layerInterface :jm_getHalfHeight_0))))))
(JR/signature 'UnitWaypointBehavior2 :jm_isCloseRange_2 "Lorg/allbinary/game/layer/AdvancedRTSGameLayer;I" 'jm_isCloseRange_2)

    
(defn jm_isInSensorRange_2 [this p_layerInterface p_targetDistance]
  (let [ l_layerInterface (volatile! p_layerInterface) l_targetDistance (volatile! p_targetDistance)]
        (< @l_targetDistance (int (JR/unchecked-add (JR/fget this :sensorRange) (JR/invoke @l_layerInterface :jm_getHalfHeight_0))))))
(JR/signature 'UnitWaypointBehavior2 :jm_isInSensorRange_2 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;I" 'jm_isInSensorRange_2)

    
(defn jm_getCurrentTargetingStateString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (if (not (JR/eq (JR/fget this :currentTargetLayerInterfaceP) (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (UnitWaypointBehavior2/jstatic_TARGET_LAYER))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :currentTargetLayerInterfaceP) :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " with ")
            (JR/invoke @l_stringBuffer :jm_append_1 (UnitWaypointBehavior2/jstatic_TARGET_DISTANCE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getCurrentTargetDistance_0))))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_addWaypointFromUser_1 [this p_advancedRTSGameLayer]
  (let [ l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer)]
        (if (JR/invoke @l_advancedRTSGameLayer :jm_isDestroyed_0)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Trying to add a dead: ") (JR/s @l_advancedRTSGameLayer))))))
        (JR/invoke (JR/fget (JR/fget this :associatedAdvancedRTSGameLayer) :waypoint2LogHelperP) :jm_addWaypointFromUser_2 (JR/fget this :associatedAdvancedRTSGameLayer) @l_advancedRTSGameLayer)
        (JR/invoke (JR/fget this :targetList) :jm_clear_0)
        (JR/invoke (JR/fget this :targetList) :jm_add_1 @l_advancedRTSGameLayer)
        (JR/invoke this :jm_clearTarget_0)))
(JR/signature 'UnitWaypointBehavior2 :jm_addWaypointFromUser_1 "Lorg/allbinary/game/layer/AdvancedRTSGameLayer;" 'jm_addWaypointFromUser_1)

    
(defn jm_addBuildingChase_2 [this p_allbinaryLayer p_cellPosition]
  (let [ l_allbinaryLayer (volatile! p_allbinaryLayer) l_cellPosition (volatile! p_cellPosition)]
        (if (not (JR/invoke (JR/invoke (JR/fget this :buildingSteeringVisitor) :jm_getList_0) :jm_contains_1 @l_allbinaryLayer))
            (do
            (JR/invoke (JR/invoke (JR/fget this :buildingSteeringVisitor) :jm_getList_0) :jm_add_1 @l_allbinaryLayer)
            (JR/invoke (JR/invoke (JR/fget this :buildingSteeringVisitor) :jm_getPositionList_0) :jm_add_1 @l_cellPosition)))
        (if (not (JR/invoke (JR/invoke this :jm_getSteeringVisitorList_0) :jm_contains_1 (JR/fget this :buildingSteeringVisitor)))
            (do
            (JR/invoke (JR/invoke this :jm_getSteeringVisitorList_0) :jm_add_1 (JR/fget this :buildingSteeringVisitor))))))
(JR/signature 'UnitWaypointBehavior2 :jm_addBuildingChase_2 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_addBuildingChase_2)

    
(defn jm_buildingChase_2 [this p_allbinaryLayer p_cellPosition]
  (let [ l_allbinaryLayer (volatile! p_allbinaryLayer) l_cellPosition (volatile! p_cellPosition)]
        (JR/invoke (JR/fget this :associatedAdvancedRTSGameLayer) :jm_buildingChase_2 @l_allbinaryLayer @l_cellPosition)))
(JR/signature 'UnitWaypointBehavior2 :jm_buildingChase_2 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_buildingChase_2)


(ns UnitWaypointBehavior2_BuildingSteeringVisitor (:require-macros [JR]))

(JR/register 'UnitWaypointBehavior2_BuildingSteeringVisitor 'SteeringVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :positionList nil)
        (JR/fset this :positionList (BasicArrayListD/jnew_0))
  this)

(defn jinit_0 [this]
  (SteeringVisitor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'UnitWaypointBehavior2_BuildingSteeringVisitor)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_visit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType) l_logUtil (volatile! nil) l_allbinaryLayer (volatile! nil) l_cellPosition (volatile! nil) l_clear (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (try (do
                (if (> (JR/invoke (JR/invoke this :jm_getList_0) :jm_size_0) 0)
                    (do
                    (vreset! l_allbinaryLayer (JR/invoke (JR/invoke this :jm_getList_0) :jm_get_1 0))
                    (vreset! l_cellPosition (JR/invoke (JR/invoke this :jm_getPositionList_0) :jm_get_1 0))
                    (vreset! l_clear (JR/invoke (JR/enclosing this 'UnitWaypointBehavior2) :jm_buildingChase_2 @l_allbinaryLayer @l_cellPosition))
                    (if @l_clear
                        (do
                        (JR/invoke (JR/invoke this :jm_getList_0) :jm_clear_0)
                        (JR/invoke (JR/fget this :positionList) :jm_clear_0)
                        (JR/jreturn (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))
                    (JR/jreturn (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE))))
                (JR/jreturn (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "visit" @l_e)
                (JR/jreturn (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))) :else (throw jt))))))))
(JR/signature 'UnitWaypointBehavior2_BuildingSteeringVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1)

        
(defn jm_getPositionList_0 [this]
  (let []
            (JR/fget this :positionList)))



