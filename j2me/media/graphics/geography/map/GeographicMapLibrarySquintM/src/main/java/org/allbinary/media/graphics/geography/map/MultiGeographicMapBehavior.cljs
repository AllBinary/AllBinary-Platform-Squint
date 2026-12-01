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
;; package org.allbinary.media.graphics.geography.map

(ns MultiGeographicMapBehavior (:require-macros [JR]))

(JR/register 'MultiGeographicMapBehavior nil '[])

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
  (let [o (JR/alloc 'MultiGeographicMapBehavior)] (jinit_0 o) o))

    
(defn jm_getCellTypeAt_3 [this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition]
  (let [ l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellTypeArray (volatile! p_geographicMapCellTypeArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_size (volatile! nil) l_cellType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_geographicMapInterfaceArray))
        (vreset! l_cellType (JR/sget 'GeographicMapCellType "NULL_GEOGRAPHIC_MAP_CELL_TYPE"))
        (do (vreset! l_index @l_size)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_cellType (JR/invoke (JR/aget* @l_geographicMapInterfaceArray @l_index) :jm_getCellTypeAt_1 @l_geographicMapCellPosition))
            (JR/aset* @l_geographicMapCellTypeArray @l_index @l_cellType)))
        @l_geographicMapCellTypeArray))
(JR/signature 'MultiGeographicMapBehavior :jm_getCellTypeAt_3 "[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getCellTypeAt_3)



