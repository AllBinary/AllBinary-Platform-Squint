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

(ns RTSLayerSelectedLogHelper (:require-macros [JR]))

(JR/register 'RTSLayerSelectedLogHelper 'RTSLayerLogHelper '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (RTSLayerSelectedLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :positionStrings nil)
  (JR/fdefault this :TRACKTO_TURNTO nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :positionStrings (JR/scall 'PositionStrings :jm_getInstance_0))
    (JR/fset this :TRACKTO_TURNTO "trackTo:turnTo")
  this)

(defn jinit_0 [this]
  (RTSLayerLogHelper/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RTSLayerSelectedLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RTSLayerSelectedLogHelper/jstatic_instanceC)))

    
(defn jm_setClosestGeographicMapCellHistory_2 [this p_associatedAdvancedRTSGameLayer p_pathsList]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_pathsList (volatile! p_pathsList) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_pathsList :jm_size_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " -> ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_pathsList))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: setClosestGeographicMapCellHistory")))
(JR/signature 'RTSLayerSelectedLogHelper :jm_setClosestGeographicMapCellHistory_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/util/BasicArrayList;" 'jm_setClosestGeographicMapCellHistory_2)

    
(defn jm_trackTo_5 [this p_associatedAdvancedRTSGameLayer p_nextUnvisitedPathGeographicMapCellPosition p_dx p_dy p_reason]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_nextUnvisitedPathGeographicMapCellPosition (volatile! p_nextUnvisitedPathGeographicMapCellPosition) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_reason (volatile! p_reason) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_nextUnvisitedPathGeographicMapCellPosition))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DX_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dx)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DY_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dy)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_reason)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selected: trackTo")))
(JR/signature 'RTSLayerSelectedLogHelper :jm_trackTo_5 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;IILjava/lang/String;" 'jm_trackTo_5)

    
(defn jm_turnTo_8 [this p_associatedAdvancedRTSGameLayer p_dx p_dy p_angleInfo p_angle p_movementAngle p_evading p_targetAngle]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_angleInfo (volatile! p_angleInfo) l_angle (volatile! p_angle) l_movementAngle (volatile! p_movementAngle) l_evading (volatile! p_evading) l_targetAngle (volatile! p_targetAngle) l_stringBuffer (volatile! nil) l_angleIncrement (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " steering - ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DX_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dx)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :positionStrings) :DY_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_dy)
        (JR/invoke @l_stringBuffer :jm_append_1 " angle: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_angle)
        (JR/invoke @l_stringBuffer :jm_append_1 " movementAngle: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_movementAngle :name))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :FORWARD_SLASH))
        (JR/invoke @l_stringBuffer :jm_appendshort_1 (JR/invoke @l_movementAngle :jm_getValue_0))
        (if (some? @l_angleInfo)
            (do
            (vreset! l_angleIncrement (JR/invoke (JR/invoke @l_angleInfo :jm_getAngleIncrementInfo_0) :jm_getAngleIncrement_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " angleIncrement: ")
            (JR/invoke @l_stringBuffer :jm_appendshort_1 @l_angleIncrement)))
        (JR/invoke @l_stringBuffer :jm_append_1 " Evading: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 @l_evading)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_turnTo_8 "Lorg/allbinary/game/layer/PathFindingLayerInterface;IILorg/allbinary/math/AngleInfo;ILorg/allbinary/math/NamedAngle;ZI" 'jm_turnTo_8)

    
(defn jm_doneMoving_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - done moving 0,0")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_doneMoving_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_doneMoving_1)

    
(defn jm_closeEnough_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - close enough")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_closeEnough_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_closeEnough_1)

    
(defn jm_movingLeft_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - allow movingLeft")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_movingLeft_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingLeft_1)

    
(defn jm_movingRight_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - allow movingRight")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_movingRight_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingRight_1)

    
(defn jm_movingUp_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - allow movingUp")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_movingUp_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingUp_1)

    
(defn jm_movingDown_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - allow movingDown")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_movingDown_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_movingDown_1)

    
(defn jm_currentMoveEnded_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - correct angle, but movement not needed for current deltas so reseting movement angle")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_currentMoveEnded_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_currentMoveEnded_1)

    
(defn jm_evade_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - evade")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_evade_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_evade_1)

    
(defn jm_rotateLeft_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - rotating left")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_rotateLeft_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_rotateLeft_1)

    
(defn jm_rotateRight_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - rotating right")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_rotateRight_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_rotateRight_1)

    
(defn jm_handle_2 [this p_associatedAdvancedRTSGameLayer p_movementAngle]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_movementAngle (volatile! p_movementAngle)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - movementAngle: ") :jm_append_1 (JR/fget @l_movementAngle :name)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :FORWARD_SLASH)) :jm_appendshort_1 (JR/invoke @l_movementAngle :jm_getValue_0))) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_handle_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/math/NamedAngle;" 'jm_handle_2)

    
(defn jm_noRotation_1 [this p_associatedAdvancedRTSGameLayer]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 " steering - Do not rotate")) this (JR/fget this :TRACKTO_TURNTO))))
(JR/signature 'RTSLayerSelectedLogHelper :jm_noRotation_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_noRotation_1)

    
(defn jm_notOnPath_4 [this p_associatedAdvancedRTSGameLayer p_geographicMapCellHistory p_currentGeographicMapCellPosition p_pathList]
  (let [ l_associatedAdvancedRTSGameLayer (volatile! p_associatedAdvancedRTSGameLayer) l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_currentGeographicMapCellPosition (volatile! p_currentGeographicMapCellPosition) l_pathList (volatile! p_pathList) l_stringUtil (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_associatedAdvancedRTSGameLayer :jm_getName_0)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_appendint_1 (JR/invoke @l_geographicMapCellHistory :jm_getTotalVisited_0)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 @l_currentGeographicMapCellPosition)) :jm_append_1 " - trying to move but not on path: ") :jm_append_1 (JR/invoke @l_stringUtil :jm_toString_1 @l_pathList))) this "turnTo")))
(JR/signature 'RTSLayerSelectedLogHelper :jm_notOnPath_4 "Lorg/allbinary/game/layer/PathFindingLayerInterface;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/util/BasicArrayList;" 'jm_notOnPath_4)



