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
;; package org.allbinary.media.graphics.geography.map.racetrack

(ns CustomMapGenerator (:require-macros [JR]))

(JR/register 'CustomMapGenerator 'CustomMapGeneratorBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :customMapArray nil)
  (JR/fdefault this :raceTrackGeographicMap nil)
  (JR/fdefault this :geographicMapCellTypeFactory nil)
  (JR/fdefault this :dropCellPositionHistory nil)
    (JR/fset this :dropCellPositionHistory (JR/scall 'DropCellPositionHistory :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_raceTrackGeographicMap]
  (let [ l_raceTrackGeographicMap (volatile! p_raceTrackGeographicMap) l_mapArray (volatile! nil) l_size2 (volatile! nil)]
    (CustomMapGeneratorBase/jinit_0 this) (jinitfields this)
        (JR/fset this :raceTrackGeographicMap @l_raceTrackGeographicMap)
        (JR/fset this :geographicMapCellTypeFactory (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getGeographicMapCellTypeFactory_0))
        (vreset! l_mapArray (JR/invoke (JR/invoke @l_raceTrackGeographicMap :jm_getRaceTrackData_0) :jm_getMapArray_0))
        (vreset! l_size2 (JR/alen (JR/aget* @l_mapArray 0)))
        (JR/fset this :customMapArray (JR/anew "INT" 2 (JR/alen @l_mapArray) @l_size2))
        (if (or (not (== (JR/alen @l_mapArray) (JR/alen (JR/fget this :customMapArray)))) (not (== (JR/alen (JR/aget* @l_mapArray 0)) (JR/alen (JR/aget* (JR/fget this :customMapArray) 0)))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Array Incorrect")))))
  this)

(defn jnew_1 [p_raceTrackGeographicMap ]
  (let [o (JR/alloc 'CustomMapGenerator)] (jinit_1 o p_raceTrackGeographicMap) o))

    
(defn jm_copyMapIntoCustomMap_0 [this]
  (let [ l_mapArray (volatile! nil) l_startIndex2 (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_mapArray (JR/invoke (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getRaceTrackData_0) :jm_getMapArray_0))
        (vreset! l_startIndex2 (int (JR/unchecked-subtract (JR/alen (JR/aget* @l_mapArray 0)) 1)))
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen @l_mapArray) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (do (vreset! l_index2 @l_startIndex2)
                (JR/jfor false false (>= @l_index2 0) (do (JR/vinc l_index2 -1 :int false))
                (JR/aset* (JR/aget* (JR/fget this :customMapArray) @l_index) @l_index2 (JR/invoke this :jm_getCustomType_3 @l_index2 @l_index (JR/aget* (JR/aget* @l_mapArray @l_index) @l_index2)))))))))

    
(defn jm_getCustomType_3 [this p_column p_row p_currentType]
  (let [ l_column (volatile! p_column) l_row (volatile! p_row) l_currentType (volatile! p_currentType) l_emptyType (volatile! nil) l_geographicMapCellPositionFactory (volatile! nil) l_cellPosition (volatile! nil) l_layer (volatile! nil) l_rtsLayer (volatile! nil)](JR/method
        (vreset! l_emptyType (JR/invoke (JR/fget this :geographicMapCellTypeFactory) :jm_getEmptyType_0))
        (vreset! l_geographicMapCellPositionFactory (JR/invoke (JR/fget this :raceTrackGeographicMap) :jm_getGeographicMapCellPositionFactory_0))
        (vreset! l_cellPosition (JR/invoke @l_geographicMapCellPositionFactory :jm_getAt_2 @l_column @l_row))
        (if (JR/invoke (JR/fget this :dropCellPositionHistory) :jm_isCellPositionWithDrop_1 @l_cellPosition)
            (do
            (vreset! l_layer (JR/invoke (JR/fget this :dropCellPositionHistory) :jm_getLayerInterface_1 @l_cellPosition))
            (if (JR/eq @l_layer (JR/sget 'AllBinaryLayer "NULL_ALLBINARY_LAYER"))
                (do
                (JR/jreturn @l_emptyType)))
            (vreset! l_rtsLayer @l_layer)
            (if (not (== (JR/invoke @l_rtsLayer :jm_getType_0) (JR/scall 'WaypointLayer :jm_getStaticType_0)))
                (do
                (JR/jreturn @l_emptyType)))))
        @l_currentType)))
(JR/signature 'CustomMapGenerator :jm_getCustomType_3 "III" 'jm_getCustomType_3)

    
(defn jm_getCustomMapArray_0 [this]
  (let []
        (JR/fget this :customMapArray)))



