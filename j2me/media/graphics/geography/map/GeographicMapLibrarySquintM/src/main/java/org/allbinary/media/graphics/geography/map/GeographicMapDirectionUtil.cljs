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

(ns GeographicMapDirectionUtil (:require-macros [JR]))

(JR/register 'GeographicMapDirectionUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GeographicMapDirectionUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MESSAGE nil)
  (JR/fdefault this :ERROR nil)
  (JR/fdefault this :EQUAL nil)
    (JR/fset this :MESSAGE "Cell Position should have been cached!!!")
    (JR/fset this :ERROR "Error: ")
    (JR/fset this :EQUAL " == ")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GeographicMapDirectionUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapDirectionUtil)] (jinit_0 o) o))

    
(defn jm_getDirectionFromCellPositionToAdjacentCellPosition_2 [this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition]
  (let [ l_fromGeographicMapCellPosition (volatile! p_fromGeographicMapCellPosition) l_toGeographicMapCellPosition (volatile! p_toGeographicMapCellPosition) l_fromColumn (volatile! nil) l_fromRow (volatile! nil) l_goColumn (volatile! nil) l_goRow (volatile! nil) l_directionFactory (volatile! nil)](JR/method
        (vreset! l_fromColumn (JR/invoke @l_fromGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_fromRow (JR/invoke @l_fromGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_goColumn (JR/invoke @l_toGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_goRow (JR/invoke @l_toGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_directionFactory (JR/scall 'DirectionFactory :jm_getInstance_0))
        (if (== (int (JR/unchecked-subtract @l_fromColumn 1)) @l_goColumn)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :LEFT)))
            (if (== (int (JR/unchecked-add @l_fromColumn 1)) @l_goColumn)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :RIGHT)))
            (if (== (int (JR/unchecked-subtract @l_fromRow 1)) @l_goRow)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :UP)))
            (if (== (int (JR/unchecked-add @l_fromRow 1)) @l_goRow)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :DOWN)))
            (if (JR/eq @l_fromGeographicMapCellPosition @l_toGeographicMapCellPosition)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :NO_DIRECTION)))
            (if (and (== @l_fromRow @l_goRow) (== @l_fromColumn @l_goColumn))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget this :MESSAGE))))))))))
        (JR/fget @l_directionFactory :NOT_BORDERED_WITH))))
(JR/signature 'GeographicMapDirectionUtil :jm_getDirectionFromCellPositionToAdjacentCellPosition_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getDirectionFromCellPositionToAdjacentCellPosition_2)

    
(defn jm_getEightDirectionFromCellPositionToAdjacentCellPosition_2 [this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition]
  (let [ l_fromGeographicMapCellPosition (volatile! p_fromGeographicMapCellPosition) l_toGeographicMapCellPosition (volatile! p_toGeographicMapCellPosition) l_fromColumn (volatile! nil) l_fromRow (volatile! nil) l_goColumn (volatile! nil) l_goRow (volatile! nil) l_directionFactory (volatile! nil)](JR/method
        (vreset! l_fromColumn (JR/invoke @l_fromGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_fromRow (JR/invoke @l_fromGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_goColumn (JR/invoke @l_toGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_goRow (JR/invoke @l_toGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_directionFactory (JR/scall 'DirectionFactory :jm_getInstance_0))
        (if (== @l_fromRow @l_goRow)
            (do
            (if (== (int (JR/unchecked-subtract @l_fromColumn 1)) @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :LEFT)))
                (if (== (int (JR/unchecked-add @l_fromColumn 1)) @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :RIGHT))))))
            (if (== (int (JR/unchecked-subtract @l_fromRow 1)) @l_goRow)
            (do
            (if (== @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :UP))))
            (if (== (int (JR/unchecked-subtract @l_fromColumn 1)) @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :UP_LEFT)))
                (if (== (int (JR/unchecked-add @l_fromColumn 1)) @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :UP_RIGHT))))))
            (if (== (int (JR/unchecked-add @l_fromRow 1)) @l_goRow)
            (do
            (if (== @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :DOWN))))
            (if (== (int (JR/unchecked-subtract @l_fromColumn 1)) @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :DOWN_LEFT)))
                (if (== (int (JR/unchecked-add @l_fromColumn 1)) @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :DOWN_RIGHT))))))
            (if (JR/eq @l_fromGeographicMapCellPosition @l_toGeographicMapCellPosition)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :NO_DIRECTION)))
            (if (and (== @l_fromRow @l_goRow) (== @l_fromColumn @l_goColumn))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget this :MESSAGE)))))))))
        (JR/fget @l_directionFactory :NOT_BORDERED_WITH))))
