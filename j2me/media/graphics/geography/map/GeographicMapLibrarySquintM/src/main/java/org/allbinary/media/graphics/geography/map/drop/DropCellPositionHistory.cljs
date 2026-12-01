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
;; package org.allbinary.media.graphics.geography.map.drop

(ns DropCellPositionHistory (:require-macros [JR]))

(JR/register 'DropCellPositionHistory nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (DropCellPositionHistory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :cellPositionFactory nil)
  (JR/fdefault this :positionList nil)
  (JR/fdefault this :layerList nil)
    (JR/fset this :cellPositionFactory (JR/scall 'CellPositionFactory :jm_getInstance_0))
    (JR/fset this :positionList (BasicArrayListD/jnew_0))
    (JR/fset this :layerList (BasicArrayListD/jnew_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DropCellPositionHistory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (DropCellPositionHistory/jstatic_SINGLETON)))

    
(defn jm_add_2 [this p_cellPosition p_layerInterface]
  (let [ l_cellPosition (volatile! p_cellPosition) l_layerInterface (volatile! p_layerInterface)]
        (JR/invoke (JR/fget this :positionList) :jm_add_1 @l_cellPosition)
        (JR/invoke (JR/fget this :layerList) :jm_add_1 @l_layerInterface)))
(JR/signature 'DropCellPositionHistory :jm_add_2 "Lorg/allbinary/graphics/CellPosition;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_add_2)

    
(defn jm_addAll_2 [this p_list p_layerInterface]
  (let [ l_list (volatile! p_list) l_layerInterface (volatile! p_layerInterface) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke this :jm_add_2 (JR/invoke @l_list :jm_get_1 @l_index) @l_layerInterface)))))
(JR/signature 'DropCellPositionHistory :jm_addAll_2 "Lorg/allbinary/util/BasicArrayList;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_addAll_2)

    
(defn jm_remove_1 [this p_cellPosition]
  (let [ l_cellPosition (volatile! p_cellPosition) l_index (volatile! nil)]
        (vreset! l_index (JR/invoke (JR/fget this :positionList) :jm_indexOf_1 @l_cellPosition))
        (if (>= @l_index 0)
            (do
            (JR/invoke (JR/fget this :positionList) :jm_removeAt_1 @l_index)
            (JR/invoke (JR/fget this :layerList) :jm_removeAt_1 @l_index)))))
(JR/signature 'DropCellPositionHistory :jm_remove_1 "Lorg/allbinary/graphics/CellPosition;" 'jm_remove_1)

    
(defn jm_removeAll_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface) l_index (volatile! nil)]
        (vreset! l_index 0)
        (JR/jwhile false false (not (== @l_index (int (JR/unchecked-negate (JR/c2i 1)))))
            (vreset! l_index (JR/invoke (JR/fget this :layerList) :jm_indexOf_1 @l_layerInterface))
            (if (>= @l_index 0)
                (do
                (JR/invoke (JR/fget this :positionList) :jm_removeAt_1 @l_index)
                (JR/invoke (JR/fget this :layerList) :jm_removeAt_1 @l_index))))))
(JR/signature 'DropCellPositionHistory :jm_removeAll_1 "Lorg/allbinary/layer/AllBinaryLayer;" 'jm_removeAll_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/invoke (JR/fget this :positionList) :jm_clear_0)
        (JR/invoke (JR/fget this :layerList) :jm_clear_0)))

    
(defn jm_isCellPositionWithDrop_1 [this p_cellPosition]
  (let [ l_cellPosition (volatile! p_cellPosition)]
        (JR/invoke (JR/fget this :positionList) :jm_contains_1 @l_cellPosition)))
(JR/signature 'DropCellPositionHistory :jm_isCellPositionWithDrop_1 "Lorg/allbinary/graphics/CellPosition;" 'jm_isCellPositionWithDrop_1)

    
(defn jm_anyCellPositionWithDrop_1 [this p_list]
  (let [ l_list (volatile! p_list) l_index (volatile! nil)](JR/method
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (if (JR/invoke this :jm_isCellPositionWithDrop_1 (JR/invoke @l_list :jm_get_1 @l_index))
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'DropCellPositionHistory :jm_anyCellPositionWithDrop_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_anyCellPositionWithDrop_1)

    
(defn jm_getCellPositionWithDrop_1 [this p_list]
  (let [ l_list (volatile! p_list) l_cellPosition (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_cellPosition nil)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_cellPosition (JR/invoke @l_list :jm_get_1 @l_index))
            (if (JR/invoke this :jm_isCellPositionWithDrop_1 @l_cellPosition)
                (do
                (JR/jreturn @l_cellPosition)))))
        (JR/fget (JR/fget this :cellPositionFactory) :NONE))))
(JR/signature 'DropCellPositionHistory :jm_getCellPositionWithDrop_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_getCellPositionWithDrop_1)

    
(defn jm_getLayerInterface_1 [this p_cellPosition]
  (let [ l_cellPosition (volatile! p_cellPosition) l_index (volatile! nil)]
        (vreset! l_index (JR/invoke (JR/fget this :positionList) :jm_indexOf_1 @l_cellPosition))
        (if (>= @l_index 0)
            (do
            (JR/invoke (JR/fget this :layerList) :jm_get_1 @l_index))
            (do
            (JR/sget 'AllBinaryLayer "NULL_ALLBINARY_LAYER")))))
(JR/signature 'DropCellPositionHistory :jm_getLayerInterface_1 "Lorg/allbinary/graphics/CellPosition;" 'jm_getLayerInterface_1)



