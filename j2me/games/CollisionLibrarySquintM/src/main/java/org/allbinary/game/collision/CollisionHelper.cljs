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
;; package org.allbinary.game.collision

(ns CollisionHelper (:require-macros [JR]))

(JR/register 'CollisionHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :sourceLayerInterface nil)
  this)

    
(defn jinit_1 [this p_sourceLayerInterface]
  (let [ l_sourceLayerInterface (volatile! p_sourceLayerInterface)]
    nil (jinitfields this)
        (JR/fset this :sourceLayerInterface @l_sourceLayerInterface))
  this)

(defn jnew_1 [p_sourceLayerInterface ]
  (let [o (JR/alloc 'CollisionHelper)] (jinit_1 o p_sourceLayerInterface) o))

    
(defn jm_isCollidable_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface)]
        true))
(JR/signature 'CollisionHelper :jm_isCollidable_1 "Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_isCollidable_1)

    
(defn jm_getOwnerLayerInterface_0 [this]
  (let []
        (JR/fget this :sourceLayerInterface)))

    
(defn jm_setOwnerLayerInterface_1 [this p_sourceLayerInterface]
  (let [ l_sourceLayerInterface (volatile! p_sourceLayerInterface)]
        (JR/fset this :sourceLayerInterface @l_sourceLayerInterface)))
(JR/signature 'CollisionHelper :jm_setOwnerLayerInterface_1 "Lorg/allbinary/layer/AllBinaryLayer;" 'jm_setOwnerLayerInterface_1)



