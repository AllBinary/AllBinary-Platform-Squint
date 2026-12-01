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

(ns SelectedRTSLayersPlayerDowngradeGameInputProcessor (:require-macros [JR]))

(JR/register 'SelectedRTSLayersPlayerDowngradeGameInputProcessor 'SelectedRTSLayersPlayerGameInputProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_selectedRTSLayersPlayerGameInput]
  (let [ l_selectedRTSLayersPlayerGameInput (volatile! p_selectedRTSLayersPlayerGameInput)]
        (SelectedRTSLayersPlayerGameInputProcessor/jinit_1 this @l_selectedRTSLayersPlayerGameInput) (jinitfields this))
  this)

(defn jnew_1 [p_selectedRTSLayersPlayerGameInput ]
  (let [o (JR/alloc 'SelectedRTSLayersPlayerDowngradeGameInputProcessor)] (jinit_1 o p_selectedRTSLayersPlayerGameInput) o))

    
(defn jm_processEvent_2 [this p_allbinaryLayerManager p_gameKeyEvent]
  (let [ l_allbinaryLayerManager (volatile! p_allbinaryLayerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        (JR/invoke (JR/fget this :selectedRTSLayersPlayerGameInput) :jm_downgrade_0)))
(JR/signature 'SelectedRTSLayersPlayerDowngradeGameInputProcessor :jm_processEvent_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_processEvent_2)



