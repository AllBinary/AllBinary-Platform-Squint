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
;; package org.allbinary.game.displayable.screen

(ns LicenseRegistrationTextBox (:require-macros [JR]))

(JR/register 'LicenseRegistrationTextBox 'CustomTextBox '[])

(def jsv_DISPLAY_COMMAND (atom nil))
(def jsv_SUBMIT_COMMAND (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DISPLAY_COMMAND [] (JR/ensure-init jclinit-state jclinit) @jsv_DISPLAY_COMMAND)
(defn jstatic_set_DISPLAY_COMMAND [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DISPLAY_COMMAND v))
(defn jstatic_SUBMIT_COMMAND [] (JR/ensure-init jclinit-state jclinit) @jsv_SUBMIT_COMMAND)
(defn jstatic_set_SUBMIT_COMMAND [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SUBMIT_COMMAND v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DISPLAY_COMMAND (Command/jnew_4 "Register" (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/sget 'Command "SCREEN") 3))
    (reset! jsv_SUBMIT_COMMAND (Command/jnew_4 "Submit" (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/sget 'Command "SCREEN") 3))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :pleaseWaitPaintable nil)
  (JR/fdefault this :paintable nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :pleaseWaitPaintable (SimpleTextPaintable/jnew_2 (JR/fget (JR/fget this :commonStrings) :PLEASE_WAIT) (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE)))
    (JR/fset this :paintable (JR/scall 'NullPaintable :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_cmdListener p_backgrounBasicColor p_foregroundBasicColor]
  (let [ l_cmdListener (volatile! p_cmdListener) l_backgrounBasicColor (volatile! p_backgrounBasicColor) l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
        (CustomTextBox/jinit_8 this @l_cmdListener "Enter Registration Code:" (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) 60 (JR/sget 'TextField "ANY") (JR/scall 'Font :jm_getDefaultFont_0) @l_backgrounBasicColor @l_foregroundBasicColor) (jinitfields this))
  this)

(defn jnew_3 [p_cmdListener p_backgrounBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'LicenseRegistrationTextBox)] (jinit_3 o p_cmdListener p_backgrounBasicColor p_foregroundBasicColor) o))

    
(defn jm_initCommands_1 [this p_cmdListener]
  (let [ l_cmdListener (volatile! p_cmdListener)]
        (JR/invoke this :jm_removeAllCommands_0)
        (JR/invoke this :jm_addCommand_1 (JR/fget (JR/scall 'GameCommandsFactory :jm_getInstance_0) :CLOSE_AND_SHOW_GAME_CANVAS))
        (JR/invoke this :jm_addCommand_1 (JR/fget (JR/scall 'GameCommandsFactory :jm_getInstance_0) :TOGGLE_KEYBOARD))
        (JR/invoke this :jm_addCommand_1 (LicenseRegistrationTextBox/jstatic_SUBMIT_COMMAND))
        (JR/invoke this :jm_setCommandListener_1 @l_cmdListener)))
(JR/signature 'LicenseRegistrationTextBox :jm_initCommands_1 "Ljavax/microedition/lcdui/CommandListener;" 'jm_initCommands_1)

    
(defn jm_open_0 [this]
  (let [ l_virtualKeyboardEventHandler (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_virtualKeyboardEventHandler (JR/scall 'VirtualKeyboardEventHandler :jm_getInstance_0))
            (JR/invoke @l_virtualKeyboardEventHandler :jm_fireEvent_1 (JR/fget @l_virtualKeyboardEventHandler :SHOW_EVENT)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "open" @l_e)) :else (throw jt)))))
        (JR/invoke-super 'CustomTextBox this :jm_open_0)
        (JR/fset this :paintable (JR/scall 'NullPaintable :jm_getInstance_0))
        (JR/invoke this :jm_repaint_0)))

    
(defn jm_close_0 [this]
  (let [ l_virtualKeyboardEventHandler (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_virtualKeyboardEventHandler (JR/scall 'VirtualKeyboardEventHandler :jm_getInstance_0))
            (JR/invoke @l_virtualKeyboardEventHandler :jm_fireEvent_1 (JR/fget @l_virtualKeyboardEventHandler :HIDE_EVENT)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "open" @l_e)) :else (throw jt)))))
        (JR/fset this :paintable (JR/fget this :pleaseWaitPaintable))
        (JR/invoke this :jm_repaint_0)
        (JR/invoke-super 'CustomTextBox this :jm_close_0)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'CustomTextBox this :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :paintable) :jm_paint_1 @l_graphics)))
(JR/signature 'LicenseRegistrationTextBox :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_submit_0 [this]
  (let [ l_commandListener (volatile! nil)]
        (vreset! l_commandListener (JR/invoke this :jm_getCustomCommandListener_0))
        (JR/invoke @l_commandListener :jm_commandAction_2 (LicenseRegistrationTextBox/jstatic_SUBMIT_COMMAND) this)))



