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
;; package org.allbinary.game.view

(ns TileLayerPositionIntoViewPosition (:require-macros [JR]))

(JR/register 'TileLayerPositionIntoViewPosition 'ViewPosition '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :tiledLayer nil)
    (JR/fset this :tiledLayer (JR/scall 'NullLayer :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (ViewPosition/jinit_3 this 0 0 0) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TileLayerPositionIntoViewPosition)] (jinit_0 o) o))

    
(defn jm_getX_0 [this]
  (let []
        (- (JR/invoke-super 'ViewPosition this :jm_getX_0) (JR/invoke (JR/fget this :tiledLayer) :jm_getXP_0))))

    
(defn jm_getY_0 [this]
  (let []
        (- (JR/invoke-super 'ViewPosition this :jm_getY_0) (JR/invoke (JR/fget this :tiledLayer) :jm_getYP_0))))

    
(defn jm_getZ_0 [this]
  (let []
        (- (JR/invoke-super 'ViewPosition this :jm_getZ_0) (JR/invoke (JR/fget this :tiledLayer) :jm_getZP_0))))

    
(defn jm_setTiledLayer_1 [this p_tiledLayer]
  (let [ l_tiledLayer (volatile! p_tiledLayer)]
        (JR/fset this :tiledLayer @l_tiledLayer)))
(JR/signature 'TileLayerPositionIntoViewPosition :jm_setTiledLayer_1 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;" 'jm_setTiledLayer_1)



