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
;; package org.allbinary.graphics.displayable

(ns MyCanvas (:require-macros [JR]))

(JR/register 'MyCanvas 'Canvas '[DisplayableInterface MyCommandInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :canvasStrings nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :displayInfo nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :childNameList nil)
  (JR/fdefault this :commandStack nil)
  (JR/fdefault this :commandListener nil)
  (JR/fdefault this :paused false)
  (JR/fdefault this :touchME nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :canvasStrings (JR/scall 'CanvasStrings :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
    (JR/fset this :commandListener (JR/sget 'NullCommandListener "NULL_COMMAND_LISTENER"))
    (JR/fset this :touchME (TouchJ2ME/jnew_0))
  this)

    
(defn jinit_2 [this p_name p_childNameList]
  (let [ l_name p_name l_childNameList p_childNameList]
    (Canvas/jinit_0 this) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/invoke (JR/fget this :displayInfo) :jm_update_2 this (JR/fget (JR/fget this :canvasStrings) :CONSTRUCTOR))
        (JR/fset this :name l_name)
        (JR/fset this :childNameList l_childNameList)
        (JR/fset this :commandStack (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createStack_0)))
  this)

(defn jnew_2 [p_name p_childNameList ]
  (let [o (JR/alloc 'MyCanvas)] (jinit_2 o p_name p_childNameList) o))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/invoke-super 'Canvas this :jm_getWidth_0)))

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/invoke-super 'Canvas this :jm_getHeight_0)))

    
(defn jm_setFullScreenMode_1 [this p_mode]
  (let [ l_mode p_mode]
        (JR/invoke-super 'Canvas this :jm_setFullScreenMode_1 l_mode)
        (JR/invoke (JR/fget this :displayInfo) :jm_update_2 this (JR/fget (JR/fget this :canvasStrings) :SET_FULL_SCREEN_MODE))))
(JR/signature 'MyCanvas :jm_setFullScreenMode_1 "Z" 'jm_setFullScreenMode_1)

    
(defn jm_sizeChanged_2 [this p_w p_h]
  (let [ l_w p_w l_h p_h]
        (JR/invoke (JR/fget this :displayInfo) :jm_update_2 this (JR/fget (JR/fget this :canvasStrings) :SIZE_CHANGED))))
(JR/signature 'MyCanvas :jm_sizeChanged_2 "II" 'jm_sizeChanged_2)

    
(defn jm_getCommandStack_0 [this]
  (let []
        (JR/fget this :commandStack)))

    
(defn jm_isCommand_1 [this p_command]
  (let [ l_command p_command](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/invoke (JR/fget this :commandStack) :jm_contains_1 l_command))))))
(JR/signature 'MyCanvas :jm_isCommand_1 "Ljavax/microedition/lcdui/Command;" 'jm_isCommand_1)

    
(defn jm_addCommand_1 [this p_command]
  (let [ l_command p_command]
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/invoke (JR/fget this :commandStack) :jm_contains_1 l_command))
                (do
                (JR/invoke (JR/fget this :commandStack) :jm_push_1 l_command)
                (JR/invoke-super 'Canvas this :jm_addCommand_1 l_command))))))
(JR/signature 'MyCanvas :jm_addCommand_1 "Ljavax/microedition/lcdui/Command;" 'jm_addCommand_1)

    
(defn jm_removeCommand_1 [this p_command]
  (let [ l_command p_command]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :commandStack) :jm_removeElement_1 l_command)
            (JR/invoke-super 'Canvas this :jm_removeCommand_1 l_command))))
(JR/signature 'MyCanvas :jm_removeCommand_1 "Ljavax/microedition/lcdui/Command;" 'jm_removeCommand_1)

    
(defn jm_removeAllCommands_0 [this]
  (let [ l_size (volatile! nil) l_index (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_size (JR/invoke (JR/fget this :commandStack) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke-super 'Canvas this :jm_removeCommand_1 (JR/invoke (JR/fget this :commandStack) :jm_pop_0)))))))

    
(defn jm_setCommandListener_1 [this p_l]
  (let [ l_l p_l]
        (JR/invoke-super 'Canvas this :jm_setCommandListener_1 l_l)
        (JR/fset this :commandListener l_l)))
(JR/signature 'MyCanvas :jm_setCommandListener_1 "Ljavax/microedition/lcdui/CommandListener;" 'jm_setCommandListener_1)

    
(defn jm_getCustomCommandListener_0 [this]
  (let []
        (JR/fget this :commandListener)))

    
(defn jm_isPaused_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :paused))))))

    
(defn jm_removePauseCommand_0 [this]
  (let []
        (JR/invoke this :jm_removeCommand_1 (JR/fget (JR/scall 'MyCommandsFactory :jm_getInstance_0) :PAUSE_COMMAND))))

    
(defn jm_pause_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :canvasStrings) :PAUSE))
            (JR/invoke this :jm_removePauseCommand_0)
            (JR/invoke this :jm_addCommand_1 (JR/fget (JR/scall 'MyCommandsFactory :jm_getInstance_0) :RESUME_COMMAND))
            (JR/invoke this :jm_setPaused_1 true))))

    
(defn jm_unPause_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :canvasStrings) :UN_PAUSE))
            (JR/invoke this :jm_removeCommand_1 (JR/fget (JR/scall 'MyCommandsFactory :jm_getInstance_0) :RESUME_COMMAND))
            (JR/invoke this :jm_addCommand_1 (JR/fget (JR/scall 'MyCommandsFactory :jm_getInstance_0) :PAUSE_COMMAND))
            (JR/invoke this :jm_setPaused_1 false))))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (JR/fget this :displayInfo) :jm_process_0)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics p_graphics]
        nil))
(JR/signature 'MyCanvas :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_draw_1 [this p_graphics]
  (let [ l_graphics p_graphics]
        nil))
(JR/signature 'MyCanvas :jm_draw_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_draw_1)

    
(defn jm_hasChild_1 [this p_displayable]
  (let [ l_displayable p_displayable]
        (JR/invoke (JR/fget this :childNameList) :jm_contains_1 (JR/fget l_displayable :name))))
(JR/signature 'MyCanvas :jm_hasChild_1 "Lorg/allbinary/graphics/displayable/MyCanvas;" 'jm_hasChild_1)

    
(defn jm_destroy_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Destroyed MyCanvas" this "destroy")))

    
(defn jm_setPaused_1 [this p_isPaused]
  (let [ l_isPaused p_isPaused]
        (JR/fset this :paused l_isPaused)))
(JR/signature 'MyCanvas :jm_setPaused_1 "Z" 'jm_setPaused_1)

    
(defn jm_keyPressedByDevice_2 [this p_keyCode p_deviceId]
  (let [ l_keyCode p_keyCode l_deviceId p_deviceId]
        nil))
(JR/signature 'MyCanvas :jm_keyPressedByDevice_2 "II" 'jm_keyPressedByDevice_2)

    
(defn jm_keyRepeatedByDevice_2 [this p_keyCode p_deviceId]
  (let [ l_keyCode p_keyCode l_deviceId p_deviceId]
        nil))
(JR/signature 'MyCanvas :jm_keyRepeatedByDevice_2 "II" 'jm_keyRepeatedByDevice_2)

    
(defn jm_keyReleasedByDevice_2 [this p_keyCode p_deviceId]
  (let [ l_keyCode p_keyCode l_deviceId p_deviceId]
        nil))
(JR/signature 'MyCanvas :jm_keyReleasedByDevice_2 "II" 'jm_keyReleasedByDevice_2)

    
(defn jm_pointerDragged_2 [this p_x p_y]
  (let [ l_x p_x l_y p_y]
        (JR/invoke (JR/fget this :touchME) :jm_pointerDragged_2 l_x l_y)))
(JR/signature 'MyCanvas :jm_pointerDragged_2 "II" 'jm_pointerDragged_2)

    
(defn jm_pointerPressed_2 [this p_x p_y]
  (let [ l_x p_x l_y p_y]
        (JR/invoke (JR/fget this :touchME) :jm_pointerPressed_2 l_x l_y)))
(JR/signature 'MyCanvas :jm_pointerPressed_2 "II" 'jm_pointerPressed_2)

    
(defn jm_pointerReleased_2 [this p_x p_y]
  (let [ l_x p_x l_y p_y]
        (JR/invoke (JR/fget this :touchME) :jm_pointerReleased_2 l_x l_y)))
(JR/signature 'MyCanvas :jm_pointerReleased_2 "II" 'jm_pointerReleased_2)

    
(defn jm_nextSong_3 [this p_nextSongSound p_leftVolume p_rightVolume]
  (let [ l_nextSongSound p_nextSongSound l_leftVolume p_leftVolume l_rightVolume p_rightVolume]
        nil))
(JR/signature 'MyCanvas :jm_nextSong_3 "Lorg/allbinary/media/audio/Sound;II" 'jm_nextSong_3)



