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
;; package org.allbinary.game.layer.geological.resources

(ns GeologicalGeographicMapCellPosition (:require-macros [JR]))

(JR/register 'GeologicalGeographicMapCellPosition 'GeographicMapCellPosition '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :geologicalResource nil)
  this)

    
(defn jinit_7 [this p_column p_row p_columns p_rows p_width p_height p_geologicalResource]
  (let [ l_column (volatile! p_column) l_row (volatile! p_row) l_columns (volatile! p_columns) l_rows (volatile! p_rows) l_width (volatile! p_width) l_height (volatile! p_height) l_geologicalResource (volatile! p_geologicalResource)]
        (GeographicMapCellPosition/jinit_6 this @l_column @l_row @l_columns @l_rows @l_width @l_height) (jinitfields this)
        (JR/fset this :geologicalResource @l_geologicalResource))
  this)

(defn jnew_7 [p_column p_row p_columns p_rows p_width p_height p_geologicalResource ]
  (let [o (JR/alloc 'GeologicalGeographicMapCellPosition)] (jinit_7 o p_column p_row p_columns p_rows p_width p_height p_geologicalResource) o))

    
(defn jm_getGeologicalResource_0 [this]
  (let []
        (JR/fget this :geologicalResource)))



