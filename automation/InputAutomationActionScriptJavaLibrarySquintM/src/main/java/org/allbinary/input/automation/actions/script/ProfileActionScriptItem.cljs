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
;; package org.allbinary.input.automation.actions.script

(ns ProfileActionScriptItem (:require-macros [JR]))

(JR/register 'ProfileActionScriptItem 'javax.swing.tree.DefaultMutableTreeNode '[ProfileActionScriptItemInterface java.awt.event.ActionListener])

(def jsv_EDIT (atom nil))
(def jsv_DELETE (atom nil))
(def jsv_NEW_CONDITION (atom nil))
(def jsv_NEW_INPUT (atom nil))
(def jsv_NEW_OUTPUT (atom nil))
(def jsv_NEW_COLOR_AT (atom nil))
(def jsv_NEW_TIME_INTERVAL (atom nil))
(def jsv_NEW_ALWAYS (atom nil))
(def jsv_NEW_KEY_INPUT (atom nil))
(def jsv_NEW_MOUSE_INPUT (atom nil))
(def jsv_NEW_JOYSTICK_INPUT (atom nil))
(def jsv_NEW_IMAGE_OUTPUT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_EDIT [] (JR/ensure-init jclinit-state jclinit) @jsv_EDIT)
(defn jstatic_set_EDIT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_EDIT v))
(defn jstatic_DELETE [] (JR/ensure-init jclinit-state jclinit) @jsv_DELETE)
(defn jstatic_set_DELETE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DELETE v))
(defn jstatic_NEW_CONDITION [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_CONDITION)
(defn jstatic_set_NEW_CONDITION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_CONDITION v))
(defn jstatic_NEW_INPUT [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_INPUT)
(defn jstatic_set_NEW_INPUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_INPUT v))
(defn jstatic_NEW_OUTPUT [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_OUTPUT)
(defn jstatic_set_NEW_OUTPUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_OUTPUT v))
(defn jstatic_NEW_COLOR_AT [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_COLOR_AT)
(defn jstatic_set_NEW_COLOR_AT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_COLOR_AT v))
(defn jstatic_NEW_TIME_INTERVAL [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_TIME_INTERVAL)
(defn jstatic_set_NEW_TIME_INTERVAL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_TIME_INTERVAL v))
(defn jstatic_NEW_ALWAYS [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_ALWAYS)
(defn jstatic_set_NEW_ALWAYS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_ALWAYS v))
(defn jstatic_NEW_KEY_INPUT [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_KEY_INPUT)
(defn jstatic_set_NEW_KEY_INPUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_KEY_INPUT v))
(defn jstatic_NEW_MOUSE_INPUT [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_MOUSE_INPUT)
(defn jstatic_set_NEW_MOUSE_INPUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_MOUSE_INPUT v))
(defn jstatic_NEW_JOYSTICK_INPUT [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_JOYSTICK_INPUT)
(defn jstatic_set_NEW_JOYSTICK_INPUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_JOYSTICK_INPUT v))
(defn jstatic_NEW_IMAGE_OUTPUT [] (JR/ensure-init jclinit-state jclinit) @jsv_NEW_IMAGE_OUTPUT)
(defn jstatic_set_NEW_IMAGE_OUTPUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEW_IMAGE_OUTPUT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_EDIT "Edit")
    (reset! jsv_DELETE "Delete")
    (reset! jsv_NEW_CONDITION "New Condition")
    (reset! jsv_NEW_INPUT "New Input")
    (reset! jsv_NEW_OUTPUT "New Output")
    (reset! jsv_NEW_COLOR_AT "Color At")
    (reset! jsv_NEW_TIME_INTERVAL "Time Interval")
    (reset! jsv_NEW_ALWAYS "Always On/Off")
    (reset! jsv_NEW_KEY_INPUT "Key")
    (reset! jsv_NEW_MOUSE_INPUT "Mouse")
    (reset! jsv_NEW_JOYSTICK_INPUT "Joystick")
    (reset! jsv_NEW_IMAGE_OUTPUT "Image")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :jPopupMenu nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_label p_node]
  (let [ l_label (volatile! p_label) l_node (volatile! p_node)]
        (JR/jsuper-init this 'javax.swing.tree.DefaultMutableTreeNode [@l_label]) (jinitfields this)
        (JR/invoke this :jm_init_0)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Label: ") (JR/s @l_label)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

(defn jnew_2 [p_label p_node ]
  (let [o (JR/alloc 'ProfileActionScriptItem)] (jinit_2 o p_label p_node) o))

    
(defn jinit_1 [this p_label]
  (let [ l_label (volatile! p_label)]
        (JR/jsuper-init this 'javax.swing.tree.DefaultMutableTreeNode [@l_label]) (jinitfields this)
        (JR/invoke this :jm_init_0)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Label: ") (JR/s @l_label)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

(defn jnew_1 [p_label ]
  (let [o (JR/alloc 'ProfileActionScriptItem)] (jinit_1 o p_label) o))

    
(defn jm_init_0 [this]
  (let [ l_jMenuItemEdit (volatile! nil) l_jMenuItemDelete (volatile! nil)]
        (JR/invoke this :jm_setJPopupMenu_1 (JR/jvm-new javax.swing.JPopupMenu))
        (vreset! l_jMenuItemEdit (JR/jvm-new javax.swing.JMenuItem (ProfileActionScriptItem/jstatic_EDIT)))
        (vreset! l_jMenuItemDelete (JR/jvm-new javax.swing.JMenuItem (ProfileActionScriptItem/jstatic_DELETE)))
        (JR/invoke @l_jMenuItemEdit :jm_addActionListener_1 this)
        (JR/invoke @l_jMenuItemDelete :jm_addActionListener_1 this)
        (JR/invoke (JR/invoke this :jm_getJPopupMenu_0) :jm_add_1 @l_jMenuItemEdit)
        (JR/invoke (JR/invoke this :jm_getJPopupMenu_0) :jm_add_1 @l_jMenuItemDelete)))

    
(defn jm_process_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'ProfileActionScriptItem :jm_process_1 "Ljava/lang/Long;" 'jm_process_1)

    
(defn jm_getJPopupMenu_0 [this]
  (let []
        (JR/fget this :jPopupMenu)))

    
(defn jm_showDialog_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_actionPerformed_1 [this p_actionEvent]
  (let [ l_actionEvent (volatile! p_actionEvent)]
        (if (== (JR/invoke (JR/invoke @l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (ProfileActionScriptItem/jstatic_EDIT)) 0)
            (do
            (JR/invoke this :jm_showDialog_0)))))
(JR/signature 'ProfileActionScriptItem :jm_actionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_actionPerformed_1)

    
(defn jm_setJPopupMenu_1 [this p_jPopupMenu]
  (let [ l_jPopupMenu (volatile! p_jPopupMenu)]
        (JR/fset this :jPopupMenu @l_jPopupMenu)))
(JR/signature 'ProfileActionScriptItem :jm_setJPopupMenu_1 "Ljavax/swing/JPopupMenu;" 'jm_setJPopupMenu_1)



