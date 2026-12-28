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
;; package org.allbinary.input.automation.actions.script.condition

(ns BasicProfileActionScriptCondition (:require-macros [JR]))

(JR/register 'BasicProfileActionScriptCondition 'ProfileActionScriptItem '[ProfileActionScriptConditionInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :profileActionProcessorInterfaceVector nil)
  (JR/fdefault this :profileActionConditionInterfaceVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_label p_node]
  (let [ l_label p_label l_node p_node l_nodeList (volatile! nil) l_actionItemNode (volatile! nil) l_index (volatile! nil)]
        (ProfileActionScriptItem/jinit_2 this l_label l_node) (jinitfields this)
        (BasicProfileActionScriptCondition/jm_init_0 this)
        (vreset! l_nodeList (JR/invoke l_node :jm_getChildNodes_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_actionItemNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (JR/eq (JR/invoke @l_actionItemNode :jm_getNodeType_0) (JR/sget 'Node "ELEMENT_NODE"))
                (do
                (if (== (JR/invoke (JR/invoke @l_actionItemNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'GenericProfileActionScriptConditionData "NAME")) 0)
                    (do
                    (JR/invoke this :jm_addCondition_1 (JR/scall 'ProfileActionScriptConditionFactory :jm_getInstance_1 @l_actionItemNode)))
                    (if (== (JR/invoke (JR/invoke @l_actionItemNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'GenericProfileActionScriptInputData "NAME")) 0)
                    (do
                    (JR/invoke this :jm_addProcessor_1 (JR/scall 'ProfileActionScriptInputFactory :jm_getInstance_1 @l_actionItemNode)))
                    (if (== (JR/invoke (JR/invoke @l_actionItemNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'GenericProfileActionScriptOutputData "NAME")) 0)
                    (do
                    (JR/invoke this :jm_addProcessor_1 (JR/scall 'ProfileActionScriptOutputFactory :jm_getInstance_1 @l_actionItemNode)))))))))))
  this)

(defn jnew_2 [p_label p_node ]
  (let [o (JR/alloc 'BasicProfileActionScriptCondition)] (jinit_2 o p_label p_node) o))

    
(defn jm_addProcessorNodes_1 [this p_node]
  (let [ l_node p_node l_nodeList (volatile! nil) l_processorActionItemNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_nodeList (JR/invoke l_node :jm_getChildNodes_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_processorActionItemNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_processorActionItemNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'GenericProfileActionScriptInputData "NAME")) 0)
                (do
                (JR/invoke this :jm_addProcessor_1 (JR/scall 'ProfileActionScriptInputFactory :jm_getInstance_1 @l_processorActionItemNode)))
                (if (== (JR/invoke (JR/invoke @l_processorActionItemNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'GenericProfileActionScriptOutputData "NAME")) 0)
                (do
                (JR/invoke this :jm_addProcessor_1 (JR/scall 'ProfileActionScriptOutputFactory :jm_getInstance_1 @l_processorActionItemNode)))))))))
(JR/signature 'BasicProfileActionScriptCondition :jm_addProcessorNodes_1 "Lorg/w3c/dom/Node;" 'jm_addProcessorNodes_1)

    
(defn jinit_1 [this p_label]
  (let [ l_label p_label]
        (ProfileActionScriptItem/jinit_1 this l_label) (jinitfields this)
        (BasicProfileActionScriptCondition/jm_init_0 this))
  this)

(defn jnew_1 [p_label ]
  (let [o (JR/alloc 'BasicProfileActionScriptCondition)] (jinit_1 o p_label) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke this :jm_setProfileActionProcessorInterfaceVector_1 (BasicArrayListD/jnew_0))
        (JR/invoke this :jm_setProfileActionConditionInterfaceVector_1 (BasicArrayListD/jnew_0))
        (JR/invoke (JR/invoke this :jm_getJPopupMenu_0) :jm_add_1 (BasicProfileActionScriptCondition/jm_getConditionJPopupMenu_0 this))
        (JR/invoke (JR/invoke this :jm_getJPopupMenu_0) :jm_add_1 (BasicProfileActionScriptCondition/jm_getInputJPopupMenu_0 this))
        (JR/invoke (JR/invoke this :jm_getJPopupMenu_0) :jm_add_1 (BasicProfileActionScriptCondition/jm_getOutputJPopupMenu_0 this))))

    
(defn jm_getConditionJPopupMenu_0 [this]
  (let [ l_jMenu (volatile! nil) l_jMenuItemColorAt (volatile! nil) l_jMenuItemAlways (volatile! nil) l_jMenuItemTimeInterval (volatile! nil)]
        (vreset! l_jMenu (JR/jvm-new javax.swing.JMenu (JR/sget 'BasicProfileActionScriptCondition "NEW_CONDITION")))
        (vreset! l_jMenuItemColorAt (JR/jvm-new javax.swing.JMenuItem (JR/sget 'BasicProfileActionScriptCondition "NEW_COLOR_AT")))
        (vreset! l_jMenuItemAlways (JR/jvm-new javax.swing.JMenuItem (JR/sget 'BasicProfileActionScriptCondition "NEW_ALWAYS")))
        (vreset! l_jMenuItemTimeInterval (JR/jvm-new javax.swing.JMenuItem (JR/sget 'BasicProfileActionScriptCondition "NEW_TIME_INTERVAL")))
        (JR/invoke @l_jMenuItemColorAt :jm_addActionListener_1 this)
        (JR/invoke @l_jMenuItemAlways :jm_addActionListener_1 this)
        (JR/invoke @l_jMenuItemTimeInterval :jm_addActionListener_1 this)
        (JR/invoke @l_jMenu :jm_add_1 @l_jMenuItemColorAt)
        (JR/invoke @l_jMenu :jm_add_1 @l_jMenuItemAlways)
        (JR/invoke @l_jMenu :jm_add_1 @l_jMenuItemTimeInterval)
        @l_jMenu))

    
(defn jm_getInputJPopupMenu_0 [this]
  (let [ l_jMenu (volatile! nil) l_jMenuItemKey (volatile! nil) l_jMenuItemMouse (volatile! nil) l_jMenuItemJoystick (volatile! nil)]
        (vreset! l_jMenu (JR/jvm-new javax.swing.JMenu (JR/sget 'BasicProfileActionScriptCondition "NEW_INPUT")))
        (vreset! l_jMenuItemKey (JR/jvm-new javax.swing.JMenuItem (JR/sget 'BasicProfileActionScriptCondition "NEW_KEY_INPUT")))
        (vreset! l_jMenuItemMouse (JR/jvm-new javax.swing.JMenuItem (JR/sget 'BasicProfileActionScriptCondition "NEW_MOUSE_INPUT")))
        (vreset! l_jMenuItemJoystick (JR/jvm-new javax.swing.JMenuItem (JR/sget 'BasicProfileActionScriptCondition "NEW_JOYSTICK_INPUT")))
        (JR/invoke @l_jMenuItemKey :jm_addActionListener_1 this)
        (JR/invoke @l_jMenuItemMouse :jm_addActionListener_1 this)
        (JR/invoke @l_jMenuItemJoystick :jm_addActionListener_1 this)
        (JR/invoke @l_jMenu :jm_add_1 @l_jMenuItemKey)
        (JR/invoke @l_jMenu :jm_add_1 @l_jMenuItemMouse)
        (JR/invoke @l_jMenu :jm_add_1 @l_jMenuItemJoystick)
        @l_jMenu))

    
(defn jm_getOutputJPopupMenu_0 [this]
  (let [ l_jMenu (volatile! nil) l_jMenuItemImage (volatile! nil)]
        (vreset! l_jMenu (JR/jvm-new javax.swing.JMenu (JR/sget 'BasicProfileActionScriptCondition "NEW_OUTPUT")))
        (vreset! l_jMenuItemImage (JR/jvm-new javax.swing.JMenuItem (JR/sget 'BasicProfileActionScriptCondition "NEW_IMAGE_OUTPUT")))
        (JR/invoke @l_jMenuItemImage :jm_addActionListener_1 this)
        (JR/invoke @l_jMenu :jm_add_1 @l_jMenuItemImage)
        @l_jMenu))

    
(defn jm_addProcessor_1 [this p_profileActionProcessorInterface]
  (let [ l_profileActionProcessorInterface p_profileActionProcessorInterface]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "addInput")
        (JR/invoke (JR/invoke this :jm_getProfileActionProcessorInterfaceVector_0) :jm_add_1 l_profileActionProcessorInterface)
        (JR/invoke this :jm_add_1 l_profileActionProcessorInterface)))
(JR/signature 'BasicProfileActionScriptCondition :jm_addProcessor_1 "Lorg/allbinary/input/automation/actions/script/condition/processors/ProfileActionScriptProcessorInterface;" 'jm_addProcessor_1)

    
(defn jm_removeProcessor_1 [this p_profileActionProcessorInterface]
  (let [ l_profileActionProcessorInterface p_profileActionProcessorInterface]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "removeInput")
        (JR/invoke (JR/invoke this :jm_getProfileActionProcessorInterfaceVector_0) :jm_remove_1 l_profileActionProcessorInterface)
        (JR/invoke this :jm_remove_1 l_profileActionProcessorInterface)))
(JR/signature 'BasicProfileActionScriptCondition :jm_removeProcessor_1 "Lorg/allbinary/input/automation/actions/script/condition/processors/ProfileActionScriptProcessorInterface;" 'jm_removeProcessor_1)

    
(defn jm_removeCondition_1 [this p_profileActionScriptNodeInterface]
  (let [ l_profileActionScriptNodeInterface p_profileActionScriptNodeInterface]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "removeCondition")
        (JR/invoke (JR/invoke this :jm_getProfileActionConditionInterfaceVector_0) :jm_remove_1 l_profileActionScriptNodeInterface)
        (JR/invoke this :jm_remove_1 l_profileActionScriptNodeInterface)))
(JR/signature 'BasicProfileActionScriptCondition :jm_removeCondition_1 "Lorg/allbinary/input/automation/actions/script/ProfileActionScriptNodeInterface;" 'jm_removeCondition_1)

    
(defn jm_addCondition_1 [this p_profileActionScriptNodeInterface]
  (let [ l_profileActionScriptNodeInterface p_profileActionScriptNodeInterface]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "addCondition")
        (JR/invoke (JR/invoke this :jm_getProfileActionConditionInterfaceVector_0) :jm_add_1 l_profileActionScriptNodeInterface)
        (JR/invoke this :jm_add_1 l_profileActionScriptNodeInterface)))
(JR/signature 'BasicProfileActionScriptCondition :jm_addCondition_1 "Lorg/allbinary/input/automation/actions/script/ProfileActionScriptNodeInterface;" 'jm_addCondition_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document p_document l_node (volatile! nil) l_profileActionConditionInterfaceVector (volatile! nil) l_size (volatile! nil) l_profileActionConditionInterface (volatile! nil) l_index (volatile! nil) l_profileActionProcessorInterfaceVector (volatile! nil) l_size2 (volatile! nil) l_profileActionProcessorInterface (volatile! nil)]
        (vreset! l_node (JR/invoke l_document :jm_createElement_1 (JR/sget 'GenericProfileActionScriptConditionData "NAME")))
        (vreset! l_profileActionConditionInterfaceVector (JR/invoke this :jm_getProfileActionConditionInterfaceVector_0))
        (vreset! l_size (JR/invoke @l_profileActionConditionInterfaceVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileActionConditionInterface (JR/invoke @l_profileActionConditionInterfaceVector :jm_get_1 @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_profileActionConditionInterface :jm_toXmlNode_1 l_document))))
        (vreset! l_profileActionProcessorInterfaceVector (JR/invoke this :jm_getProfileActionProcessorInterfaceVector_0))
        (vreset! l_size2 (JR/invoke @l_profileActionProcessorInterfaceVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileActionProcessorInterface (JR/invoke @l_profileActionProcessorInterfaceVector :jm_get_1 @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_profileActionProcessorInterface :jm_toXmlNode_1 l_document))))
        @l_node))
(JR/signature 'BasicProfileActionScriptCondition :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getProfileActionConditionInterfaceVector_0 [this]
  (let []
        (JR/fget this :profileActionConditionInterfaceVector)))

    
(defn jm_setProfileActionConditionInterfaceVector_1 [this p_profileActionConditionInterfaceVector]
  (let [ l_profileActionConditionInterfaceVector p_profileActionConditionInterfaceVector]
        (JR/fset this :profileActionConditionInterfaceVector l_profileActionConditionInterfaceVector)))
(JR/signature 'BasicProfileActionScriptCondition :jm_setProfileActionConditionInterfaceVector_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setProfileActionConditionInterfaceVector_1)

    
(defn jm_actionPerformed_1 [this p_actionEvent]
  (let [ l_actionEvent p_actionEvent l_profileActionScriptNodeInterface (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'ProfileActionScriptItem this :jm_actionPerformed_1 l_actionEvent)
            (if (== (JR/invoke (JR/invoke l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptCondition "DELETE")) 0)
                (do
                (if (JR/instance-of (JR/invoke this :jm_getParent_0) 'ProfileActionScriptNodeInterface)
                    (do
                    (vreset! l_profileActionScriptNodeInterface (JR/invoke this :jm_getParent_0))
                    (JR/invoke @l_profileActionScriptNodeInterface :jm_removeCondition_1 this)
                    (JR/invoke (JR/invoke (JR/scall 'JTreeInterfaceFactory :jm_getInstance_0) :jm_getJTreeInterface_0) :jm_updateJTree_0))))
                (if (== (JR/invoke (JR/invoke l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptCondition "NEW_COLOR_AT")) 0)
                (do
                (JR/invoke this :jm_addCondition_1 (ColorAtActionScriptCondition/jnew_0))
                (BasicProfileActionScriptCondition/jm_updateTree_0 this))
                (if (== (JR/invoke (JR/invoke l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptCondition "NEW_ALWAYS")) 0)
                (do
                (JR/invoke this :jm_addCondition_1 (AlwaysActionScriptCondition/jnew_0))
                (BasicProfileActionScriptCondition/jm_updateTree_0 this))
                (if (== (JR/invoke (JR/invoke l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptCondition "NEW_TIME_INTERVAL")) 0)
                (do
                (JR/invoke this :jm_addCondition_1 (TimeIntervalActionScriptCondition/jnew_0))
                (BasicProfileActionScriptCondition/jm_updateTree_0 this))
                (if (== (JR/invoke (JR/invoke l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptCondition "NEW_KEY_INPUT")) 0)
                (do
                (JR/invoke this :jm_addProcessor_1 (KeyboardActionScriptInput/jnew_0))
                (BasicProfileActionScriptCondition/jm_updateTree_0 this))
                (if (== (JR/invoke (JR/invoke l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptCondition "NEW_MOUSE_INPUT")) 0)
                (do
                (JR/invoke this :jm_addProcessor_1 (MouseActionScriptInput/jnew_0))
                (BasicProfileActionScriptCondition/jm_updateTree_0 this))
                (if (== (JR/invoke (JR/invoke l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptCondition "NEW_IMAGE_OUTPUT")) 0)
                (do
                (JR/invoke this :jm_addProcessor_1 (ImageActionScriptOutput/jnew_0))
                (BasicProfileActionScriptCondition/jm_updateTree_0 this))))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Error" this "actionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'BasicProfileActionScriptCondition :jm_actionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_actionPerformed_1)

    
(defn jm_getProfileActionProcessorInterfaceVector_0 [this]
  (let []
        (JR/fget this :profileActionProcessorInterfaceVector)))

    
(defn jm_setProfileActionProcessorInterfaceVector_1 [this p_profileActionProcessorInterfaceVector]
  (let [ l_profileActionProcessorInterfaceVector p_profileActionProcessorInterfaceVector]
        (JR/fset this :profileActionProcessorInterfaceVector l_profileActionProcessorInterfaceVector)))
(JR/signature 'BasicProfileActionScriptCondition :jm_setProfileActionProcessorInterfaceVector_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setProfileActionProcessorInterfaceVector_1)

    
(defn jm_updateTree_0 [this]
  (let [ l_treePath (volatile! nil)]
        (JR/invoke (JR/invoke (JR/scall 'JTreeInterfaceFactory :jm_getInstance_0) :jm_getJTreeInterface_0) :jm_updateJTree_0)
        (vreset! l_treePath (JR/jvm-new javax.swing.tree.TreePath this))
        (JR/invoke (JR/invoke (JR/invoke (JR/scall 'JTreeInterfaceFactory :jm_getInstance_0) :jm_getJTreeInterface_0) :jm_getActionScriptJTree_0) :jm_expandPath_1 @l_treePath)))

    
(defn jm_shouldProcess_1 [this p_frame]
  (let [ l_frame p_frame l_profileActionConditionInterfaceVector (volatile! nil) l_size (volatile! nil) l_profileActionScriptConditionInterface (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_profileActionConditionInterfaceVector (JR/invoke this :jm_getProfileActionConditionInterfaceVector_0))
        (vreset! l_size (JR/invoke @l_profileActionConditionInterfaceVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileActionScriptConditionInterface (JR/invoke @l_profileActionConditionInterfaceVector :jm_get_1 @l_index))
            (if (not (JR/invoke @l_profileActionScriptConditionInterface :jm_shouldProcess_1 l_frame))
                (do
                (JR/jreturn false)))))
        true)))
(JR/signature 'BasicProfileActionScriptCondition :jm_shouldProcess_1 "Ljava/lang/Long;" 'jm_shouldProcess_1)

    
(defn jm_process_1 [this p_frame]
  (let [ l_frame p_frame l_profileActionProcessorInterfaceVector (volatile! nil) l_size (volatile! nil) l_profileActionScriptProcessorInterface (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Start - Processing ") :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getProfileActionProcessorInterfaceVector_0) :jm_size_0)) :jm_append_1 " inputs")) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (vreset! l_profileActionProcessorInterfaceVector (JR/invoke this :jm_getProfileActionProcessorInterfaceVector_0))
        (vreset! l_size (JR/invoke @l_profileActionProcessorInterfaceVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileActionScriptProcessorInterface (JR/invoke @l_profileActionProcessorInterfaceVector :jm_get_1 @l_index))
            (JR/invoke @l_profileActionScriptProcessorInterface :jm_process_1 l_frame)))))
(JR/signature 'BasicProfileActionScriptCondition :jm_process_1 "Ljava/lang/Long;" 'jm_process_1)



