;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.layer

(ns LinePathAnimation (:require-macros [JR]))

(JR/register 'LinePathAnimation nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LinePathAnimation/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LinePathAnimation)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LinePathAnimation/jstatic_instance)))

    
(defn jm_paint_4 [this p_graphics p_point p_nextPoint p_tiledLayer]
  (let [ l_graphics (volatile! p_graphics) l_point (volatile! p_point) l_nextPoint (volatile! p_nextPoint) l_tiledLayer (volatile! p_tiledLayer)]
        (JR/invoke @l_graphics :jm_drawLine_4 (JR/invoke @l_nextPoint :jm_getX_0) (JR/invoke @l_nextPoint :jm_getY_0) (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_point :jm_getY_0))))
(JR/signature 'LinePathAnimation :jm_paint_4 "Ljavax/microedition/lcdui/Graphics;Lorg/allbinary/graphics/GPoint;Lorg/allbinary/graphics/GPoint;Lorg/allbinary/layer/Layer;" 'jm_paint_4)



