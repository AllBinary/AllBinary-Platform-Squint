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

(ns MapSelectionGameInputProcessor (:require-macros [JR]))

(JR/register 'MapSelectionGameInputProcessor 'Processor '[GameInputProcessorInterface PlayerGameInputCompositeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :gameCanvas nil)
  (JR/fdefault this :raceTrackGeographicMapInterfaceFactoryInterface nil)
  (JR/fdefault this :preGameSelectorPaintable nil)
  (JR/fdefault this :inputTimeHelper nil)
  (JR/fdefault this :playerGameInput nil)
  (JR/fdefault this :lockedIndex 0)
  (JR/fdefault this :abRunnable nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :inputTimeHelper (TimeDelayHelper/jnew_1 650))
    (JR/fset this :abRunnable (MapSelectionGameInputProcessor_MapSelectionRunnable/jnew_1 this this))
  this)

    
(defn jinit_4 [this p_gameCanvas p_raceTrackGeographicMapInterfaceFactoryInterface p_mapSelectorPaintable p_lockedIndex]
  (let [ l_gameCanvas (volatile! p_gameCanvas) l_raceTrackGeographicMapInterfaceFactoryInterface (volatile! p_raceTrackGeographicMapInterfaceFactoryInterface) l_mapSelectorPaintable (volatile! p_mapSelectorPaintable) l_lockedIndex (volatile! p_lockedIndex)]
    (Processor/jinit_0 this) (jinitfields this)
        (JR/fset this :gameCanvas @l_gameCanvas)
        (JR/fset this :raceTrackGeographicMapInterfaceFactoryInterface @l_raceTrackGeographicMapInterfaceFactoryInterface)
        (JR/fset this :preGameSelectorPaintable @l_mapSelectorPaintable)
        (JR/fset this :playerGameInput (GameInputProcessorComposite/jnew_2 "Map Selection" this))
        (JR/fset this :lockedIndex @l_lockedIndex))
  this)

(defn jnew_4 [p_gameCanvas p_raceTrackGeographicMapInterfaceFactoryInterface p_mapSelectorPaintable p_lockedIndex ]
  (let [o (JR/alloc 'MapSelectionGameInputProcessor)] (jinit_4 o p_gameCanvas p_raceTrackGeographicMapInterfaceFactoryInterface p_mapSelectorPaintable p_lockedIndex) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getPlayerGameInput_0) :jm_update_0)))

    
(defn jm_onInput_1 [this p_list]
  (let [ l_list (volatile! p_list) l_size (volatile! nil) l_anyType (volatile! nil) l_key (volatile! nil) l_selectedIndex (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor true false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_anyType (JR/invoke @l_list :jm_get_1 @l_index))
            (vreset! l_key (JR/scall 'GameKeyEventUtil :jm_getKey_1 @l_anyType))
            (if (or (or (or (JR/eq @l_key (JR/sget 'Canvas "LEFT")) (JR/eq @l_key (JR/sget 'Canvas "RIGHT"))) (JR/eq @l_key (JR/sget 'Canvas "UP"))) (JR/eq @l_key (JR/sget 'Canvas "DOWN")))
                (do
                (if (JR/invoke (JR/fget this :inputTimeHelper) :jm_isTimeTNT_0)
                    (do
                    (JR/invoke (JR/scall 'SecondaryPlayerQueueFactory :jm_getInstance_0) :jm_add_1 (JR/scall 'SelectSound :jm_getInstance_0))
                    (JR/invoke (JR/invoke (JR/fget this :preGameSelectorPaintable) :jm_getPreGameSelectionForm_0) :jm_processInputKey_1 @l_key)
                    (JR/jbreak))))
                (if (== @l_key (JR/sget 'Canvas "KEY_NUM0"))
                (do
                (vreset! l_selectedIndex (JR/invoke (JR/invoke (JR/fget this :preGameSelectorPaintable) :jm_getPreGameSelectionForm_0) :jm_getSelectedIndex_0))
                (if (or (< @l_selectedIndex (JR/fget this :lockedIndex)) (not (JR/invoke (JR/scall 'LockedUtil :jm_getInstance_0) :jm_isLocked_0)))
                    (do
                    (if (not (JR/invoke (JR/fget this :abRunnable) :jm_isRunning_0))
                        (do
                        (JR/invoke (JR/fget this :abRunnable) :jm_setRunning_1 true)
                        (JR/invoke (JR/scall 'ThreadObjectUtil :jm_getInstance_0) :jm_processThread_1 (JR/fget this :abRunnable))))
                    (JR/jbreak))
                    (do
                    (JR/invoke (JR/scall 'LockedFeatureNotificationUtil :jm_getInstance_0) :jm_fire_0))))))
            (JR/invoke @l_list :jm_clear_0)))))
(JR/signature 'MapSelectionGameInputProcessor :jm_onInput_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_onInput_1)

    
(defn jm_processInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager)]
        nil))
(JR/signature 'MapSelectionGameInputProcessor :jm_processInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processInput_1)

    
(defn jm_initInputProcessors_0 [this]
  (let []
        nil))

    
(defn jm_getName_0 [this]
  (let []
        (JR/to-string-of this)))

    
(defn jm_getPlayerGameInput_0 [this]
  (let []
        (JR/fget this :playerGameInput)))


(ns MapSelectionGameInputProcessor_MapSelectionRunnable (:require-macros [JR]))

(JR/register 'MapSelectionGameInputProcessor_MapSelectionRunnable 'ABRunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputProcessor nil)
  this)

        
(defn jinit_1 [this p_inputProcessor]
  (let [ l_inputProcessor (volatile! p_inputProcessor)]
    (ABRunnable/jinit_0 this) (jinitfields this)
            (JR/fset this :inputProcessor @l_inputProcessor))
  this)

(defn jnew_1 [jouter p_inputProcessor ]
  (let [o (JR/alloc 'MapSelectionGameInputProcessor_MapSelectionRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_inputProcessor) o))

        
(defn jm_run_0 [this]
  (let [ l_track (volatile! nil) l_wave (volatile! nil) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
            (try (do
                (JR/invoke this :jm_setRunning_1 true)
                (JR/invoke (JR/scall 'SecondaryPlayerQueueFactory :jm_getInstance_0) :jm_add_1 (JR/scall 'SelectSound :jm_getInstance_0))
                (vreset! l_track (int (JR/unchecked-add (JR/invoke (JR/invoke (JR/fget (JR/fget this :inputProcessor) :preGameSelectorPaintable) :jm_getPreGameSelectionForm_0) :jm_getSelectedIndex_0) 1)))
                (vreset! l_wave (JR/invoke (JR/fget (JR/fget this :inputProcessor) :raceTrackGeographicMapInterfaceFactoryInterface) :jm_getFirstWaveWithTrack_1 @l_track))
                (JR/invoke (JR/invoke (JR/invoke (JR/fget (JR/fget this :inputProcessor) :gameCanvas) :jm_getLayerManager_0) :jm_getGameInfo_0) :jm_setCurrentLevel_1 @l_wave)
                (JR/invoke (JR/fget (JR/fget this :inputProcessor) :gameCanvas) :jm_buildGameInit_1 false)
                (JR/invoke (JR/scall 'GameKeyEventHandler :jm_getInstance_0) :jm_removeListener_1 (JR/invoke (JR/fget this :inputProcessor) :jm_getPlayerGameInput_0))
                (JR/invoke this :jm_setRunning_1 false))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke this :jm_setRunning_1 false)
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))



