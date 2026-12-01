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
;; package org.allbinary.input.automation.actions.script.condition.processors.input

(ns KeyboardActionScriptInputJPanel (:require-macros [JR]))

(JR/register 'KeyboardActionScriptInputJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :keyActionScriptInputInterface nil)
  (JR/fdefault this :addKeyJLabel nil)
  (JR/fdefault this :delayBetweenJLabel nil)
  (JR/fdefault this :delayJTextField nil)
  (JR/fdefault this :holdTimeJLabel nil)
  (JR/fdefault this :inputAutomationTypeJComboBox nil)
  (JR/fdefault this :inputTypeJLabel nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :keyActionJButton nil)
  (JR/fdefault this :keyActionJDialog nil)
  (JR/fdefault this :keyIntegerJComboBox nil)
  (JR/fdefault this :keyNameJComboBox nil)
  (JR/fdefault this :normalJRadioButton nil)
  (JR/fdefault this :okJButton nil)
  (JR/fdefault this :pressJRadioButton nil)
  (JR/fdefault this :releaseJRadioButton nil)
  (JR/fdefault this :sequenceJRadioButton nil)
  (JR/fdefault this :simultaneousJRadioButton nil)
  (JR/fdefault this :testJLabel nil)
  (JR/fdefault this :textJTextField nil)
  (JR/fdefault this :timeJTextField nil)
  (JR/fdefault this :titleJLabel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_keyActionScriptInputInterface]
  (let [ l_keyActionScriptInputInterface (volatile! p_keyActionScriptInputInterface) l_defaultComboBoxModel (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :keyActionScriptInputInterface @l_keyActionScriptInputInterface)
        (vreset! l_defaultComboBoxModel (JR/jvm-new javax.swing.DefaultComboBoxModel))
        (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 (JR/sget 'TempInputRobotNames "DX_NAME"))
        (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 (JR/sget 'InputRobot "NAME"))
        (JR/invoke (JR/fget this :inputAutomationTypeJComboBox) :jm_setModel_1 @l_defaultComboBoxModel)
        (JR/invoke (JR/fget this :keyNameJComboBox) :jm_setModel_1 (JR/scall 'KeyNameDefaultComboBoxModelFactory :jm_getInstance_0))
        (JR/invoke (JR/fget this :keyIntegerJComboBox) :jm_setModel_1 (JR/scall 'KeyCharDefaultComboBoxModelFactory :jm_getInstance_0))
        (if (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_isNormal_0)
            (do
            (JR/invoke (JR/fget this :normalJRadioButton) :jm_setSelected_1 true)
            (JR/invoke (JR/fget this :pressJRadioButton) :jm_setSelected_1 false)
            (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setSelected_1 false))
            (if (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_isPress_0)
            (do
            (JR/invoke (JR/fget this :normalJRadioButton) :jm_setSelected_1 false)
            (JR/invoke (JR/fget this :pressJRadioButton) :jm_setSelected_1 true)
            (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setSelected_1 false))
            (if (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_isRelease_0)
            (do
            (JR/invoke (JR/fget this :normalJRadioButton) :jm_setSelected_1 false)
            (JR/invoke (JR/fget this :pressJRadioButton) :jm_setSelected_1 false)
            (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setSelected_1 true)))))
        (JR/invoke this :jm_set_0))
  this)

(defn jnew_1 [p_keyActionScriptInputInterface ]
  (let [o (JR/alloc 'KeyboardActionScriptInputJPanel)] (jinit_1 o p_keyActionScriptInputInterface) o))

    
(defn jm_set_0 [this]
  (let [ l_inputTypeComboBoxModel (volatile! nil)]
        (vreset! l_inputTypeComboBoxModel (JR/invoke (JR/fget this :inputAutomationTypeJComboBox) :jm_getModel_0))
        (JR/invoke @l_inputTypeComboBoxModel :jm_setSelectedItem_1 (JR/invoke (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_getInputRobotInterface_0) :jm_getName_0))
        (JR/invoke (JR/fget this :textJTextField) :jm_setText_1 (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_getText_0))
        (JR/invoke (JR/fget this :delayJTextField) :jm_setText_1 (JR/s (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_getDelayBetweenKeys_0)))
        (JR/invoke (JR/fget this :timeJTextField) :jm_setText_1 (JR/s (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_getTime_0)))
        (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_log_0)))

    
(defn jm_updateInputType_0 [this]
  (let [ l_comboBoxModel (volatile! nil) l_selectedItem (volatile! nil)]
        (vreset! l_comboBoxModel (JR/invoke (JR/fget this :inputAutomationTypeJComboBox) :jm_getModel_0))
        (vreset! l_selectedItem (JR/invoke @l_comboBoxModel :jm_getSelectedItem_0))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_selectedItem))
            (do
            (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setInputRobotInterface_1 (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_get_1 @l_selectedItem))))))

    
(defn jm_getSelectedKey_0 [this]
  (let [ l_comboBoxModel (volatile! nil) l_selectedItem (volatile! nil)](JR/method
        (vreset! l_comboBoxModel (JR/invoke (JR/fget this :keyNameJComboBox) :jm_getModel_0))
        (vreset! l_selectedItem (JR/invoke @l_comboBoxModel :jm_getSelectedItem_0))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_selectedItem))
            (do
            (JR/jreturn (JR/invoke (JR/scall 'KeySingletonFactory :jm_getHashtable_0) :jm_get_1 @l_selectedItem))))
        nil)))

    
(defn jm_updateKeys_0 [this]
  (let [ l_text (volatile! nil)]
        (vreset! l_text (JR/invoke (JR/fget this :textJTextField) :jm_getText_0))
        (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setText_1 @l_text)))

    
(defn jm_update_0 [this]
  (let []
        (JR/invoke this :jm_updateInputType_0)
        (JR/invoke this :jm_updateKeys_0)
        (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setTime_1 (JR/invoke (JR/s (JR/invoke (JR/fget this :timeJTextField) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_log_0)))

    
(defn jm_getKeyActionJDialog_0 [this]
  (let []
        (JR/fget this :keyActionJDialog)))

    
(defn jm_setKeyActionJDialog_1 [this p_keyActionJDialog]
  (let [ l_keyActionJDialog (volatile! p_keyActionJDialog)]
        (JR/fset this :keyActionJDialog @l_keyActionJDialog)))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_setKeyActionJDialog_1 "Ljavax/swing/JDialog;" 'jm_setKeyActionJDialog_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_keyActionJDialogLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :keyActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :titleJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :addKeyJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :keyNameJComboBox (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :timeJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :holdTimeJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :inputAutomationTypeJComboBox (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :inputTypeJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :delayJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :delayBetweenJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :testJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :textJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :pressJRadioButton (JR/jvm-new javax.swing.JRadioButton))
        (JR/fset this :releaseJRadioButton (JR/jvm-new javax.swing.JRadioButton))
        (JR/fset this :normalJRadioButton (JR/jvm-new javax.swing.JRadioButton))
        (JR/fset this :simultaneousJRadioButton (JR/jvm-new javax.swing.JRadioButton))
        (JR/fset this :sequenceJRadioButton (JR/jvm-new javax.swing.JRadioButton))
        (JR/fset this :jPanel1 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :okJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :keyIntegerJComboBox (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :keyActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :keyActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 255 280))
        (JR/invoke (JR/fget this :titleJLabel) :jm_setHorizontalAlignment_1 javax.swing.SwingConstants/CENTER)
        (JR/invoke (JR/fget this :titleJLabel) :jm_setText_1 "Keyboard Input Options")
        (JR/invoke (JR/fget this :addKeyJLabel) :jm_setText_1 "Add Key:")
        (JR/invoke (JR/fget this :keyNameJComboBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_keyNameJComboBoxActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :timeJTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :holdTimeJLabel) :jm_setText_1 "Hold Time (ms):")
        (JR/invoke (JR/fget this :inputTypeJLabel) :jm_setText_1 "Input Type:")
        (JR/invoke (JR/fget this :delayJTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :delayBetweenJLabel) :jm_setText_1 "Delay Between Keys (ms):")
        (JR/invoke (JR/fget this :testJLabel) :jm_setText_1 "Text:")
        (JR/invoke (JR/fget this :textJTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :pressJRadioButton) :jm_setText_1 "Press")
        (JR/invoke (JR/fget this :pressJRadioButton) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :pressJRadioButton) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :pressJRadioButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_pressJRadioButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setText_1 "Release")
        (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :releaseJRadioButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_releaseJRadioButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :normalJRadioButton) :jm_setSelected_1 true)
        (JR/invoke (JR/fget this :normalJRadioButton) :jm_setText_1 "Normal")
        (JR/invoke (JR/fget this :normalJRadioButton) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :normalJRadioButton) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :normalJRadioButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_normalJRadioButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :simultaneousJRadioButton) :jm_setSelected_1 true)
        (JR/invoke (JR/fget this :simultaneousJRadioButton) :jm_setText_1 "Simultaneous")
        (JR/invoke (JR/fget this :simultaneousJRadioButton) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :simultaneousJRadioButton) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :simultaneousJRadioButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_simultaneousJRadioButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :sequenceJRadioButton) :jm_setText_1 "Sequence")
        (JR/invoke (JR/fget this :sequenceJRadioButton) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :sequenceJRadioButton) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :sequenceJRadioButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_sequenceJRadioButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :okJButton) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :okJButton) :jm_setHorizontalTextPosition_1 javax.swing.SwingConstants/CENTER)
        (JR/invoke (JR/fget this :okJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_okJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jPanel1) :jm_add_1 (JR/fget this :okJButton))
        (JR/invoke (JR/fget this :keyIntegerJComboBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_keyIntegerJComboBoxActionPerformed_1 @l_evt)))} [])))
        (vreset! l_keyActionJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :keyActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :keyActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_keyActionJDialogLayout)
        (JR/invoke @l_keyActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_2 javax.swing.GroupLayout$Alignment/LEADING false) :jm_addComponent_4 (JR/fget this :addKeyJLabel) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :inputTypeJLabel) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addComponent_4 (JR/fget this :inputAutomationTypeJComboBox) 0 148 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :textJTextField) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 148 java.lang.Short/MAX_VALUE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :keyNameJComboBox) 0 101 java.lang.Short/MAX_VALUE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :keyIntegerJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE 41 javax.swing.GroupLayout/PREFERRED_SIZE)))) :jm_addComponent_4 (JR/fget this :testJLabel) javax.swing.GroupLayout/PREFERRED_SIZE 60 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :normalJRadioButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :pressJRadioButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :releaseJRadioButton)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 48 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :holdTimeJLabel)) :jm_addGap_3 22 22 22) :jm_addComponent_4 (JR/fget this :timeJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 113 java.lang.Short/MAX_VALUE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :delayBetweenJLabel)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 15 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :delayJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 68 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :simultaneousJRadioButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :sequenceJRadioButton)))) :jm_addContainerGap_0)) :jm_addComponent_5 (JR/fget this :titleJLabel) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 229 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/DEFAULT_SIZE 229 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_keyActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :inputTypeJLabel)) :jm_addComponent_4 (JR/fget this :inputAutomationTypeJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :addKeyJLabel)) :jm_addComponent_4 (JR/fget this :keyIntegerJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :keyNameJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :testJLabel)) :jm_addComponent_4 (JR/fget this :textJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :pressJRadioButton)) :jm_addComponent_1 (JR/fget this :normalJRadioButton)) :jm_addComponent_1 (JR/fget this :releaseJRadioButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :holdTimeJLabel)) :jm_addComponent_4 (JR/fget this :timeJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :delayBetweenJLabel)) :jm_addComponent_4 (JR/fget this :delayJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_keyActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :simultaneousJRadioButton)) :jm_addComponent_1 (JR/fget this :sequenceJRadioButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addContainerGap_0)))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 100 0))
        (JR/invoke (JR/fget this :keyActionJButton) :jm_setText_1 "Edit")
        (JR/invoke (JR/fget this :keyActionJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_keyActionJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Key:")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 49 java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :keyActionJButton))))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :keyActionJButton))))))

    
(defn jm_prependText_1 [this p_integer]
  (let [ l_integer (volatile! p_integer) l_newKey (volatile! nil)]
        (if (some? @l_integer)
            (do
            (vreset! l_newKey (str (JR/s (str (JR/s "&#") (JR/s (JR/to-string-of @l_integer)))) (JR/s ";")))
            (JR/invoke (JR/fget this :textJTextField) :jm_setText_1 (str (JR/s @l_newKey) (JR/s (JR/invoke (JR/fget this :textJTextField) :jm_getText_0))))))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_prependText_1 "Ljava/lang/Integer;" 'jm_prependText_1)

    
(defn jm_keyIntegerJComboBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/fget this :keyIntegerJComboBox) :jm_getSelectedIndex_0)
        (JR/invoke (JR/fget this :keyNameJComboBox) :jm_setSelectedIndex_1 (JR/invoke (JR/fget this :keyIntegerJComboBox) :jm_getSelectedIndex_0))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_keyIntegerJComboBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_keyIntegerJComboBoxActionPerformed_1)

    
(defn jm_sequenceJRadioButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (if (JR/invoke (JR/fget this :sequenceJRadioButton) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :delayJTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ONE))
            (JR/invoke (JR/fget this :simultaneousJRadioButton) :jm_setSelected_1 false)))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_sequenceJRadioButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_sequenceJRadioButtonActionPerformed_1)

    
