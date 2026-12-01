;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.game.ai.path

(ns BasicAIProcessor (:require-macros [JR]))

(JR/register 'BasicAIProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :geographicMapCellHistory nil)
  (JR/fdefault this :geographicMapCellPositionBasicArrayList nil)
  (JR/fdefault this :geographicMapCellPathHistoryInfo nil)
  (JR/fdefault this :basicAI nil)
  (JR/fdefault this :geographicMapDirectionUtil nil)
    (JR/fset this :geographicMapDirectionUtil (JR/scall 'GeographicMapDirectionUtil :jm_getInstance_0))
  this)

    
(defn jinit_6 [this p_name p_geographicMapCellHistory p_geographicMapCellPathHistoryInfo p_chosenPathList p_angleInfo p_seed]
  (let [ l_name (volatile! p_name) l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_geographicMapCellPathHistoryInfo (volatile! p_geographicMapCellPathHistoryInfo) l_chosenPathList (volatile! p_chosenPathList) l_angleInfo (volatile! p_angleInfo) l_seed (volatile! p_seed)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :geographicMapCellHistory @l_geographicMapCellHistory)
        (JR/fset this :geographicMapCellPositionBasicArrayList @l_chosenPathList)
        (JR/fset this :geographicMapCellPathHistoryInfo @l_geographicMapCellPathHistoryInfo)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/invoke this :jm_setNewPath_2 @l_geographicMapCellHistory @l_chosenPathList)
        (JR/fset this :basicAI (BasicDirectionAIHelper/jnew_2 (JR/invoke this :jm_getName_0) @l_angleInfo)))
  this)

(defn jnew_6 [p_name p_geographicMapCellHistory p_geographicMapCellPathHistoryInfo p_chosenPathList p_angleInfo p_seed ]
  (let [o (JR/alloc 'BasicAIProcessor)] (jinit_6 o p_name p_geographicMapCellHistory p_geographicMapCellPathHistoryInfo p_chosenPathList p_angleInfo p_seed) o))

    
(defn jm_setNewPath_2 [this p_geographicMapCellHistory p_chosenPathList]
  (let [ l_geographicMapCellHistory (volatile! p_geographicMapCellHistory) l_chosenPathList (volatile! p_chosenPathList)]
        (JR/invoke this :jm_setGeographicMapCellHistory_1 @l_geographicMapCellHistory)
        (JR/fset this :geographicMapCellPositionBasicArrayList @l_chosenPathList)
        (JR/invoke this :jm_init_0)))
(JR/signature 'BasicAIProcessor :jm_setNewPath_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;Lorg/allbinary/util/BasicArrayList;" 'jm_setNewPath_2)

    
(defn jm_init_0 [this]
  (let []
        (JR/fset this :geographicMapCellPathHistoryInfo (GeographicMapCellPathHistoryInfo/jnew_0))
        (JR/invoke (JR/fget this :geographicMapCellPathHistoryInfo) :jm_setPreviousOnPathGeographicMapCellPosition_1 (JR/invoke (JR/fget this :geographicMapCellPositionBasicArrayList) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :geographicMapCellPositionBasicArrayList) :jm_size_0) 1))))
        (JR/invoke (JR/fget this :geographicMapCellPathHistoryInfo) :jm_setNextOnPathGeographicMapCellPosition_1 (JR/invoke (JR/fget this :geographicMapCellPositionBasicArrayList) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :geographicMapCellPositionBasicArrayList) :jm_size_0) 1))))
        (JR/invoke this :jm_update_0)))

    
