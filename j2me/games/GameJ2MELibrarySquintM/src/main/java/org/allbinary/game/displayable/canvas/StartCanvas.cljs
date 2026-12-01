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
;; package org.allbinary.game.displayable.canvas

(ns StartCanvas (:require-macros [JR]))

(JR/register 'StartCanvas 'RunnableCanvas '[GameCanvasRunnableInterface MenuListener DisplayChangeEventListener])

(def jsv_id (atom 0))
(def jsv_BOT_GAME_STATS (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_id [] (JR/ensure-init jclinit-state jclinit) @jsv_id)
(defn jstatic_set_id [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_id v))
(defn jstatic_BOT_GAME_STATS [] (JR/ensure-init jclinit-state jclinit) @jsv_BOT_GAME_STATS)
(defn jstatic_set_BOT_GAME_STATS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BOT_GAME_STATS v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_id 0)
    (reset! jsv_BOT_GAME_STATS "Bot Game Statistics: ")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :basicColorFactory nil)
  (JR/fdefault this :features nil)
  (JR/fdefault this :openGLFeatureFactory nil)
  (JR/fdefault this :myCommandsFactory nil)
  (JR/fdefault this :gameAdStateFactory nil)
  (JR/fdefault this :gameStateFactory nil)
  (JR/fdefault this :gameInputStrings nil)
  (JR/fdefault this :formUtil nil)
  (JR/fdefault this :basicGameDemoPaintable nil)
  (JR/fdefault this :specialAnimationInterface nil)
  (JR/fdefault this :paintedSpecialAnimationInterface nil)
  (JR/fdefault this :fullScreenUtil nil)
  (JR/fdefault this :highScoresHelper nil)
  (JR/fdefault this :realHighScoresPaintable nil)
  (JR/fdefault this :highScoresPaintable nil)
  (JR/fdefault this :state 0)
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :highScoresFactoryInterface nil)
  (JR/fdefault this :menuInputProcessor nil)
  (JR/fdefault this :menuForm nil)
  (JR/fdefault this :gameInitializationInterfaceFactoryInterface nil)
  (JR/fdefault this :initialized false)
  (JR/fdefault this :defaultPaintableInterface nil)
  (JR/fdefault this :paintableInterface nil)
  (JR/fdefault this :overlayPaintable nil)
  (JR/fdefault this :tempWait 0)
  (JR/fdefault this :inputToGameKeyMapping nil)
  (JR/fdefault this :gameRunnable nil)
  (JR/fdefault this :progressPaintable nil)
  (JR/fdefault this :isSingleKeyRepeatableProcessing false)
  (JR/fdefault this :NONE nil)
  (JR/fdefault this :gameKeyEventFactory nil)
  (JR/fdefault this :SET_STATE nil)
  (JR/fdefault this :baseGameStatistics nil)
    (JR/fset this :basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
    (JR/fset this :features (JR/scall 'Features :jm_getInstance_0))
    (JR/fset this :openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
    (JR/fset this :myCommandsFactory (JR/scall 'MyCommandsFactory :jm_getInstance_0))
    (JR/fset this :gameAdStateFactory (JR/scall 'GameAdStateFactory :jm_getInstance_0))
    (JR/fset this :gameStateFactory (JR/scall 'GameStateFactory :jm_getInstance_0))
    (JR/fset this :gameInputStrings (JR/scall 'GameInputStrings :jm_getInstance_0))
    (JR/fset this :formUtil (JR/scall 'FormUtil :jm_getInstance_0))
    (JR/fset this :basicGameDemoPaintable (JR/scall 'StatePaintableFactory :jm_getInstance_0))
    (JR/fset this :specialAnimationInterface (JR/scall 'SpecialAnimation :jm_getInstance_0))
    (JR/fset this :paintedSpecialAnimationInterface (JR/scall 'SpecialAnimation :jm_getInstance_0))
    (JR/fset this :fullScreenUtil (JR/scall 'FullScreenUtil :jm_getInstance_0))
    (JR/fset this :highScoresHelper (HighScoresHelper/jnew_0))
    (JR/fset this :realHighScoresPaintable (HighScoresPaintable/jnew_0))
    (JR/fset this :highScoresPaintable (JR/scall 'NullPaintable :jm_getInstance_0))
    (JR/fset this :state 0)
    (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 6000))
    (JR/fset this :menuInputProcessor (JR/scall 'NoMenuInputProcessor :jm_getInstance_0))
    (JR/fset this :menuForm (JR/scall 'ScrollSelectionForm :jm_getNullScrollSelectionForm_0))
    (JR/fset this :defaultPaintableInterface (JR/scall 'NullPaintable :jm_getInstance_0))
    (JR/fset this :paintableInterface (JR/scall 'NullPaintable :jm_getInstance_0))
    (JR/fset this :tempWait (JR/fget (JR/scall 'NullWaitGameRunnable :jm_getInstance_0) :WAIT))
    (JR/fset this :inputToGameKeyMapping (JR/invoke (JR/invoke (JR/scall 'PlatformInputMappingFactory :jm_getInstance_0) :jm_getPersistentInputMappingInstance_0) :jm_getInputMapping_0))
    (JR/fset this :gameRunnable (JR/scall 'NullWaitGameRunnable :jm_getInstance_0))
    (JR/fset this :progressPaintable (JR/scall 'ProgressCanvasFactory :jm_getLazyInstance_0))
    (JR/fset this :isSingleKeyRepeatableProcessing (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/scall 'InputFeatureFactory :jm_getInstance_0) :SINGLE_KEY_REPEAT_PRESS)))
    (JR/fset this :NONE (JR/fget (JR/scall 'GameKeyFactory :jm_getInstance_0) :NONE))
    (JR/fset this :gameKeyEventFactory (JR/scall 'GameKeyEventFactory :jm_getInstance_0))
    (JR/fset this :SET_STATE "setState")
    (JR/fset this :baseGameStatistics (JR/scall 'GameStatisticsFactory :jm_getInstance_0))
  this)

    
(defn jinit_7 [this p_abeClientInformation p_commandListener p_highScoresFactoryInterface p_paintable p_overlayPaintable p_gameInitializationInterfaceFactoryInterface p_isContinue]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_commandListener (volatile! p_commandListener) l_highScoresFactoryInterface (volatile! p_highScoresFactoryInterface) l_paintable (volatile! p_paintable) l_overlayPaintable (volatile! p_overlayPaintable) l_gameInitializationInterfaceFactoryInterface (volatile! p_gameInitializationInterfaceFactoryInterface) l_isContinue (volatile! p_isContinue)]
        (RunnableCanvas/jinit_3 this @l_commandListener (JR/fget (JR/scall 'CurrentDisplayableFactory :jm_getInstance_0) :DEFAULT_CHILD_NAME_LIST) true) (jinitfields this)
        (JR/invoke this :jm_setWait_1 (JR/fget (JR/scall 'NullWaitGameRunnable :jm_getInstance_0) :WAIT))
        (JR/fset this :gameInitializationInterfaceFactoryInterface @l_gameInitializationInterfaceFactoryInterface)
        (JR/invoke (JR/scall 'GameInitializationUtil :jm_getInstance_0) :jm_initDemo_3 @l_abeClientInformation this @l_gameInitializationInterfaceFactoryInterface)
        (JR/invoke (JR/scall 'ResizableListenerHandler :jm_getInstance_0) :jm_fireEvent_1 false)
        (JR/fset this :overlayPaintable @l_overlayPaintable)
        (JR/fset this :highScoresFactoryInterface @l_highScoresFactoryInterface)
        (JR/invoke this :jm_setDefaultPaintableInterface_1 @l_paintable)
        (JR/invoke this :jm_setPaintableInterface_1 (JR/invoke this :jm_getDefaultPaintableInterface_0))
        (if @l_isContinue
            (do
            (JR/invoke this :jm_addCommand_1 (JR/fget (JR/scall 'GameCommandsFactory :jm_getInstance_0) :CONTINUE_COMMAND))))
        (if (JR/invoke (JR/scall 'ChangedGameFeatureListener :jm_getInstance_0) :jm_isChangedFeature_1 (JR/fget (JR/scall 'GameFeatureFactory :jm_getInstance_0) :SOUND))
            (do
            (JR/invoke this :jm_mediaInit_0)))
        (JR/invoke (JR/scall 'DisplayChangeEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 this))
  this)

(defn jnew_7 [p_abeClientInformation p_commandListener p_highScoresFactoryInterface p_paintable p_overlayPaintable p_gameInitializationInterfaceFactoryInterface p_isContinue ]
  (let [o (JR/alloc 'StartCanvas)] (jinit_7 o p_abeClientInformation p_commandListener p_highScoresFactoryInterface p_paintable p_overlayPaintable p_gameInitializationInterfaceFactoryInterface p_isContinue) o))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'StartCanvas :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onDisplayChangeEvent_1 [this p_displayChangeEvent]
  (let [ l_displayChangeEvent (volatile! p_displayChangeEvent) l_scrollSelectionForm (volatile! nil) l_formType (volatile! nil) l_rectangle (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_scrollSelectionForm (JR/invoke this :jm_getMenuForm_0))
            (if (some? @l_scrollSelectionForm)
                (do
                (vreset! l_formType (JR/invoke (JR/scall 'FormTypeFactory :jm_getInstance_0) :jm_getFormType_0))
                (vreset! l_rectangle (JR/invoke (JR/fget this :formUtil) :jm_createFormRectangle_0))
                (JR/invoke @l_scrollSelectionForm :jm_init_2 @l_rectangle @l_formType)))
            (JR/invoke (JR/fget this :overlayPaintable) :jm_init_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :canvasStrings) :ON_DISPLAY_CHANGE_EVENT) @l_e)) :else (throw jt)))))))
(JR/signature 'StartCanvas :jm_onDisplayChangeEvent_1 "Lorg/allbinary/graphics/displayable/event/DisplayChangeEvent;" 'jm_onDisplayChangeEvent_1)

    
(defn jm_getCustomCommands_0 [this]
  (let [ l_gameCommandsFactory (volatile! nil) l_commandList (volatile! nil) l_inApplicationPurchaseFactory (volatile! nil) l_list (volatile! nil) l_isOverScan (volatile! nil) l_e (volatile! nil) l_commandArray (volatile! nil)]
        (vreset! l_gameCommandsFactory (JR/scall 'GameCommandsFactory :jm_getInstance_0))
        (if (JR/scall 'J2MEUtil :jm_isHTML_0)
            (do
            (vreset! l_commandArray (JR/afrom "Object" 1 [(JR/fget @l_gameCommandsFactory :START_COMMAND) (JR/fget (JR/scall 'HighScoreCommands :jm_getInstance_0) :DISPLAY) (JR/sget 'GameInputMappingCanvas "DISPLAY") (JR/fget @l_gameCommandsFactory :DISPLAY_ABOUT)]))
            @l_commandArray)
            (do
            (vreset! l_commandList (BasicArrayListD/jnew_0))
            (JR/invoke @l_commandList :jm_add_1 (JR/fget @l_gameCommandsFactory :START_COMMAND))
            (vreset! l_inApplicationPurchaseFactory (JR/scall 'InApplicationPurchaseFactory :jm_getInstance_0))
            (if (JR/invoke @l_inApplicationPurchaseFactory :jm_isEnabled_0)
                (do
                (vreset! l_list (JR/invoke (JR/scall 'LockableFeatureFactory :jm_getInstance_0) :jm_getList_0))
                (if (and (> (JR/invoke @l_list :jm_size_0) 0) (not (JR/invoke @l_inApplicationPurchaseFactory :jm_isPurchased_1 (JR/invoke @l_list :jm_get_1 0))))
                    (do
                    (JR/invoke @l_commandList :jm_add_1 (JR/fget @l_gameCommandsFactory :BUY_COMMAND))))))
            (JR/invoke @l_commandList :jm_add_1 (JR/fget (JR/scall 'HighScoreCommands :jm_getInstance_0) :DISPLAY))
            (try (do
                (vreset! l_isOverScan (JR/invoke (JR/invoke (JR/scall 'OperatingSystemFactory :jm_getInstance_0) :jm_getOperatingSystemInstance_0) :jm_isOverScan_0))
                (if (JR/sget 'SWTUtil "isSWT")
                    (do
                    (JR/invoke @l_commandList :jm_add_1 (JR/sget 'GameInputMappingCanvas "DISPLAY")))
                    (if (not @l_isOverScan)
                    (do
                    (JR/invoke @l_commandList :jm_add_1 (JR/fget @l_gameCommandsFactory :DISPLAY_OPTIONS))
                    (JR/invoke @l_commandList :jm_add_1 (JR/fget @l_gameCommandsFactory :DISPLAY_LOAD_FORM))
                    (JR/invoke @l_commandList :jm_add_1 (JR/sget 'GameInputMappingCanvas "DISPLAY"))))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                nil) :else (throw jt)))))
            (JR/invoke @l_commandList :jm_add_1 (JR/fget @l_gameCommandsFactory :DISPLAY_ABOUT))
            (vreset! l_commandArray (JR/invoke @l_commandList :jm_toArray_0))
            @l_commandArray))))

    
(defn jm_initCommands_1 [this p_cmdListener]
  (let [ l_cmdListener (volatile! p_cmdListener) l_commandArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (JR/invoke this :jm_removeAllCommands_0)
        (vreset! l_commandArray (JR/invoke this :jm_getCustomCommands_0))
        (vreset! l_size (JR/alen @l_commandArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke this :jm_addCommand_1 (JR/aget* @l_commandArray @l_index))))
        (JR/scall 'CustomGameMenuUtil :jm_add_1 this)
        (JR/invoke this :jm_setCommandListener_1 @l_cmdListener)))
(JR/signature 'StartCanvas :jm_initCommands_1 "Ljavax/microedition/lcdui/CommandListener;" 'jm_initCommands_1)

    
(defn jm_initPostPaint_0 [this]
  (let []
        nil))

    
(defn jm_mediaInit_0 [this]
  (let []
        (JR/scall 'AllBinaryMediaManager :jm_init_1 (JR/scall 'EarlySoundsFactory :jm_getInstance_0))))

    
(defn jm_itemStateChanged_1 [this p_item]
  (let [ l_item (volatile! p_item)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED) this)))
(JR/signature 'StartCanvas :jm_itemStateChanged_1 "Ljavax/microedition/lcdui/Item;" 'jm_itemStateChanged_1)

    
(defn jm_initMenu_0 [this]
  (let []
        (JR/invoke this :jm_close_0)
        (JR/invoke this :jm_open_0)))

    
(defn jm_open_0 [this]
  (let []
        (JR/invoke (JR/scall 'BasicMotionGesturesHandler :jm_getInstance_0) :jm_addListenerInterface_1 (JR/invoke this :jm_getMenuInputProcessor_0))
        (JR/invoke (JR/scall 'GameKeyEventHandler :jm_getInstance_0) :jm_addListener_1 (JR/invoke this :jm_getMenuInputProcessor_0))))

    
(defn jm_close_0 [this]
  (let []
        (JR/invoke (JR/scall 'BasicMotionGesturesHandler :jm_getInstance_0) :jm_removeListener_1 (JR/invoke this :jm_getMenuInputProcessor_0))
        (JR/invoke (JR/scall 'GameKeyEventHandler :jm_getInstance_0) :jm_removeListener_1 (JR/invoke this :jm_getMenuInputProcessor_0))))

    
(defn jm_getSourceId_0 [this]
  (let []
        (StartCanvas/jstatic_id)))

    
(defn jm_keyPressed_1 [this p_keyCode]
  (let [ l_keyCode (volatile! p_keyCode)]
        (JR/invoke this :jm_keyPressedByDevice_2 @l_keyCode 0)))
(JR/signature 'StartCanvas :jm_keyPressed_1 "I" 'jm_keyPressed_1)

    
(defn jm_keyReleased_1 [this p_keyCode]
  (let [ l_keyCode (volatile! p_keyCode)]
        (JR/invoke this :jm_keyReleasedByDevice_2 @l_keyCode 0)))
(JR/signature 'StartCanvas :jm_keyReleased_1 "I" 'jm_keyReleased_1)

    
(defn jm_keyRepeated_1 [this p_keyCode]
  (let [ l_keyCode (volatile! p_keyCode)]
        (JR/invoke this :jm_keyRepeatedByDevice_2 @l_keyCode 0)))
(JR/signature 'StartCanvas :jm_keyRepeated_1 "I" 'jm_keyRepeated_1)

    
(defn jm_keyPressedByDevice_2 [this p_keyCode p_deviceId]
  (let [ l_keyCode (volatile! p_keyCode) l_deviceId (volatile! p_deviceId)]
        (JR/invoke this :jm_addGameKeyEvent_2 @l_keyCode false)))
(JR/signature 'StartCanvas :jm_keyPressedByDevice_2 "II" 'jm_keyPressedByDevice_2)

    
(defn jm_keyReleasedByDevice_2 [this p_keyCode p_deviceId]
  (let [ l_keyCode (volatile! p_keyCode) l_deviceId (volatile! p_deviceId)]
        (JR/invoke this :jm_removeGameKeyEvent_2 @l_keyCode false)))
(JR/signature 'StartCanvas :jm_keyReleasedByDevice_2 "II" 'jm_keyReleasedByDevice_2)

    
(defn jm_keyRepeatedByDevice_2 [this p_keyCode p_deviceId]
  (let [ l_keyCode (volatile! p_keyCode) l_deviceId (volatile! p_deviceId)]
        (if (JR/fget this :isSingleKeyRepeatableProcessing)
            (do
            (JR/invoke this :jm_addGameKeyEvent_2 @l_keyCode true)))))
(JR/signature 'StartCanvas :jm_keyRepeatedByDevice_2 "II" 'jm_keyRepeatedByDevice_2)

    
(defn jm_addGameKeyEvent_2 [this p_keyCode p_repeated]
  (let [ l_keyCode (volatile! p_keyCode) l_repeated (volatile! p_repeated) l_gameKey (volatile! nil) l_gameKeyEvent (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_gameKey (JR/invoke (JR/fget this :inputToGameKeyMapping) :jm_getInstanceForCanvas_2 this @l_keyCode))
            (if (not (JR/eq @l_gameKey (JR/fget this :NONE)))
                (do
                (vreset! l_gameKeyEvent (JR/invoke (JR/fget this :gameKeyEventFactory) :jm_getInstanceForInput_2 this @l_gameKey))
                (JR/invoke (JR/scall 'DownGameKeyEventHandler :jm_getInstance_0) :jm_fireEvent_1 @l_gameKeyEvent))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/fget this :gameInputStrings) :NO_KEY)) :jm_appendint_1 @l_keyCode)) this (JR/fget (JR/fget this :gameInputStrings) :ADD_KEY_EVENT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Key Event Error" this (JR/fget (JR/fget this :gameInputStrings) :ADD_KEY_EVENT) @l_e)) :else (throw jt)))))))
(JR/signature 'StartCanvas :jm_addGameKeyEvent_2 "IZ" 'jm_addGameKeyEvent_2)

    
(defn jm_removeGameKeyEvent_2 [this p_keyCode p_repeated]
  (let [ l_keyCode (volatile! p_keyCode) l_repeated (volatile! p_repeated) l_gameKey (volatile! nil) l_gameKeyEvent (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_gameKey (JR/invoke (JR/fget this :inputToGameKeyMapping) :jm_getInstanceForCanvas_2 this @l_keyCode))
            (if (not (JR/eq @l_gameKey (JR/fget this :NONE)))
                (do
                (vreset! l_gameKeyEvent (JR/invoke (JR/fget this :gameKeyEventFactory) :jm_getInstanceForInput_2 this @l_gameKey))
                (JR/invoke (JR/scall 'UpGameKeyEventHandler :jm_getInstance_0) :jm_fireEvent_1 @l_gameKeyEvent))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/fget this :gameInputStrings) :NO_KEY)) :jm_appendint_1 @l_keyCode)) this (JR/fget (JR/fget this :gameInputStrings) :REMOVE_KEY_EVENT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Key Event Error" this (JR/fget (JR/fget this :gameInputStrings) :REMOVE_KEY_EVENT) @l_e)) :else (throw jt)))))))
(JR/signature 'StartCanvas :jm_removeGameKeyEvent_2 "IZ" 'jm_removeGameKeyEvent_2)

    
(defn jm_pause_0 [this]
  (JR/locking this (let []
        (JR/invoke this :jm_close_0)
        (JR/invoke this :jm_setPaused_1 true))))

    
(defn jm_unPause_0 [this]
  (JR/locking this (let []
        (JR/invoke this :jm_open_0)
        (JR/invoke this :jm_setPaused_1 false))))

    
(defn jm_isPausable_0 [this]
  (let []
        (if (JR/eq (JR/invoke (JR/scall 'CurrentDisplayableFactory :jm_getInstance_0) :jm_getUsedRunnable_0) (JR/scall 'NullWaitGameRunnable :jm_getInstance_0))
            (do
            true)
            (do
            false))))

    
(defn jm_isGameOver_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)) :jm_append_1 " since not a game")) this "isGameOver")
        false))

    
(defn jm_setLoadStateHashtable_1 [this p_hashtable]
  (let [ l_hashtable (volatile! p_hashtable)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Trying to continue a demo lol - only continue a game canvas not the demo" this "setLoadStateHashtable")))
(JR/signature 'StartCanvas :jm_setLoadStateHashtable_1 "Lorg/allbinary/util/ABHashtable;" 'jm_setLoadStateHashtable_1)

    
(defn jm_getLoadStateHashtable_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Trying to continue a demo lol - only continue a game canvas not the demo" this "getLoadStateHashtable")
        (JR/fget (JR/fget this :stdUtil) :NULL_TABLE)))

    
(defn jm_getCurrentStateHashtable_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Trying to save the AI lol" this "getCurrentStateHashtable")
        (JR/fget (JR/fget this :stdUtil) :NULL_TABLE)))

    
(defn jm_setHighScoreSubmitted_1 [this p_isNotUsed]
  (let [ l_isNotUsed (volatile! p_isNotUsed)]
        nil))
(JR/signature 'StartCanvas :jm_setHighScoreSubmitted_1 "Z" 'jm_setHighScoreSubmitted_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke (JR/fget this :paintableInterface) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :paintedSpecialAnimationInterface) :jm_paintXY_3 @l_graphics 0 0)
        (JR/invoke (JR/fget this :highScoresPaintable) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/invoke this :jm_getBasicGameDemoPaintable_0) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :overlayPaintable) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :progressPaintable) :jm_paint_1 @l_graphics)))
(JR/signature 'StartCanvas :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_paintThreed_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke (JR/fget this :paintableInterface) :jm_paintThreed_1 @l_graphics)
        (JR/invoke (JR/fget this :paintedSpecialAnimationInterface) :jm_paintThreedXYZ_4 @l_graphics 0 0 0)))
(JR/signature 'StartCanvas :jm_paintThreed_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paintThreed_1)

    
(defn jm_processGameOver_0 [this]
  (JR/locking this (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Not Implemented since not a game" this "setGameOver"))))

    
(defn jm_demoStateChange_0 [this]
  (let [ l_newState (volatile! nil) l_highScores (volatile! nil)]
        (vreset! l_newState (int (JR/unchecked-add (JR/fget this :state) 1)))
        (if (> @l_newState 2)
            (do
            (vreset! l_newState 0))
            (if (== @l_newState 2)
            (do
            (if (not (JR/invoke (JR/fget this :highScoresHelper) :jm_isAnyHighScores_0))
                (do
                (vreset! l_newState 0))
                (do
                (vreset! l_highScores (JR/invoke (JR/fget this :highScoresHelper) :jm_getNextHighScores_0))
                (if (JR/eq @l_highScores (JR/scall 'NullHighScoresSingletonFactory :jm_getInstance_0))
                    (do
                    (vreset! l_newState 0))
                    (do
                    (JR/invoke (JR/invoke this :jm_getRealHighScoresPaintable_0) :jm_setHighScores_1 @l_highScores))))))))
        (JR/invoke this :jm_setState_1 @l_newState)
        (JR/invoke this :jm_updateDemoState_0)))

    
(defn jm_updateDemoState_0 [this]
  (let [ l_gameAdState (volatile! nil)]
        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_createInstance_1 (JR/fget this :state))) this (JR/fget this :SET_STATE))
        (JR/invoke (JR/invoke this :jm_getBasicGameDemoPaintable_0) :jm_setState_1 (JR/fget this :state))
        (if (== (JR/fget this :state) 0)
            (do
            (JR/fset this :highScoresPaintable (JR/scall 'NullPaintable :jm_getInstance_0))
            (JR/fset this :paintedSpecialAnimationInterface (JR/invoke this :jm_getSpecialAnimationInterface_0))
            (JR/invoke (JR/invoke this :jm_getSpecialAnimationInterface_0) :jm_reset_0))
            (if (== (JR/fget this :state) 1)
            (do
            (JR/fset this :paintedSpecialAnimationInterface (JR/scall 'SpecialAnimation :jm_getInstance_0)))
            (if (== (JR/fget this :state) 2)
            (do
            (JR/fset this :highScoresPaintable (JR/invoke this :jm_getRealHighScoresPaintable_0))))))
        (vreset! l_gameAdState (JR/invoke (JR/fget this :gameAdStateFactory) :jm_getCurrentInstance_0))
        (JR/invoke @l_gameAdState :jm_processPageAdState_0)))

    
(defn jm_getNextRandom_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))

    
(defn jm_createGameLayerManager_1 [this p_randomValue]
  (let [ l_randomValue (volatile! p_randomValue)]
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))
(JR/signature 'StartCanvas :jm_createGameLayerManager_1 "I" 'jm_createGameLayerManager_1)

    
(defn jm_createRunnable_1 [this p_randomLevel]
  (let [ l_randomLevel (volatile! p_randomLevel)]
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))
(JR/signature 'StartCanvas :jm_createRunnable_1 "I" 'jm_createRunnable_1)

    
(defn jm_createCanvas_0 [this]
  (let [ l_randomLevel (volatile! nil)]
        (JR/fset this :highScoresPaintable (JR/scall 'NullPaintable :jm_getInstance_0))
        (vreset! l_randomLevel (JR/invoke this :jm_getNextRandom_0))))

    
(defn jm_start_0 [this]
  (let []
        nil))

    
(defn jm_preDemoProcess_0 [this]
  (let []
        (JR/invoke (JR/fget this :overlayPaintable) :jm_update_0)))

    
(defn jm_process_0 [this]
  (let [ l_indexedAnimationBehavior (volatile! nil) l_demoGameMidlet (volatile! nil)]
        (JR/invoke (JR/invoke this :jm_getMenuInputProcessor_0) :jm_processInputList_0)
        (JR/invoke this :jm_preDemoProcess_0)
        (if (== (JR/fget this :state) 0)
            (do
            (vreset! l_indexedAnimationBehavior (JR/invoke (JR/invoke this :jm_getSpecialAnimationInterface_0) :jm_getAnimationBehavior_0))
            (if (< (JR/fget @l_indexedAnimationBehavior :loopIndex) 1)
                (do
                (JR/invoke (JR/fget this :timeDelayHelper) :jm_setStartTimeTNT_0)))
            (vreset! l_demoGameMidlet (JR/invoke this :jm_getCustomCommandListener_0))))))

    
(defn jm_startDemoGame_0 [this]
  (let []
        nil))

    
(defn jm_processGame_0 [this]
  (let []
        (JR/invoke (JR/fget this :gameRunnable) :jm_run_0)
        (JR/invoke (JR/fget this :specialAnimationInterface) :jm_nextFrame_0)
        (JR/invoke this :jm_process_0)))

    
(defn jm_run_0 [this]
  (let [ l_progressCanvas (volatile! nil) l_e (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START_RUNNABLE) this (JR/fget (JR/fget this :commonStrings) :RUN))
        (try (do
            (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
            (JR/invoke @l_progressCanvas :jm_addNormalPortion_2 50 "Demo Thread")
            (JR/invoke this :jm_setCurrentThread_0)
            (JR/invoke this :jm_setRunning_1 true)
            (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/scall 'MainFeatureFactory :jm_getInstance_0) :LOAD_ONDEMAND))
                (do
                (JR/invoke @l_progressCanvas :jm_end_0))
                (do
                (JR/invoke @l_progressCanvas :jm_addNormalPortion_2 50 "Demo Thread Running")))
            (JR/invoke (JR/fget this :fullScreenUtil) :jm_initOnRun_2 this (JR/invoke this :jm_getCustomCommandListener_0))
            (JR/invoke this :jm_initMenu_0)
            (JR/invoke this :jm_initPostPaint_0)
            (JR/invoke this :jm_updateDemoState_0)
            (if (JR/invoke (JR/fget this :features) :jm_isDefault_1 (JR/fget (JR/fget this :openGLFeatureFactory) :OPENGL_AS_GAME_THREAD))
                (do
                (JR/invoke (JR/scall 'OpenGLThreadUtil :jm_getInstance_0) :jm_onResume_0)))
            (if (or (JR/invoke (JR/fget this :features) :jm_isDefault_1 (JR/fget (JR/fget this :openGLFeatureFactory) :OPENGL_AS_GAME_THREAD)) (JR/scall 'J2MEUtil :jm_isHTML_0))
                (do
                nil)
                (do
                (JR/jwhile false false (JR/invoke this :jm_isRunning_0)
                    (JR/invoke (JR/fget this :loopTimeHelper) :jm_setStartTimeTNT_0)
                    (JR/invoke this :jm_processGame_0)
                    (JR/invoke this :jm_processLoopSleep_0))
                (JR/invoke this :jm_end_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :RUN) @l_e)) :else (throw jt)))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END_RUNNABLE) this (JR/fget (JR/fget this :commonStrings) :RUN))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running (volatile! p_running) l_currentDisplayableFactory (volatile! nil) l_e (volatile! nil)]
        (JR/invoke-super 'RunnableCanvas this :jm_setRunning_1 @l_running)
        (try (do
            (if (and (or (JR/invoke (JR/fget this :features) :jm_isDefault_1 (JR/fget (JR/fget this :openGLFeatureFactory) :OPENGL)) (JR/scall 'J2MEUtil :jm_isHTML_0)) (not @l_running))
                (do
                (vreset! l_currentDisplayableFactory (JR/scall 'CurrentDisplayableFactory :jm_getInstance_0))
                (JR/invoke @l_currentDisplayableFactory :jm_clearRunnable_0)
                (JR/invoke this :jm_end_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :SET_RUNNING) @l_e)) :else (throw jt)))))))
(JR/signature 'StartCanvas :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_end_0 [this]
  (let [ l_progressCanvas (volatile! nil)]
        (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
        (JR/invoke (JR/fget this :baseGameStatistics) :jm_add_1 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (StartCanvas/jstatic_BOT_GAME_STATS)) :jm_append_1 (JR/to-string-of (JR/fget this :baseGameStatistics))) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))
        (JR/invoke (JR/fget this :baseGameStatistics) :jm_init_0)
        (if (JR/invoke (JR/fget this :features) :jm_isFeature_1 (JR/fget (JR/scall 'MainFeatureFactory :jm_getInstance_0) :LOAD_ONDEMAND))
            (do
            (JR/invoke @l_progressCanvas :jm_start_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Demo End" this (JR/fget (JR/fget this :commonStrings) :RUN))
        (JR/invoke this :jm_close_0)
        (JR/invoke (JR/scall 'DisplayChangeEventHandler :jm_getInstance_0) :jm_removeListener_1 this)))

    
(defn jm_setGameState_1 [this p_gameState]
  (let [ l_gameState (volatile! p_gameState)]
        nil))
(JR/signature 'StartCanvas :jm_setGameState_1 "Lorg/allbinary/game/state/GameState;" 'jm_setGameState_1)

    
(defn jm_getGameState_0 [this]
  (let []
        (JR/fget (JR/fget this :gameStateFactory) :PLAYING_GAME_STATE)))

    
(defn jm_getState_0 [this]
  (let []
        (JR/fget this :state)))

    
(defn jm_setState_1 [this p_state]
  (let [ l_state (volatile! p_state)]
        (JR/fset this :state @l_state)))
(JR/signature 'StartCanvas :jm_setState_1 "I" 'jm_setState_1)

    
(defn jm_isHighScoreSubmitted_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Wow the AI got a high score!" this "isHighScoreSubmitted")
        false))

    
(defn jm_getRealHighScoresPaintable_0 [this]
  (let []
        (JR/fget this :realHighScoresPaintable)))

    
(defn jm_setSpecialAnimationInterface_1 [this p_specialAnimationInterface]
  (let [ l_specialAnimationInterface (volatile! p_specialAnimationInterface)]
        (JR/invoke @l_specialAnimationInterface :jm_setFrame_1 0)
        (JR/fset this :specialAnimationInterface @l_specialAnimationInterface)))
(JR/signature 'StartCanvas :jm_setSpecialAnimationInterface_1 "Lorg/allbinary/animation/special/SpecialAnimation;" 'jm_setSpecialAnimationInterface_1)

    
(defn jm_getSpecialAnimationInterface_0 [this]
  (let []
        (JR/fget this :specialAnimationInterface)))

    
(defn jm_setPaintableInterface_1 [this p_paintableInterface]
  (let [ l_paintableInterface (volatile! p_paintableInterface)]
        (JR/fset this :paintableInterface @l_paintableInterface)))
(JR/signature 'StartCanvas :jm_setPaintableInterface_1 "Lorg/allbinary/graphics/paint/PaintableInterface;" 'jm_setPaintableInterface_1)

    
(defn jm_getPaintableInterface_0 [this]
  (let []
        (JR/fget this :paintableInterface)))

    
(defn jm_setDefaultPaintableInterface_1 [this p_defaultPaintableInterface]
  (let [ l_defaultPaintableInterface (volatile! p_defaultPaintableInterface)]
        (JR/fset this :defaultPaintableInterface @l_defaultPaintableInterface)))
(JR/signature 'StartCanvas :jm_setDefaultPaintableInterface_1 "Lorg/allbinary/graphics/paint/Paintable;" 'jm_setDefaultPaintableInterface_1)

    
(defn jm_getDefaultPaintableInterface_0 [this]
  (let []
        (JR/fget this :defaultPaintableInterface)))

    
(defn jm_getHighScoresFactoryInterface_0 [this]
  (let []
        (JR/fget this :highScoresFactoryInterface)))

    
(defn jm_setMenuInputProcessor_1 [this p_menuInputProcessor]
  (let [ l_menuInputProcessor (volatile! p_menuInputProcessor)]
        (JR/fset this :menuInputProcessor @l_menuInputProcessor)))
(JR/signature 'StartCanvas :jm_setMenuInputProcessor_1 "Lorg/allbinary/game/displayable/canvas/BasicMenuInputProcessor;" 'jm_setMenuInputProcessor_1)

    
(defn jm_getMenuInputProcessor_0 [this]
  (let []
        (JR/fget this :menuInputProcessor)))

    
(defn jm_getMenuForm_0 [this]
  (let []
        (JR/fget this :menuForm)))

    
(defn jm_setMenuForm_1 [this p_menuForm]
  (let [ l_menuForm (volatile! p_menuForm)]
        (JR/fset this :menuForm @l_menuForm)))
(JR/signature 'StartCanvas :jm_setMenuForm_1 "Lorg/allbinary/graphics/form/ScrollSelectionForm;" 'jm_setMenuForm_1)

    
(defn jm_isInitialized_0 [this]
  (let []
        (JR/fget this :initialized)))

    
(defn jm_getOverlayPaintable_0 [this]
  (let []
        (JR/fget this :overlayPaintable)))

    
(defn jm_setBasicGameDemoPaintable_1 [this p_basicGameDemoPaintable]
  (let [ l_basicGameDemoPaintable (volatile! p_basicGameDemoPaintable)]
        (JR/fset this :basicGameDemoPaintable @l_basicGameDemoPaintable)))
(JR/signature 'StartCanvas :jm_setBasicGameDemoPaintable_1 "Lorg/allbinary/graphics/paint/StatePaintable;" 'jm_setBasicGameDemoPaintable_1)

    
(defn jm_getBasicGameDemoPaintable_0 [this]
  (let []
        (JR/fget this :basicGameDemoPaintable)))

    
(defn jm_setTempWait_1 [this p_tempWait]
  (let [ l_tempWait (volatile! p_tempWait)]
        (JR/fset this :tempWait @l_tempWait)))
(JR/signature 'StartCanvas :jm_setTempWait_1 "I" 'jm_setTempWait_1)

    
(defn jm_getTempWait_0 [this]
  (let []
        (JR/fget this :tempWait)))

    
(defn jm_isSingleThread_0 [this]
  (let []
        (or (JR/invoke (JR/scall 'OpenGLFeatureUtil :jm_getInstance_0) :jm_isAnyThreed_0) (JR/sget 'SWTUtil "isSWT"))))

    
(defn jm_isRunningInAnotherThread_0 [this]
  (let [ l_features (volatile! nil) l_openGLFeatureFactory (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
        (if (JR/invoke @l_features :jm_isDefault_1 (JR/fget @l_openGLFeatureFactory :OPENGL_AS_GAME_THREAD))
            (do
            true)
            (do
            (JR/invoke this :jm_isRunning_0)))))

    
(defn jm_getGameInitializationInterfaceFactoryInterface_0 [this]
  (let []
        (JR/fget this :gameInitializationInterfaceFactoryInterface)))

    
(defn jm_getTitle_0 [this]
  (let []
        (JR/invoke-super 'RunnableCanvas this :jm_getTitle_0)))

    
(defn jm_isPaused_0 [this]
  (let []
        (JR/invoke-super 'RunnableCanvas this :jm_isPaused_0)))

    
(defn jm_getType_0 [this]
  (let []
        (JR/invoke-super 'RunnableCanvas this :jm_getType_0)))



