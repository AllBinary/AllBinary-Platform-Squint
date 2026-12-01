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

(ns BasicGeographicMapUtil (:require-macros [JR]))

(JR/register 'BasicGeographicMapUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicGeographicMapUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BasicGeographicMapUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BasicGeographicMapUtil/jstatic_instance)))

    
(defn jm_getBorderingRow_2 [this p_direction p_oldGeographicMapCellPosition]
  (let [ l_direction (volatile! p_direction) l_oldGeographicMapCellPosition (volatile! p_oldGeographicMapCellPosition) l_LOCATION_CHANGE (volatile! nil)](JR/method
        (vreset! l_LOCATION_CHANGE 1)
        (let [jswitch @l_direction]
            (cond
            (or (JR/case-eq jswitch 0)) (do
                (JR/jreturn (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0)))
            (or (JR/case-eq jswitch 1)) (do
                (JR/jreturn (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0)))
            (or (JR/case-eq jswitch 2)) (do
                (JR/jreturn (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) @l_LOCATION_CHANGE))))
            (or (JR/case-eq jswitch 3)) (do
                (JR/jreturn (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getRow_0) @l_LOCATION_CHANGE))))
            :else (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Only Four Directions"))))))))
(JR/signature 'BasicGeographicMapUtil :jm_getBorderingRow_2 "ILorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getBorderingRow_2)

    
(defn jm_getBorderingColumn_2 [this p_direction p_oldGeographicMapCellPosition]
  (let [ l_direction (volatile! p_direction) l_oldGeographicMapCellPosition (volatile! p_oldGeographicMapCellPosition) l_LOCATION_CHANGE (volatile! nil)](JR/method
        (vreset! l_LOCATION_CHANGE 1)
        (let [jswitch @l_direction]
            (cond
            (or (JR/case-eq jswitch 0)) (do
                (JR/jreturn (int (JR/unchecked-subtract (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) @l_LOCATION_CHANGE))))
            (or (JR/case-eq jswitch 1)) (do
                (JR/jreturn (int (JR/unchecked-add (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0) @l_LOCATION_CHANGE))))
            (or (JR/case-eq jswitch 2)) (do
                (JR/jreturn (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0)))
            (or (JR/case-eq jswitch 3)) (do
                (JR/jreturn (JR/invoke @l_oldGeographicMapCellPosition :jm_getColumn_0)))
            :else (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Only Four Directions"))))))))
(JR/signature 'BasicGeographicMapUtil :jm_getBorderingColumn_2 "ILorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getBorderingColumn_2)

    
(defn jm_isSameCellPosition_2 [this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition]
  (let [ l_fromGeographicMapCellPosition (volatile! p_fromGeographicMapCellPosition) l_toGeographicMapCellPosition (volatile! p_toGeographicMapCellPosition) l_fromColumn (volatile! nil) l_fromRow (volatile! nil) l_goColumn (volatile! nil) l_goRow (volatile! nil)]
        (vreset! l_fromColumn (JR/invoke @l_fromGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_fromRow (JR/invoke @l_fromGeographicMapCellPosition :jm_getRow_0))
        (vreset! l_goColumn (JR/invoke @l_toGeographicMapCellPosition :jm_getColumn_0))
        (vreset! l_goRow (JR/invoke @l_toGeographicMapCellPosition :jm_getRow_0))
        (if (and (== @l_fromColumn @l_goColumn) (== @l_fromRow @l_goRow))
            (do
            true)
            (do
            false))))
(JR/signature 'BasicGeographicMapUtil :jm_isSameCellPosition_2 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_isSameCellPosition_2)

    
(defn jm_createAllBinaryTiledLayerArray_1 [this p_geographicMapInterfaceArray]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_tiledLayerArray (volatile! nil)]
        (vreset! l_tiledLayerArray (JR/anew "Object" 1 (JR/alen @l_geographicMapInterfaceArray)))
        (JR/invoke this :jm_getAllBinaryTiledLayerArray_3 @l_geographicMapInterfaceArray @l_tiledLayerArray 0)))
(JR/signature 'BasicGeographicMapUtil :jm_createAllBinaryTiledLayerArray_1 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_createAllBinaryTiledLayerArray_1)

    
(defn jm_getAllBinaryTiledLayerArray_3 [this p_geographicMapInterfaceArray p_tiledLayerArray p_startIndex]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_tiledLayerArray (volatile! p_tiledLayerArray) l_startIndex (volatile! p_startIndex) l_geographicMapInterface (volatile! nil) l_size (volatile! nil) l_count (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapInterface nil)
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (vreset! l_count 0)
        (do (vreset! l_index (int (JR/unchecked-add @l_size @l_startIndex)))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) @l_startIndex) (do )
            (vreset! l_geographicMapInterface (JR/aget* @l_geographicMapInterfaceArray @l_index))
            (JR/aset* @l_tiledLayerArray (JR/vinc l_count 1 :int true) (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))))
        @l_tiledLayerArray))
(JR/signature 'BasicGeographicMapUtil :jm_getAllBinaryTiledLayerArray_3 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/layer/Layer;I" 'jm_getAllBinaryTiledLayerArray_3)

    
(defn jm_move_3 [this p_geographicMapInterfaceArray p_dx p_dy]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_geographicMapInterface (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapInterface nil)
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (do (vreset! l_index @l_size)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_geographicMapInterface (JR/aget* @l_geographicMapInterfaceArray @l_index))
            (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_moveDXY_2 @l_dx @l_dy)))))
(JR/signature 'BasicGeographicMapUtil :jm_move_3 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;II" 'jm_move_3)

    
(defn jm_setPosition_3 [this p_geographicMapInterfaceArray p_x p_y]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_x (volatile! p_x) l_y (volatile! p_y) l_geographicMapInterface (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_geographicMapInterface nil)
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (do (vreset! l_index @l_size)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_geographicMapInterface (JR/aget* @l_geographicMapInterfaceArray @l_index))
            (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_setPosition_3 @l_x @l_y (JR/invoke (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getZP_0))))))
(JR/signature 'BasicGeographicMapUtil :jm_setPosition_3 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;II" 'jm_setPosition_3)



