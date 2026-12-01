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

(ns GeologicalGeographicMapCellPositionFactoryInitVisitor (:require-macros [JR]))

(JR/register 'GeologicalGeographicMapCellPositionFactoryInitVisitor nil '[GeographicMapCellPositionFactoryInitVisitorInterface])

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
  (let [o (JR/alloc 'GeologicalGeographicMapCellPositionFactoryInitVisitor)] (jinit_0 o) o))

    
(defn jm_visit_2 [this p_tiledLayer p_cellPosition]
  (let [ l_tiledLayer (volatile! p_tiledLayer) l_cellPosition (volatile! p_cellPosition) l_geologicalGeographicMapCellPosition (volatile! nil)]
        (vreset! l_geologicalGeographicMapCellPosition @l_cellPosition)
        (JR/invoke (JR/invoke @l_geologicalGeographicMapCellPosition :jm_getGeologicalResource_0) :jm_init_0)))
(JR/signature 'GeologicalGeographicMapCellPositionFactoryInitVisitor :jm_visit_2 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_visit_2)



