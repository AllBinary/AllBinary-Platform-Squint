;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.input

(ns SelectRTSLayerVisitorFactory (:require-macros [JR]))

(JR/register 'SelectRTSLayerVisitorFactory nil '[SelectRTSLayerVisitorFactoryInterface])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SelectRTSLayerVisitorFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SelectRTSLayerVisitorFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SelectRTSLayerVisitorFactory)] (jinit_0 o) o))

    
(defn jm_create_1 [this p_selectedRTSLayersPlayerGameInput]
  (let [ l_selectedRTSLayersPlayerGameInput (volatile! p_selectedRTSLayersPlayerGameInput)]
        (SelectRTSLayerVisitor/jnew_0)))
(JR/signature 'SelectRTSLayerVisitorFactory :jm_create_1 "Lorg/allbinary/game/input/SelectedRTSLayersPlayerGameInput;" 'jm_create_1)



