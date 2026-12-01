;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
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
;; package org.allbinary.game.layer.geological.resources

(ns GeologicalGeographicMapCellPositionFactory (:require-macros [JR]))

(JR/register 'GeologicalGeographicMapCellPositionFactory nil '[GeographicMapCellPositionFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :resourcePerMapCellType nil)
  this)

    
(defn jinit_1 [this p_resourcePerMapCellType]
  (let [ l_resourcePerMapCellType (volatile! p_resourcePerMapCellType)]
    nil (jinitfields this)
        (JR/fset this :resourcePerMapCellType @l_resourcePerMapCellType))
  this)

(defn jnew_1 [p_resourcePerMapCellType ]
  (let [o (JR/alloc 'GeologicalGeographicMapCellPositionFactory)] (jinit_1 o p_resourcePerMapCellType) o))

    
(defn jm_getInstance_7 [this p_geographicMapInterface p_i_column p_i_row p_columns p_rows p_width p_height]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_i_column (volatile! p_i_column) l_i_row (volatile! p_i_row) l_columns (volatile! p_columns) l_rows (volatile! p_rows) l_width (volatile! p_width) l_height (volatile! p_height) l_tiledLayer (volatile! nil) l_resources (volatile! nil)]
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (vreset! l_resources (int (JR/unchecked-add (JR/aget* (JR/fget this :resourcePerMapCellType) (JR/invoke @l_tiledLayer :jm_getCell_2 @l_i_column @l_i_row)) (JR/invoke (JR/scall 'MyRandomFactory :jm_getInstance_0) :jm_getAbsoluteNextInt_1 1000))))
        (GeologicalGeographicMapCellPosition/jnew_7 @l_i_column @l_i_row @l_columns @l_rows @l_width @l_height (GeologicalResource/jnew_1 @l_resources))))
(JR/signature 'GeologicalGeographicMapCellPositionFactory :jm_getInstance_7 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;IIIIII" 'jm_getInstance_7)



