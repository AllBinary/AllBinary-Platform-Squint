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

(ns AllBinaryJ2METiledLayer (:require-macros [JR]))

(JR/register 'AllBinaryJ2METiledLayer 'AllBinaryTiledLayer '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :tiledLayerP nil)
  (JR/fdefault this :debugColor 0)
  (JR/fdefault this :font2 nil)
    (JR/fset this :font2 (JR/scall 'Font :jm_getFont_3 (JR/sget 'Font "FACE_SYSTEM") (JR/sget 'Font "STYLE_PLAIN") 4))
  this)

    
(defn jinit_4 [this p_dataId p_tiledLayer p_mapTwoDArray p_debugColor]
  (let [ l_dataId (volatile! p_dataId) l_tiledLayer (volatile! p_tiledLayer) l_mapTwoDArray (volatile! p_mapTwoDArray) l_debugColor (volatile! p_debugColor)]
        (AllBinaryTiledLayer/jinit_5 this @l_dataId (JR/invoke @l_tiledLayer :jm_getWidth_0) (JR/invoke @l_tiledLayer :jm_getHeight_0) (JR/invoke @l_tiledLayer :jm_getCellWidth_0) (JR/invoke @l_tiledLayer :jm_getCellHeight_0)) (jinitfields this)
        (JR/fset this :tiledLayerP @l_tiledLayer)
        (JR/fset this :debugColor @l_debugColor)
        (JR/invoke this :jm_setCells_1 @l_mapTwoDArray))
  this)

(defn jnew_4 [p_dataId p_tiledLayer p_mapTwoDArray p_debugColor ]
  (let [o (JR/alloc 'AllBinaryJ2METiledLayer)] (jinit_4 o p_dataId p_tiledLayer p_mapTwoDArray p_debugColor) o))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke (JR/fget this :tiledLayerP) :jm_paint_1 @l_graphics)))
(JR/signature 'AllBinaryJ2METiledLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_paintDebug_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_firstColumn (volatile! nil) l_firstRow (volatile! nil) l_totalColumns (volatile! nil) l_totalRows (volatile! nil) l_x0 (volatile! nil) l_tile (volatile! nil) l_tileHeight (volatile! nil) l_tileWidth (volatile! nil) l_commonSeps (volatile! nil) l_stringMaker (volatile! nil) l_columnIndex (volatile! nil) l_rowIndex (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/invoke @l_graphics :jm_setFont_1 (JR/fget this :font2))
        (JR/invoke @l_graphics :jm_setColor_1 (JR/fget this :debugColor))
        (vreset! l_x (JR/invoke (JR/fget this :tiledLayerP) :jm_getX_0))
        (vreset! l_y (JR/invoke (JR/fget this :tiledLayerP) :jm_getY_0))
        (vreset! l_firstColumn 0)
        (vreset! l_firstRow 0)
        (vreset! l_totalColumns (JR/invoke (JR/fget this :tiledLayerP) :jm_getColumns_0))
        (vreset! l_totalRows (JR/invoke (JR/fget this :tiledLayerP) :jm_getRows_0))
        (vreset! l_x0 @l_x)
        (vreset! l_tile 0)
        (vreset! l_tileHeight (JR/invoke (JR/fget this :tiledLayerP) :jm_getCellHeight_0))
        (vreset! l_tileWidth (JR/invoke (JR/fget this :tiledLayerP) :jm_getCellWidth_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_stringMaker (StringMaker/jnew_0))
        (do (vreset! l_rowIndex @l_firstRow)
            (JR/jfor false false (< @l_rowIndex @l_totalRows) (do (JR/vinc l_rowIndex 1 :int false) (vreset! l_y (int (JR/unchecked-add @l_y @l_tileHeight))))
            (vreset! l_x @l_x0)
            (do (vreset! l_columnIndex @l_firstColumn)
                (JR/jfor false true (< @l_columnIndex @l_totalColumns) (do (JR/vinc l_columnIndex 1 :int false) (vreset! l_x (int (JR/unchecked-add @l_x @l_tileWidth))))
                (vreset! l_tile (JR/invoke (JR/fget this :tiledLayerP) :jm_getCell_2 @l_columnIndex @l_rowIndex))
                (if (< @l_tile 0)
                    (do
                    (vreset! l_tile (JR/invoke (JR/fget this :tiledLayerP) :jm_getAnimatedTile_1 @l_tile))))
                (if (== @l_tile 0)
                    (do
                    (JR/jcontinue)))
                (JR/vinc l_tile -1 :int false)
                (JR/invoke @l_stringMaker :jm_delete_2 0 (JR/invoke @l_stringMaker :jm_length_0))
                (JR/invoke @l_graphics :jm_drawString_4 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_appendint_1 @l_columnIndex) :jm_append_1 (JR/fget @l_commonSeps :COMMA)) :jm_appendint_1 @l_rowIndex) :jm_append_1 (JR/fget @l_commonSeps :COLON)) :jm_appendint_1 @l_tile)) (int (JR/unchecked-add @l_x 5)) (int (JR/unchecked-add @l_y 10)) 0)))))
        (JR/invoke @l_graphics :jm_setFont_1 @l_font)))
