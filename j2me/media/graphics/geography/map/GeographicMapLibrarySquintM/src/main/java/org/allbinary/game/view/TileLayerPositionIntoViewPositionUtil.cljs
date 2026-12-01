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
;; package org.allbinary.game.view

(ns TileLayerPositionIntoViewPositionUtil (:require-macros [JR]))

(JR/register 'TileLayerPositionIntoViewPositionUtil nil '[])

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
  (let [o (JR/alloc 'TileLayerPositionIntoViewPositionUtil)] (jinit_0 o) o))

    
(defn jm_init_2 [p_gameCanvasInterface p_viewPosition]
  (let [this nil l_gameCanvasInterface (volatile! p_gameCanvasInterface) l_viewPosition (volatile! p_viewPosition) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_tiledLayer (volatile! nil)]
        (vreset! l_geographicMapCompositeInterface (JR/invoke @l_gameCanvasInterface :jm_getLayerManager_0))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (JR/invoke @l_viewPosition :jm_setTiledLayer_1 @l_tiledLayer)))



