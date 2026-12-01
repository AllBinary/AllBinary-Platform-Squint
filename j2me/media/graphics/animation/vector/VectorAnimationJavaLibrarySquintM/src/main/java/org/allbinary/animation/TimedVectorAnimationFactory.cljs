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
;; package org.allbinary.animation

(ns TimedVectorAnimationFactory (:require-macros [JR]))

(JR/register 'TimedVectorAnimationFactory nil '[VectorAnimationFactoryInterface])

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
  (let [o (JR/alloc 'TimedVectorAnimationFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_points p_basicColor]
  (let [ l_points (volatile! p_points) l_basicColor (volatile! p_basicColor)]
        (TimedVectorAnimation/jnew_3 @l_points @l_basicColor (JR/scall 'AnimationBehavior :jm_getInstance_0))))
(JR/signature 'TimedVectorAnimationFactory :jm_getInstance_2 "[[[ILorg/allbinary/graphics/color/BasicColor;" 'jm_getInstance_2)



