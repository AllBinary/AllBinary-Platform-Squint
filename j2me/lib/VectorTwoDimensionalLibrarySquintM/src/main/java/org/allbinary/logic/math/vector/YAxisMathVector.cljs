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
;; package org.allbinary.logic.math.vector

(ns YAxisMathVector (:require-macros [JR]))

(JR/register 'YAxisMathVector 'MathVector '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_magnitudeBasicDecimal p_direction]
  (let [ l_magnitudeBasicDecimal (volatile! p_magnitudeBasicDecimal) l_direction (volatile! p_direction)]
        (MathVector/jinit_2 this @l_magnitudeBasicDecimal @l_direction) (jinitfields this)
        (JR/invoke this :jm_calculate_0))
  this)

(defn jnew_2 [p_magnitudeBasicDecimal p_direction ]
  (let [o (JR/alloc 'YAxisMathVector)] (jinit_2 o p_magnitudeBasicDecimal p_direction) o))

    
(defn jm_getResult_0 [this]
  (let []
        (JR/fget this :resultBasicDecimal)))

    
(defn jm_calculate_0 [this]
  (let [ l_result (volatile! nil)]
        (vreset! l_result (JR/scall 'YAxisMathVectorUtil :jm_calculate_2 (JR/invoke (JR/invoke this :jm_getMagnitude_0) :jm_getUnscaled_0) (JR/invoke this :jm_getDirection_0)))
        (JR/fset this :resultBasicDecimal (BasicDecimal/jnew_1 @l_result))))



