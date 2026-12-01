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
;; package org.allbinary.game.layer.pickup

(ns RaceTrackPickupLayer (:require-macros [JR]))

(JR/register 'RaceTrackPickupLayer 'PickupLayer '[])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "RaceTrackPickupLayer")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :viewPositionEventHandler nil)
    (JR/fset this :viewPositionEventHandler (JR/scall 'ViewPositionEventHandler :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (PickupLayer/jinit_7 this (RaceTrackPickupLayer/jstatic_NAME) (JR/sget 'RemoteInfo "REMOTE_INFO") 0 (JR/sget 'CountedPickedUpLayerInterfaceFactory "NULL_COUNTED_PICKUP_LAYER_FACTORY") (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0) (Rectangle/jnew_3 (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO) 0 0) (TileLayerPositionIntoViewPosition/jnew_0)) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackPickupLayer)] (jinit_0 o) o))

    
(defn jm_setTiledLayer_1 [this p_tiledLayer]
  (let [ l_tiledLayer (volatile! p_tiledLayer) l_viewPosition (volatile! nil)]
        (vreset! l_viewPosition (JR/invoke this :jm_getViewPosition_0))
        (JR/invoke @l_viewPosition :jm_setTiledLayer_1 @l_tiledLayer)
        (JR/invoke (JR/fget this :viewPositionEventHandler) :jm_addListener_1 this)))
(JR/signature 'RaceTrackPickupLayer :jm_setTiledLayer_1 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;" 'jm_setTiledLayer_1)

    
(defn jm_setDestroyed_1 [this p_destroyed]
  (let [ l_destroyed (volatile! p_destroyed)]
        (JR/invoke-super 'PickupLayer this :jm_setDestroyed_1 @l_destroyed)
        (if (JR/invoke this :jm_isDestroyed_0)
            (do
            (JR/invoke (JR/fget this :viewPositionEventHandler) :jm_removeListener_1 this)))))
(JR/signature 'RaceTrackPickupLayer :jm_setDestroyed_1 "Z" 'jm_setDestroyed_1)



