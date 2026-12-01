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

(ns UnitLayer (:require-macros [JR]))

(JR/register 'UnitLayer 'AdvancedRTSGameLayer '[BuildingEventListenerInterface TrackingEventListenerInterface])

(def jsv_partialPositionList (atom nil))
(def jsv_SENSOR_RANGE_MULTIPLIER (atom 0))
(def jsv_MOVE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_partialPositionList [] (JR/ensure-init jclinit-state jclinit) @jsv_partialPositionList)
(defn jstatic_set_partialPositionList [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_partialPositionList v))
(defn jstatic_SENSOR_RANGE_MULTIPLIER [] (JR/ensure-init jclinit-state jclinit) @jsv_SENSOR_RANGE_MULTIPLIER)
(defn jstatic_set_SENSOR_RANGE_MULTIPLIER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SENSOR_RANGE_MULTIPLIER v))
(defn jstatic_MOVE [] (JR/ensure-init jclinit-state jclinit) @jsv_MOVE)
(defn jstatic_set_MOVE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOVE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_partialPositionList (BasicArrayListS/jnew_1 4))
    (reset! jsv_SENSOR_RANGE_MULTIPLIER 6)
    (reset! jsv_MOVE "Moving")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :basicColorFactory nil)
  (JR/fdefault this :groupCommonFactory nil)
  (JR/fdefault this :layerPartialCellPositionsUtil nil)
  (JR/fdefault this :layerDistanceUtil nil)
  (JR/fdefault this :angleFactory nil)
  (JR/fdefault this :cellPositionFactory nil)
  (JR/fdefault this :maxResourceLoad 0)
  (JR/fdefault this :vehicleProperties nil)
  (JR/fdefault this :accelerationBasicDecimal nil)
  (JR/fdefault this :decelerationBasicDecimal nil)
  (JR/fdefault this :trackingEvent nil)
  (JR/fdefault this :damageFloaters nil)
  (JR/fdefault this :damageFloatersPaintableInterface nil)
  (JR/fdefault this :healthBar nil)
  (JR/fdefault this :moveSoundInterface nil)
  (JR/fdefault this :initResourceAnimation nil)
  (JR/fdefault this :resourceAnimation nil)
  (JR/fdefault this :initPathAnimation nil)
  (JR/fdefault this :pathAnimation nil)
  (JR/fdefault this :captionAnimationHelper nil)
  (JR/fdefault this :decalAnimation nil)
  (JR/fdefault this :waypointLayerInterfaceFactoryInterface nil)
  (JR/fdefault this :resourceLoad 0)
  (JR/fdefault this :weaponRange 0)
  (JR/fdefault this :rtsLogHelper nil)
  (JR/fdefault this :rotationAnimationInterfaceP nil)
  (JR/fdefault this :movementAngle nil)
  (JR/fdefault this :steeringInsideGeographicMapCellPosition nil)
  (JR/fdefault this :sensorGeographicMapCellPositionList nil)
  (JR/fdefault this :CAPITAL_EVENT nil)
    (JR/fset this :basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
    (JR/fset this :groupCommonFactory (JR/scall 'GroupCommonFactory :jm_getInstance_0))
    (JR/fset this :layerPartialCellPositionsUtil (JR/scall 'LayerPartialCellPositionsUtil :jm_getInstance_0))
    (JR/fset this :layerDistanceUtil (JR/scall 'LayerDistanceUtil :jm_getInstance_0))
    (JR/fset this :angleFactory (JR/scall 'AngleFactory :jm_getInstance_0))
    (JR/fset this :cellPositionFactory (JR/scall 'CellPositionFactory :jm_getInstance_0))
    (JR/fset this :accelerationBasicDecimal (BasicDecimal/jnew_1 1600))
    (JR/fset this :decelerationBasicDecimal (BasicDecimal/jnew_1 (int (JR/unchecked-negate (JR/c2i 1000)))))
    (JR/fset this :resourceAnimation (JR/invoke (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
    (JR/fset this :pathAnimation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
    (JR/fset this :captionAnimationHelper (CaptionAnimationHelper/jnew_5 (JR/invoke (JR/invoke (JR/scall 'FeaturedAnimationInterfaceFactoryInterfaceFactory :jm_getInstance_0) :jm_get_1 (JR/fget (JR/scall 'LayerCaptionResources :jm_getInstance_0) :RESOURCE)) :jm_getInstance_1 0) (int (JR/unchecked-negate (JR/c2i 23))) (int (JR/unchecked-negate (JR/c2i 25))) 6 0))
    (JR/fset this :resourceLoad 0)
    (JR/fset this :rtsLogHelper (JR/scall 'RTSLayerLogHelper :jm_getInstance_0))
    (JR/fset this :movementAngle (JR/fget (JR/fget this :angleFactory) :NOT_ANGLE))
    (JR/fset this :steeringInsideGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :sensorGeographicMapCellPositionList (BasicArrayListD/jnew_0))
    (JR/fset this :CAPITAL_EVENT (CapitalEvent/jnew_1 this))
  this)

    
(defn jinit_25 [this p_remoteInfo p_parentLayer p_advancedRTSProperties p_groupInterface p_rootName p_name p_vehicleProperties p_healthInterface p_maxResourceLoad p_moveSoundInterface p_waypointLayerInterfaceFactoryInterface p_animationInterfaceFactoryInterface p_emptyAnimationInterfaceFactoryInterface p_baseAnimationInterfaceFactoryInterface p_buildAnimationInterfaceFactoryInterface p_verticleBuildAnimationInterfaceFactoryInterface p_decalAnimationInterfaceFactoryInterface p_resourceAnimationInterfaceFactoryInterface & [p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_direction p_x p_y p_z p_viewPosition]]
  (let [ l_remoteInfo (volatile! p_remoteInfo) l_parentLayer (volatile! p_parentLayer) l_advancedRTSProperties (volatile! p_advancedRTSProperties) l_groupInterface (volatile! p_groupInterface) l_rootName (volatile! p_rootName) l_name (volatile! p_name) l_vehicleProperties (volatile! p_vehicleProperties) l_healthInterface (volatile! p_healthInterface) l_maxResourceLoad (volatile! p_maxResourceLoad) l_moveSoundInterface (volatile! p_moveSoundInterface) l_waypointLayerInterfaceFactoryInterface (volatile! p_waypointLayerInterfaceFactoryInterface) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface) l_emptyAnimationInterfaceFactoryInterface (volatile! p_emptyAnimationInterfaceFactoryInterface) l_baseAnimationInterfaceFactoryInterface (volatile! p_baseAnimationInterfaceFactoryInterface) l_buildAnimationInterfaceFactoryInterface (volatile! p_buildAnimationInterfaceFactoryInterface) l_verticleBuildAnimationInterfaceFactoryInterface (volatile! p_verticleBuildAnimationInterfaceFactoryInterface) l_decalAnimationInterfaceFactoryInterface (volatile! p_decalAnimationInterfaceFactoryInterface) l_resourceAnimationInterfaceFactoryInterface (volatile! p_resourceAnimationInterfaceFactoryInterface) l_proceduralAnimationInterfaceFactoryInterface (volatile! p_proceduralAnimationInterfaceFactoryInterface) l_rectangle (volatile! p_rectangle) l_direction (volatile! p_direction) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_viewPosition (volatile! p_viewPosition)]
        (AdvancedRTSGameLayer/jinit_18 this @l_remoteInfo @l_parentLayer @l_advancedRTSProperties @l_groupInterface @l_rootName @l_name @l_healthInterface (WaypointRTSFormInput/jnew_2 @l_groupInterface true) @l_animationInterfaceFactoryInterface @l_emptyAnimationInterfaceFactoryInterface @l_baseAnimationInterfaceFactoryInterface @l_buildAnimationInterfaceFactoryInterface @l_verticleBuildAnimationInterfaceFactoryInterface @l_proceduralAnimationInterfaceFactoryInterface @l_rectangle @l_x @l_y @l_viewPosition) (jinitfields this)
        (JR/invoke this :jm_setCollidableInferface_1 (CollidableUnitBehavior/jnew_1 true))
        (JR/fset this :waypointLayerInterfaceFactoryInterface @l_waypointLayerInterfaceFactoryInterface)
        (JR/fset this :maxResourceLoad (JR/invoke @l_maxResourceLoad :jm_shortValue_0))
        (JR/fset this :moveSoundInterface @l_moveSoundInterface)
        (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'GameFeatureFactory :jm_getInstance_0) :DAMAGE_FLOATERS))
            (do
            (JR/fset this :damageFloaters (PtsDamageFloaters/jnew_1 this))
            (JR/fset this :damageFloatersPaintableInterface (JR/fget this :damageFloaters)))
            (do
            (JR/fset this :damageFloatersPaintableInterface (JR/scall 'NullPaintable :jm_getInstance_0))
            (JR/fset this :damageFloaters (DamageFloaters/jnew_0))))
        (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'GameFeatureFactory :jm_getInstance_0) :HEALTH_BARS))
            (do
            (JR/fset this :healthBar (HealthBar/jnew_4 this (JR/invoke this :jm_getHealthInterface_0) (HealthBarTwodAnimation/jnew_2 this (JR/fget (JR/scall 'BasicHudFactory :jm_getInstance_0) :BOTTOMLEFT)) (int (JR/unchecked-negate (JR/c2i 1))))))
            (do
            (JR/fset this :healthBar (JR/scall 'NullPaintable :jm_getInstance_0))))
        (JR/fset this :decalAnimation (JR/invoke @l_decalAnimationInterfaceFactoryInterface :jm_getInstance_1 0))
        (JR/fset this :initResourceAnimation (JR/invoke @l_resourceAnimationInterfaceFactoryInterface :jm_getInstance_1 0))
        (JR/invoke (JR/fget this :initResourceAnimation) :jm_setFrameByDirection_1 @l_direction)
        (JR/invoke (JR/fget this :decalAnimation) :jm_setFrameByDirection_1 @l_direction)
        (JR/fset this :rotationAnimationInterfaceP (JR/fget this :indexedButShouldBeRotationAnimationInterface))
        (JR/invoke (JR/fget this :rotationAnimationInterfaceP) :jm_setFrameByDirection_1 @l_direction)
        (JR/invoke this :jm_setMaxLevel_1 12)
        (JR/fset this :vehicleProperties @l_vehicleProperties)
        (JR/fset this :trackingEvent (TrackingEvent/jnew_1 this))
        (JR/fset this :initPathAnimation (PathAnimation/jnew_2 this (JR/scall 'LinePathRelativeAnimation :jm_getInstance_0))))
  this)

(defn jnew_25 [& jargs]
  (let [o (JR/alloc 'UnitLayer)] (apply jinit_25 o jargs) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (JR/invoke (JR/fget this :initPathAnimation) :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)))
(JR/signature 'UnitLayer :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_updateWaypointBehavior_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_hashtable (volatile! nil) l_features (volatile! nil) l_waypoint (volatile! nil)]
        (vreset! l_hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
        (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/fget this :groupCommonFactory) :ID) (JR/invoke this :jm_getGroupInterface_0))
        (JR/invoke @l_hashtable :jm_put_2 (JR/sget 'Layer "ID") this)
        (JR/invoke @l_hashtable :jm_put_2 (JR/sget 'AllBinaryGameLayerManager "ID") (JR/fget this :allBinaryGameLayerManagerP))
        (JR/invoke this :jm_setWaypointBehavior_1 (UnitWaypointBehavior2/jnew_2 this (JR/invoke (JR/fget this :waypointLayerInterfaceFactoryInterface) :jm_getNextInstance_4 @l_hashtable (JR/fget this :x) (JR/fget this :y) (JR/fget this :z))))
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_waypoint (if (JR/scall 'J2MEUtil :jm_isHTML_0) (MultipassNoCacheWaypoint/jnew_2 this (JR/scall 'AttackSound :jm_getInstance_0)) (NoCacheWaypoint/jnew_2 this (JR/scall 'AttackSound :jm_getInstance_0))))
        (JR/invoke (JR/invoke this :jm_getWaypointBehavior_0) :jm_setWaypoint_1 @l_waypoint)
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_updateWaypointBehavior_1 @l_geographicMapInterface)
        (JR/invoke this :jm_initRangeHack_0)))
(JR/signature 'UnitLayer :jm_updateWaypointBehavior_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_updateWaypointBehavior_1)

    
(defn jm_construct_1 [this p_rtsPlayerLayerInterface]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_construct_1 @l_rtsPlayerLayerInterface)
        (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 this)
        (JR/invoke (JR/scall 'WaypointEventHandlerFactory :jm_getInstance_1 (JR/aget* (JR/invoke this :jm_getGroupInterface_0) 0)) :jm_addListenerInterface_1 (JR/invoke this :jm_getUnitWaypointBehavior_0))
        (JR/invoke (JR/scall 'BuildingEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 this)
        (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_setCurrentPathGeographicMapCellPosition_1 (JR/invoke this :jm_getCurrentGeographicMapCellPosition_0))
        (JR/invoke this :jm_updateSensorGeographicMapCellPositionList_0)
        (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_setLastPathGeographicMapCellPosition_1 (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_getCurrentPathGeographicMapCellPosition_0))))
(JR/signature 'UnitLayer :jm_construct_1 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;" 'jm_construct_1)

    
(defn jm_updateSensorGeographicMapCellPositionList_0 [this]
  (let [ l_currentGeographicMapCellPosition (volatile! nil) l_sensorRange (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_tiledLayer (volatile! nil) l_totalCells (volatile! nil) l_geographicMapCellPositionFactory (volatile! nil) l_column (volatile! nil) l_row (volatile! nil) l_lastColumn (volatile! nil) l_lastRow (volatile! nil) l_firstColumn (volatile! nil) l_firstRow (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/scall 'VisibleCellPositionsSingleton :jm_getInstance_0) :jm_shouldProcess_0)
            (do
            (vreset! l_currentGeographicMapCellPosition (JR/invoke this :jm_getCurrentGeographicMapCellPosition_0))
            (JR/invoke (JR/fget this :sensorGeographicMapCellPositionList) :jm_clear_0)
            (JR/invoke (JR/fget this :sensorGeographicMapCellPositionList) :jm_add_1 @l_currentGeographicMapCellPosition)
            (vreset! l_sensorRange (JR/imul (JR/fget this :weaponRange) (UnitLayer/jstatic_SENSOR_RANGE_MULTIPLIER)))
            (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
            (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
            (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
            (vreset! l_totalCells (JR/idiv (JR/idiv @l_sensorRange (JR/invoke @l_tiledLayer :jm_getCellHeight_0)) 2))
            (vreset! l_geographicMapCellPositionFactory (JR/invoke @l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
            (vreset! l_column (JR/invoke @l_currentGeographicMapCellPosition :jm_getColumn_0))
            (vreset! l_row (JR/invoke @l_currentGeographicMapCellPosition :jm_getRow_0))
            (vreset! l_lastColumn (int (JR/unchecked-add @l_column @l_totalCells)))
            (vreset! l_lastRow (int (JR/unchecked-add @l_row @l_totalCells)))
            (if (> @l_lastColumn (JR/invoke @l_tiledLayer :jm_getColumns_0))
                (do
                (vreset! l_lastColumn (JR/invoke @l_tiledLayer :jm_getColumns_0))))
            (if (> @l_lastRow (JR/invoke @l_tiledLayer :jm_getRows_0))
                (do
                (vreset! l_lastRow (JR/invoke @l_tiledLayer :jm_getRows_0))))
            (vreset! l_firstColumn (int (JR/unchecked-subtract @l_column @l_totalCells)))
            (vreset! l_firstRow (int (JR/unchecked-subtract @l_row @l_totalCells)))
            (if (< @l_firstColumn 0)
                (do
                (vreset! l_firstColumn 0)))
            (if (< @l_firstRow 0)
                (do
                (vreset! l_firstRow 0)))
            (do (vreset! l_index (int (JR/unchecked-subtract @l_lastColumn 1)))
                (JR/jfor false false (>= @l_index @l_firstColumn) (do (JR/vinc l_index -1 :int false))
                (do (vreset! l_index2 (int (JR/unchecked-subtract @l_lastRow 1)))
                    (JR/jfor false false (>= @l_index2 @l_firstRow) (do (JR/vinc l_index2 -1 :int false))
                    (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_index @l_index2))
                    (if (not (JR/invoke (JR/fget this :sensorGeographicMapCellPositionList) :jm_contains_1 @l_geographicMapCellPosition))
                        (do
                        (JR/invoke (JR/fget this :sensorGeographicMapCellPositionList) :jm_add_1 @l_geographicMapCellPosition)))))))))))

    
(defn jm_getSensorGeographicMapCellPositionList_0 [this]
  (let []
        (JR/fget this :sensorGeographicMapCellPositionList)))

    
(defn jm_select_0 [this]
  (let []
        (JR/fset this :pathAnimation (JR/fget this :initPathAnimation))
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_select_0)))

    
(defn jm_deselect_0 [this]
  (let []
        (JR/fset this :pathAnimation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_deselect_0)))

    
(defn jm_setSelected_1 [this p_selected]
  (let [ l_selected (volatile! p_selected)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_setSelected_1 @l_selected)
        (if @l_selected
            (do
            (if (JR/fget this :debug)
                (do
                (JR/fset this :rtsLogHelper (JR/scall 'RTSLayerSelectedLogHelper :jm_getInstance_0))))
            (JR/fset this :rtsLayer2LogHelper (JR/scall 'RTSLayer2SelectedLogHelper :jm_getInstance_0)))
            (do
            (if (JR/fget this :debug)
                (do
                (JR/fset this :rtsLogHelper (JR/scall 'RTSLayerLogHelper :jm_getInstance_0))))
            (JR/fset this :rtsLayer2LogHelper (JR/scall 'RTSLayer2LogHelper :jm_getInstance_0))))))
(JR/signature 'UnitLayer :jm_setSelected_1 "Z" 'jm_setSelected_1)

    
(defn jm_setClosestGeographicMapCellHistory_1 [this p_pathsList]
  (let [ l_pathsList (volatile! p_pathsList) l_closestIndex (volatile! nil) l_shortestDistance (volatile! nil) l_currentDistance (volatile! nil) l_geographicMapCellPositionBasicArrayList (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :rtsLogHelper) :jm_setClosestGeographicMapCellHistory_2 this @l_pathsList)
        (vreset! l_closestIndex (int (JR/unchecked-negate (JR/c2i 1))))
        (vreset! l_shortestDistance java.lang.Integer/MAX_VALUE)
        (vreset! l_currentDistance java.lang.Integer/MAX_VALUE)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_pathsList :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_geographicMapCellPositionBasicArrayList (JR/invoke @l_pathsList :jm_get_1 @l_index))
            (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapCellPositionBasicArrayList :jm_get_1 (int (JR/unchecked-subtract (JR/invoke @l_geographicMapCellPositionBasicArrayList :jm_size_0) 1))))
            (vreset! l_currentDistance (JR/invoke (JR/fget this :layerDistanceUtil) :jm_getDistanceAt_2 this (JR/invoke @l_geographicMapCellPosition :jm_getMidPoint_0)))
            (if (< @l_currentDistance @l_shortestDistance)
                (do
                (vreset! l_shortestDistance @l_currentDistance)
                (vreset! l_closestIndex @l_index)))))
        (if (>= @l_closestIndex 0)
            (do
            (vreset! l_geographicMapCellPositionBasicArrayList (JR/invoke @l_pathsList :jm_get_1 @l_closestIndex))
            (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapCellPositionBasicArrayList :jm_get_1 0))
            (JR/invoke this :jm_teleportTo_1 @l_geographicMapCellPosition)))))
(JR/signature 'UnitLayer :jm_setClosestGeographicMapCellHistory_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setClosestGeographicMapCellHistory_1)

    
(defn jm_init_2 [this p_geographicMapCellHistory p_geographicMapCellPositionBasicArrayList]
  (let [ l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_geographicMapCellPositionBasicArrayList (volatile! p_geographicMapCellPositionBasicArrayList)]
        (JR/invoke @l_geographicMapCellHistory :jm_trackAll_1 @l_geographicMapCellPositionBasicArrayList)))
(JR/signature 'UnitLayer :jm_init_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/util/BasicArrayList;" 'jm_init_2)

    
(defn jm_onMovement_1 [this p_trackingEvent]
  (let [ l_trackingEvent (volatile! p_trackingEvent) l_layerInterface (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_layerInterface (JR/invoke @l_trackingEvent :jm_getLayerInterface_0))
            (if (not (JR/eq (JR/aget* (JR/invoke @l_layerInterface :jm_getGroupInterface_0) 0) (JR/aget* (JR/invoke this :jm_getGroupInterface_0) 0)))
                (do
                (JR/invoke (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_getPossibleTargetList_0) :jm_add_1 @l_layerInterface)
                (JR/invoke @l_layerInterface :jm_onMovementFound_1 (JR/invoke this :jm_getTrackingEvent_0)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onMovement" @l_e)) :else (throw jt)))))))
(JR/signature 'UnitLayer :jm_onMovement_1 "Lorg/allbinary/game/tracking/TrackingEvent;" 'jm_onMovement_1)

    
(defn jm_onMovementFound_1 [this p_trackingEvent]
  (let [ l_trackingEvent (volatile! p_trackingEvent) l_layerInterface (volatile! nil)]
        (vreset! l_layerInterface (JR/invoke @l_trackingEvent :jm_getLayerInterface_0))
        (if (not (JR/eq (JR/aget* (JR/invoke @l_layerInterface :jm_getGroupInterface_0) 0) (JR/aget* (JR/invoke this :jm_getGroupInterface_0) 0)))
            (do
            (JR/invoke (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_getPossibleTargetList_0) :jm_add_1 @l_layerInterface)))))
(JR/signature 'UnitLayer :jm_onMovementFound_1 "Lorg/allbinary/game/tracking/TrackingEvent;" 'jm_onMovementFound_1)

    
(defn jm_initRangeHack_0 [this]
  (let [ l_basicWeaponPart (volatile! nil) l_weaponProperties (volatile! nil) l_sensorRange (volatile! nil)]
        (vreset! l_basicWeaponPart (JR/aget* (JR/invoke this :jm_getPartInterfaceArray_0) 0))
        (vreset! l_weaponProperties (JR/invoke @l_basicWeaponPart :jm_getWeaponProperties_0))
        (JR/fset this :weaponRange (JR/invoke @l_weaponProperties :jm_getRange_0))
        (JR/fset this :initRangeAnimation (JR/scall 'AdjustedCircleAnimation :jm_createW_4 (JR/fget this :weaponRange) (JR/fget this :weaponRange) (JR/invoke this :jm_getWidth_0) (JR/fget (JR/fget this :basicColorFactory) :GREEN)))
        (vreset! l_sensorRange (JR/imul (JR/fget this :weaponRange) (UnitLayer/jstatic_SENSOR_RANGE_MULTIPLIER)))
        (JR/fset this :initSensorRangeAnimation (JR/scall 'AdjustedCircleAnimation :jm_createW_4 @l_sensorRange @l_sensorRange (JR/invoke this :jm_getWidth_0) (JR/fget (JR/fget this :basicColorFactory) :RED)))
        (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_initRange_1 (JR/fget this :weaponRange))
        (JR/fset (JR/fget this :fireTimeHelper) :delay (JR/i32 (JR/invoke @l_weaponProperties :jm_getReloadTime_0)))))

    
(defn jm_processBuiltTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_currentFrame (volatile! nil) l_size (volatile! nil)]
        (if (not (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_isAlive_0))
            (do
            (if (JR/invoke this :jm_isReadyForExplosion_0)
                (do
                (vreset! l_currentFrame (JR/invoke (JR/fget this :destroyAnimationInterface) :jm_getFrame_0))
                (vreset! l_size (- (JR/invoke (JR/fget this :destroyAnimationInterface) :jm_getSize_0) 1))
                (if (== @l_currentFrame @l_size)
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
                (JR/invoke this :jm_setReadyForExplosion_1 true))))
            (do
            (JR/invoke-super 'AdvancedRTSGameLayer this :jm_processBuiltTick_1 @l_allBinaryLayerManager)))
        (JR/invoke (JR/fget this :captionAnimationHelper) :jm_tick_0)
        (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_processTick_1 @l_allBinaryLayerManager)))
(JR/signature 'UnitLayer :jm_processBuiltTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processBuiltTick_1)

    
(defn jm_teleportTo_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_point (volatile! nil)]
        (vreset! l_point (JR/invoke @l_geographicMapCellPosition :jm_getMidPoint_0))
        (JR/invoke this :jm_setPosition_3 (int (JR/unchecked-subtract (JR/invoke @l_point :jm_getX_0) (JR/invoke this :jm_getHalfWidth_0))) (int (JR/unchecked-subtract (JR/invoke @l_point :jm_getY_0) (JR/invoke this :jm_getHalfHeight_0))) (JR/fget this :z))))
(JR/signature 'UnitLayer :jm_teleportTo_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_teleportTo_1)

    
(defn jm_getCurrentGeographicMapCellPosition_0 [this]
  (let [ l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_raceTrackGeographicMap (volatile! nil)]
        (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_geographicMapCellPosition (JR/invoke @l_geographicMapInterface :jm_getCellPositionAtXY_2 (JR/add (JR/fget this :x) (JR/invoke this :jm_getHalfWidth_0)) (JR/add (JR/fget this :y) (JR/invoke this :jm_getHalfHeight_0))))
        (vreset! l_raceTrackGeographicMap @l_geographicMapInterface)
        (if (not (JR/invoke @l_raceTrackGeographicMap :jm_isValid_1 @l_geographicMapCellPosition))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Position is not really on the map: ") (JR/s @l_geographicMapCellPosition))))))
        @l_geographicMapCellPosition))

    
(defn jm_fire_2 [this p_layerManager p_gameKeyEvent]
  (let [ l_layerManager (volatile! p_layerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        (if (JR/invoke (JR/fget this :fireTimeHelper) :jm_isTimeTNT_0)
            (do
            (JR/invoke this :jm_fireAll_1 @l_layerManager))
            (do
            (JR/invoke this :jm_reload_0)))))
(JR/signature 'UnitLayer :jm_fire_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_fire_2)

    
(defn jm_left_0 [this]
  (let []
        (JR/invoke (JR/fget this :initResourceAnimation) :jm_previousRotation_0)
        (JR/invoke (JR/fget this :decalAnimation) :jm_previousRotation_0)
        (JR/invoke (JR/fget this :rotationAnimationInterfaceP) :jm_previousRotation_0)))

    
(defn jm_right_0 [this]
  (let []
        (JR/invoke (JR/fget this :initResourceAnimation) :jm_nextRotation_0)
        (JR/invoke (JR/fget this :decalAnimation) :jm_nextRotation_0)
        (JR/invoke (JR/fget this :rotationAnimationInterfaceP) :jm_nextRotation_0)))

    
(defn jm_down_0 [this]
  (let [ l_velocityProperties (volatile! nil)]
        (vreset! l_velocityProperties (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVelocityProperties_0))
        (if (not (JR/invoke @l_velocityProperties :jm_isOverXYMaxForwardVelocity_0))
            (do
            (JR/invoke this :jm_accelerate_1 (JR/fget this :decelerationBasicDecimal))))))

    
(defn jm_up_0 [this]
  (let [ l_velocityProperties (volatile! nil)]
        (vreset! l_velocityProperties (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVelocityProperties_0))
        (if (not (JR/invoke @l_velocityProperties :jm_isOverXYMaxForwardVelocity_0))
            (do
            (JR/invoke this :jm_accelerate_1 (JR/fget this :accelerationBasicDecimal))))))

    
(defn jm_initInputProcessors_0 [this]
  (let []
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "RIGHT") (SpecialRightGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "LEFT") (SpecialLeftGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_NUM0") (SpecialFireGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_POUND") (JR/aget* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_NUM0")))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "DOWN") (SpecialDownGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "UP") (SpecialUpGameInputProcessor/jnew_1 this))
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_initInputProcessors_0)))

    
(defn jm_processInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_list (volatile! nil) l_size (volatile! nil) l_anyType (volatile! nil) l_key (volatile! nil) l_index (volatile! nil)]
        (vreset! l_list (JR/invoke this :jm_getGameKeyEventList_0))
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_anyType (JR/invoke @l_list :jm_get_1 @l_index))
            (vreset! l_key (JR/scall 'GameKeyEventUtil :jm_getKey_1 @l_anyType))
            (JR/invoke (JR/aget* (JR/fget this :inputProcessorArray) @l_key) :jm_processEvent_2 @l_layerManager (JR/sget 'GameKeyEvent "NONE"))))
        (JR/invoke @l_list :jm_clear_0)
        (JR/invoke this :jm_groundFriction_0)
        (JR/invoke this :jm_move_0)))
(JR/signature 'UnitLayer :jm_processInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processInput_1)

    
(defn jm_accelerate_1 [this p_accelerate]
  (let [ l_accelerate (volatile! p_accelerate)]
        (JR/invoke (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVelocityProperties_0) :jm_addVelocityi_3 (JR/invoke @l_accelerate :jm_getUnscaled_0) (JR/invoke (JR/invoke (JR/fget this :rotationAnimationInterfaceP) :jm_getAngleInfoP_0) :jm_getAngle_0) 90)))
(JR/signature 'UnitLayer :jm_accelerate_1 "Lorg/allbinary/logic/math/BasicDecimal;" 'jm_accelerate_1)

    
(defn jm_fireAll_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_angleInfo (volatile! nil) l_angle (volatile! nil) l_salvoInterface (volatile! nil)]
        (vreset! l_angleInfo (JR/invoke (JR/fget this :rotationAnimationInterfaceP) :jm_getAngleInfoP_0))
        (vreset! l_angle (JR/i32 (JR/add (JR/invoke @l_angleInfo :jm_getAngle_0) (JR/fget this :slightAngle))))
        (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 1) (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 (JR/i32 (JR/invoke (JR/invoke (JR/scall 'AngleFactory :jm_getInstance_0) :jm_getAt_1 @l_angle) :jm_getValue_0))))
        (vreset! l_salvoInterface (JR/aget* (JR/invoke this :jm_getPartInterfaceArray_0) 0))
        (JR/invoke @l_salvoInterface :jm_process_3 @l_layerManager (JR/i16 @l_angle) (JR/i16 90))))
(JR/signature 'UnitLayer :jm_fireAll_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_fireAll_1)

    
(defn jm_downgrade_0 [this]
  (let []
        (if (> (JR/invoke this :jm_getLevel_0) 1)
            (do
            (JR/invoke-super 'AdvancedRTSGameLayer this :jm_downgrade_0)))))

    
(defn jm_upgrade_0 [this]
  (let []
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_upgrade_0)
        (JR/invoke this :jm_initRangeHack_0)))

    
(defn jm_groundFriction_0 [this]
  (let [ l_vehicleFrictionProperties (volatile! nil)]
        (vreset! l_vehicleFrictionProperties (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVehicleFrictionProperties_0))
        (JR/invoke (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVehicleFrictionProperties_0) :jm_friction_2 (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVelocityProperties_0) (JR/invoke @l_vehicleFrictionProperties :jm_getTireFrictionNominator_0))))

    
(defn jm_trackTo_1 [this p_reason]
  (let [ l_reason (volatile! p_reason) l_waypointBehaviorBase (volatile! nil) l_nextUnvisitedPathGeographicMapCellPosition (volatile! nil) l_point (volatile! nil) l_dx (volatile! nil) l_dy (volatile! nil)]
        (vreset! l_waypointBehaviorBase (JR/fget this :waypointBehaviorBase))
        (vreset! l_nextUnvisitedPathGeographicMapCellPosition (JR/invoke @l_waypointBehaviorBase :jm_getNextUnvisitedPathGeographicMapCellPosition_0))
        (vreset! l_point (JR/invoke @l_nextUnvisitedPathGeographicMapCellPosition :jm_getMidPoint_0))
        (vreset! l_dx (int (JR/unchecked-subtract (int (JR/unchecked-add (JR/invoke this :jm_getXP_0) (JR/invoke this :jm_getHalfWidth_0))) (JR/invoke @l_point :jm_getX_0))))
        (vreset! l_dy (int (JR/unchecked-subtract (int (JR/unchecked-add (JR/invoke this :jm_getYP_0) (JR/invoke this :jm_getHalfHeight_0))) (JR/invoke @l_point :jm_getY_0))))
        (JR/invoke (JR/fget this :rtsLogHelper) :jm_trackTo_5 this @l_nextUnvisitedPathGeographicMapCellPosition @l_dx @l_dy @l_reason)
        (JR/invoke this :jm_trackToDXY_2 @l_dx @l_dy)))
(JR/signature 'UnitLayer :jm_trackTo_1 "Ljava/lang/String;" 'jm_trackTo_1)

    
(defn jm_trackToDXY_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_angleOfTarget (volatile! nil)]
        (vreset! l_angleOfTarget 0)
        (JR/invoke this :jm_trackToDXYTargetAngle_3 @l_dx @l_dy @l_angleOfTarget)))
(JR/signature 'UnitLayer :jm_trackToDXY_2 "II" 'jm_trackToDXY_2)

    
(defn jm_turnTo_3 [this p_dx p_dy p_targetAngle]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_targetAngle (volatile! p_targetAngle) l_waypointBehaviorBase (volatile! nil) l_nextUnvisitedPathGeographicMapCellPosition (volatile! nil) l_evading (volatile! nil) l_angleInfo (volatile! nil) l_angle (volatile! nil) l_gameKeyEventFactory (volatile! nil) l_deltaAngle2 (volatile! nil)](JR/method
        (vreset! l_waypointBehaviorBase (JR/fget this :waypointBehaviorBase))
        (vreset! l_nextUnvisitedPathGeographicMapCellPosition (JR/invoke @l_waypointBehaviorBase :jm_getNextUnvisitedPathGeographicMapCellPosition_0))
        (vreset! l_evading false)
        (if (JR/eq (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_getSensorAction_0) (JR/fget (JR/scall 'SensorActionFactory :jm_getInstance_0) :EVADE))
            (do
            (JR/invoke (JR/fget this :rtsLogHelper) :jm_evade_1 this)
            (vreset! l_evading true)
            (vreset! l_targetAngle (int (JR/unchecked-add @l_targetAngle 180)))))
        (vreset! l_angleInfo (JR/invoke (JR/fget this :rotationAnimationInterfaceP) :jm_getAngleInfoP_0))
        (vreset! l_angle (JR/invoke (JR/scall 'FrameUtil :jm_getInstance_0) :jm_adjustAngleToFrameAngle_1 (int (JR/unchecked-subtract (JR/invoke @l_angleInfo :jm_getAngle_0) 270))))
        (JR/invoke (JR/fget this :rtsLogHelper) :jm_turnTo_8 this @l_dx @l_dy @l_angleInfo @l_angle (JR/fget this :movementAngle) @l_evading @l_targetAngle)
        (vreset! l_gameKeyEventFactory (JR/scall 'GameKeyEventFactory :jm_getInstance_0))
        (if (and (== @l_dx 0) (== @l_dy 0))
            (do
            (JR/invoke (JR/fget this :rtsLogHelper) :jm_doneMoving_1 this)
            true)
            (if (== (JR/i32 (JR/invoke (JR/fget this :movementAngle) :jm_getValue_0)) @l_angle)
            (do
            (if (and (> @l_dx 0) (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :LEFT)))
                (do
                (JR/invoke (JR/fget this :rtsLogHelper) :jm_movingLeft_1 this)
                (JR/jreturn false)))
            (if (and (< @l_dx 0) (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :RIGHT)))
                (do
                (JR/invoke (JR/fget this :rtsLogHelper) :jm_movingRight_1 this)
                (JR/jreturn false)))
            (if (and (> @l_dy 0) (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :UP)))
                (do
                (JR/invoke (JR/fget this :rtsLogHelper) :jm_movingUp_1 this)
                (JR/jreturn false)))
            (if (and (< @l_dy 0) (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :DOWN)))
                (do
                (JR/invoke (JR/fget this :rtsLogHelper) :jm_movingDown_1 this)
                (JR/jreturn false)))
            (JR/invoke (JR/fget this :rtsLogHelper) :jm_currentMoveEnded_1 this)
            (if (or (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :LEFT)) (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :RIGHT)))
                (do
                (JR/invoke this :jm_handleDeltalY_2 @l_dx @l_dy))
                (if (or (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :UP)) (JR/eq (JR/fget this :movementAngle) (JR/fget (JR/fget this :angleFactory) :DOWN)))
                (do
                (JR/invoke this :jm_handleDeltalX_2 @l_dx @l_dy))))
            true)
            (do
            (if (not (JR/eq @l_nextUnvisitedPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION")))
                (do
                (if (not (JR/eq (JR/fget this :steeringInsideGeographicMapCellPosition) @l_nextUnvisitedPathGeographicMapCellPosition))
                    (do
                    (if (and (> (abs @l_dx) (abs @l_dy)) (not (== @l_dy 0)))
                        (do
                        (JR/invoke this :jm_handleDeltalY_2 @l_dx @l_dy))
                        (if (not (== @l_dx 0))
                        (do
                        (JR/invoke this :jm_handleDeltalX_2 @l_dx @l_dy))
                        (do
                        (JR/invoke this :jm_handleDeltalY_2 @l_dx @l_dy))))))
                (vreset! l_deltaAngle2 (- (JR/invoke (JR/fget this :movementAngle) :jm_getValue_0) @l_angle))
                (if (> @l_deltaAngle2 0)
                    (do
                    (JR/invoke (JR/fget this :rtsLogHelper) :jm_rotateRight_1 this)
                    (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "RIGHT"))))
                    (do
                    (JR/invoke (JR/fget this :rtsLogHelper) :jm_rotateLeft_1 this)
                    (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "LEFT")))))
                (JR/jreturn true))
                (do
                (JR/invoke (JR/fget this :rtsLogHelper) :jm_noRotation_1 this)))
            false))))))
(JR/signature 'UnitLayer :jm_turnTo_3 "III" 'jm_turnTo_3)

    
(defn jm_handleDeltalX_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_waypointBehaviorBase (volatile! nil) l_nextUnvisitedPathGeographicMapCellPosition (volatile! nil)]
        (vreset! l_waypointBehaviorBase (JR/fget this :waypointBehaviorBase))
        (vreset! l_nextUnvisitedPathGeographicMapCellPosition (JR/invoke @l_waypointBehaviorBase :jm_getNextUnvisitedPathGeographicMapCellPosition_0))
        (if (> @l_dx 0)
            (do
            (JR/fset this :movementAngle (JR/fget (JR/fget this :angleFactory) :LEFT))
            (JR/fset this :steeringInsideGeographicMapCellPosition @l_nextUnvisitedPathGeographicMapCellPosition))
            (do
            (JR/fset this :movementAngle (JR/fget (JR/fget this :angleFactory) :RIGHT))
            (JR/fset this :steeringInsideGeographicMapCellPosition @l_nextUnvisitedPathGeographicMapCellPosition)))
        (JR/invoke (JR/fget this :rtsLogHelper) :jm_handle_2 this (JR/fget this :movementAngle))))
(JR/signature 'UnitLayer :jm_handleDeltalX_2 "II" 'jm_handleDeltalX_2)

    
(defn jm_handleDeltalY_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_waypointBehaviorBase (volatile! nil) l_nextUnvisitedPathGeographicMapCellPosition (volatile! nil)]
        (vreset! l_waypointBehaviorBase (JR/fget this :waypointBehaviorBase))
        (vreset! l_nextUnvisitedPathGeographicMapCellPosition (JR/invoke @l_waypointBehaviorBase :jm_getNextUnvisitedPathGeographicMapCellPosition_0))
        (if (> @l_dy 0)
            (do
            (JR/fset this :movementAngle (JR/fget (JR/fget this :angleFactory) :UP))
            (JR/fset this :steeringInsideGeographicMapCellPosition @l_nextUnvisitedPathGeographicMapCellPosition))
            (do
            (JR/fset this :movementAngle (JR/fget (JR/fget this :angleFactory) :DOWN))
            (JR/fset this :steeringInsideGeographicMapCellPosition @l_nextUnvisitedPathGeographicMapCellPosition)))
        (JR/invoke (JR/fget this :rtsLogHelper) :jm_handle_2 this (JR/fget this :movementAngle))))
(JR/signature 'UnitLayer :jm_handleDeltalY_2 "II" 'jm_handleDeltalY_2)

    
(defn jm_trackToDXYTargetAngle_3 [this p_dx p_dy p_targetAngle]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_targetAngle (volatile! p_targetAngle) l_list (volatile! nil) l_steeringVisitor (volatile! nil) l_anyType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_list (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_getSteeringVisitorList_0))
        (if (> (JR/invoke @l_list :jm_size_0) 0)
            (do
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_steeringVisitor (JR/invoke @l_list :jm_get_1 @l_index))
                (vreset! l_anyType (JR/invoke @l_steeringVisitor :jm_visit_1 this))
                (if (nil? @l_anyType)
                    (do
                    (JR/invoke @l_list :jm_removeAt_1 @l_index)))))
            (JR/invoke this :jm_fireOrMove_0))
            (if (not (JR/invoke this :jm_turnTo_3 @l_dx @l_dy @l_targetAngle))
            (do
            (JR/invoke this :jm_fireOrMove_0))))))
(JR/signature 'UnitLayer :jm_trackToDXYTargetAngle_3 "III" 'jm_trackToDXYTargetAngle_3)

    
(defn jm_fireOrMove_0 [this]
  (let [ l_gameKeyEventFactory (volatile! nil)]
        (vreset! l_gameKeyEventFactory (JR/scall 'GameKeyEventFactory :jm_getInstance_0))
        (if (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_needToMove_0)
            (do
            (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_steeringUp_1 this)
            (if (and (JR/fget this :showMoreCaptionStates) (not (JR/invoke (JR/fget this :captionAnimationHelper) :jm_isShowing_0)))
                (do
                (JR/invoke (JR/fget this :captionAnimationHelper) :jm_update_2 (UnitLayer/jstatic_MOVE) (JR/fget (JR/fget this :basicColorFactory) :GREEN))))
            (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "UP"))))
            (do
            (JR/invoke (JR/fget this :captionAnimationHelper) :jm_update_2 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :FIRE) (JR/fget (JR/fget this :basicColorFactory) :RED))
            (JR/invoke (JR/fget this :rtsLayer2LogHelper) :jm_steeringFireOrStop_1 this)
            (JR/invoke this :jm_allStop_0)
            (JR/invoke (JR/invoke this :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke @l_gameKeyEventFactory :jm_getInstanceForKey_2 this (JR/sget 'Canvas "KEY_NUM0")))
            (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/invoke this :jm_getTrackingEvent_0))))))

    
(defn jm_move_0 [this]
  (let [ l_velocityProperties (volatile! nil) l_velocityXScaled (volatile! nil) l_velocityYScaled (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_cellPosition (volatile! nil) l_allbinaryLayer (volatile! nil) l_tiledLayer (volatile! nil) l_tiledLayerUtil (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_velocityProperties (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVelocityProperties_0))
            (vreset! l_velocityXScaled (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityXBasicDecimalP_0) :jm_getScaled_0))
            (vreset! l_velocityYScaled (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityYBasicDecimalP_0) :jm_getScaled_0))
            (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_move_0)
            (if (or (not (== @l_velocityXScaled 0)) (not (== @l_velocityYScaled 0)))
                (do
                (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_setMoving_1 true)
                (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
                (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
                (JR/invoke (JR/fget this :layerPartialCellPositionsUtil) :jm_getAllDXY_5 @l_geographicMapInterface this (JR/i32 @l_velocityXScaled) (JR/i32 @l_velocityYScaled) (UnitLayer/jm_getPartialpositionlist_0))
                (vreset! l_cellPosition (JR/invoke (JR/scall 'DropCellPositionHistory :jm_getInstance_0) :jm_getCellPositionWithDrop_1 (UnitLayer/jm_getPartialpositionlist_0)))
                (if (JR/eq @l_cellPosition (JR/fget (JR/fget this :cellPositionFactory) :NONE))
                    (do
                    (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
                    (vreset! l_tiledLayerUtil (JR/scall 'TiledLayerUtil :jm_getInstance_0))
                    (vreset! l_x (JR/add (JR/fget this :x) (JR/i32 @l_velocityXScaled)))
                    (vreset! l_y (JR/add (JR/fget this :y) (JR/i32 @l_velocityYScaled)))
                    (vreset! l_x (JR/invoke @l_tiledLayerUtil :jm_keepOnMapX_3 @l_tiledLayer @l_x (JR/invoke this :jm_getWidth_0)))
                    (vreset! l_y (JR/invoke @l_tiledLayerUtil :jm_keepOnMapY_3 @l_tiledLayer @l_y (JR/invoke this :jm_getHeight_0)))
                    (JR/invoke this :jm_setPosition_3 @l_x @l_y (JR/fget this :z)))
                    (do
                    (vreset! l_allbinaryLayer (JR/invoke (JR/scall 'DropCellPositionHistory :jm_getInstance_0) :jm_getLayerInterface_1 @l_cellPosition))
                    (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_setMovingFromStopped_1 false)
                    (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_addBuildingChase_2 @l_allbinaryLayer @l_cellPosition)))))
            (if (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_isMoving_0)
                (do
                (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/invoke this :jm_getTrackingEvent_0)))
                (do
                (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_setMovingFromStopped_1 false)))
            (if (and (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_isMovingFromStopped_0) (JR/invoke this :jm_isVisible_0))
                (do
                (JR/invoke (JR/scall 'SecondaryPlayerQueueFactory :jm_getInstance_0) :jm_add_1 (JR/fget this :moveSoundInterface)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "move" @l_e)) :else (throw jt)))))))

    
(defn jm_allStop_0 [this]
  (let [ l_velocityProperties (volatile! nil)]
        (vreset! l_velocityProperties (JR/invoke (JR/invoke this :jm_getVehicleProperties_0) :jm_getVelocityProperties_0))
        (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityXBasicDecimalP_0) :jm_setint_1 0)
        (JR/invoke (JR/invoke @l_velocityProperties :jm_getVelocityYBasicDecimalP_0) :jm_setint_1 0)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_viewPosition (volatile! nil) l_viewX (volatile! nil) l_viewY (volatile! nil)]
        (if (JR/invoke this :jm_isVisible_0)
            (do
            (JR/invoke-super 'AdvancedRTSGameLayer this :jm_paint_1 @l_graphics)
            (vreset! l_viewPosition (JR/invoke this :jm_getViewPosition_0))
            (vreset! l_viewX (JR/invoke @l_viewPosition :jm_getX_0))
            (vreset! l_viewY (JR/invoke @l_viewPosition :jm_getY_0))
            (JR/invoke (JR/fget this :decalAnimation) :jm_paintXY_3 @l_graphics @l_viewX @l_viewY)
            (JR/invoke (JR/fget this :rangeAnimation) :jm_paintXY_3 @l_graphics @l_viewX @l_viewY)
            (JR/invoke (JR/fget this :sensorRangeAnimation) :jm_paintXY_3 @l_graphics @l_viewX @l_viewY)
            (JR/invoke (JR/fget this :damageFloatersPaintableInterface) :jm_paint_1 @l_graphics)
            (JR/invoke (JR/fget this :healthBar) :jm_paint_1 @l_graphics)
            (JR/invoke (JR/fget this :captionAnimationHelper) :jm_paintXY_3 @l_graphics @l_viewX @l_viewY)
            (JR/invoke (JR/fget this :pathAnimation) :jm_paintXY_3 @l_graphics @l_viewX @l_viewY)
            (JR/invoke (JR/fget this :resourceAnimation) :jm_paintXY_3 @l_graphics @l_viewX @l_viewY)))))
(JR/signature 'UnitLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_onBuildingEvent_1 [this p_event]
  (let [ l_event (volatile! p_event) l_buildingLayer (volatile! nil)]
        (vreset! l_buildingLayer (JR/invoke @l_event :jm_getRtsLayer_0))
        (JR/invoke (JR/invoke this :jm_getUnitWaypointBehavior_0) :jm_moveAwayFromBuilding_1 @l_buildingLayer)))
(JR/signature 'UnitLayer :jm_onBuildingEvent_1 "Lorg/allbinary/game/layer/RTSLayerEvent;" 'jm_onBuildingEvent_1)

    
(defn jm_getVehicleProperties_0 [this]
  (let []
        (JR/fget this :vehicleProperties)))

    
(defn jm_damage_2 [this p_damage p_damageType]
  (let [ l_damage (volatile! p_damage) l_damageType (volatile! p_damageType)]
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_damage_2 @l_damage @l_damageType)
        (JR/invoke (JR/fget this :damageFloaters) :jm_add_1 @l_damage)
        (if (> @l_damage 0)
            (do
            (JR/invoke (JR/invoke this :jm_getHealthInterface_0) :jm_damage_1 @l_damage)))))
(JR/signature 'UnitLayer :jm_damage_2 "II" 'jm_damage_2)

    
(defn jm_getDamage_1 [this p_damageType]
  (let [ l_damageType (volatile! p_damageType)]
        0))
(JR/signature 'UnitLayer :jm_getDamage_1 "I" 'jm_getDamage_1)

    
(defn jm_setDestroyed_1 [this p_destroyed]
  (let [ l_destroyed (volatile! p_destroyed) l_damage (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "setDestroyed")
        (JR/invoke-super 'AdvancedRTSGameLayer this :jm_setDestroyed_1 @l_destroyed)
        (if (JR/invoke this :jm_isDestroyed_0)
            (do
            (JR/invoke (JR/scall 'WaypointEventHandlerFactory :jm_getInstance_1 (JR/aget* (JR/invoke this :jm_getGroupInterface_0) 0)) :jm_removeListener_1 (JR/invoke this :jm_getUnitWaypointBehavior_0))
            (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_removeListener_1 this)
            (JR/invoke (JR/scall 'BuildingEventHandler :jm_getInstance_0) :jm_removeListener_1 this)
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
(JR/signature 'UnitLayer :jm_setDestroyed_1 "Z" 'jm_setDestroyed_1)

    
(defn jm_getLoad_0 [this]
  (let []
        (JR/fget this :resourceLoad)))

    
(defn jm_clearResourceAnimation_0 [this]
  (let []
        (JR/fset this :resourceAnimation (JR/invoke (JR/scall 'NullIndexedAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))))

    
(defn jm_setLoad_1 [this p_resource]
  (let [ l_resource (volatile! p_resource)]
        (if (> @l_resource 0)
            (do
            (JR/fset this :resourceAnimation (JR/fget this :initResourceAnimation)))
            (do
            (JR/invoke this :jm_clearResourceAnimation_0)))
        (JR/fset this :resourceLoad @l_resource)))
(JR/signature 'UnitLayer :jm_setLoad_1 "I" 'jm_setLoad_1)

    
(defn jm_addLoad_1 [this p_resource]
  (let [ l_resource (volatile! p_resource)]
        (JR/fset this :resourceLoad (int (JR/unchecked-add (JR/fget this :resourceLoad) @l_resource)))))
(JR/signature 'UnitLayer :jm_addLoad_1 "I" 'jm_addLoad_1)

    
(defn jm_handleCost_1 [this p_ownerLayer]
  (let [ l_ownerLayer (volatile! p_ownerLayer)]
        (if (> (JR/invoke this :jm_getLoad_0) 0)
            (do
            (JR/invoke (JR/fget this :CAPITAL_EVENT) :jm_setValue_1 (JR/invoke this :jm_getLoad_0))
            (JR/invoke (JR/scall 'CapitalEventHandlerFactory :jm_getInstance_1 (JR/aget* (JR/invoke @l_ownerLayer :jm_getGroupInterface_0) 0)) :jm_fireEvent_1 (JR/fget this :CAPITAL_EVENT))
            (JR/invoke this :jm_setLoad_1 0)))))
(JR/signature 'UnitLayer :jm_handleCost_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_handleCost_1)

    
(defn jm_createHudPaintable_0 [this]
  (let [ l_rtsLayerHudPaintable (volatile! nil)]
        (vreset! l_rtsLayerHudPaintable (JR/scall 'RTSLayerHudPaintable :jm_getInstance_0))
        (JR/invoke @l_rtsLayerHudPaintable :jm_setBasicColorP_1 (JR/invoke (JR/fget this :allBinaryGameLayerManagerP) :jm_getForegroundBasicColor_0))
        (JR/invoke @l_rtsLayerHudPaintable :jm_setRtsLayer_1 this)
        @l_rtsLayerHudPaintable))

    
(defn jm_getHudPaintable_0 [this]
  (let [ l_rtsLayerHudPaintable (volatile! nil)]
        (vreset! l_rtsLayerHudPaintable (JR/scall 'RTSLayerHudPaintable :jm_getInstance_0))
        @l_rtsLayerHudPaintable))

    
(defn jm_getType_0 [this]
  (let []
        1))

    
(defn jm_getStaticType_0 []
  (let [this nil]
        1))

    
(defn jm_getUnitWaypointBehavior_0 [this]
  (let []
        (JR/invoke this :jm_getWaypointBehavior_0)))

    
(defn jm_getTrackingEvent_0 [this]
  (let []
        (JR/fget this :trackingEvent)))

    
(defn jm_getCaptionAnimationHelper_0 [this]
  (let []
        (JR/fget this :captionAnimationHelper)))

    
(defn jm_isSelfUpgradeable_0 [this]
  (let []
        false))

    
(defn jm_getMaxResourceLoad_0 [this]
  (let []
        (JR/fget this :maxResourceLoad)))

    
(defn jm_getPartialpositionlist_0 []
  (let [this nil]
        (UnitLayer/jstatic_partialPositionList)))



