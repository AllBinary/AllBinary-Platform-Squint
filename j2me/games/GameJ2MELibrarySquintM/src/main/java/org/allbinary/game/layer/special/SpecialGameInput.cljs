;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.game.layer.special

(ns SpecialGameInput (:require-macros [JR]))

(JR/register 'SpecialGameInput nil '[SpecialGameInputInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SpecialGameInput)] (jinit_0 o) o))

    
(defn jm_up_0 [this]
  (let []
        nil))

    
(defn jm_down_0 [this]
  (let []
        nil))

    
(defn jm_right_0 [this]
  (let []
        nil))

    
(defn jm_left_0 [this]
  (let []
        nil))

    
(defn jm_strafeLeft_0 [this]
  (let []
        nil))

    
(defn jm_strafeRight_0 [this]
  (let []
        nil))

    
(defn jm_fire_2 [this p_layerManager p_gameKeyEvent]
  (let [ l_layerManager (volatile! p_layerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        nil))
(JR/signature 'SpecialGameInput :jm_fire_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_fire_2)

    
(defn jm_special1_2 [this p_layerManager p_gameKeyEvent]
  (let [ l_layerManager (volatile! p_layerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        nil))
(JR/signature 'SpecialGameInput :jm_special1_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_special1_2)

    
(defn jm_special2_2 [this p_layerManager p_gameKeyEvent]
  (let [ l_layerManager (volatile! p_layerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        nil))
(JR/signature 'SpecialGameInput :jm_special2_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_special2_2)

    
(defn jm_special3_2 [this p_layerManager p_gameKeyEvent]
  (let [ l_layerManager (volatile! p_layerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        nil))
(JR/signature 'SpecialGameInput :jm_special3_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_special3_2)

    
(defn jm_special4_2 [this p_layerManager p_gameKeyEvent]
  (let [ l_layerManager (volatile! p_layerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        nil))
(JR/signature 'SpecialGameInput :jm_special4_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_special4_2)

    
(defn jm_special5_2 [this p_layerManager p_gameKeyEvent]
  (let [ l_layerManager (volatile! p_layerManager) l_gameKeyEvent (volatile! p_gameKeyEvent)]
        nil))
(JR/signature 'SpecialGameInput :jm_special5_2 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_special5_2)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        nil))
(JR/signature 'SpecialGameInput :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_paintThreed_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        nil))
(JR/signature 'SpecialGameInput :jm_paintThreed_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paintThreed_1)



