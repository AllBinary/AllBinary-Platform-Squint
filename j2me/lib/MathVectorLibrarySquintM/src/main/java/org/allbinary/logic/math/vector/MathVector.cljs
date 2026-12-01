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

(ns MathVector (:require-macros [JR]))

(JR/register 'MathVector nil '[MathVectorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :magnitudeBasicDecimal nil)
  (JR/fdefault this :direction 0)
  (JR/fdefault this :resultBasicDecimal nil)
  this)

    
(defn jinit_2 [this p_magnitudeBasicDecimal p_direction]
  (let [ l_magnitudeBasicDecimal (volatile! p_magnitudeBasicDecimal) l_direction (volatile! p_direction)]
    nil (jinitfields this)
        (JR/fset this :magnitudeBasicDecimal @l_magnitudeBasicDecimal)
        (JR/fset this :direction @l_direction))
  this)

(defn jnew_2 [p_magnitudeBasicDecimal p_direction ]
  (let [o (JR/alloc 'MathVector)] (jinit_2 o p_magnitudeBasicDecimal p_direction) o))

    
(defn jm_getMagnitude_0 [this]
  (let []
        (JR/fget this :magnitudeBasicDecimal)))

    
(defn jm_getDirection_0 [this]
  (let []
        (JR/fget this :direction)))

    
(defn jm_getResult_0 [this]
  (let []
        (JR/fget this :resultBasicDecimal)))



