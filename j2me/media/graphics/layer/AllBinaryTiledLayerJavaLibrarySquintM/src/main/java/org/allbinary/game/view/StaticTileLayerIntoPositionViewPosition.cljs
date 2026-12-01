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

(ns StaticTileLayerIntoPositionViewPosition (:require-macros [JR]))

(JR/register 'StaticTileLayerIntoPositionViewPosition 'ViewPosition '[])

(def jsv_tiledLayer (atom nil))
(def jsv_layer (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_tiledLayer [] (JR/ensure-init jclinit-state jclinit) @jsv_tiledLayer)
(defn jstatic_set_tiledLayer [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_tiledLayer v))
(defn jstatic_layer [] (JR/ensure-init jclinit-state jclinit) @jsv_layer)
(defn jstatic_set_layer [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_layer v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_tiledLayer (JR/scall 'NullLayer :jm_getInstance_0))
    (reset! jsv_layer (JR/sget 'AllBinaryLayer "NULL_ALLBINARY_LAYER"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        (ViewPosition/jinit_3 this 0 0 0) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StaticTileLayerIntoPositionViewPosition)] (jinit_0 o) o))

    
(defn jm_getX_0 [this]
  (let []
        (- (JR/invoke-super 'ViewPosition this :jm_getX_0) (JR/invoke (StaticTileLayerIntoPositionViewPosition/jstatic_tiledLayer) :jm_getXP_0))))

    
(defn jm_getY_0 [this]
  (let []
        (- (JR/invoke-super 'ViewPosition this :jm_getY_0) (JR/invoke (StaticTileLayerIntoPositionViewPosition/jstatic_tiledLayer) :jm_getYP_0))))

    
(defn jm_getZ_0 [this]
  (let []
        (- (JR/invoke-super 'ViewPosition this :jm_getZ_0) (JR/invoke (StaticTileLayerIntoPositionViewPosition/jstatic_tiledLayer) :jm_getZP_0))))

    
(defn jm_setTiledLayer_1 [p_tiledLayer]
  (let [this nil l_tiledLayer (volatile! p_tiledLayer)]
        (StaticTileLayerIntoPositionViewPosition/jstatic_set_tiledLayer @l_tiledLayer)))



