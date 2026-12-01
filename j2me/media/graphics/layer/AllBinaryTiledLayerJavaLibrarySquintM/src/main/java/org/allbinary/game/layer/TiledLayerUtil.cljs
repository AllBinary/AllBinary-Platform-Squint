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
;; package org.allbinary.game.layer

(ns TiledLayerUtil (:require-macros [JR]))

(JR/register 'TiledLayerUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TiledLayerUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TiledLayerUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TiledLayerUtil/jstatic_instance)))

    
(defn jm_keepOnBorderdMapX_4 [this p_terrainTiledLayer p_x p_width p_mapBorderBufferWidth]
  (let [ l_terrainTiledLayer (volatile! p_terrainTiledLayer) l_x (volatile! p_x) l_width (volatile! p_width) l_mapBorderBufferWidth (volatile! p_mapBorderBufferWidth) l_newX (volatile! nil) l_maxRight (volatile! nil)]
        (vreset! l_newX @l_x)
        (vreset! l_maxRight (int (JR/unchecked-subtract (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getWidth_0) @l_width)) @l_mapBorderBufferWidth)))
        (if (> (int (JR/unchecked-add @l_x @l_width)) @l_maxRight)
            (do
            (vreset! l_newX @l_maxRight)))
        (if (< @l_x @l_mapBorderBufferWidth)
            (do
            (vreset! l_newX @l_mapBorderBufferWidth)))
        @l_newX))
(JR/signature 'TiledLayerUtil :jm_keepOnBorderdMapX_4 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;III" 'jm_keepOnBorderdMapX_4)

    
(defn jm_keepOnBorderdMapY_4 [this p_terrainTiledLayer p_y p_height p_mapBorderBufferHeight]
  (let [ l_terrainTiledLayer (volatile! p_terrainTiledLayer) l_y (volatile! p_y) l_height (volatile! p_height) l_mapBorderBufferHeight (volatile! p_mapBorderBufferHeight) l_newY (volatile! nil) l_maxBottom (volatile! nil)]
        (vreset! l_newY @l_y)
        (vreset! l_maxBottom (int (JR/unchecked-subtract (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getHeight_0) @l_height)) @l_mapBorderBufferHeight)))
        (if (> (int (JR/unchecked-add @l_y @l_height)) @l_maxBottom)
            (do
            (vreset! l_newY @l_maxBottom)))
        (if (< @l_y @l_mapBorderBufferHeight)
            (do
            (vreset! l_newY @l_mapBorderBufferHeight)))
        @l_newY))
(JR/signature 'TiledLayerUtil :jm_keepOnBorderdMapY_4 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;III" 'jm_keepOnBorderdMapY_4)

    
(defn jm_keepOnMapX_3 [this p_terrainTiledLayer p_x p_width]
  (let [ l_terrainTiledLayer (volatile! p_terrainTiledLayer) l_x (volatile! p_x) l_width (volatile! p_width) l_newX (volatile! nil) l_maxRight (volatile! nil)]
        (vreset! l_newX @l_x)
        (vreset! l_maxRight (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getWidth_0) @l_width)))
        (if (>= @l_x @l_maxRight)
            (do
            (vreset! l_newX @l_maxRight)))
        (if (< @l_x 0)
            (do
            (vreset! l_newX 0)))
        @l_newX))
(JR/signature 'TiledLayerUtil :jm_keepOnMapX_3 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;II" 'jm_keepOnMapX_3)

    
(defn jm_keepOnMapY_3 [this p_terrainTiledLayer p_y p_height]
  (let [ l_terrainTiledLayer (volatile! p_terrainTiledLayer) l_y (volatile! p_y) l_height (volatile! p_height) l_newY (volatile! nil) l_maxBottom (volatile! nil)]
        (vreset! l_newY @l_y)
        (vreset! l_maxBottom (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getHeight_0) @l_height)))
        (if (>= @l_y @l_maxBottom)
            (do
            (vreset! l_newY @l_maxBottom)))
        (if (< @l_y 0)
            (do
            (vreset! l_newY 0)))
        @l_newY))
(JR/signature 'TiledLayerUtil :jm_keepOnMapY_3 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;II" 'jm_keepOnMapY_3)