(JR/signature 'GeographicMapDirectionUtil :jm_getEightDirectionFromCellPositionToAdjacentCellPosition_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getEightDirectionFromCellPositionToAdjacentCellPosition_2)

    
(defn jm_getDirectionFromCellPositionToCellPosition_2 [this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition]
  (let [ l_fromGeographicMapCellPosition (volatile! p_fromGeographicMapCellPosition) l_toGeographicMapCellPosition (volatile! p_toGeographicMapCellPosition) l_fromColumn (volatile! nil) l_fromRow (volatile! nil) l_goColumn (volatile! nil) l_goRow (volatile! nil) l_directionFactory (volatile! nil) l_stringMaker (volatile! nil) l_string (volatile! nil)](JR/method
        (vreset! l_fromColumn (JR/invoke @l_fromGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_fromRow (JR/invoke @l_fromGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_goColumn (JR/invoke @l_toGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_goRow (JR/invoke @l_toGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_directionFactory (JR/scall 'DirectionFactory :jm_getInstance_0))
        (if (> @l_fromColumn @l_goColumn)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :LEFT)))
            (if (< @l_fromColumn @l_goColumn)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :RIGHT)))
            (if (> @l_fromRow @l_goRow)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :UP)))
            (if (< @l_fromRow @l_goRow)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :DOWN)))))))
        (vreset! l_stringMaker (StringMaker/jnew_0))
        (vreset! l_string (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 (JR/scall 'CellPosition :jm_toStringCellPosition_1 @l_fromGeographicMapCellPosition)) :jm_append_1 " == ") :jm_append_1 (JR/scall 'CellPosition :jm_toStringCellPosition_1 @l_toGeographicMapCellPosition))))
        (JR/invoke @l_stringMaker :jm_delete_2 0 (JR/invoke @l_stringMaker :jm_length_0))
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 "Error: ") :jm_append_1 @l_string)))))))
(JR/signature 'GeographicMapDirectionUtil :jm_getDirectionFromCellPositionToCellPosition_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getDirectionFromCellPositionToCellPosition_2)

    
(defn jm_getEightDirectionFromCellPositionToCellPosition_2 [this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition]
  (let [ l_fromGeographicMapCellPosition (volatile! p_fromGeographicMapCellPosition) l_toGeographicMapCellPosition (volatile! p_toGeographicMapCellPosition) l_fromColumn (volatile! nil) l_fromRow (volatile! nil) l_goColumn (volatile! nil) l_goRow (volatile! nil) l_directionFactory (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (vreset! l_fromColumn (JR/invoke @l_fromGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_fromRow (JR/invoke @l_fromGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_goColumn (JR/invoke @l_toGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_goRow (JR/invoke @l_toGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_directionFactory (JR/scall 'DirectionFactory :jm_getInstance_0))
        (if (JR/eq @l_fromGeographicMapCellPosition @l_toGeographicMapCellPosition)
            (do
            (JR/jreturn (JR/fget @l_directionFactory :NO_DIRECTION)))
            (if (== @l_fromRow @l_goRow)
            (do
            (if (> @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :LEFT)))
                (if (< @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :RIGHT))))))
            (if (> @l_fromRow @l_goRow)
            (do
            (if (> @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :UP_LEFT)))
                (if (< @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :UP_RIGHT)))
                (if (== @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :UP)))))))
            (if (< @l_fromRow @l_goRow)
            (do
            (if (> @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :DOWN_LEFT)))
                (if (< @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :DOWN_RIGHT)))
                (if (== @l_fromColumn @l_goColumn)
                (do
                (JR/jreturn (JR/fget @l_directionFactory :DOWN)))))))))))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :ERROR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'CellPosition :jm_toStringCellPosition_1 @l_fromGeographicMapCellPosition))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :EQUAL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'CellPosition :jm_toStringCellPosition_1 @l_toGeographicMapCellPosition))
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of @l_stringBuffer))))))
(JR/signature 'GeographicMapDirectionUtil :jm_getEightDirectionFromCellPositionToCellPosition_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getEightDirectionFromCellPositionToCellPosition_2)



