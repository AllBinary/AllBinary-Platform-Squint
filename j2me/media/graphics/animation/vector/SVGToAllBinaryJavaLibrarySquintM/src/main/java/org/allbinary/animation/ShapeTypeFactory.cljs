;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2026 AllBinary 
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

(ns ShapeTypeFactory (:require-macros [JR]))

(JR/register 'ShapeTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ShapeTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :KEY_LINE nil)
  (JR/fdefault this :KEY_CIRCLE nil)
  (JR/fdefault this :KEY_RECTANGLE nil)
  (JR/fdefault this :KEY_RECT nil)
  (JR/fdefault this :LINE nil)
  (JR/fdefault this :CIRCLE nil)
  (JR/fdefault this :RECTANGLE nil)
    (JR/fset this :KEY_LINE "line")
    (JR/fset this :KEY_CIRCLE "circle")
    (JR/fset this :KEY_RECTANGLE "rectangle")
    (JR/fset this :KEY_RECT "rect")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ShapeTypeFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :LINE (ShapeType/jnew_1 (JR/fget this :KEY_LINE)))
        (JR/fset this :CIRCLE (ShapeType/jnew_1 (JR/fget this :KEY_CIRCLE)))
        (JR/fset this :RECTANGLE (ShapeType/jnew_1 (JR/fget this :KEY_RECTANGLE))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ShapeTypeFactory)] (jinit_0 o) o))



