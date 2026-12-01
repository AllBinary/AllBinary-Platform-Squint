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
;; package org.allbinary.game.layer.building

(ns BuildingLayer (:require-macros [JR]))

(JR/register 'BuildingLayer 'AdvancedRTSGameLayer '[RotationAnimationInterfaceCompositeInterface TrackingEventListenerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :buildingLevelCost 0)
  (JR/fdefault this :productivity 0)
  (JR/fdefault this :efficiency 0)
  (JR/fdefault this :efficiencyPerLevel 0)
  (JR/fdefault this :trackingEvent nil)
  (JR/fdefault this :damageFloaters nil)
  (JR/fdefault this :damageFloatersPaintableInterface nil)
  (JR/fdefault this :healthBar nil)
  (JR/fdefault this :pathsHashtable nil)
  (JR/fdefault this :local false)
  (JR/fdefault this :timeDelayHelper nil)
    (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 3000))
  this)

    
(defn jm_createSimulated_0 []
  (let [this nil l_nullAnimationInterfaceFactoryInterface (volatile! nil) l_nullIndexedAnimationInterfaceFactoryInterface (volatile! nil)]
        (vreset! l_nullAnimationInterfaceFactoryInterface (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0))
        (vreset! l_nullIndexedAnimationInterfaceFactoryInterface (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0))
        (BuildingLayer/jnew_17 (JR/sget 'RemoteInfo "REMOTE_INFO") (JR/scall 'SimulatedBuildingPropertiesFactory :jm_getInstance_0) (JR/scall 'AdvancedRTSProperties :jm_createPropertiesSimulated_0) (JR/fget (JR/scall 'GroupFactory :jm_getInstance_0) :NULL_GROUP_ARRAY) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/sget 'Health "NULL_HEALTH") (JR/scall 'NullRTSFormInputFactory :jm_getInstance_0) @l_nullAnimationInterfaceFactoryInterface @l_nullIndexedAnimationInterfaceFactoryInterface @l_nullAnimationInterfaceFactoryInterface @l_nullAnimationInterfaceFactoryInterface @l_nullIndexedAnimationInterfaceFactoryInterface (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0) (JR/sget 'RectangleFactory "SINGLETON") 0 0)))

    
(defn jinit_17 [this p_remoteInfo p_buildingPropertiesFactory p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y]
  (let [ l_remoteInfo (volatile! p_remoteInfo) l_buildingPropertiesFactory (volatile! p_buildingPropertiesFactory) l_advancedRTSProperties (volatile! p_advancedRTSProperties) l_groupInterface (volatile! p_groupInterface) l_rootName (volatile! p_rootName) l_name (volatile! p_name) l_healthInterface (volatile! p_healthInterface) l_rtsFormInput (volatile! p_rtsFormInput) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface) l_emptyAnimationInterfaceFactoryInterface (volatile! p_emptyAnimationInterfaceFactoryInterface) l_baseAnimationInterfaceFactoryInterface (volatile! p_baseAnimationInterfaceFactoryInterface) l_buildAnimationInterfaceFactoryInterface (volatile! p_buildAnimationInterfaceFactoryInterface) l_verticleBuildAnimationInterfaceFactoryInterface (volatile! p_verticleBuildAnimationInterfaceFactoryInterface) l_proceduralAnimationInterfaceFactoryInterface (volatile! p_proceduralAnimationInterfaceFactoryInterface) l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y)]
        (AdvancedRTSGameLayer/jinit_18 this @l_remoteInfo (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER") @l_advancedRTSProperties @l_groupInterface @l_rootName @l_name @l_healthInterface @l_rtsFormInput @l_animationInterfaceFactoryInterface @l_emptyAnimationInterfaceFactoryInterface @l_baseAnimationInterfaceFactoryInterface @l_buildAnimationInterfaceFactoryInterface @l_verticleBuildAnimationInterfaceFactoryInterface @l_proceduralAnimationInterfaceFactoryInterface @l_rectangle @l_x @l_y (TileLayerPositionIntoViewPosition/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setCollidableInferface_1 (CollidableRTSBehavior/jnew_1 true))
        (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_setWaypoint_1 (Waypoint/jnew_2 this (JR/scall 'SelectSound :jm_getInstance_0)))
        (JR/fset this :damageFloaters (JR/invoke @l_buildingPropertiesFactory :jm_getDamageFloaters_1 this))
        (JR/fset this :damageFloatersPaintableInterface (JR/fget @l_buildingPropertiesFactory :damageFloatersPaintableInterface))
        (JR/fset this :healthBar (JR/invoke @l_buildingPropertiesFactory :jm_getHealthBar_1 this))
        (JR/fset this :pathsHashtable (JR/invoke @l_buildingPropertiesFactory :jm_getHashtable_0))
        (JR/invoke this :jm_setMaxLevel_1 30)
        (JR/invoke this :jm_setProductivity_1 1)
        (JR/invoke this :jm_setEfficiency_1 (JR/invoke this :jm_calculateEfficiency_0))
        (JR/fset this :efficiencyPerLevel (JR/invoke @l_buildingPropertiesFactory :jm_getEfficiencyPerLevel_1 this))
        (JR/fset this :efficiency (JR/fget this :efficiencyPerLevel))
        (JR/invoke this :jm_generateMoveOutOfBuildAreaPaths_0)
        (JR/fset this :trackingEvent (JR/invoke @l_buildingPropertiesFactory :jm_getTrackingEvent_1 this)))
  this)

(defn jnew_17 [p_remoteInfo p_buildingPropertiesFactory p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y ]
  (let [o (JR/alloc 'BuildingLayer)] (jinit_17 o p_remoteInfo p_buildingPropertiesFactory p_advancedRTSProperties p_groupInterface p_rootName p_name p_healthInterface p_rtsFormInput p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y) o))

    
(defn jm_initVisibility_1 [this p_rtsPlayerLayerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_advancedRTSPlayerLayerInterface (volatile! nil)]
        (vreset! l_advancedRTSPlayerLayerInterface @l_rtsPlayerLayerInterface)
        (if (JR/invoke @l_advancedRTSPlayerLayerInterface :jm_isLocalPlayer_0)
            (do
            (JR/fset this :local true)
            (JR/invoke this :jm_addVisibility_0))
            (do
            (JR/fset this :local false)))
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_initVisibility_1 @l_rtsPlayerLayerInterface)))
(JR/signature 'BuildingLayer :jm_initVisibility_1 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;" 'jm_initVisibility_1)

    
(defn jm_construct_1 [this p_rtsPlayerLayerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_construct_1 @l_rtsPlayerLayerInterface)
        (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 this)))
(JR/signature 'BuildingLayer :jm_construct_1 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;" 'jm_construct_1)

    
(defn jm_onMovement_1 [this p_trackingEvent]
  (let [ l_trackingEvent (volatile! p_trackingEvent) l_layerInterface (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_layerInterface (JR/invoke @l_trackingEvent :jm_getLayerInterface_0))
            (if (not (JR/eq (JR/aget* (JR/invoke @l_layerInterface :jm_getGroupInterface_0) 0) (JR/aget* (JR/invoke this :jm_getGroupInterface_0) 0)))
                (do
                (JR/invoke @l_layerInterface :jm_onMovementFound_1 (JR/fget this :trackingEvent)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onMovement" @l_e)) :else (throw jt)))))))
(JR/signature 'BuildingLayer :jm_onMovement_1 "Lorg/allbinary/game/tracking/TrackingEvent;" 'jm_onMovement_1)

    
(defn jm_processBuiltTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_currentFrame (volatile! nil) l_size (volatile! nil)]
        (if (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_isDamaged_0)
            (do
            (JR/invoke this :jm_setAnimationInterface_1 (JR/fget this :destroyAnimationInterface))))
        (if (not (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_isAlive_0))
            (do
            (if (JR/invoke this :jm_isReadyForExplosion_0)
                (do
                (vreset! l_currentFrame (JR/invoke (JR/fget this :destroyAnimationInterface) :jm_getFrame_0))
                (vreset! l_size (int (JR/unchecked-subtract (JR/invoke (JR/fget this :destroyAnimationInterface) :jm_getSize_0) 1)))
                (if (and (== @l_currentFrame @l_size) (not (JR/invoke (JR/fget this :timeDelayHelper) :jm_isTimeTNT_0)))
                    (do
                    (if (not (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_isAlive_0))
                        (do
                        (JR/invoke this :jm_setDestroyed_1 true))))
                    (do
                    (JR/invoke (JR/fget this :destroyAnimationInterface) :jm_nextFrame_0))))
                (do
                (JR/invoke this :jm_setAnimationInterface_1 (JR/fget this :destroyAnimationInterface))
                (JR/invoke (JR/scall 'SecondaryPlayerQueueFactory :jm_getInstance_0) :jm_add_1 (JR/scall 'ExplosionBasicSound :jm_getInstance_0))
                (JR/invoke (JR/fget this :shakeListener) :jm_onSmallShakeEvent_0)
                (JR/invoke (JR/fget this :vibration) :jm_vibrate_3 (JR/fget this :duration) 0 0)
                (JR/invoke (JR/fget this :timeDelayHelper) :jm_setStartTimeTNT_0)
                (JR/invoke this :jm_setReadyForExplosion_1 true))))
            (do
            (JR/invoke-super 'AdvancedRTSGameLayer this :jm_processBuiltTick_1 @l_allBinaryLayerManager)))
        (JR/invoke (JR/fget this :indexedButShouldBeRotationAnimationInterface) :jm_nextFrame_0)))
(JR/signature 'BuildingLayer :jm_processBuiltTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processBuiltTick_1)

    
(defn jm_calculateEfficiency_0 [this]
  (let []
        (JR/fget this :efficiencyPerLevel)))

    
(defn jm_getCost_0 [this]
  (let [ l_total (volatile! nil)]
        (vreset! l_total (JR/invoke (JR/scall 'RTSLayerUtil :jm_getInstance_0) :jm_getCostExponential_1 (JR/imul (JR/invoke this :jm_getLevel_0) (JR/invoke this :jm_getBuildingLevelCost_0))))
        (JR/i32 @l_total)))

    
(defn jm_getDowngradeCost_0 [this]
  (let [ l_downgradeCost (volatile! nil)]
        (vreset! l_downgradeCost (JR/invoke (JR/scall 'RTSLayerUtil :jm_getInstance_0) :jm_getCostExponential_1 (JR/imul (int (JR/unchecked-subtract (JR/invoke this :jm_getLevel_0) 1)) (JR/invoke this :jm_getBuildingLevelCost_0))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Cost: ") (JR/s @l_downgradeCost)) this "getDowngradeCost")
        (JR/idiv (JR/imul (JR/i32 @l_downgradeCost) 9) 10)))

    
(defn jm_getUpgradeCost_0 [this]
  (let [ l_upgradeCost (volatile! nil)]
        (vreset! l_upgradeCost (JR/invoke (JR/scall 'RTSLayerUtil :jm_getInstance_0) :jm_getCostExponential_1 (JR/imul (int (JR/unchecked-add (JR/invoke this :jm_getLevel_0) 1)) (JR/invoke this :jm_getBuildingLevelCost_0))))
        (JR/i32 @l_upgradeCost)))

    
(defn jm_downgrade_0 [this]
  (let []
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_downgrade_0)
        (JR/invoke this :jm_setProductivity_1 (int (JR/unchecked-subtract (JR/invoke this :jm_getProductivity_0) 1)))
        (JR/invoke this :jm_setEfficiency_1 (int (JR/unchecked-subtract (JR/invoke this :jm_getEfficiency_0) (JR/invoke this :jm_calculateEfficiency_0))))
        (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_setMaxHealth_1 (int (JR/unchecked-subtract (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_getMaxHealth_0) (JR/imul (int (JR/unchecked-add (JR/invoke this :jm_getLevel_0) 1)) 100))))))

    
(defn jm_upgrade_0 [this]
  (let []
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_upgrade_0)
        (JR/invoke this :jm_setProductivity_1 (int (JR/unchecked-add (JR/invoke this :jm_getProductivity_0) 1)))
        (JR/invoke this :jm_setEfficiency_1 (int (JR/unchecked-add (JR/invoke this :jm_getEfficiency_0) (JR/invoke this :jm_calculateEfficiency_0))))
        (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_setMaxHealth_1 (int (JR/unchecked-add (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_getMaxHealth_0) (JR/imul (JR/invoke this :jm_getLevel_0) 100))))))

    
(defn jm_getBuildingLevelCost_0 [this]
  (let []
        (JR/fget this :buildingLevelCost)))

    
(defn jm_setBuildingLevelCost_1 [this p_buildingLevelCost]
  (let [ l_buildingLevelCost (volatile! p_buildingLevelCost)]
        (JR/fset this :buildingLevelCost @l_buildingLevelCost)))
(JR/signature 'BuildingLayer :jm_setBuildingLevelCost_1 "I" 'jm_setBuildingLevelCost_1)

    
(defn jm_getProductivity_0 [this]
  (let []
        (JR/fget this :productivity)))

    
(defn jm_setProductivity_1 [this p_productivity]
  (let [ l_productivity (volatile! p_productivity)]
        (JR/fset this :productivity @l_productivity)))
(JR/signature 'BuildingLayer :jm_setProductivity_1 "I" 'jm_setProductivity_1)

    
(defn jm_getEfficiency_0 [this]
  (let []
        (JR/fget this :efficiency)))

    
(defn jm_setEfficiency_1 [this p_efficiency]
  (let [ l_efficiency (volatile! p_efficiency)]
        (JR/fset this :efficiency @l_efficiency)))
(JR/signature 'BuildingLayer :jm_setEfficiency_1 "I" 'jm_setEfficiency_1)

    
(defn jm_generateMoveOutOfBuildAreaPaths_0 [this]
  (let [ l_occupyList (volatile! nil) l_surroundList (volatile! nil) l_NO_DIRECTION (volatile! nil) l_geographicMapDirectionUtil (volatile! nil) l_pathsList (volatile! nil) l_occupyGeographicMapCellPosition (volatile! nil) l_surroundGeographicMapCellPosition (volatile! nil) l_list (volatile! nil) l_index (volatile! nil) l_index2 (volatile! nil)]
        (vreset! l_occupyList (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_getOccupyingGeographicMapCellPositionList_0))
        (vreset! l_surroundList (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_getSurroundingGeographicMapCellPositionList_0))
        (vreset! l_NO_DIRECTION (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :NO_DIRECTION))
        (vreset! l_geographicMapDirectionUtil (JR/scall 'GeographicMapDirectionUtil :jm_getInstance_0))
        (vreset! l_pathsList nil)
        (vreset! l_occupyGeographicMapCellPosition nil)
        (vreset! l_surroundGeographicMapCellPosition nil)
        (vreset! l_list nil)
        (do (vreset! l_index2 (int (JR/unchecked-subtract (JR/invoke @l_occupyList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index2 0) (do (JR/vinc l_index2 -1 :int false))
            (vreset! l_pathsList (BasicArrayListD/jnew_0))
            (vreset! l_occupyGeographicMapCellPosition (JR/invoke @l_occupyList :jm_get_1 @l_index2))
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_surroundList :jm_size_0) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_surroundGeographicMapCellPosition (JR/invoke @l_surroundList :jm_get_1 @l_index))
                (if (not (JR/eq (JR/invoke @l_geographicMapDirectionUtil :jm_getEightDirectionFromCellPositionToAdjacentCellPosition_2 @l_surroundGeographicMapCellPosition @l_occupyGeographicMapCellPosition) @l_NO_DIRECTION))
                    (do
                    (vreset! l_list (BasicArrayListS/jnew_1 1))
                    (JR/invoke @l_list :jm_add_1 @l_surroundGeographicMapCellPosition)
                    (JR/invoke @l_pathsList :jm_add_1 @l_list)))))
            (JR/invoke (JR/fget this :pathsHashtable) :jm_put_2 @l_occupyGeographicMapCellPosition @l_pathsList)))))

    
(defn jm_getMoveOutOfBuildAreaPath_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_pathsList (volatile! nil)]
        (vreset! l_pathsList (JR/invoke (JR/fget this :pathsHashtable) :jm_get_1 @l_geographicMapCellPosition))
        @l_pathsList))
(JR/signature 'BuildingLayer :jm_getMoveOutOfBuildAreaPath_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getMoveOutOfBuildAreaPath_1)

    
(defn jm_getEndGeographicMapCellPositionList_0 [this]
  (let []
        (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_getSurroundingGeographicMapCellPositionList_0)))

    
(defn jm_shouldHandleStartSameAsEnd_0 [this]
  (let []
        false))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (if (JR/invoke this :jm_isVisible_0)
            (do
            (JR/invoke-super 'AdvancedRTSGameLayer this :jm_paint_1 @l_graphics)
            (JR/invoke (JR/fget this :damageFloatersPaintableInterface) :jm_paint_1 @l_graphics)
            (JR/invoke (JR/fget this :healthBar) :jm_paint_1 @l_graphics)))))
(JR/signature 'BuildingLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_damage_2 [this p_damage p_damageType]
  (let [ l_damage (volatile! p_damage) l_damageType (volatile! p_damageType)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_damage_2 @l_damage @l_damageType)
        (JR/invoke (JR/fget this :damageFloaters) :jm_add_1 @l_damage)
        (if (> @l_damage 0)
            (do
            (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_damage_1 @l_damage)))))
(JR/signature 'BuildingLayer :jm_damage_2 "II" 'jm_damage_2)

    
(defn jm_getDamage_1 [this p_damageType]
  (let [ l_damageType (volatile! p_damageType)]
        0))
(JR/signature 'BuildingLayer :jm_getDamage_1 "I" 'jm_getDamage_1)

    
(defn jm_addVisibility_0 [this]
  (let [ l_geographicMapCellPositionArea (volatile! nil) l_occupyList (volatile! nil) l_surroundList (volatile! nil)]
        (vreset! l_geographicMapCellPositionArea (JR/fget this :geographicMapCellPositionAreaBase))
        (vreset! l_occupyList (JR/invoke @l_geographicMapCellPositionArea :jm_getOccupyingGeographicMapCellPositionList_0))
        (JR/invoke (JR/scall 'VisibleCellPositionsSingleton :jm_getInstance_0) :jm_addStationaryCellPositions_1 @l_occupyList)
        (vreset! l_surroundList (JR/invoke @l_geographicMapCellPositionArea :jm_getSurroundingGeographicMapCellPositionList_0))
        (JR/invoke (JR/scall 'VisibleCellPositionsSingleton :jm_getInstance_0) :jm_addStationaryCellPositions_1 @l_surroundList)))

    
(defn jm_removeVisibility_0 [this]
  (let [ l_occupyList (volatile! nil) l_surroundList (volatile! nil)]
        (vreset! l_occupyList (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_getOccupyingGeographicMapCellPositionList_0))
        (JR/invoke (JR/scall 'VisibleCellPositionsSingleton :jm_getInstance_0) :jm_removeStationaryCellPositions_1 @l_occupyList)
        (vreset! l_surroundList (JR/invoke (JR/fget this :geographicMapCellPositionAreaBase) :jm_getSurroundingGeographicMapCellPositionList_0))
        (JR/invoke (JR/scall 'VisibleCellPositionsSingleton :jm_getInstance_0) :jm_removeStationaryCellPositions_1 @l_surroundList)))

    
(defn jm_setDestroyed_1 [this p_destroyed]
  (let [ l_destroyed (volatile! p_destroyed) l_damage (volatile! nil)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_setDestroyed_1 @l_destroyed)
        (if (JR/invoke this :jm_isDestroyed_0)
            (do
            (JR/invoke (JR/scall 'DropCellPositionHistory :jm_getInstance_0) :jm_removeAll_1 this)
            (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_removeListener_1 this)
            (if (JR/fget this :local)
                (do
                (JR/invoke this :jm_removeVisibility_0)))
            (if (not (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_isAlive_0))
                (do
                (vreset! l_damage (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_getMaxHealth_0))
                (if (> @l_damage 10)
                    (do
                    (JR/invoke (JR/scall 'SecondaryPlayerQueueFactory :jm_getInstance_0) :jm_add_1 (JR/scall 'ExplosionBasicSound :jm_getInstance_0))
                    (if (< @l_damage 100)
                        (do
                        (JR/invoke (JR/fget this :shakeListener) :jm_onSmallShakeEvent_0)
                        (JR/invoke (JR/fget this :vibration) :jm_vibrate_3 (JR/fget this :duration) 0 0))
                        (if (< @l_damage 1000)
                        (do
                        (JR/invoke (JR/fget this :shakeListener) :jm_onMediumShakeEvent_0)
                        (JR/invoke (JR/fget this :vibration) :jm_vibrate_3 (* (JR/fget this :duration) 2) 0 0))
                        (if (< @l_damage 3000)
                        (do
                        (JR/invoke (JR/fget this :shakeListener) :jm_onLargeShakeEvent_0)
                        (JR/invoke (JR/fget this :vibration) :jm_vibrate_3 (* (JR/fget this :duration) 4) 0 0)))))))))))))
(JR/signature 'BuildingLayer :jm_setDestroyed_1 "Z" 'jm_setDestroyed_1)

    
(defn jm_createHudPaintable_0 [this]
  (let [ l_buildingInfoHudPaintable (volatile! nil)]
        (vreset! l_buildingInfoHudPaintable (JR/scall 'BuildingInfoHudPaintable :jm_getInstance_0))
        (JR/invoke @l_buildingInfoHudPaintable :jm_setBasicColorP_1 (JR/invoke (JR/fget this :allBinaryGameLayerManagerP) :jm_getForegroundBasicColor_0))
        (JR/invoke @l_buildingInfoHudPaintable :jm_setRtsLayer_1 this)
        @l_buildingInfoHudPaintable))

    
(defn jm_getHudPaintable_0 [this]
  (let [ l_buildingInfoHudPaintable (volatile! nil)]
        (vreset! l_buildingInfoHudPaintable (JR/scall 'BuildingInfoHudPaintable :jm_getInstance_0))
        @l_buildingInfoHudPaintable))

    
(defn jm_getType_0 [this]
  (let []
        (BuildingLayer/jm_getStaticType_0)))

    
(defn jm_getStaticType_0 []
  (let [this nil]
        2))

    
(defn jm_getRotationAnimationInterface_0 [this]
  (let []
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_getRotationAnimationInterface_0)))

    
(defn jm_setFrame_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_setFrame_1 @l_index)))
(JR/signature 'BuildingLayer :jm_setFrame_1 "I" 'jm_setFrame_1)



