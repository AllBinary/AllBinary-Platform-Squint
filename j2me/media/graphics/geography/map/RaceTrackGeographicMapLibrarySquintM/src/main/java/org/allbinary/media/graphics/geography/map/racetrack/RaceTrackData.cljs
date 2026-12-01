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
;; package org.allbinary.media.graphics.geography.map.racetrack

(ns RaceTrackData (:require-macros [JR]))

(JR/register 'RaceTrackData nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :tileSetImage nil)
  (JR/fdefault this :miniTileSetImage nil)
  (JR/fdefault this :cellWidth 0)
  (JR/fdefault this :cellHeight 0)
  (JR/fdefault this :miniCellWidth 0)
  (JR/fdefault this :miniCellHeight 0)
  (JR/fdefault this :mapArray nil)
  (JR/fdefault this :cellTypeIdToGeographicMapCellTypeArray nil)
  (JR/fdefault this :NO_OVER_PASSES_ARRAY nil)
  (JR/fdefault this :overPassGeographicMapCellPositionArray nil)
  (JR/fdefault this :id nil)
    (JR/fset this :tileSetImage (JR/sget 'NullImage "NULL_IMAGE"))
    (JR/fset this :miniTileSetImage (JR/sget 'NullImage "NULL_IMAGE"))
    (JR/fset this :cellWidth 0)
    (JR/fset this :cellHeight 0)
    (JR/fset this :miniCellWidth 0)
    (JR/fset this :miniCellHeight 0)
    (JR/fset this :mapArray (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_INT_ARRAY_ARRAY))
    (JR/fset this :cellTypeIdToGeographicMapCellTypeArray (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_INT_ARRAY))
    (JR/fset this :NO_OVER_PASSES_ARRAY (JR/anew "Object" 1 0))
    (JR/fset this :overPassGeographicMapCellPositionArray (JR/fget this :NO_OVER_PASSES_ARRAY))
  this)

    
(defn jinit_7 [this p_id p_cellWidth p_cellHeight p_miniCellWidth p_miniCellHeight p_cellTypeIdToGeographicMapCellTypeArray p_mapArray]
  (let [ l_id (volatile! p_id) l_cellWidth (volatile! p_cellWidth) l_cellHeight (volatile! p_cellHeight) l_miniCellWidth (volatile! p_miniCellWidth) l_miniCellHeight (volatile! p_miniCellHeight) l_cellTypeIdToGeographicMapCellTypeArray (volatile! p_cellTypeIdToGeographicMapCellTypeArray) l_mapArray (volatile! p_mapArray)]
    nil (jinitfields this)
        (JR/fset this :id @l_id)
        (JR/fset this :cellWidth @l_cellWidth)
        (JR/fset this :cellHeight @l_cellHeight)
        (JR/fset this :miniCellWidth @l_miniCellWidth)
        (JR/fset this :miniCellHeight @l_miniCellHeight)
        (JR/fset this :mapArray @l_mapArray)
        (JR/fset this :cellTypeIdToGeographicMapCellTypeArray @l_cellTypeIdToGeographicMapCellTypeArray))
  this)

(defn jnew_7 [p_id p_cellWidth p_cellHeight p_miniCellWidth p_miniCellHeight p_cellTypeIdToGeographicMapCellTypeArray p_mapArray ]
  (let [o (JR/alloc 'RaceTrackData)] (jinit_7 o p_id p_cellWidth p_cellHeight p_miniCellWidth p_miniCellHeight p_cellTypeIdToGeographicMapCellTypeArray p_mapArray) o))

    
(defn jm_setMapArray_1 [this p_mapArray]
  (let [ l_mapArray (volatile! p_mapArray)]
        (JR/fset this :mapArray @l_mapArray)))
(JR/signature 'RaceTrackData :jm_setMapArray_1 "[[I" 'jm_setMapArray_1)

    
(defn jm_getMapArray_0 [this]
  (let []
        (JR/fget this :mapArray)))

    
(defn jm_setCellTypeIdToGeographicMapCellTypeArray_1 [this p_cellTypeIdToGeographicMapCellTypeArray]
  (let [ l_cellTypeIdToGeographicMapCellTypeArray (volatile! p_cellTypeIdToGeographicMapCellTypeArray)]
        (JR/fset this :cellTypeIdToGeographicMapCellTypeArray @l_cellTypeIdToGeographicMapCellTypeArray)))
(JR/signature 'RaceTrackData :jm_setCellTypeIdToGeographicMapCellTypeArray_1 "[I" 'jm_setCellTypeIdToGeographicMapCellTypeArray_1)

    
(defn jm_getCellTypeIdToGeographicMapCellTypeArray_0 [this]
  (let []
        (JR/fget this :cellTypeIdToGeographicMapCellTypeArray)))

    
(defn jm_setCellWidth_1 [this p_cellWidth]
  (let [ l_cellWidth (volatile! p_cellWidth)]
        (JR/fset this :cellWidth @l_cellWidth)))
(JR/signature 'RaceTrackData :jm_setCellWidth_1 "I" 'jm_setCellWidth_1)

    
(defn jm_getCellWidth_0 [this]
  (let []
        (JR/fget this :cellWidth)))

    
(defn jm_setCellHeight_1 [this p_cellHeight]
  (let [ l_cellHeight (volatile! p_cellHeight)]
        (JR/fset this :cellHeight @l_cellHeight)))
(JR/signature 'RaceTrackData :jm_setCellHeight_1 "I" 'jm_setCellHeight_1)

    
(defn jm_getCellHeight_0 [this]
  (let []
        (JR/fget this :cellHeight)))

    
(defn jm_getOverPassGeographicMapCellPositionArray_0 [this]
  (let []
        (JR/fget this :overPassGeographicMapCellPositionArray)))

    
(defn jm_setOverPassGeographicMapCellPositionArray_1 [this p_overPassGeographicMapCellPositionArray]
  (let [ l_overPassGeographicMapCellPositionArray (volatile! p_overPassGeographicMapCellPositionArray)]
        (JR/fset this :overPassGeographicMapCellPositionArray @l_overPassGeographicMapCellPositionArray)))
(JR/signature 'RaceTrackData :jm_setOverPassGeographicMapCellPositionArray_1 "[Lorg/allbinary/graphics/CellPosition;" 'jm_setOverPassGeographicMapCellPositionArray_1)

    
(defn jm_getTileSetImage_0 [this]
  (let []
        (JR/fget this :tileSetImage)))

    
(defn jm_setTileSetImage_1 [this p_tileSetImage]
  (let [ l_tileSetImage (volatile! p_tileSetImage)]
        (JR/fset this :tileSetImage @l_tileSetImage)))
(JR/signature 'RaceTrackData :jm_setTileSetImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_setTileSetImage_1)

    
(defn jm_getMiniTileSetImage_0 [this]
  (let []
        (JR/fget this :miniTileSetImage)))

    
(defn jm_setMiniTileSetImage_1 [this p_miniTileSetImage]
  (let [ l_miniTileSetImage (volatile! p_miniTileSetImage)]
        (JR/fset this :miniTileSetImage @l_miniTileSetImage)))
(JR/signature 'RaceTrackData :jm_setMiniTileSetImage_1 "Ljavax/microedition/lcdui/Image;" 'jm_setMiniTileSetImage_1)

    
(defn jm_getMiniCellWidth_0 [this]
  (let []
        (JR/fget this :miniCellWidth)))

    
(defn jm_setMiniCellWidth_1 [this p_miniCellWidth]
  (let [ l_miniCellWidth (volatile! p_miniCellWidth)]
        (JR/fset this :miniCellWidth @l_miniCellWidth)))
(JR/signature 'RaceTrackData :jm_setMiniCellWidth_1 "I" 'jm_setMiniCellWidth_1)

    
(defn jm_getMiniCellHeight_0 [this]
  (let []
        (JR/fget this :miniCellHeight)))

    
(defn jm_setMiniCellHeight_1 [this p_miniCellHeight]
  (let [ l_miniCellHeight (volatile! p_miniCellHeight)]
        (JR/fset this :miniCellHeight @l_miniCellHeight)))
(JR/signature 'RaceTrackData :jm_setMiniCellHeight_1 "I" 'jm_setMiniCellHeight_1)

    
(defn jm_setId_1 [this p_id]
  (let [ l_id (volatile! p_id)]
        (JR/fset this :id @l_id)))
(JR/signature 'RaceTrackData :jm_setId_1 "Ljava/lang/Integer;" 'jm_setId_1)

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))



