;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.behavior.topview

(ns TopViewCharacterBehavior (:require-macros [JR]))

(JR/register 'TopViewCharacterBehavior nil '[])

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
  (let [o (JR/alloc 'TopViewCharacterBehavior)] (jinit_0 o) o))

    
(defn jm_terrainEvent_6 [this p_layer p_direction p_x p_y p_geographicMapInterfaceArray p_geographicMapCellPosition]
  (let [ l_layer (volatile! p_layer) l_direction (volatile! p_direction) l_x (volatile! p_x) l_y (volatile! p_y) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        nil))
(JR/signature 'TopViewCharacterBehavior :jm_terrainEvent_6 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/direction/Direction;II[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_terrainEvent_6)

    
(defn jm_terrainMove_4 [this p_layer p_geographicMapInterfaceArray p_x p_y]
  (let [ l_layer (volatile! p_layer) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'TopViewCharacterBehavior :jm_terrainMove_4 "Lorg/allbinary/layer/AllBinaryLayer;[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;II" 'jm_terrainMove_4)

    
(defn jm_hasSolidBlock_2 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_size (volatile! nil) l_basicTopViewGeographicMapCellTypeFactory (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (vreset! l_basicTopViewGeographicMapCellTypeFactory nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_basicTopViewGeographicMapCellTypeFactory (JR/invoke (JR/aget* @l_geographicMapInterfaceArray @l_index) :jm_getGeographicMapCellTypeFactory_0))
            (if (JR/invoke (JR/fget @l_basicTopViewGeographicMapCellTypeFactory :BLOCK_CELL_TYPE) :jm_isType_1 (JR/aget* @l_geographicMapCellTypeArray @l_index))
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'TopViewCharacterBehavior :jm_hasSolidBlock_2 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_hasSolidBlock_2)