(defn jm_goTowardNextChosenOnPathPosition_1 [this p_currentGeographicMapCellPosition]
  (let [ l_currentGeographicMapCellPosition (volatile! p_currentGeographicMapCellPosition) l_keyDirection (volatile! nil) l_goToGeographicMapCellPosition (volatile! nil) l_geographicMapDirectionData (volatile! nil)]
        (vreset! l_keyDirection (int (JR/unchecked-negate (JR/c2i 1))))
        (vreset! l_goToGeographicMapCellPosition (JR/invoke (JR/fget this :geographicMapCellPathHistoryInfo) :jm_getNextChosenOnPathGeographicMapCellPosition_0))
        (vreset! l_geographicMapDirectionData (JR/invoke (JR/fget this :geographicMapDirectionUtil) :jm_getDirectionFromCellPositionToAdjacentCellPosition_2 @l_currentGeographicMapCellPosition @l_goToGeographicMapCellPosition))
        (if (JR/eq @l_geographicMapDirectionData (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :NOT_BORDERED_WITH))
            (do
            (vreset! l_geographicMapDirectionData (JR/invoke (JR/fget this :geographicMapDirectionUtil) :jm_getDirectionFromCellPositionToCellPosition_2 @l_currentGeographicMapCellPosition @l_goToGeographicMapCellPosition))))
        (vreset! l_keyDirection (JR/invoke (JR/fget this :basicAI) :jm_getAIKeyPressedFromDirection_1 @l_geographicMapDirectionData))
        @l_keyDirection))
(JR/signature 'BasicAIProcessor :jm_goTowardNextChosenOnPathPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_goTowardNextChosenOnPathPosition_1)

    
(defn jm_update_0 [this]
  (let []
        (JR/invoke (JR/fget this :geographicMapCellPathHistoryInfo) :jm_setNextUnvisitedOnPathGeographicMapCellPosition_1 (JR/invoke (JR/invoke this :jm_getGeographicMapCellHistory_0) :jm_getFirstUnvisited_0))
        (JR/invoke (JR/fget this :geographicMapCellPathHistoryInfo) :jm_setNextChosenOnPathGeographicMapCellPosition_1 (JR/invoke (JR/fget this :geographicMapCellPathHistoryInfo) :jm_getNextUnvisitedOnPathGeographicMapCellPosition_0))))

    
(defn jm_processAI_2 [this p_myManager p_currentGeographicMapCellPosition]
  (let [ l_myManager (volatile! p_myManager) l_currentGeographicMapCellPosition (volatile! p_currentGeographicMapCellPosition) l_keyDirection (volatile! nil)]
        (vreset! l_keyDirection (int (JR/unchecked-negate (JR/c2i 1))))
        (if (JR/invoke (JR/fget this :geographicMapCellPositionBasicArrayList) :jm_contains_1 @l_currentGeographicMapCellPosition)
            (do
            (JR/invoke this :jm_update_0)
            (vreset! l_keyDirection (JR/invoke this :jm_goTowardNextChosenOnPathPosition_1 @l_currentGeographicMapCellPosition))
            (JR/invoke (JR/fget this :geographicMapCellPathHistoryInfo) :jm_setPreviousOnPathGeographicMapCellPosition_1 @l_currentGeographicMapCellPosition))
            (do
            (vreset! l_keyDirection (JR/invoke this :jm_goTowardNextChosenOnPathPosition_1 @l_currentGeographicMapCellPosition))))
        @l_keyDirection))
(JR/signature 'BasicAIProcessor :jm_processAI_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_processAI_2)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'BasicAIProcessor :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_getGeographicMapCellPathHistoryInfo_0 [this]
  (let []
        (JR/fget this :geographicMapCellPathHistoryInfo)))

    
(defn jm_setGeographicMapCellPathHistoryInfo_1 [this p_geographicMapCellPathHistoryInfo]
  (let [ l_geographicMapCellPathHistoryInfo (volatile! p_geographicMapCellPathHistoryInfo)]
        (JR/fset this :geographicMapCellPathHistoryInfo @l_geographicMapCellPathHistoryInfo)))
(JR/signature 'BasicAIProcessor :jm_setGeographicMapCellPathHistoryInfo_1 "Lorg/allbinary/media/graphics/geography/pathfinding/GeographicMapCellPathHistoryInfo;" 'jm_setGeographicMapCellPathHistoryInfo_1)

    
(defn jm_getGeographicMapCellHistory_0 [this]
  (let []
        (JR/fget this :geographicMapCellHistory)))

    
(defn jm_setGeographicMapCellHistory_1 [this p_geographicMapCellHistory]
  (let [ l_geographicMapCellHistory (volatile! p_geographicMapCellHistory)]
        (JR/fset this :geographicMapCellHistory @l_geographicMapCellHistory)))
(JR/signature 'BasicAIProcessor :jm_setGeographicMapCellHistory_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellHistory;" 'jm_setGeographicMapCellHistory_1)



