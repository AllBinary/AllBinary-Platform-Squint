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
;; package org.allbinary.game.layer

(ns RTSLayerLogHelper (:require-macros [JR]))

(JR/register 'RTSLayerLogHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (RTSLayerLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RTSLayerLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RTSLayerLogHelper/jstatic_instance)))

    
(defn jm_setClosestGeographicMapCellHistory_2 [this p_associatedAdvancedRTSGameLayer p_pathsList]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_pathsList (volatile! p_pathsList)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_setClosestGeographicMapCellHistory_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/util/BasicArrayList;" 'jm_setClosestGeographicMapCellHistory_2)

    
(defn jm_trackTo_5 [this p_associatedAdvancedRTSGameLayer p_nextUnvisitedPathGeographicMapCellPosition p_dx p_dy p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_nextUnvisitedPathGeographicMapCellPosition (volatile! p_nextUnvisitedPathGeographicMapCellPosition) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_reason (volatile! p_reason)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_trackTo_5 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;IILjava/lang/String;" 'jm_trackTo_5)

    
(defn jm_turnTo_8 [this p_associatedAdvancedRTSGameLayer p_dx p_dy p_angleInfo p_angle p_movementAngle p_evading p_targetAngle]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_angleInfo (volatile! p_angleInfo) l_angle (volatile! p_angle) l_movementAngle (volatile! p_movementAngle) l_evading (volatile! p_evading) l_targetAngle (volatile! p_targetAngle)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_turnTo_8 "Lorg/allbinary/game/layer/PathFindingLayerInterface;IILorg/allbinary/math/AngleInfo;ILorg/allbinary/math/NamedAngle;ZI" 'jm_turnTo_8)

    
(defn jm_doneMoving_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_doneMoving_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_doneMoving_1)

    
(defn jm_closeEnough_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_closeEnough_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_closeEnough_1)

    
(defn jm_movingLeft_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_movingLeft_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingLeft_1)

    
(defn jm_movingRight_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_movingRight_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingRight_1)

    
(defn jm_movingUp_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_movingUp_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingUp_1)

    
(defn jm_movingDown_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_movingDown_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingDown_1)

    
(defn jm_currentMoveEnded_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_currentMoveEnded_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_currentMoveEnded_1)

    
(defn jm_evade_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_evade_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_evade_1)

    
(defn jm_rotateLeft_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_rotateLeft_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_rotateLeft_1)

    
(defn jm_rotateRight_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_rotateRight_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_rotateRight_1)

    
(defn jm_handle_2 [this p_associatedAdvancedRTSGameLayer p_movementAngle]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_movementAngle (volatile! p_movementAngle)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_handle_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/math/NamedAngle;" 'jm_handle_2)

    
(defn jm_noRotation_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_noRotation_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_noRotation_1)

    
(defn jm_notOnPath_4 [this p_associatedAdvancedRTSGameLayer p_geographicMapCellHistory p_currentGeographicMapCellPosition p_pathList]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_currentGeographicMapCellPosition (volatile! p_currentGeographicMapCellPosition) l_pathList (volatile! p_pathList)]
        nil))
(JR/signature 'RTSLayerLogHelper :jm_notOnPath_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/util/BasicArrayList;" 'jm_notOnPath_4)



