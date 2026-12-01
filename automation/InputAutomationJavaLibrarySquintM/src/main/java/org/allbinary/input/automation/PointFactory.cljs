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
;; package org.allbinary.input.automation

(ns PointFactory (:require-macros [JR]))

(JR/register 'PointFactory nil '[])

(def jsv_pointArray (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_pointArray [] (JR/ensure-init jclinit-state jclinit) @jsv_pointArray)
(defn jstatic_set_pointArray [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_pointArray v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_pointArray (JR/anew "Object" 2 3000 3000))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PointFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [p_x p_y]
  (let [this nil l_x (volatile! p_x) l_y (volatile! p_y) l_point (volatile! nil)]
        (vreset! l_point (JR/aget* (JR/aget* (PointFactory/jstatic_pointArray) @l_x) @l_y))
        (if (nil? @l_point)
            (do
            (JR/aset* (JR/aget* (PointFactory/jstatic_pointArray) @l_x) @l_y (JR/jvm-new java.awt.Point @l_x @l_y))
            (vreset! l_point (JR/aget* (JR/aget* (PointFactory/jstatic_pointArray) @l_x) @l_y))))
        @l_point))



