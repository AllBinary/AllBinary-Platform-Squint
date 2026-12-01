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
;; package org.allbinary.input.automation.module.generic.configuration.profile.actions.script

(ns GenericProfileActionScriptJPanel (:require-macros [JR]))

(JR/register 'GenericProfileActionScriptJPanel 'javax.swing.JPanel '[JTreeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :defaultMutableTreeNode nil)
  (JR/fdefault this :genericProfileActionScript nil)
  (JR/fdefault this :actionScriptJTree nil)
  (JR/fdefault this :jScrollPane1 nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :defaultMutableTreeNode (JR/jvm-new javax.swing.tree.DefaultMutableTreeNode "Root"))
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/invoke this :jm_initComponents_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GenericProfileActionScriptJPanel)] (jinit_0 o) o))

    
(defn jm_updateJTree_0 [this]
  (let [ l_defaultTreeModel (volatile! nil)]
        (vreset! l_defaultTreeModel (JR/jvm-new javax.swing.tree.DefaultTreeModel (JR/invoke this :jm_getGenericProfileActionScript_0)))
        (JR/invoke (JR/invoke this :jm_getActionScriptJTree_0) :jm_setModel_1 @l_defaultTreeModel)
        (JR/invoke this :jm_repaint_0)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Updated UI" this "updateJTree")))

    
(defn jm_getGenericProfileActionScript_0 [this]
  (let []
        (JR/fget this :genericProfileActionScript)))

    
(defn jm_setGenericProfileActionScript_1 [this p_genericProfileActionScript]
  (let [ l_genericProfileActionScript (volatile! p_genericProfileActionScript)]
        (JR/fset this :genericProfileActionScript @l_genericProfileActionScript)))
(JR/signature 'GenericProfileActionScriptJPanel :jm_setGenericProfileActionScript_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/script/GenericProfileActionScript;" 'jm_setGenericProfileActionScript_1)

    
(defn jm_getActionScriptJTree_0 [this]
  (let []
        (JR/fget this :actionScriptJTree)))

    
(defn jm_setActionScriptJTree_1 [this p_actionScriptJTree]
  (let [ l_actionScriptJTree (volatile! p_actionScriptJTree)]
        (JR/fset this :actionScriptJTree @l_actionScriptJTree)))
(JR/signature 'GenericProfileActionScriptJPanel :jm_setActionScriptJTree_1 "Ljavax/swing/JTree;" 'jm_setActionScriptJTree_1)

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :jScrollPane1 (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :actionScriptJTree (JR/jvm-new javax.swing.JTree))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (JR/fget this :actionScriptJTree) :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 500 500))
        (JR/invoke (JR/fget this :actionScriptJTree) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mouseClicked_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_actionScriptJTreeMouseClicked_1 @l_evt)))
            :jm_mouseReleased_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_actionScriptJTreeMouseReleased_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jScrollPane1) :jm_setViewportView_1 (JR/fget this :actionScriptJTree))
        (JR/invoke this :jm_add_1 (JR/fget this :jScrollPane1))))

    
(defn jm_actionScriptJTreeMouseReleased_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_button (volatile! nil) l_treePath (volatile! nil) l_anyType (volatile! nil) l_customTreeNodeInterface (volatile! nil) l_jPopupMenu (volatile! nil)]
        (vreset! l_button (JR/invoke @l_evt :jm_getButton_0))
        (if (JR/eq @l_button java.awt.event.MouseEvent/BUTTON3)
            (do
            (vreset! l_treePath (JR/invoke (JR/invoke this :jm_getActionScriptJTree_0) :jm_getSelectionPath_0))
            (if (some? @l_treePath)
                (do
                (vreset! l_anyType (JR/invoke @l_treePath :jm_getLastPathComponent_0))
                (if (JR/instance-of @l_anyType 'CustomTreeNodeInterface)
                    (do
                    (vreset! l_customTreeNodeInterface @l_anyType)
                    (vreset! l_jPopupMenu (JR/invoke @l_customTreeNodeInterface :jm_getJPopupMenu_0))
                    (JR/invoke @l_jPopupMenu :jm_show_3 (JR/invoke @l_evt :jm_getSource_0) (JR/invoke @l_evt :jm_getX_0) (JR/invoke @l_evt :jm_getY_0))))))))))
(JR/signature 'GenericProfileActionScriptJPanel :jm_actionScriptJTreeMouseReleased_1 "Ljava/awt/event/MouseEvent;" 'jm_actionScriptJTreeMouseReleased_1)

    
(defn jm_actionScriptJTreeMouseClicked_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'GenericProfileActionScriptJPanel :jm_actionScriptJTreeMouseClicked_1 "Ljava/awt/event/MouseEvent;" 'jm_actionScriptJTreeMouseClicked_1)



