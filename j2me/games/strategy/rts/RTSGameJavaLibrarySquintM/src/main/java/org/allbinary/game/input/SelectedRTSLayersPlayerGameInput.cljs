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

(ns SelectedRTSLayersPlayerGameInput (:require-macros [JR]))

(JR/register 'SelectedRTSLayersPlayerGameInput 'PlayerGameInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputProcessorArray nil)
  (JR/fdefault this :list nil)
  (JR/fdefault this :isSingleKeyProcessing false)
  (JR/fdefault this :selectedRTSLayersList nil)
  (JR/fdefault this :preSelectedRTSLayersList nil)
  (JR/fdefault this :paintSelectedRTSLayersList nil)
  (JR/fdefault this :rtsPlayerLayerInterface nil)
  (JR/fdefault this :selectRTSLayerVisitorInterface nil)
  (JR/fdefault this :upgradeGameNotificationEvent nil)
  (JR/fdefault this :noMoneyGameNotificationEvent nil)
  (JR/fdefault this :downgradeGameNotificationEvent nil)
    (JR/fset this :inputProcessorArray (JR/anew "Object" 1 (JR/fget (JR/scall 'InputFactory :jm_getInstance_0) :MAX)))
    (JR/fset this :isSingleKeyProcessing (or (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'InputFeatureFactory :jm_getInstance_0) :SINGLE_KEY_REPEAT_PRESS)) (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'InputFeatureFactory :jm_getInstance_0) :SINGLE_KEY_PRESS))))
    (JR/fset this :selectedRTSLayersList (BasicArrayListD/jnew_0))
    (JR/fset this :preSelectedRTSLayersList (BasicArrayListD/jnew_0))
    (JR/fset this :paintSelectedRTSLayersList (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))
  this)

    
(defn jinit_5 [this p_towerInfoPaintable p_rtsPlayerLayerInterface p_list p_playerInputId p_selectRTSLayerVisitorFactoryInterface]
  (let [ l_towerInfoPaintable (volatile! p_towerInfoPaintable) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_list (volatile! p_list) l_playerInputId (volatile! p_playerInputId) l_selectRTSLayerVisitorFactoryInterface (volatile! p_selectRTSLayerVisitorFactoryInterface) l_smallIntegerSingletonFactory (volatile! nil) l_basicColorFactory (volatile! nil)]
        (PlayerGameInput/jinit_3 this @l_list (BasicArrayListD/jnew_0) @l_playerInputId) (jinitfields this)
        (JR/invoke this :jm_initInputProcessors_0)
        (JR/fset this :rtsPlayerLayerInterface @l_rtsPlayerLayerInterface)
        (JR/fset this :list @l_list)
        (JR/fset this :selectRTSLayerVisitorInterface (JR/invoke @l_selectRTSLayerVisitorFactoryInterface :jm_create_1 this))
        (vreset! l_smallIntegerSingletonFactory (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0))
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (JR/fset this :upgradeGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :UPGRADE) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :noMoneyGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NO_MONEY) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))
        (JR/fset this :downgradeGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :DOWNGRADE) (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 2) (JR/fget @l_basicColorFactory :PINK) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE))))
  this)

(defn jnew_5 [p_towerInfoPaintable p_rtsPlayerLayerInterface p_list p_playerInputId p_selectRTSLayerVisitorFactoryInterface ]
  (let [o (JR/alloc 'SelectedRTSLayersPlayerGameInput)] (jinit_5 o p_towerInfoPaintable p_rtsPlayerLayerInterface p_list p_playerInputId p_selectRTSLayerVisitorFactoryInterface) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :upgradeGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :noMoneyGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))
        (JR/invoke (JR/fget this :downgradeGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))))
(JR/signature 'SelectedRTSLayersPlayerGameInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_isSelected_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (if (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_contains_1 @l_rtsLayer)
            (do
            true)
            (do
            false))))
