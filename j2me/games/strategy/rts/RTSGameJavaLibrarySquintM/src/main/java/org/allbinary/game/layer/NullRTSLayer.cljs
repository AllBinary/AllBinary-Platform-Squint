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
;; package org.allbinary.game.layer

(ns NullRTSLayer (:require-macros [JR]))

(JR/register 'NullRTSLayer 'NullPathFindingLayer '[RTSPlayerLayerInterface])

(def jsv_NULL_RTS_LAYER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_RTS_LAYER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_RTS_LAYER)
(defn jstatic_set_NULL_RTS_LAYER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_RTS_LAYER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_RTS_LAYER (NullRTSLayer/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (NullPathFindingLayer/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullRTSLayer)] (jinit_0 o) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_processInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRTSLayer :jm_processInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processInput_1)

    
(defn jm_initInputProcessors_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getGameNotificationHud_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getCurrentScrollSelectionForm_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setCurrentScrollSelectionForm_1 [this p_currentScrollSelectionForm]
  (let [ l_currentScrollSelectionForm (volatile! p_currentScrollSelectionForm)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRTSLayer :jm_setCurrentScrollSelectionForm_1 "Lorg/allbinary/graphics/form/ScrollSelectionForm;" 'jm_setCurrentScrollSelectionForm_1)

    
(defn jm_getBuildingScrollSelectionForm_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getPlayerGameInput_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRTSLayer :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onDestroyed_1 [this p_destroyedEvent]
  (let [ l_destroyedEvent (volatile! p_destroyedEvent)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRTSLayer :jm_onDestroyed_1 "Lorg/allbinary/game/combat/destroy/event/DestroyedEvent;" 'jm_onDestroyed_1)

    
(defn jm_processTick_1 [this p_allBinaryLayerManager]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRTSLayer :jm_processTick_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processTick_1)

    
(defn jm_getCapital_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getRTSFormInput_0 [this]
  (let []
        (JR/scall 'NullRTSFormInputFactory :jm_getInstance_0)))

    
(defn jm_add_1 [this p_sound]
  (let [ l_sound (volatile! p_sound)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullRTSLayer :jm_add_1 "Lorg/allbinary/media/audio/Sound;" 'jm_add_1)

    
(defn jm_getPlayerOwnedRTSLayers_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_implmentsArtificialIntelligenceCompositeInterface_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))



