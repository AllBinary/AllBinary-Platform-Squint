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
;; package org.allbinary.media.graphics.geography.map.topview

(ns BasicTopViewGeographicMapCellTypeFactory (:require-macros [JR]))

(JR/register 'BasicTopViewGeographicMapCellTypeFactory 'GeographicMapCellTypeFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :BLOCK_CELL_TYPE nil)
  (JR/fdefault this :OFF_MAP_CELL_TYPE nil)
  (JR/fdefault this :FLOOR_CELL_TYPE nil)
  (JR/fdefault this :DOOR_CELL_TYPE nil)
  (JR/fdefault this :STAIRS_UP_CELL_TYPE nil)
  (JR/fdefault this :STAIRS_DOWN_CELL_TYPE nil)
  (JR/fdefault this :OTHER_CELL_TYPE nil)
  (JR/fdefault this :maxTileId 0)
  this)

    
(defn jinit_2 [this p_tileTypeToTileIdsMap p_maxTileId]
  (let [ l_tileTypeToTileIdsMap (volatile! p_tileTypeToTileIdsMap) l_maxTileId (volatile! p_maxTileId) l_commonStrings (volatile! nil) l_basicTopViewGeographicMapStrings (volatile! nil) l_geographicMapCellTypeFactory (volatile! nil) l_geographicMapCellTypeArray (volatile! nil) l_type (volatile! nil) l_BLOCK_CELL_TYPE (volatile! nil) l_OFF_MAP_CELL_TYPE (volatile! nil) l_FLOOR_CELL_TYPE (volatile! nil) l_DOOR_CELL_TYPE (volatile! nil) l_STAIRS_UP_CELL_TYPE (volatile! nil) l_STAIRS_DOWN_CELL_TYPE (volatile! nil) l_OTHER_CELL_TYPE (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_idsWithTypeList (volatile! nil) l_key (volatile! nil) l_basicPlatormGeographicMapCellType (volatile! nil) l_index (volatile! nil)]
    (GeographicMapCellTypeFactory/jinit_0 this) (jinitfields this)
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :CONSTRUCTOR))
        (JR/fset this :maxTileId @l_maxTileId)
        (vreset! l_basicTopViewGeographicMapStrings (JR/scall 'BasicTopViewGeographicMapStrings :jm_getInstance_0))
        (vreset! l_geographicMapCellTypeFactory (JR/scall 'GeographicMapCellTypeFactory :jm_getInstance_0))
        (vreset! l_geographicMapCellTypeArray (JR/invoke @l_geographicMapCellTypeFactory :jm_getGeographicMapCellTypeArray_0))
        (vreset! l_type 0)
        (if (nil? (JR/aget* @l_geographicMapCellTypeArray @l_type))
            (do
            (RaceTrackGeographicMapCellType/jnew_4 (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :UNKNOWN) @l_type 999 0))
            (do
            nil))
        (vreset! l_BLOCK_CELL_TYPE (JR/scall 'BasicTopViewGeographicMapCellType :jm_createType_3 (JR/fget @l_basicTopViewGeographicMapStrings :DEFAULT) 1 1))
        (vreset! l_OFF_MAP_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_FLOOR_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_DOOR_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_STAIRS_UP_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_STAIRS_DOWN_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_OTHER_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_keyArray (JR/invoke (JR/scall 'HashtableUtil :jm_getInstance_0) :jm_getKeysAsArray_1 @l_tileTypeToTileIdsMap))
        (vreset! l_size (JR/alen @l_keyArray))
        (vreset! l_idsWithTypeList nil)
        (vreset! l_key nil)
        (vreset! l_basicPlatormGeographicMapCellType nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_key (JR/aget* @l_keyArray @l_index))
            (vreset! l_idsWithTypeList (JR/invoke @l_tileTypeToTileIdsMap :jm_get_1 @l_key))
            (if (JR/sequals @l_key (JR/fget @l_basicTopViewGeographicMapStrings :WALL))
                (do
                (vreset! l_basicPlatormGeographicMapCellType (BasicTopViewGeographicMapCellType/jnew_3 (JR/fget @l_basicTopViewGeographicMapStrings :WALL) @l_idsWithTypeList 1000))
                (vreset! l_BLOCK_CELL_TYPE @l_basicPlatormGeographicMapCellType))
                (if (JR/sequals @l_key (JR/fget @l_basicTopViewGeographicMapStrings :OFF_MAP))
                (do
                (vreset! l_basicPlatormGeographicMapCellType (BasicTopViewGeographicMapCellType/jnew_3 (JR/fget @l_basicTopViewGeographicMapStrings :OFF_MAP) @l_idsWithTypeList 1001))
                (vreset! l_OFF_MAP_CELL_TYPE @l_basicPlatormGeographicMapCellType))
                (if (JR/sequals @l_key (JR/fget @l_basicTopViewGeographicMapStrings :FLOOR))
                (do
                (vreset! l_basicPlatormGeographicMapCellType (BasicTopViewGeographicMapCellType/jnew_3 (JR/fget @l_basicTopViewGeographicMapStrings :FLOOR) @l_idsWithTypeList 1))
                (vreset! l_FLOOR_CELL_TYPE @l_basicPlatormGeographicMapCellType))
                (if (JR/sequals @l_key (JR/fget @l_basicTopViewGeographicMapStrings :DOOR))
                (do
                (vreset! l_basicPlatormGeographicMapCellType (BasicTopViewGeographicMapCellType/jnew_3 (JR/fget @l_basicTopViewGeographicMapStrings :DOOR) @l_idsWithTypeList 1))
                (vreset! l_DOOR_CELL_TYPE @l_basicPlatormGeographicMapCellType))
                (if (JR/sequals @l_key (JR/fget @l_basicTopViewGeographicMapStrings :STAIRS_UP))
                (do
                (vreset! l_basicPlatormGeographicMapCellType (BasicTopViewGeographicMapCellType/jnew_3 (JR/fget @l_basicTopViewGeographicMapStrings :STAIRS_UP) @l_idsWithTypeList 1))
                (vreset! l_STAIRS_UP_CELL_TYPE @l_basicPlatormGeographicMapCellType))
                (if (JR/sequals @l_key (JR/fget @l_basicTopViewGeographicMapStrings :STAIRS_DOWN))
                (do
                (vreset! l_basicPlatormGeographicMapCellType (BasicTopViewGeographicMapCellType/jnew_3 (JR/fget @l_basicTopViewGeographicMapStrings :STAIRS_DOWN) @l_idsWithTypeList 1))
                (vreset! l_STAIRS_DOWN_CELL_TYPE @l_basicPlatormGeographicMapCellType))
                (if (JR/sequals @l_key (JR/fget @l_basicTopViewGeographicMapStrings :OTHER))
                (do
                (vreset! l_basicPlatormGeographicMapCellType (BasicTopViewGeographicMapCellType/jnew_3 (JR/fget @l_basicTopViewGeographicMapStrings :OTHER) @l_idsWithTypeList 1))
                (vreset! l_OTHER_CELL_TYPE @l_basicPlatormGeographicMapCellType)))))))))))
        (JR/fset this :BLOCK_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (JR/fset this :OFF_MAP_CELL_TYPE @l_OFF_MAP_CELL_TYPE)
        (JR/fset this :FLOOR_CELL_TYPE @l_FLOOR_CELL_TYPE)
        (JR/fset this :DOOR_CELL_TYPE @l_DOOR_CELL_TYPE)
        (JR/fset this :STAIRS_UP_CELL_TYPE @l_STAIRS_UP_CELL_TYPE)
        (JR/fset this :STAIRS_DOWN_CELL_TYPE @l_STAIRS_DOWN_CELL_TYPE)
        (JR/fset this :OTHER_CELL_TYPE @l_OTHER_CELL_TYPE)
        (vreset! l_type (int (JR/unchecked-subtract (JR/fget this :maxTileId) 1)))
        (if (nil? (JR/aget* @l_geographicMapCellTypeArray @l_type))
            (do
            (RaceTrackGeographicMapCellType/jnew_4 (JR/fget @l_commonStrings :START) @l_type 1 0))
            (do
            nil))
        (vreset! l_type (int (JR/unchecked-subtract (JR/fget this :maxTileId) 2)))
        (if (nil? (JR/aget* @l_geographicMapCellTypeArray @l_type))
            (do
            (RaceTrackGeographicMapCellType/jnew_4 (JR/fget @l_commonStrings :START) @l_type 1 0))
            (do
            nil)))
  this)

(defn jnew_2 [p_tileTypeToTileIdsMap p_maxTileId ]
  (let [o (JR/alloc 'BasicTopViewGeographicMapCellTypeFactory)] (jinit_2 o p_tileTypeToTileIdsMap p_maxTileId) o))

    
(defn jm_getStartType_0 [this]
  (let []
        (int (JR/unchecked-subtract (JR/fget this :maxTileId) 1))))

    
(defn jm_getEndType_0 [this]
  (let []
        (int (JR/unchecked-subtract (JR/fget this :maxTileId) 2))))

    
(defn jm_getEmptyType_0 [this]
  (let []
        (JR/i32 (JR/aget* (JR/invoke (JR/fget this :FLOOR_CELL_TYPE) :jm_getTypes_0) 0))))

    
(defn jm_isPath_1 [this p_cellType]
  (let [ l_cellType (volatile! p_cellType)](JR/method
        (if (JR/invoke (JR/fget this :FLOOR_CELL_TYPE) :jm_isType_1 @l_cellType)
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'BasicTopViewGeographicMapCellTypeFactory :jm_isPath_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_isPath_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "key: WALL/BLOCK_CELL_TYPE: ") :jm_append_1 (JR/to-string-of (JR/fget this :BLOCK_CELL_TYPE))) :jm_append_1 "key: FLOOR_CELL_TYPE: ") :jm_append_1 (JR/to-string-of (JR/fget this :FLOOR_CELL_TYPE))) :jm_append_1 "key: OTHER_CELL_TYPE: ") :jm_append_1 (JR/to-string-of (JR/fget this :OTHER_CELL_TYPE))) :jm_append_1 "key: OFF_MAP_CELL_TYPE: ") :jm_append_1 (JR/to-string-of (JR/fget this :OFF_MAP_CELL_TYPE))) :jm_append_1 "key: DOOR_CELL_TYPE: ") :jm_append_1 (JR/to-string-of (JR/fget this :DOOR_CELL_TYPE))) :jm_append_1 "key: STAIRS_DOWN_CELL_TYPE: ") :jm_append_1 (JR/to-string-of (JR/fget this :STAIRS_DOWN_CELL_TYPE))) :jm_append_1 "key: STAIRS_UP_CELL_TYPE: ") :jm_append_1 (JR/to-string-of (JR/fget this :STAIRS_UP_CELL_TYPE))))))



