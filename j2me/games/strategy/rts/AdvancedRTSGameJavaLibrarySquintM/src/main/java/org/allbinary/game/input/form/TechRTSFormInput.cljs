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

(ns TechRTSFormInput (:require-macros [JR]))

(JR/register 'TechRTSFormInput 'RTSFormInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :EVENT nil)
  (JR/fdefault this :noMoneyGameNotificationEvent nil)
    (JR/fset this :EVENT (AllBinaryEventObject/jnew_1 this))
  this)

    
(defn jinit_1 [this p_groupInterface]
  (let [ l_groupInterface (volatile! p_groupInterface) l_basicColorFactory (volatile! nil)]
        (RTSFormInput/jinit_1 this @l_groupInterface) (jinitfields this)
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (JR/fset this :noMoneyGameNotificationEvent (GameNotificationEvent/jnew_5 this (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :NO_MONEY) (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 2) (JR/fget @l_basicColorFactory :WHITE) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE))))
  this)

(defn jnew_1 [p_groupInterface ]
  (let [o (JR/alloc 'TechRTSFormInput)] (jinit_1 o p_groupInterface) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_setAllBinaryGameLayerManager_1 @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapCompositeInterface @l_allBinaryGameLayerManager)
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (JR/invoke (JR/fget this :noMoneyGameNotificationEvent) :jm_setBasicColorP_1 (JR/invoke @l_geographicMapInterface :jm_getForegroundBasicColor_0))))
(JR/signature 'TechRTSFormInput :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_processGameSpecific_5 [this p_associatedRtsLayer p_rtsPlayerLayerInterface p_layerManager p_item p_itemIndex]
  (let [ l_associatedRtsLayer (volatile! p_associatedRtsLayer) l_rtsPlayerLayerInterface (volatile! p_rtsPlayerLayerInterface) l_layerManager (volatile! p_layerManager) l_item (volatile! p_item) l_itemIndex (volatile! p_itemIndex) l_commonStrings (volatile! nil) l_stringMaker (volatile! nil) l_technologyRTSInterfaceImageItem (volatile! nil) l_rtsInterface (volatile! nil) l_cost (volatile! nil) l_capital (volatile! nil)]
        (JR/invoke-super 'RTSFormInput this :jm_process_1 @l_layerManager)
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_stringMaker (StringMaker/jnew_0))
        (vreset! l_technologyRTSInterfaceImageItem @l_item)
        (vreset! l_rtsInterface (JR/invoke @l_technologyRTSInterfaceImageItem :jm_getRtsInterface_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 "isUpgradeable: ") :jm_appendboolean_1 (JR/invoke @l_rtsInterface :jm_isUpgradeable_0))) this (JR/fget @l_commonStrings :PROCESS))
        (if (JR/invoke @l_rtsInterface :jm_isUpgradeable_0)
            (do
            (vreset! l_cost (JR/invoke @l_rtsInterface :jm_getUpgradeCost_0))
            (vreset! l_capital (JR/invoke @l_rtsPlayerLayerInterface :jm_getCapital_0))
            (JR/invoke @l_stringMaker :jm_delete_2 0 (JR/invoke @l_stringMaker :jm_length_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_appendint_1 @l_cost) :jm_append_1 "<=") :jm_appendint_1 (JR/invoke @l_capital :jm_getTotalMoney_0))) this (JR/fget @l_commonStrings :PROCESS))
            (if (<= @l_cost (JR/invoke @l_capital :jm_getTotalMoney_0))
                (do
                (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'BuildingSound :jm_getInstance_0))
                (JR/invoke @l_capital :jm_removeMoney_1 @l_cost)
                (JR/invoke @l_rtsInterface :jm_upgrade_0)
                (JR/invoke @l_technologyRTSInterfaceImageItem :jm_update_0)
                (JR/invoke (JR/scall 'TechEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :EVENT)))
                (do
                (JR/invoke @l_rtsPlayerLayerInterface :jm_add_1 (JR/scall 'ErrorSound :jm_getInstance_0))
                (if (not (JR/invoke @l_rtsPlayerLayerInterface :jm_implmentsArtificialIntelligenceCompositeInterface_0))
                    (do
                    (JR/invoke (JR/scall 'GameNotificationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :noMoneyGameNotificationEvent))))))))))
(JR/signature 'TechRTSFormInput :jm_processGameSpecific_5 "Lorg/allbinary/game/layer/special/CollidableDestroyableDamageableLayer;Lorg/allbinary/game/layer/RTSPlayerLayerInterface;Lorg/allbinary/layer/AllBinaryLayerManager;Lorg/allbinary/graphics/form/item/ABCustomItem;I" 'jm_processGameSpecific_5)



