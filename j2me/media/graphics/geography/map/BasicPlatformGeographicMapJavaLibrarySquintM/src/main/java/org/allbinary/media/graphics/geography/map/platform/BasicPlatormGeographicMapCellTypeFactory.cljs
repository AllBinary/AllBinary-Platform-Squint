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
;; package org.allbinary.media.graphics.geography.map.platform

(ns BasicPlatormGeographicMapCellTypeFactory (:require-macros [JR]))

(JR/register 'BasicPlatormGeographicMapCellTypeFactory 'GeographicMapCellTypeFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :enumerationUtil nil)
  (JR/fdefault this :BLOCK_CELL_TYPE nil)
  (JR/fdefault this :JUMP_THRU_CELL_TYPE nil)
  (JR/fdefault this :LADDER_CELL_TYPE nil)
  (JR/fdefault this :maxTileId 0)
    (JR/fset this :enumerationUtil (JR/scall 'EnumerationUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_tileTypeToTileIdsMap p_maxTileId]
  (let [ l_tileTypeToTileIdsMap (volatile! p_tileTypeToTileIdsMap) l_maxTileId (volatile! p_maxTileId) l_commonStrings (volatile! nil) l_BLOCK_CELL_TYPE (volatile! nil) l_JUMP_THRU_CELL_TYPE (volatile! nil) l_LADDER_CELL_TYPE (volatile! nil) l_PLATFORM (volatile! nil) l_JUMP_TRHU (volatile! nil) l_LADDER (volatile! nil) l_enumeration (volatile! nil) l_idsWithTypeList (volatile! nil) l_key (volatile! nil) l_basicPlatormGeographicMapCellType (volatile! nil)]
    (GeographicMapCellTypeFactory/jinit_0 this) (jinitfields this)
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :INIT))
        (JR/fset this :maxTileId @l_maxTileId)
        (GeographicMapCellType/jnew_2 0 0)
        (vreset! l_BLOCK_CELL_TYPE (JR/scall 'BasicPlatormGeographicMapCellType :jm_createType_1 1))
        (vreset! l_JUMP_THRU_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_LADDER_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (vreset! l_PLATFORM "Platform")
        (vreset! l_JUMP_TRHU "JumpThru")
        (vreset! l_LADDER "Ladder")
        (vreset! l_enumeration (JR/invoke @l_tileTypeToTileIdsMap :jm_keys_0))
        (vreset! l_idsWithTypeList nil)
        (vreset! l_key nil)
        (vreset! l_basicPlatormGeographicMapCellType nil)
        (JR/jwhile false false (JR/invoke (JR/fget this :enumerationUtil) :jm_hasMoreElements_1 @l_enumeration)
            (vreset! l_key (JR/invoke (JR/fget this :enumerationUtil) :jm_nextElement_1 @l_enumeration))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_key this (JR/fget @l_commonStrings :INIT))
            (vreset! l_idsWithTypeList (JR/invoke @l_tileTypeToTileIdsMap :jm_get_1 @l_key))
            (vreset! l_basicPlatormGeographicMapCellType (BasicPlatormGeographicMapCellType/jnew_1 @l_idsWithTypeList))
            (if (JR/sequals @l_key @l_PLATFORM)
                (do
                (vreset! l_BLOCK_CELL_TYPE @l_basicPlatormGeographicMapCellType)))
            (if (JR/sequals @l_key @l_JUMP_TRHU)
                (do
                (vreset! l_JUMP_THRU_CELL_TYPE @l_basicPlatormGeographicMapCellType)))
            (if (JR/sequals @l_key @l_LADDER)
                (do
                (vreset! l_LADDER_CELL_TYPE @l_basicPlatormGeographicMapCellType))))
        (JR/fset this :BLOCK_CELL_TYPE @l_BLOCK_CELL_TYPE)
        (JR/fset this :JUMP_THRU_CELL_TYPE @l_JUMP_THRU_CELL_TYPE)
        (JR/fset this :LADDER_CELL_TYPE @l_LADDER_CELL_TYPE)
        (GeographicMapCellType/jnew_2 (int (JR/unchecked-subtract (JR/fget this :maxTileId) 1)) 0)
        (GeographicMapCellType/jnew_2 (int (JR/unchecked-subtract (JR/fget this :maxTileId) 2)) 0))
  this)

(defn jnew_2 [p_tileTypeToTileIdsMap p_maxTileId ]
  (let [o (JR/alloc 'BasicPlatormGeographicMapCellTypeFactory)] (jinit_2 o p_tileTypeToTileIdsMap p_maxTileId) o))

    
(defn jm_getStartType_0 [this]
  (let []
        (int (JR/unchecked-subtract (JR/fget this :maxTileId) 1))))

    
(defn jm_getEndType_0 [this]
  (let []
        (int (JR/unchecked-subtract (JR/fget this :maxTileId) 2))))

    
(defn jm_getEmptyType_0 [this]
  (let []
        0))

    
(defn jm_isPath_1 [this p_cellType]
  (let [ l_cellType (volatile! p_cellType)](JR/method
        (if (== (JR/invoke @l_cellType :jm_getType_0) 0)
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'BasicPlatormGeographicMapCellTypeFactory :jm_isPath_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_isPath_1)



