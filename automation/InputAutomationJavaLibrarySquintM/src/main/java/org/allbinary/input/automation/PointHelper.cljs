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

(ns PointHelper (:require-macros [JR]))

(JR/register 'PointHelper nil '[])

(def jsv_two (atom 0.0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_two [] (JR/ensure-init jclinit-state jclinit) @jsv_two)
(defn jstatic_set_two [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_two v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_two 2.0)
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
  (let [o (JR/alloc 'PointHelper)] (jinit_0 o) o))

    
(defn jm_getCenterPoint_1 [p_rectangle]
  (let [this nil l_rectangle (volatile! p_rectangle) l_x (volatile! nil) l_y (volatile! nil)]
        (vreset! l_x (JR/add (double (JR/c2i (JR/invoke @l_rectangle :jm_getX_0))) (/ (double (double (JR/c2i (JR/invoke @l_rectangle :jm_getWidth_0)))) (PointHelper/jstatic_two))))
        (vreset! l_y (JR/add (double (JR/c2i (JR/invoke @l_rectangle :jm_getY_0))) (/ (double (double (JR/c2i (JR/invoke @l_rectangle :jm_getHeight_0)))) (PointHelper/jstatic_two))))
        (JR/scall 'PointFactory :jm_getInstance_2 (JR/d2i @l_x) (JR/d2i @l_y))))



