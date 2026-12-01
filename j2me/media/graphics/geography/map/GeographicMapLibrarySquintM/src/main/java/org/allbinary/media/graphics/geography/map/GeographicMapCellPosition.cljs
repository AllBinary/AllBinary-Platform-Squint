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

(ns GeographicMapCellPosition (:require-macros [JR]))

(JR/register 'GeographicMapCellPosition 'CellPosition '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :point nil)
  (JR/fdefault this :midPoint nil)
  this)

    
(defn jinit_6 [this p_column p_row p_columns p_rows p_width p_height]
  (let [ l_column (volatile! p_column) l_row (volatile! p_row) l_columns (volatile! p_columns) l_rows (volatile! p_rows) l_width (volatile! p_width) l_height (volatile! p_height) l_x (volatile! nil) l_y (volatile! nil) l_pointFactory (volatile! nil)]
        (CellPosition/jinit_4 this @l_column @l_row @l_columns @l_rows) (jinitfields this)
        (vreset! l_x (JR/imul (JR/invoke this :jm_getColumn_0) @l_width))
        (vreset! l_y (JR/imul (JR/invoke this :jm_getRow_0) @l_height))
        (vreset! l_pointFactory (JR/scall 'PointFactory :jm_getInstance_0))
        (JR/fset this :point (JR/invoke @l_pointFactory :jm_createXY_2 @l_x @l_y))
        (JR/fset this :midPoint (JR/invoke @l_pointFactory :jm_createXY_2 (int (JR/unchecked-add @l_x (JR/ishr @l_width 1))) (int (JR/unchecked-add @l_y (JR/ishr @l_height 1))))))
  this)

(defn jnew_6 [p_column p_row p_columns p_rows p_width p_height ]
  (let [o (JR/alloc 'GeographicMapCellPosition)] (jinit_6 o p_column p_row p_columns p_rows p_width p_height) o))

    
(defn jm_getPoint_0 [this]
  (let []
        (JR/fget this :point)))

    
(defn jm_getMidPoint_0 [this]
  (let []
        (JR/fget this :midPoint)))

    
(defn jm_setMidPoint_1 [this p_midPoint]
  (let [ l_midPoint (volatile! p_midPoint)]
        (JR/fset this :midPoint @l_midPoint)))
(JR/signature 'GeographicMapCellPosition :jm_setMidPoint_1 "Lorg/allbinary/graphics/GPoint;" 'jm_setMidPoint_1)