(JR/signature 'AllBinaryJ2METiledLayer :jm_paintDebug_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paintDebug_1)

    
(defn jm_moveDXY_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/invoke (JR/fget this :tiledLayerP) :jm_move_2 @l_dx @l_dy)
        (JR/invoke-super 'AllBinaryTiledLayer this :jm_moveDXY_2 (int (JR/unchecked-negate (JR/c2i @l_dx))) (int (JR/unchecked-negate (JR/c2i @l_dy))))))
(JR/signature 'AllBinaryJ2METiledLayer :jm_moveDXY_2 "II" 'jm_moveDXY_2)

    
(defn jm_setPosition_3 [this p_x p_y p_z]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        (JR/invoke (JR/fget this :tiledLayerP) :jm_setPosition_2 @l_x @l_y)
        (JR/invoke-super 'AllBinaryTiledLayer this :jm_setPosition_3 (int (JR/unchecked-negate (JR/c2i @l_x))) (int (JR/unchecked-negate (JR/c2i @l_y))) @l_z)))
(JR/signature 'AllBinaryJ2METiledLayer :jm_setPosition_3 "III" 'jm_setPosition_3)

    
(defn jm_getTiledLayer_0 [this]
  (let []
        (JR/fget this :tiledLayerP)))

    
(defn jm_getCellWidth_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayerP) :jm_getCellWidth_0)))

    
(defn jm_getCellHeight_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayerP) :jm_getCellHeight_0)))

    
(defn jm_getCell_2 [this p_col p_row]
  (let [ l_col (volatile! p_col) l_row (volatile! p_row)]
        (JR/invoke (JR/fget this :tiledLayerP) :jm_getCell_2 @l_col @l_row)))
(JR/signature 'AllBinaryJ2METiledLayer :jm_getCell_2 "II" 'jm_getCell_2)

    
(defn jm_getColumns_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayerP) :jm_getColumns_0)))

    
(defn jm_getRows_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayerP) :jm_getRows_0)))

    
(defn jm_setCell_3 [this p_col p_row p_index]
  (let [ l_col (volatile! p_col) l_row (volatile! p_row) l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :tiledLayerP) :jm_setCell_3 @l_col @l_row @l_index)))
(JR/signature 'AllBinaryJ2METiledLayer :jm_setCell_3 "III" 'jm_setCell_3)

    
(defn jm_getAnimatedTile_1 [this p_animationTileIndex]
  (let [ l_animationTileIndex (volatile! p_animationTileIndex)]
        (JR/invoke (JR/fget this :tiledLayerP) :jm_getAnimatedTile_1 @l_animationTileIndex)))
(JR/signature 'AllBinaryJ2METiledLayer :jm_getAnimatedTile_1 "I" 'jm_getAnimatedTile_1)



