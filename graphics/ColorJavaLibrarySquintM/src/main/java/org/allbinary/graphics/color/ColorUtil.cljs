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
;; package org.allbinary.graphics.color

(ns ColorUtil (:require-macros [JR]))

(JR/register 'ColorUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ColorUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ColorUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ColorUtil/jstatic_instance)))

    
(defn jm_isGreyishOrWhiteLike_1 [this p_color]
  (let [ l_color (volatile! p_color)](JR/method
        (if (or (or (> (abs (int (JR/unchecked-subtract (JR/invoke @l_color :jm_getRed_0) (JR/invoke @l_color :jm_getGreen_0)))) 20) (> (abs (int (JR/unchecked-subtract (JR/invoke @l_color :jm_getRed_0) (JR/invoke @l_color :jm_getBlue_0)))) 20)) (> (abs (int (JR/unchecked-subtract (JR/invoke @l_color :jm_getGreen_0) (JR/invoke @l_color :jm_getBlue_0)))) 20))
            (do
            (JR/jreturn false)))
        true)))
(JR/signature 'ColorUtil :jm_isGreyishOrWhiteLike_1 "Ljava/awt/Color;" 'jm_isGreyishOrWhiteLike_1)

    
(defn jm_isDark_1 [this p_color]
  (let [ l_color (volatile! p_color)](JR/method
        (if (and (and (< (JR/invoke @l_color :jm_getRed_0) (int 0x77)) (< (JR/invoke @l_color :jm_getRed_0) (int 0x77))) (< (JR/invoke @l_color :jm_getRed_0) (int 0x77)))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'ColorUtil :jm_isDark_1 "Ljava/awt/Color;" 'jm_isDark_1)



