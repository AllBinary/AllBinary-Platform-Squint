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
;; package org.allbinary.media.graphics.geography.map

(ns SimpleGeographicMap (:require-macros [JR]))

(JR/register 'SimpleGeographicMap nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :cellTypeIdToGeographicMapCellType nil)
  (JR/fdefault this :tiledLayer nil)
  (JR/fdefault this :foregroundBasicColor nil)
  (JR/fdefault this :backgroundBasicColor nil)
  (JR/fdefault this :geographicMapCellTypeFactory nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :foregroundBasicColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :NULL_COLOR))
    (JR/fset this :backgroundBasicColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :NULL_COLOR))
    (JR/fset this :geographicMapCellTypeFactory (JR/scall 'GeographicMapCellTypeFactory :jm_getInstance_0))
  this)

    
(defn jinit_6 [this p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor]
  (let [ l_id (volatile! p_id) l_name (volatile! p_name) l_cellTypeIdToGeographicMapCellType (volatile! p_cellTypeIdToGeographicMapCellType) l_tiledLayer (volatile! p_tiledLayer) l_foregroundBasicColor (volatile! p_foregroundBasicColor) l_backgroundBasicColor (volatile! p_backgroundBasicColor)]
    nil (jinitfields this)
        (JR/fset this :id @l_id)
        (JR/fset this :name @l_name)
        (JR/fset this :cellTypeIdToGeographicMapCellType @l_cellTypeIdToGeographicMapCellType)
        (JR/fset this :tiledLayer @l_tiledLayer)
        (JR/invoke this :jm_setBackgroundBasicColor_1 @l_backgroundBasicColor)
        (JR/invoke this :jm_setForegroundBasicColor_1 @l_foregroundBasicColor))
  this)

(defn jnew_6 [p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor ]
  (let [o (JR/alloc 'SimpleGeographicMap)] (jinit_6 o p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor) o))

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_reset_0 [this]
  (let []
        nil))

    
(defn jm_getAllBinaryTiledLayer_0 [this]
  (let []
        (JR/fget this :tiledLayer)))

    
(defn jm_getCellTypeAt_1 [this p_cellPosition]
  (let [ l_cellPosition (volatile! p_cellPosition) l_i_column (volatile! nil) l_i_row (volatile! nil) l_cellTypeId (volatile! nil)]
        (vreset! l_i_column (JR/invoke @l_cellPosition :jm_getColumn_0))
        (vreset! l_i_row (JR/invoke @l_cellPosition :jm_getRow_0))
        (vreset! l_cellTypeId (JR/invoke (JR/fget this :tiledLayer) :jm_getCell_2 @l_i_column @l_i_row))
        (if (< @l_cellTypeId 0)
            (do
            (vreset! l_cellTypeId (JR/invoke (JR/fget this :tiledLayer) :jm_getAnimatedTile_1 @l_cellTypeId))))
        (JR/invoke (JR/fget this :geographicMapCellTypeFactory) :jm_get_1 (JR/aget* (JR/fget this :cellTypeIdToGeographicMapCellType) @l_cellTypeId))))
(JR/signature 'SimpleGeographicMap :jm_getCellTypeAt_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellTypeAt_1)

    
(defn jm_getCellTypeFromMapCellTypeInt_1 [this p_cellTypeId]
  (let [ l_cellTypeId (volatile! p_cellTypeId)]
        (JR/i32 (JR/aget* (JR/fget this :cellTypeIdToGeographicMapCellType) @l_cellTypeId))))
(JR/signature 'SimpleGeographicMap :jm_getCellTypeFromMapCellTypeInt_1 "I" 'jm_getCellTypeFromMapCellTypeInt_1)

    
(defn jm_getForegroundBasicColor_0 [this]
  (let []
        (JR/fget this :foregroundBasicColor)))

    
(defn jm_setForegroundBasicColor_1 [this p_foregroundBasicColor]
  (let [ l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
        (JR/fset this :foregroundBasicColor @l_foregroundBasicColor)))
(JR/signature 'SimpleGeographicMap :jm_setForegroundBasicColor_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setForegroundBasicColor_1)

    
(defn jm_getBackgroundBasicColor_0 [this]
  (let []
        (JR/fget this :backgroundBasicColor)))

    
(defn jm_setBackgroundBasicColor_1 [this p_backgroundBasicColor]
  (let [ l_backgroundBasicColor (volatile! p_backgroundBasicColor)]
        (JR/fset this :backgroundBasicColor @l_backgroundBasicColor)))
(JR/signature 'SimpleGeographicMap :jm_setBackgroundBasicColor_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBackgroundBasicColor_1)



