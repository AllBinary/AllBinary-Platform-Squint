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
;; package org.allbinary.media.graphics.geography.pathfinding

(ns PathFindingNode (:require-macros [JR]))

(JR/register 'PathFindingNode nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :parent nil)
  (JR/fdefault this :geographicMapCellPosition nil)
    (JR/fset this :parent (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    (JR/fset this :geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
  this)

    
(defn jinit_2 [this p_parent p_geographicMapCellPosition]
  (let [ l_parent (volatile! p_parent) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
    nil (jinitfields this)
        (JR/fset this :parent @l_parent)
        (JR/invoke this :jm_setGeographicMapCellPositionP_1 @l_geographicMapCellPosition)
        (if (JR/eq (JR/fget this :geographicMapCellPosition) (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No GeographicMapCellPosition")))))
  this)

(defn jnew_2 [p_parent p_geographicMapCellPosition ]
  (let [o (JR/alloc 'PathFindingNode)] (jinit_2 o p_parent p_geographicMapCellPosition) o))

    
(defn jm_getParentP_0 [this]
  (let []
        (JR/fget this :parent)))

    
(defn jm_setGeographicMapCellPositionP_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/fset this :geographicMapCellPosition @l_geographicMapCellPosition)))
(JR/signature 'PathFindingNode :jm_setGeographicMapCellPositionP_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setGeographicMapCellPositionP_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_pathFindingNode (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :COLON_SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 " Path: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :geographicMapCellPosition)))
        (vreset! l_pathFindingNode (JR/invoke this :jm_getParentP_0))
        (JR/jwhile false false (some? @l_pathFindingNode)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_pathFindingNode :geographicMapCellPosition)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
            (vreset! l_pathFindingNode (JR/invoke @l_pathFindingNode :jm_getParentP_0)))
        (JR/to-string-of @l_stringBuffer)))



