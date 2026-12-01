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
;; package org.allbinary.game.input

(ns OptimizedGameInputLayerProcessorForCollidableLayer (:require-macros [JR]))

(JR/register 'OptimizedGameInputLayerProcessorForCollidableLayer 'LayerProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        (LayerProcessor/jinit_1 this (OptimizedGameInputLayerManager/jnew_0)) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OptimizedGameInputLayerProcessorForCollidableLayer)] (jinit_0 o) o))

    
(defn jm_processAt_3 [this p_allBinaryLayerManager p_layerInterface p_index]
  (let [ l_allBinaryLayerManager (volatile! p_allBinaryLayerManager) l_layerInterface (volatile! p_layerInterface) l_index (volatile! p_index) l_gameInputInterface (volatile! nil)]
        (vreset! l_gameInputInterface @l_layerInterface)
        (JR/invoke @l_gameInputInterface :jm_processInput_1 @l_allBinaryLayerManager)))
(JR/signature 'OptimizedGameInputLayerProcessorForCollidableLayer :jm_processAt_3 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/layer/AllBinaryLayer;I" 'jm_processAt_3)

    
(defn jm_isProcessorLayer_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface)]
        (if (JR/invoke @l_layerInterface :jm_implmentsGameInputInterface_0)
            (do
            true)
            (do
            false))))
(JR/signature 'OptimizedGameInputLayerProcessorForCollidableLayer :jm_isProcessorLayer_1 "Lorg/allbinary/layer/AllBinaryLayer;" 'jm_isProcessorLayer_1)



