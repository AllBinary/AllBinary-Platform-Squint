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

(ns AlwaysActionScriptConditionJPanel (:require-macros [JR]))

(JR/register 'AlwaysActionScriptConditionJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :alwaysActionScriptConditionInterface nil)
  (JR/fdefault this :alwaysActionJButton nil)
  (JR/fdefault this :alwaysActionJDialog nil)
  (JR/fdefault this :alwaysJComboBox nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :okJButton nil)
  (JR/fdefault this :titleJLabel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_alwaysActionScriptConditionInterface]
  (let [ l_alwaysActionScriptConditionInterface p_alwaysActionScriptConditionInterface]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (AlwaysActionScriptConditionJPanel/jm_initComponents_0 this)
        (JR/fset this :alwaysActionScriptConditionInterface l_alwaysActionScriptConditionInterface)
        (AlwaysActionScriptConditionJPanel/jm_set_0 this))
  this)

(defn jnew_1 [p_alwaysActionScriptConditionInterface ]
  (let [o (JR/alloc 'AlwaysActionScriptConditionJPanel)] (jinit_1 o p_alwaysActionScriptConditionInterface) o))

    
(defn jm_set_0 [this]
  (let []
        (if (JR/invoke (JR/fget this :alwaysActionScriptConditionInterface) :jm_isIsOn_0)
            (do
            (JR/invoke (JR/fget this :alwaysJComboBox) :jm_setSelectedIndex_1 0))
            (do
            (JR/invoke (JR/fget this :alwaysJComboBox) :jm_setSelectedIndex_1 1)))
        (JR/invoke (JR/fget this :alwaysActionScriptConditionInterface) :jm_log_0)))

    
(defn jm_update_0 [this]
  (let []
        (if (JR/eq (JR/invoke (JR/fget this :alwaysJComboBox) :jm_getSelectedIndex_0) 0)
            (do
            (JR/invoke (JR/fget this :alwaysActionScriptConditionInterface) :jm_setIsOn_1 true))
            (do
            (JR/invoke (JR/fget this :alwaysActionScriptConditionInterface) :jm_setIsOn_1 false)))
        (JR/invoke (JR/fget this :alwaysActionScriptConditionInterface) :jm_log_0)))

    
(defn jm_getAlwaysActionJDialog_0 [this]
  (let []
        (JR/fget this :alwaysActionJDialog)))

    
(defn jm_setAlwaysActionJDialog_1 [this p_alwaysActionJDialog]
  (let [ l_alwaysActionJDialog p_alwaysActionJDialog]
        (JR/fset this :alwaysActionJDialog l_alwaysActionJDialog)))
(JR/signature 'AlwaysActionScriptConditionJPanel :jm_setAlwaysActionJDialog_1 "Ljavax/swing/JDialog;" 'jm_setAlwaysActionJDialog_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_alwaysActionJDialogLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :alwaysActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :titleJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :okJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :alwaysJComboBox (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :alwaysActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :alwaysActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 250 150))
        (JR/invoke (JR/fget this :titleJLabel) :jm_setText_1 "Always Condition Options")
        (JR/invoke (JR/fget this :okJButton) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :okJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_okJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "On:")
        (JR/invoke (JR/fget this :alwaysJComboBox) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel (JR/afrom "String" 1 ["true" "false"])))
        (vreset! l_alwaysActionJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :alwaysActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :alwaysActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_alwaysActionJDialogLayout)
        (JR/invoke @l_alwaysActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 47 47 47) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createParallelGroup_2 javax.swing.GroupLayout$Alignment/LEADING false) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :alwaysJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addComponent_1 (JR/fget this :titleJLabel)))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 79 79 79) :jm_addComponent_1 (JR/fget this :okJButton)))) :jm_addContainerGap_2 45 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_alwaysActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addGap_3 20 20 20) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_alwaysActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_4 (JR/fget this :alwaysJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel2))) :jm_addGap_3 15 15 15) :jm_addComponent_1 (JR/fget this :okJButton)) :jm_addContainerGap_0)))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 100 0))
        (JR/invoke (JR/fget this :alwaysActionJButton) :jm_setText_1 "Edit")
        (JR/invoke (JR/fget this :alwaysActionJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_alwaysActionJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Always:")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 33 java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :alwaysActionJButton))))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :alwaysActionJButton))))))

    
(defn jm_okJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (AlwaysActionScriptConditionJPanel/jm_update_0 this)
        (JR/invoke (JR/invoke this :jm_getAlwaysActionJDialog_0) :jm_setVisible_1 false)))
(JR/signature 'AlwaysActionScriptConditionJPanel :jm_okJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okJButtonActionPerformed_1)

    
(defn jm_alwaysActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (JR/invoke (JR/invoke this :jm_getAlwaysActionJDialog_0) :jm_setVisible_1 true)))
(JR/signature 'AlwaysActionScriptConditionJPanel :jm_alwaysActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_alwaysActionJButtonActionPerformed_1)



