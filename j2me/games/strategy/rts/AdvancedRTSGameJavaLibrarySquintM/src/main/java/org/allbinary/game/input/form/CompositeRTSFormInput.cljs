;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.input.form

(ns CompositeRTSFormInput (:require-macros [JR]))

(JR/register 'CompositeRTSFormInput 'RTSFormInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rtsFormInputArray nil)
  (JR/fdefault this :itemIndex nil)
  (JR/fdefault this :isPrimaryWaypointCreator false)
  this)

    
(defn jinit_3 [this p_groupInterface p_isPrimaryWaypointCreator p_itemIndex]
  (let [ l_groupInterface (volatile! p_groupInterface) l_isPrimaryWaypointCreator (volatile! p_isPrimaryWaypointCreator) l_itemIndex (volatile! p_itemIndex)]
        (RTSFormInput/jinit_1 this @l_groupInterface) (jinitfields this)
        (JR/fset this :itemIndex @l_itemIndex)
        (JR/fset this :isPrimaryWaypointCreator @l_isPrimaryWaypointCreator)
        (JR/fset this :rtsFormInputArray (JR/anew "Object" 1 2))
        (JR/aset* (JR/fget this :rtsFormInputArray) 0 (WaypointRTSFormInput/jnew_2 (JR/fget this :groupInterfaceArray) @l_isPrimaryWaypointCreator))
        (JR/aset* (JR/fget this :rtsFormInputArray) 1 (UnitRTSFormInput/jnew_1 (JR/fget this :groupInterfaceArray))))
  this)

(defn jnew_3 [p_groupInterface p_isPrimaryWaypointCreator p_itemIndex ]
  (let [o (JR/alloc 'CompositeRTSFormInput)] (jinit_3 o p_groupInterface p_isPrimaryWaypointCreator p_itemIndex) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_size (JR/alen (JR/fget this :rtsFormInputArray)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) @l_index) :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)))))
(JR/signature 'CompositeRTSFormInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_processAtPoint_4 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_point (volatile! p_point) l_scrollSelectionForm (volatile! nil) l_index (volatile! nil)]
        (vreset! l_scrollSelectionForm (JR/invoke @l_rtsPlayerLayerInterface :jm_getCurrentScrollSelectionForm_0))
        (vreset! l_index (JR/invoke @l_scrollSelectionForm :jm_getSelectedIndexForPoint_1 @l_point))
        (if (and (JR/invoke this :jm_isStickyItemSelected_0) (JR/eq @l_associatedRtsLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (if (<= (JR/invoke this :jm_getSelectedStickyItemIndex_0) (JR/aget* (JR/fget this :itemIndex) 0))
                (do
                (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_processAtPoint_4 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_point))))
            (if (> @l_index (JR/aget* (JR/fget this :itemIndex) 0))
            (do
            (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 1) :jm_processAtPoint_4 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_point))))))
(JR/signature 'CompositeRTSFormInput :jm_processAtPoint_4 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/GPoint;" 'jm_processAtPoint_4)

    
(defn jm_processGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_index (volatile! p_index) l_commonStrings (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :INDEX_LABEL)) (JR/s @l_index))) (JR/s " > "))) (JR/s (JR/aget* (JR/fget this :itemIndex) 0))) this (JR/fget @l_commonStrings :PROCESS))
        (if (and (JR/invoke this :jm_isStickyItemSelected_0) (JR/eq @l_associatedRtsLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (if (<= (JR/invoke this :jm_getSelectedStickyItemIndex_0) (JR/aget* (JR/fget this :itemIndex) 0))
                (do
                (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_processGameSpecific_5 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_item @l_index))))
            (if (> @l_index (JR/aget* (JR/fget this :itemIndex) 0))
            (do
            (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 1) :jm_processGameSpecific_5 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_item @l_index))))))
(JR/signature 'CompositeRTSFormInput :jm_processGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processGameSpecific_5)

    
(defn jm_processSticky_4 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_point (volatile! p_point)]
        (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_processSticky_4 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_point)))
(JR/signature 'CompositeRTSFormInput :jm_processSticky_4 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/GPoint;" 'jm_processSticky_4)

    
(defn jm_processStickyGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_index (volatile! p_index)]
        (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_processStickyGameSpecific_5 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_item @l_index)))
(JR/signature 'CompositeRTSFormInput :jm_processStickyGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processStickyGameSpecific_5)

    
(defn jm_getSelectedStickyItemIndex_0 [this]
  (let []
        (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_getSelectedStickyItemIndex_0)))

    
(defn jm_isStickyItemSelected_0 [this]
  (let []
        (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_isStickyItemSelected_0)))

    
(defn jm_setStickyItemSelected_1 [this p_stickyItemSelected]
  (let [ l_stickyItemSelected (volatile! p_stickyItemSelected)]
        (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_setStickyItemSelected_1 @l_stickyItemSelected)))
(JR/signature 'CompositeRTSFormInput :jm_setStickyItemSelected_1 "Z" 'jm_setStickyItemSelected_1)

    
(defn jm_getSelectedStickyItem_0 [this]
  (let []
        (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_getSelectedStickyItem_0)))

    
(defn jm_setSelectedStickyItem_1 [this p_selectedStickyItem]
  (let [ l_selectedStickyItem (volatile! p_selectedStickyItem)]
        (JR/invoke (JR/aget* (JR/fget this :rtsFormInputArray) 0) :jm_setSelectedStickyItem_1 @l_selectedStickyItem)))
(JR/signature 'CompositeRTSFormInput :jm_setSelectedStickyItem_1 "Lorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_setSelectedStickyItem_1)



