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

(ns NoGeographicMapCellPositionFactoryInitVisitor (:require-macros [JR]))

(JR/register 'NoGeographicMapCellPositionFactoryInitVisitor nil '[GeographicMapCellPositionFactoryInitVisitorInterface])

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
  (let [o (JR/alloc 'NoGeographicMapCellPositionFactoryInitVisitor)] (jinit_0 o) o))

    
(defn jm_visit_2 [this p_tiledLayer p_cellPosition]
  (let [ l_tiledLayer (volatile! p_tiledLayer) l_cellPosition (volatile! p_cellPosition)]
        nil))
(JR/signature 'NoGeographicMapCellPositionFactoryInitVisitor :jm_visit_2 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_visit_2)



