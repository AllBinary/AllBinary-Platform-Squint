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
;; package org.allbinary.logic.control.contraints.size

(ns TwoDimensionalConstraint (:require-macros [JR]))

(JR/register 'TwoDimensionalConstraint nil '[TwoDimensionalConstraintInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :widthSizeConstraintInterface nil)
  (JR/fdefault this :heightSizeConstraintInterface nil)
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'TwoDimensionalConstraint)] (jinit_1 o p_node) o))

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/fget this :heightSizeConstraintInterface)))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/fget this :widthSizeConstraintInterface)))

    
(defn jm_setHeight_1 [this p_heightSizeConstraintInterface]
  (let [ l_heightSizeConstraintInterface (volatile! p_heightSizeConstraintInterface)]
        (JR/fset this :heightSizeConstraintInterface @l_heightSizeConstraintInterface)))
(JR/signature 'TwoDimensionalConstraint :jm_setHeight_1 "Lorg/allbinary/logic/control/contraints/size/SizeConstraintInterface;" 'jm_setHeight_1)

    
(defn jm_setWidth_1 [this p_widthSizeConstraintInterface]
  (let [ l_widthSizeConstraintInterface (volatile! p_widthSizeConstraintInterface)]
        (JR/fset this :widthSizeConstraintInterface @l_widthSizeConstraintInterface)))
(JR/signature 'TwoDimensionalConstraint :jm_setWidth_1 "Lorg/allbinary/logic/control/contraints/size/SizeConstraintInterface;" 'jm_setWidth_1)



