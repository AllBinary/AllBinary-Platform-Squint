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
;; package org.allbinary.game.input.form

(ns RTSFormInput (:require-macros [JR]))

(JR/register 'RTSFormInput nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :groupCommonFactory nil)
  (JR/fdefault this :hashtable nil)
  (JR/fdefault this :newUnconstructedRTSLayerInterfaceArray nil)
  (JR/fdefault this :groupInterfaceArray nil)
  (JR/fdefault this :selectedGeographicCellPosition nil)
  (JR/fdefault this :stickyItemSelected false)
  (JR/fdefault this :selectedStickyItemIndex 0)
  (JR/fdefault this :selectedStickyItem nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :groupCommonFactory (JR/scall 'GroupCommonFactory :jm_getInstance_0))
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
    (JR/fset this :newUnconstructedRTSLayerInterfaceArray (JR/anew "Object" 1 7))
    (JR/fset this :selectedGeographicCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :selectedStickyItem (JR/scall 'ABCustomItem :jm_getNullInstance_0))
  this)

    
(defn jinit_1 [this p_groupInterfaceArray]
  (let [ l_groupInterfaceArray (volatile! p_groupInterfaceArray) l_size (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_size (JR/alen (JR/fget this :newUnconstructedRTSLayerInterfaceArray)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :newUnconstructedRTSLayerInterfaceArray) @l_index (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))))
        (JR/fset this :groupInterfaceArray @l_groupInterfaceArray)
        (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :NAME) (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :DOWN))
        (if (some? @l_groupInterfaceArray)
            (do
            (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/fget (JR/fget this :groupCommonFactory) :ID) @l_groupInterfaceArray))))
  this)

(defn jnew_1 [p_groupInterfaceArray ]
  (let [o (JR/alloc 'RTSFormInput)] (jinit_1 o p_groupInterfaceArray) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager)]
        nil))
(JR/signature 'RTSFormInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_processAtPoint_4 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_point (volatile! p_point) l_index (volatile! nil) l_scrollSelectionForm (volatile! nil) l_item (volatile! nil)](JR/method
        (vreset! l_index (JR/invoke this :jm_getIndexAt_2 @l_rtsPlayerLayerInterface @l_point))
        (if (< @l_index 0)
            (do
            (JR/jreturn)))
        (vreset! l_scrollSelectionForm (JR/invoke @l_rtsPlayerLayerInterface :jm_getCurrentScrollSelectionForm_0))
        (vreset! l_item (JR/invoke @l_scrollSelectionForm :jm_get_1 @l_index))
        (if (nil? @l_item)
            (do
            (JR/jreturn)))
        (JR/invoke this :jm_processGameSpecific_5 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_item @l_index))))
(JR/signature 'RTSFormInput :jm_processAtPoint_4 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/GPoint;" 'jm_processAtPoint_4)

    
(defn jm_process_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager)]
        (JR/invoke this :jm_setAllBinaryGameLayerManager_1 @l_layerManager)))
(JR/signature 'RTSFormInput :jm_process_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_process_1)

    
(defn jm_processGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_index (volatile! p_index)]
        nil))
(JR/signature 'RTSFormInput :jm_processGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processGameSpecific_5)

    
(defn jm_processSticky_4 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_point]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_point (volatile! p_point) l_index (volatile! nil) l_scrollSelectionForm (volatile! nil) l_item (volatile! nil)](JR/method
        (vreset! l_index (JR/invoke this :jm_getIndexAt_2 @l_rtsPlayerLayerInterface @l_point))
        (if (< @l_index 0)
            (do
            (JR/jreturn false)))
        (vreset! l_scrollSelectionForm (JR/invoke @l_rtsPlayerLayerInterface :jm_getCurrentScrollSelectionForm_0))
        (vreset! l_item (JR/invoke @l_scrollSelectionForm :jm_get_1 @l_index))
        (if (nil? @l_item)
            (do
            (JR/jreturn false)))
        (JR/invoke this :jm_processStickyGameSpecific_5 @l_associatedRtsLayer @l_rtsPlayerLayerInterface @l_layerManager @l_item @l_index)
        true)))
(JR/signature 'RTSFormInput :jm_processSticky_4 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/GPoint;" 'jm_processSticky_4)

    
(defn jm_processStickyGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_index]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_index (volatile! p_index)]
        nil))
(JR/signature 'RTSFormInput :jm_processStickyGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processStickyGameSpecific_5)

    
(defn jm_getItemAt_2 [this p_rtsPlayerLayerInterface p_point]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_point (volatile! p_point) l_scrollSelectionForm (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Point: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_point))) this "getItemAt")
        (vreset! l_scrollSelectionForm (JR/invoke @l_rtsPlayerLayerInterface :jm_getCurrentScrollSelectionForm_0))
        (JR/invoke @l_scrollSelectionForm :jm_getSelectedItem_1 @l_point)))