(JR/signature 'SelectedRTSLayersPlayerGameInput :jm_isSelected_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_isSelected_1)

    
(defn jm_upgrade_0 [this]
  (let [ l_anyChanged (volatile! nil) l_rtsLayer (volatile! nil) l_capital (volatile! nil) l_upgradeCost (volatile! nil) l_index (volatile! nil) l_rtsPlayerGameInput (volatile! nil)]
        (vreset! l_anyChanged false)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rtsLayer (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_get_1 @l_index))
            (if (JR/invoke @l_rtsLayer :jm_isUpgradeable_0)
                (do
                (vreset! l_capital (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_getCapital_0))
                (vreset! l_upgradeCost (JR/invoke @l_rtsLayer :jm_getUpgradeCost_0))
                (if (<= @l_upgradeCost (JR/invoke @l_capital :jm_getTotalMoney_0))
                    (do
                    (vreset! l_anyChanged true)
                    (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_add_1 (JR/scall 'UpgradeSound :jm_getInstance_0))
                    (JR/invoke @l_rtsLayer :jm_upgrade_0)
                    (JR/invoke @l_capital :jm_removeMoney_1 @l_upgradeCost)
                    (if (not (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                        (do
                        (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :upgradeGameNotificationEvent)))))
                    (do
                    (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
                    (if (not (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                        (do
                        (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :noMoneyGameNotificationEvent))))))))))
        (if @l_anyChanged
            (do
            (vreset! l_rtsPlayerGameInput (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_getPlayerGameInput_0))
            (JR/invoke @l_rtsPlayerGameInput :jm_updatePaintable_0)))))

    
(defn jm_downgrade_0 [this]
  (let [ l_anyChanged (volatile! nil) l_rtsLayer (volatile! nil) l_downgradeCost (volatile! nil) l_capital (volatile! nil) l_index (volatile! nil) l_rtsPlayerGameInput (volatile! nil)]
        (vreset! l_anyChanged false)
        (do (vreset! l_index (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_size_0))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_rtsLayer (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_get_1 @l_index))
            (if (JR/invoke @l_rtsLayer :jm_isDowngradeable_0)
                (do
                (vreset! l_anyChanged true)
                (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_add_1 (JR/scall 'DowngradeSound :jm_getInstance_0))
                (vreset! l_downgradeCost (JR/invoke @l_rtsLayer :jm_getDowngradeCost_0))
                (JR/invoke @l_rtsLayer :jm_downgrade_0)
                (vreset! l_capital (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_getCapital_0))
                (JR/invoke @l_capital :jm_addMoney_1 @l_downgradeCost)
                (if (not (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                    (do
                    (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :downgradeGameNotificationEvent))))))))
        (if @l_anyChanged
            (do
            (vreset! l_rtsPlayerGameInput (JR/invoke (JR/fget this :rtsPlayerLayerInterface) :jm_getPlayerGameInput_0))
            (JR/invoke @l_rtsPlayerGameInput :jm_updatePaintable_0)))))

    
(defn jm_initInputProcessors_0 [this]
  (let []
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_NUM1") (SelectedRTSLayersPlayerUpgradeGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_NUM3") (SelectedRTSLayersPlayerDowngradeGameInputProcessor/jnew_1 this))
        (JR/scall 'GameInputProcessorUtil :jm_init_1 (JR/fget this :inputProcessorArray))))

    
(defn jm_processInputKey_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (if (some? (JR/fget this :selectedRTSLayersList))
            (do
            (JR/invoke (JR/aget* (JR/fget this :inputProcessorArray) @l_key) :jm_processEvent_2 (JR/scall 'AllBinaryGameLayerManager :jm_getNullInstance_0) (JR/sget 'GameKeyEvent "NONE"))))))
(JR/signature 'SelectedRTSLayersPlayerGameInput :jm_processInputKey_1 "I" 'jm_processInputKey_1)

    
(defn jm_processInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_size (volatile! nil) l_key (volatile! nil) l_gameKeyEvent (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_size (JR/invoke (JR/fget this :list) :jm_size_0))
            (vreset! l_key 0)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_gameKeyEvent (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
                (vreset! l_key (JR/invoke @l_gameKeyEvent :jm_getKey_0))
                (JR/invoke this :jm_processInputKey_1 @l_key)))
            (if (JR/fget this :isSingleKeyProcessing)
                (do
                (JR/invoke this :jm_clear_0))
                (do
                (JR/invoke this :jm_update_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :gameInputStrings) :PROCESS_INPUT) @l_e)) :else (throw jt)))))))