(defn jm_simultaneousJRadioButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (if (JR/invoke (JR/fget this :simultaneousJRadioButton) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :delayJTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
            (JR/invoke (JR/fget this :sequenceJRadioButton) :jm_setSelected_1 false)))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_simultaneousJRadioButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_simultaneousJRadioButtonActionPerformed_1)

    
(defn jm_keyNameJComboBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_integer (volatile! nil)]
        (vreset! l_integer (JR/invoke this :jm_getSelectedKey_0))
        (JR/invoke this :jm_prependText_1 @l_integer)
        (JR/invoke (JR/fget this :keyIntegerJComboBox) :jm_setSelectedIndex_1 (JR/invoke (JR/fget this :keyNameJComboBox) :jm_getSelectedIndex_0))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_keyNameJComboBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_keyNameJComboBoxActionPerformed_1)

    
(defn jm_okJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke this :jm_update_0)
            (JR/invoke (JR/invoke this :jm_getKeyActionJDialog_0) :jm_setVisible_1 false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "okButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_okJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okJButtonActionPerformed_1)

    
(defn jm_keyActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/invoke this :jm_getKeyActionJDialog_0) :jm_setVisible_1 true)))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_keyActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_keyActionJButtonActionPerformed_1)

    
(defn jm_normalJRadioButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (if (JR/invoke (JR/fget this :normalJRadioButton) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setNormal_0)
            (JR/invoke (JR/fget this :pressJRadioButton) :jm_setSelected_1 false)
            (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setSelected_1 false)))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_normalJRadioButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_normalJRadioButtonActionPerformed_1)

    
(defn jm_releaseJRadioButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (if (JR/invoke (JR/fget this :releaseJRadioButton) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setRelease_1 true)
            (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setPress_1 false)
            (JR/invoke (JR/fget this :pressJRadioButton) :jm_setSelected_1 false)
            (JR/invoke (JR/fget this :normalJRadioButton) :jm_setSelected_1 false)))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_releaseJRadioButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_releaseJRadioButtonActionPerformed_1)

    
(defn jm_pressJRadioButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (if (JR/invoke (JR/fget this :pressJRadioButton) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setPress_1 true)
            (JR/invoke (JR/fget this :keyActionScriptInputInterface) :jm_setRelease_1 false)
            (JR/invoke (JR/fget this :releaseJRadioButton) :jm_setSelected_1 false)
            (JR/invoke (JR/fget this :normalJRadioButton) :jm_setSelected_1 false)))))
(JR/signature 'KeyboardActionScriptInputJPanel :jm_pressJRadioButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_pressJRadioButtonActionPerformed_1)