(JR/signature 'RTSFormInput :jm_getItemAt_2 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/graphics/GPoint;" 'jm_getItemAt_2)

    
(defn jm_getIndexAt_2 [this p_rtsPlayerLayerInterface p_point]
  (let [ l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_point (volatile! p_point) l_scrollSelectionForm (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Point: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_point))) this "getItemAt")
        (vreset! l_scrollSelectionForm (JR/invoke @l_rtsPlayerLayerInterface :jm_getCurrentScrollSelectionForm_0))
        (JR/invoke @l_scrollSelectionForm :jm_getSelectedIndexForPoint_1 @l_point)))
(JR/signature 'RTSFormInput :jm_getIndexAt_2 "Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/graphics/GPoint;" 'jm_getIndexAt_2)

    
(defn jm_getInstance_3 [this p_layerManager p_aItem p_geographicMapCellPosition]
  (let [ l_layerManager (volatile! p_layerManager) l_aItem (volatile! p_aItem) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition) l_item (volatile! nil) l_layerInterfaceFactoryInterface (volatile! nil) l_cellPoint (volatile! nil)](JR/method
        (vreset! l_item @l_aItem)
        (vreset! l_layerInterfaceFactoryInterface (JR/invoke @l_item :jm_getLayerInterfaceFactoryInterface_0))
        (vreset! l_cellPoint (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
        (if (some? @l_layerInterfaceFactoryInterface)
            (do
            (JR/invoke (JR/fget this :hashtable) :jm_put_2 (JR/sget 'AllBinaryGameLayerManager "ID") @l_layerManager)
            (JR/jreturn (JR/invoke @l_layerInterfaceFactoryInterface :jm_getNextInstance_4 (JR/invoke this :jm_getHashtable_0) (JR/invoke @l_cellPoint :jm_getX_0) (JR/invoke @l_cellPoint :jm_getY_0) (JR/invoke @l_cellPoint :jm_getZ_0)))))
        (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))))
(JR/signature 'RTSFormInput :jm_getInstance_3 "Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_getInstance_3)

    
(defn jm_getSelectedGeographicCellPosition_0 [this]
  (let []
        (JR/fget this :selectedGeographicCellPosition)))

    
(defn jm_setSelectedGeographicCellPosition_1 [this p_selectedGeographicCellPosition]
  (let [ l_selectedGeographicCellPosition (volatile! p_selectedGeographicCellPosition)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Selected GeographicMapCellPosition: ") :jm_append_1 (JR/to-string-of @l_selectedGeographicCellPosition))) this "setSelectedGeographicCellPosition")
        (JR/fset this :selectedGeographicCellPosition @l_selectedGeographicCellPosition)))
(JR/signature 'RTSFormInput :jm_setSelectedGeographicCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setSelectedGeographicCellPosition_1)

    
(defn jm_isStickyItemSelected_0 [this]
  (let []
        (JR/fget this :stickyItemSelected)))

    
(defn jm_setStickyItemSelected_1 [this p_stickyItemSelected]
  (let [ l_stickyItemSelected (volatile! p_stickyItemSelected)]
        (JR/fset this :stickyItemSelected @l_stickyItemSelected)))
(JR/signature 'RTSFormInput :jm_setStickyItemSelected_1 "Z" 'jm_setStickyItemSelected_1)

    
(defn jm_getSelectedStickyItem_0 [this]
  (let []
        (JR/fget this :selectedStickyItem)))

    
(defn jm_setSelectedStickyItem_1 [this p_selectedStickyItem]
  (let [ l_selectedStickyItem (volatile! p_selectedStickyItem)]
        (JR/fset this :selectedStickyItem @l_selectedStickyItem)))
(JR/signature 'RTSFormInput :jm_setSelectedStickyItem_1 "Lorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_setSelectedStickyItem_1)

    
(defn jm_getSelectedStickyItemIndex_0 [this]
  (let []
        (JR/fget this :selectedStickyItemIndex)))

    
(defn jm_setSelectedStickyItemIndex_1 [this p_selectedStickyItemIndex]
  (let [ l_selectedStickyItemIndex (volatile! p_selectedStickyItemIndex)]
        (JR/fset this :selectedStickyItemIndex @l_selectedStickyItemIndex)))
(JR/signature 'RTSFormInput :jm_setSelectedStickyItemIndex_1 "I" 'jm_setSelectedStickyItemIndex_1)

    
(defn jm_getHashtable_0 [this]
  (let []
        (JR/fget this :hashtable)))