(JR/signature 'SelectedRTSLayersPlayerGameInput :jm_processInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processInput_1)

    
(defn jm_getSelectedBasicArrayList_0 [this]
  (let []
        (JR/fget this :selectedRTSLayersList)))

    
(defn jm_addSelectedRTSLayer_1 [this p_selectedLayer]
  (let [ l_selectedLayer (volatile! p_selectedLayer)]
        (JR/fset this :paintSelectedRTSLayersList (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))
        (if (JR/eq @l_selectedLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
            (do
            (JR/invoke this :jm_deselectAll_0)
            (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_clear_0))
            (do
            (if (not (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_contains_1 @l_selectedLayer))
                (do
                (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_add_1 @l_selectedLayer)))))
        (JR/fset this :paintSelectedRTSLayersList (JR/fget this :selectedRTSLayersList))))
(JR/signature 'SelectedRTSLayersPlayerGameInput :jm_addSelectedRTSLayer_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addSelectedRTSLayer_1)

    
(defn jm_setSelectedRTSLayer_1 [this p_selectedLayer]
  (let [ l_selectedLayer (volatile! p_selectedLayer) l_stringBuffer (volatile! nil) l_tempList (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Selected Layer: ")
        (if (some? @l_selectedLayer)
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_selectedLayer :jm_getName_0))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "setSelectedRTSLayer")
        (JR/fset this :paintSelectedRTSLayersList (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))
        (JR/invoke (JR/fget this :selectRTSLayerVisitorInterface) :jm_visit_1 @l_selectedLayer)
        (JR/invoke this :jm_deselectAll_0)
        (if (> (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_size_0) 0)
            (do
            (JR/invoke (JR/invoke this :jm_getPreSelectedRTSLayersList_0) :jm_clear_0)
            (vreset! l_tempList (JR/invoke this :jm_getPreSelectedRTSLayersList_0))
            (JR/fset this :preSelectedRTSLayersList (JR/fget this :selectedRTSLayersList))
            (JR/fset this :selectedRTSLayersList @l_tempList)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Preselected: ") :jm_append_1 (JR/to-string-of (JR/fget this :preSelectedRTSLayersList)))) this "setSelectedRTSLayer")))
        (if (not (JR/eq @l_selectedLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))
            (do
            (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_add_1 @l_selectedLayer)))
        (JR/fset this :paintSelectedRTSLayersList (JR/fget this :selectedRTSLayersList))))
(JR/signature 'SelectedRTSLayersPlayerGameInput :jm_setSelectedRTSLayer_1 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;" 'jm_setSelectedRTSLayer_1)

    
(defn jm_getLastSelectedRtsLayer_0 [this]
  (let []
        (if (JR/invoke this :jm_isAnyRTSLayerSelected_0)
            (do
            (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_size_0) 1))))
            (do
            (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0)))))

    
(defn jm_selectAllPreselected_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_rtsLayer (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Select all Preselected: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :preSelectedRTSLayersList)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "selectAllPreselected")
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :preSelectedRTSLayersList) :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rtsLayer (JR/invoke (JR/fget this :preSelectedRTSLayersList) :jm_get_1 @l_index))
            (JR/invoke @l_rtsLayer :jm_select_0)))))

    
(defn jm_deselectAllPreselected_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_rtsLayer (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Deselect all Preselected: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :preSelectedRTSLayersList)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "deselectAllPreselected")
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :preSelectedRTSLayersList) :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rtsLayer (JR/invoke (JR/fget this :preSelectedRTSLayersList) :jm_get_1 @l_index))
            (JR/invoke @l_rtsLayer :jm_deselect_0)))
        (JR/invoke (JR/fget this :preSelectedRTSLayersList) :jm_clear_0)))

    
(defn jm_deselectAll_0 [this]
  (let [ l_rtsLayer (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rtsLayer (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_get_1 @l_index))
            (JR/invoke @l_rtsLayer :jm_deselect_0)))))

    
(defn jm_isAnyRTSLayerSelected_0 [this]
  (let [](JR/method
        (if (== (JR/invoke (JR/fget this :selectedRTSLayersList) :jm_size_0) 0)
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_getPaintSelectedRTSLayersList_0 [this]
  (let []
        (JR/fget this :paintSelectedRTSLayersList)))

    
(defn jm_getPreSelectedRTSLayersList_0 [this]
  (let []
        (JR/fget this :preSelectedRTSLayersList)))



