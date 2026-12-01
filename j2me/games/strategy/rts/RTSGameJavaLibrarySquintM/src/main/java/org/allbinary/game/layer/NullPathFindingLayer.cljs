;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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

(ns NullPathFindingLayer (:require-macros [JR]))

(JR/register 'NullPathFindingLayer nil '[PathFindingLayerInterface])

(def jsv_NULL_PATH_FINDING_LAYER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_PATH_FINDING_LAYER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_PATH_FINDING_LAYER)
(defn jstatic_set_NULL_PATH_FINDING_LAYER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_PATH_FINDING_LAYER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_PATH_FINDING_LAYER (NullPathFindingLayer/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullPathFindingLayer)] (jinit_0 o) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getEndGeographicMapCellPositionList_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_shouldHandleStartSameAsEnd_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getGeographicMapCellPositionArea_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getHudPaintable_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_handleCost_1 [this p_ownerLayer]
  (let [ l_ownerLayer (volatile! p_ownerLayer)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_handleCost_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_handleCost_1)

    
(defn jm_getParentLayer_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getRTSLayer2LogHelper_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setTarget_1 [this p_targetGameLayer]
  (let [ l_targetGameLayer (volatile! p_targetGameLayer)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_setTarget_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setTarget_1)

    
(defn jm_init_2 [this p_geographicMapCellHistory p_geographicMapCellPositionBasicArrayList]
  (let [ l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_geographicMapCellPositionBasicArrayList (volatile! p_geographicMapCellPositionBasicArrayList)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_init_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/util/BasicArrayList;" 'jm_init_2)

    
(defn jm_getMoveOutOfBuildAreaPath_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_getMoveOutOfBuildAreaPath_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getMoveOutOfBuildAreaPath_1)

    
(defn jm_setClosestGeographicMapCellHistory_1 [this p_pathsList]
  (let [ l_pathsList (volatile! p_pathsList)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_setClosestGeographicMapCellHistory_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setClosestGeographicMapCellHistory_1)

    
(defn jm_teleportTo_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_teleportTo_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_teleportTo_1)

    
(defn jm_setLoad_1 [this p_resource]
  (let [ l_resource (volatile! p_resource)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_setLoad_1 "I" 'jm_setLoad_1)

    
(defn jm_getSurroundingGeographicMapCellPositionList_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isSelected_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_shouldAddWaypointFromBuilding_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isShowMoreCaptionStates_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_trackTo_1 [this p_reason]
  (let [ l_reason (volatile! p_reason)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_trackTo_1 "Ljava/lang/String;" 'jm_trackTo_1)

    
(defn jm_trackToDXY_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_trackToDXY_2 "II" 'jm_trackToDXY_2)

    
(defn jm_buildingChase_2 [this p_allbinaryLayer p_cellPosition]
  (let [ l_allbinaryLayer (volatile! p_allbinaryLayer) l_cellPosition (volatile! p_cellPosition)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullPathFindingLayer :jm_buildingChase_2 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_buildingChase_2)

    
(defn jm_getTrackingEvent_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_allStop_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isWaypointListEmptyOrOnlyTargets_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getCurrentGeographicMapCellPosition_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getTopLeftGeographicMapCellPosition_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getCaptionAnimationHelper_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getWaypointBehavior_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getWaypointLogHelper_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getWaypoint2LogHelper_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getWaypointRunnableLogHelper_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getGroupInterface_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isDestroyed_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getSourceId_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))



