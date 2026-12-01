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
;; package org.allbinary.game.layer

(ns AllBinaryTiledLayer (:require-macros [JR]))

(JR/register 'AllBinaryTiledLayer 'Layer '[NamedInterface PaintableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :cellWidth 0)
  (JR/fdefault this :cellHeight 0)
  (JR/fdefault this :halfWidth 0)
  (JR/fdefault this :halfHeight 0)
  (JR/fdefault this :halfCellWidth 0)
  (JR/fdefault this :halfCellHeight 0)
  (JR/fdefault this :dataId nil)
  this)

    
(defn jinit_5 [this p_dataId p_width p_height p_cellWidth p_cellHeight]
  (let [ l_dataId (volatile! p_dataId) l_width (volatile! p_width) l_height (volatile! p_height) l_cellWidth (volatile! p_cellWidth) l_cellHeight (volatile! p_cellHeight)]
        (Layer/jinit_2 this 0 0) (jinitfields this)
        (JR/fset this :dataId @l_dataId)
        (JR/invoke this :jm_setLayerWidth_1 @l_width)
        (JR/invoke this :jm_setLayerHeight_1 @l_height)
        (JR/invoke-super 'Layer this :jm_setPosition_3 0 0 0)
        (JR/fset this :cellWidth @l_cellWidth)
        (JR/fset this :cellHeight @l_cellHeight)
        (JR/fset this :halfWidth (JR/ishr (JR/invoke this :jm_getWidth_0) 1))
        (JR/fset this :halfHeight (JR/ishr (JR/invoke this :jm_getHeight_0) 1))
        (JR/fset this :halfCellWidth (JR/ishr @l_cellWidth 1))
        (JR/fset this :halfCellHeight (JR/ishr @l_cellHeight 1)))
  this)

(defn jnew_5 [p_dataId p_width p_height p_cellWidth p_cellHeight ]
  (let [o (JR/alloc 'AllBinaryTiledLayer)] (jinit_5 o p_dataId p_width p_height p_cellWidth p_cellHeight) o))

    
(defn jm_setCells_1 [this p_mapTwoDArray]
  (let [ l_mapTwoDArray (volatile! p_mapTwoDArray) l_stringBuffer (volatile! nil) l_rows (volatile! nil) l_columns (volatile! nil) l_row (volatile! nil) l_col (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Start: r: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/alen @l_mapTwoDArray))
        (JR/invoke @l_stringBuffer :jm_append_1 " c: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/alen (JR/aget* @l_mapTwoDArray 0)))
        (JR/invoke @l_stringBuffer :jm_append_1 " rows: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getRows_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " columns: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getColumns_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "setCells")
        (vreset! l_rows (JR/invoke this :jm_getRows_0))
        (vreset! l_columns (JR/invoke this :jm_getColumns_0))
        (do (vreset! l_col 0)
            (JR/jfor false false (< @l_col @l_columns) (do (JR/vinc l_col 1 :int false))
            (do (vreset! l_row 0)
                (JR/jfor false false (< @l_row @l_rows) (do (JR/vinc l_row 1 :int false))
                (JR/invoke this :jm_setCell_3 @l_col @l_row (JR/aget* (JR/aget* @l_mapTwoDArray @l_row) @l_col))))))))
(JR/signature 'AllBinaryTiledLayer :jm_setCells_1 "[[I" 'jm_setCells_1)

    
(defn jm_updateCells_3 [this p_mapTwoDArray p_fromTileId p_toTileId]
  (let [ l_mapTwoDArray (volatile! p_mapTwoDArray) l_fromTileId (volatile! p_fromTileId) l_toTileId (volatile! p_toTileId) l_rows (volatile! nil) l_columns (volatile! nil) l_row (volatile! nil) l_col (volatile! nil)]
        (vreset! l_rows (JR/invoke this :jm_getRows_0))
        (vreset! l_columns (JR/invoke this :jm_getColumns_0))
        (do (vreset! l_col 0)
            (JR/jfor false false (< @l_col @l_columns) (do (JR/vinc l_col 1 :int false))
            (do (vreset! l_row 0)
                (JR/jfor false false (< @l_row @l_rows) (do (JR/vinc l_row 1 :int false))
                (if (JR/eq @l_fromTileId (JR/aget* (JR/aget* @l_mapTwoDArray @l_row) @l_col))
                    (do
                    (JR/aset* (JR/aget* @l_mapTwoDArray @l_row) @l_col @l_toTileId)
                    (JR/invoke this :jm_setCell_3 @l_col @l_row (JR/aget* (JR/aget* @l_mapTwoDArray @l_row) @l_col))))))))))
(JR/signature 'AllBinaryTiledLayer :jm_updateCells_3 "[[III" 'jm_updateCells_3)

    
(defn jm_getName_0 [this]
  (let []
        (JR/class-name this)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        nil))
(JR/signature 'AllBinaryTiledLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_paintThreed_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        nil))
(JR/signature 'AllBinaryTiledLayer :jm_paintThreed_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paintThreed_1)

    
(defn jm_getX2_0 [this]
  (let []
        (JR/add (JR/fget this :x) (JR/invoke this :jm_getWidth_0))))

    
(defn jm_getY2_0 [this]
  (let []
        (JR/add (JR/fget this :y) (JR/invoke this :jm_getHeight_0))))

    
(defn jm_getZ2_0 [this]
  (let []
        (JR/i32 (JR/unchecked-add (JR/fget this :z) (JR/invoke this :jm_getDepth_0)))))

    
(defn jm_getCellWidth_0 [this]
  (let []
        (JR/fget this :cellWidth)))

    
(defn jm_getCellHeight_0 [this]
  (let []
        (JR/fget this :cellHeight)))

    
(defn jm_getCell_2 [this p_col p_row]
  (let [ l_col (volatile! p_col) l_row (volatile! p_row)]
        (int (JR/unchecked-negate (JR/c2i 1)))))
(JR/signature 'AllBinaryTiledLayer :jm_getCell_2 "II" 'jm_getCell_2)

    
(defn jm_getColumns_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))

    
(defn jm_getRows_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))

    
(defn jm_setCell_3 [this p_col p_row p_tileIndex]
  (let [ l_col (volatile! p_col) l_row (volatile! p_row) l_tileIndex (volatile! p_tileIndex)]
        nil))
(JR/signature 'AllBinaryTiledLayer :jm_setCell_3 "III" 'jm_setCell_3)

    
(defn jm_getHalfWidth_0 [this]
  (let []
        (JR/fget this :halfWidth)))

    
(defn jm_getHalfHeight_0 [this]
  (let []
        (JR/fget this :halfHeight)))

    
(defn jm_getDataId_0 [this]
  (let []
        (JR/fget this :dataId)))

    
(defn jm_getHalfCellWidth_0 [this]
  (let []
        (JR/fget this :halfCellWidth)))

    
(defn jm_getHalfCellHeight_0 [this]
  (let []
        (JR/fget this :halfCellHeight)))

    
(defn jm_isOnTileLayer_2 [this p_column p_row]
  (let [ l_column (volatile! p_column) l_row (volatile! p_row)]
        (if (and (and (and (> (JR/invoke this :jm_getColumns_0) @l_column) (> (JR/invoke this :jm_getRows_0) @l_row)) (>= @l_row 0)) (>= @l_column 0))
            (do
            true)
            (do
            false))))
(JR/signature 'AllBinaryTiledLayer :jm_isOnTileLayer_2 "II" 'jm_isOnTileLayer_2)

    
(defn jm_getAnimatedTile_1 [this p_animationTileIndex]
  (let [ l_animationTileIndex (volatile! p_animationTileIndex)]
        @l_animationTileIndex))
(JR/signature 'AllBinaryTiledLayer :jm_getAnimatedTile_1 "I" 'jm_getAnimatedTile_1)



