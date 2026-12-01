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

(ns BaseDropCellPositionGenerator (:require-macros [JR]))

(JR/register 'BaseDropCellPositionGenerator nil '[DropCellPositionGeneratorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BaseDropCellPositionGenerator)] (jinit_0 o) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/class-name this)))

    
(defn jm_update_2 [this p_allBinaryGameLayerManager p_geographicMapInterface]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapInterface (volatile! p_geographicMapInterface)]
        nil))
(JR/signature 'BaseDropCellPositionGenerator :jm_update_2 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_update_2)

    
(defn jm_isDropAllowedAt_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        true))
(JR/signature 'BaseDropCellPositionGenerator :jm_isDropAllowedAt_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_isDropAllowedAt_1)

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager)]
        nil))
(JR/signature 'BaseDropCellPositionGenerator :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)



