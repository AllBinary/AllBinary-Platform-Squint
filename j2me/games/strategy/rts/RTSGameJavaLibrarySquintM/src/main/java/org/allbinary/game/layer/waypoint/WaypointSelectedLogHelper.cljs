;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.layer.waypoint

(ns WaypointSelectedLogHelper (:require-macros [JR]))

(JR/register 'WaypointSelectedLogHelper 'WaypointLogHelper '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (WaypointSelectedLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :stringUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (WaypointLogHelper/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointSelectedLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WaypointSelectedLogHelper/jstatic_instanceC)))

    
(defn jm_onWaypointEvent_2 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " onWaypointEvent: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_advancedRTSGameLayer :jm_getName_0))
        (if (some? (JR/invoke @l_advancedRTSGameLayer :jm_getParentLayer_0))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 " With Parent: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke @l_advancedRTSGameLayer :jm_getParentLayer_0) :jm_getName_0))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "onWaypointEvent")))
(JR/signature 'WaypointSelectedLogHelper :jm_onWaypointEvent_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_onWaypointEvent_2)

    
(defn jm_addWaypointFromBuilding_2 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Adding Waypoint: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_advancedRTSGameLayer :jm_getName_0))
        (if (some? (JR/invoke @l_advancedRTSGameLayer :jm_getParentLayer_0))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 " With Parent: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke @l_advancedRTSGameLayer :jm_getParentLayer_0) :jm_getName_0))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: onWaypointEvent")))
(JR/signature 'WaypointSelectedLogHelper :jm_addWaypointFromBuilding_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_addWaypointFromBuilding_2)

    
(defn jm_addWaypointFromBuildingList_3 [this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer p_list]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_advancedRTSGameLayer (volatile! p_advancedRTSGameLayer) l_list (volatile! p_list) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Waypoints: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 @l_list))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: onWaypointEvent")))
(JR/signature 'WaypointSelectedLogHelper :jm_addWaypointFromBuildingList_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/util/BasicArrayList;" 'jm_addWaypointFromBuildingList_3)

    
(defn jm_insertWaypoint_4 [this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_index (volatile! p_index) l_rtsLayer (volatile! p_rtsLayer) l_waypointName (volatile! p_waypointName) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_waypointName)
        (JR/invoke @l_stringBuffer :jm_append_1 " Insert: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_rtsLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " for Waypoint: ")
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: insertWaypoint")))
(JR/signature 'WaypointSelectedLogHelper :jm_insertWaypoint_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;ILorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Ljava/lang/String;" 'jm_insertWaypoint_4)

    
(defn jm_insertWaypointList_5 [this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName p_list]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_index (volatile! p_index) l_rtsLayer (volatile! p_rtsLayer) l_waypointName (volatile! p_waypointName) l_list (volatile! p_list) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_waypointName)
        (JR/invoke @l_stringBuffer :jm_append_1 " Insert: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_rtsLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Waypoints: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 @l_list))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: insertWaypoint")))
(JR/signature 'WaypointSelectedLogHelper :jm_insertWaypointList_5 "Lorg/allbinary/game/layer/PathFindingLayerInterface;ILorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" 'jm_insertWaypointList_5)

    
(defn jm_setRandomGeographicMapCellHistoryList_2 [this p_associatedAdvancedRTSGameLayer p_pathsList]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_pathsList (volatile! p_pathsList) l_size (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_size (JR/invoke @l_pathsList :jm_size_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_size)
        (JR/invoke @l_stringBuffer :jm_append_1 " -> ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 @l_pathsList))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: setRandomGeographicMapCellHistory")))
(JR/signature 'WaypointSelectedLogHelper :jm_setRandomGeographicMapCellHistoryList_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/util/BasicArrayList;" 'jm_setRandomGeographicMapCellHistoryList_2)

    
(defn jm_moveAwayFromBuilding_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " Trying to move away from building")) this "selected: moveAwayFromBuilding")))
(JR/signature 'WaypointSelectedLogHelper :jm_moveAwayFromBuilding_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_moveAwayFromBuilding_1)

    
(defn jm_needToMove_2 [this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_unitWaypointBehavior (volatile! p_unitWaypointBehavior)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 (JR/invoke @l_unitWaypointBehavior :jm_getMovementLogicAsString_0))) this "needToMove")))
(JR/signature 'WaypointSelectedLogHelper :jm_needToMove_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/game/layer/WaypointBehaviorBase;" 'jm_needToMove_2)

    
(defn jm_setRandomGeographicMapCellHistory_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " pathsList is null")) this "setRandomGeographicMapCellHistory")))
(JR/signature 'WaypointSelectedLogHelper :jm_setRandomGeographicMapCellHistory_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setRandomGeographicMapCellHistory_1)

    
(defn jm_setCurrentPathGeographicMapCellPosition_3 [this p_associatedAdvancedRTSGameLayer p_existingCurrentPathGeographicMapCellPosition p_currentPathGeographicMapCellPosition]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_existingCurrentPathGeographicMapCellPosition (volatile! p_existingCurrentPathGeographicMapCellPosition) l_currentPathGeographicMapCellPosition (volatile! p_currentPathGeographicMapCellPosition)]
        (if (nil? @l_existingCurrentPathGeographicMapCellPosition)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " currentPathGeographicMapCellPosition: ") :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 @l_currentPathGeographicMapCellPosition))) this "setCurrentPathGeographicMapCellPosition")))))
(JR/signature 'WaypointSelectedLogHelper :jm_setCurrentPathGeographicMapCellPosition_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setCurrentPathGeographicMapCellPosition_3)

    
(defn jm_setNextUnvisitedPathGeographicMapCellPosition_3 [this p_associatedAdvancedRTSGameLayer p_existingNextUnvisitedPathGeographicMapCellPosition p_nextUnvisitedPathGeographicMapCellPosition]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_existingNextUnvisitedPathGeographicMapCellPosition (volatile! p_existingNextUnvisitedPathGeographicMapCellPosition) l_nextUnvisitedPathGeographicMapCellPosition (volatile! p_nextUnvisitedPathGeographicMapCellPosition)]
        (if (not (JR/eq @l_existingNextUnvisitedPathGeographicMapCellPosition @l_nextUnvisitedPathGeographicMapCellPosition))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " nextUnvisitedPathGeographicMapCellPosition: ") :jm_append_1 (JR/invoke (JR/fget this :stringUtil) :jm_toString_1 @l_nextUnvisitedPathGeographicMapCellPosition))) this "setNextUnvisitedPathGeographicMapCellPosition")))))
(JR/signature 'WaypointSelectedLogHelper :jm_setNextUnvisitedPathGeographicMapCellPosition_3 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setNextUnvisitedPathGeographicMapCellPosition_3)



