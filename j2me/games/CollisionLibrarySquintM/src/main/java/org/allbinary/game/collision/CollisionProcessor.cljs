;; Generated Code Do Not Modify
;; package org.allbinary.game.collision

(ns CollisionProcessor (:require-macros [JR]))

(JR/register 'CollisionProcessor nil '[])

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
  (let [o (JR/alloc 'CollisionProcessor)] (jinit_0 o) o))

    
(defn jm_isCollision_2 [this p_myLayer p_myLayer2]
  (let [ l_myLayer (volatile! p_myLayer) l_myLayer2 (volatile! p_myLayer2)]
        false))
(JR/signature 'CollisionProcessor :jm_isCollision_2 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/layer/AllBinaryLayer;" 'jm_isCollision_2)



