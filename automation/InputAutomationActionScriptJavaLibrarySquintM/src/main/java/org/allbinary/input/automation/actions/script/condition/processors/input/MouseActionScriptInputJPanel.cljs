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

(ns MouseActionScriptInputJPanel (:require-macros [JR]))

(JR/register 'MouseActionScriptInputJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :mouseActionScriptInputInterface nil)
  (JR/fdefault this :button1JCheckBox nil)
  (JR/fdefault this :button2JCheckBox nil)
  (JR/fdefault this :inputAutomationTypeJComboBox nil)
  (JR/fdefault this :inputTypeJLabel nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jLabel3 nil)
  (JR/fdefault this :jLabel4 nil)
  (JR/fdefault this :jLabel5 nil)
  (JR/fdefault this :jLabel6 nil)
  (JR/fdefault this :mouseActionJButton nil)
  (JR/fdefault this :mouseActionJDialog nil)
  (JR/fdefault this :mouseDelayJTextField nil)
  (JR/fdefault this :mouseXJTextField nil)
  (JR/fdefault this :mouseYJTextField nil)
  (JR/fdefault this :okJButton nil)
  (JR/fdefault this :titleJLabel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_mouseActionScriptInputInterface]
  (let [ l_mouseActionScriptInputInterface p_mouseActionScriptInputInterface l_defaultComboBoxModel (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s l_mouseActionScriptInputInterface)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (MouseActionScriptInputJPanel/jm_initComponents_0 this)
        (JR/fset this :mouseActionScriptInputInterface l_mouseActionScriptInputInterface)
        (vreset! l_defaultComboBoxModel (JR/jvm-new javax.swing.DefaultComboBoxModel))
        (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 (JR/sget 'TempInputRobotNames "LOW_NAME"))
        (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 (JR/sget 'TempInputRobotNames "SYS_NAME"))
        (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 (JR/sget 'InputRobot "NAME"))
        (JR/invoke (JR/fget this :inputAutomationTypeJComboBox) :jm_setModel_1 @l_defaultComboBoxModel)
        (MouseActionScriptInputJPanel/jm_set_0 this))
  this)

(defn jnew_1 [p_mouseActionScriptInputInterface ]
  (let [o (JR/alloc 'MouseActionScriptInputJPanel)] (jinit_1 o p_mouseActionScriptInputInterface) o))

    
(defn jm_set_0 [this]
  (let [ l_inputTypeComboBoxModel (volatile! nil)]
        (vreset! l_inputTypeComboBoxModel (JR/invoke (JR/fget this :inputAutomationTypeJComboBox) :jm_getModel_0))
        (JR/invoke @l_inputTypeComboBoxModel :jm_setSelectedItem_1 (JR/invoke (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getInputRobotInterface_0) :jm_getName_0))
        (if (not (JR/eq (bit-and (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON1_MASK) 0))
            (do
            (JR/invoke (JR/fget this :button1JCheckBox) :jm_setSelected_1 true))
            (do
            (JR/invoke (JR/fget this :button1JCheckBox) :jm_setSelected_1 false)))
        (if (not (JR/eq (bit-and (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON2_MASK) 0))
            (do
            (JR/invoke (JR/fget this :button2JCheckBox) :jm_setSelected_1 true))
            (do
            (JR/invoke (JR/fget this :button2JCheckBox) :jm_setSelected_1 false)))
        (JR/invoke (JR/fget this :mouseDelayJTextField) :jm_setText_1 (JR/s (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getTime_0)))
        (JR/invoke (JR/fget this :mouseXJTextField) :jm_setText_1 (JR/s (JR/fget (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getPoint_0) :x)))
        (JR/invoke (JR/fget this :mouseYJTextField) :jm_setText_1 (JR/s (JR/fget (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getPoint_0) :y)))
        (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_log_0)))

    
(defn jm_updateInputType_0 [this]
  (let [ l_comboBoxModel (volatile! nil) l_selectedItem (volatile! nil)]
        (vreset! l_comboBoxModel (JR/invoke (JR/fget this :inputAutomationTypeJComboBox) :jm_getModel_0))
        (vreset! l_selectedItem (JR/invoke @l_comboBoxModel :jm_getSelectedItem_0))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_selectedItem))
            (do
            (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_setInputRobotInterface_1 (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_get_1 @l_selectedItem))))))

    
(defn jm_update_0 [this]
  (let [ l_mouseXString (volatile! nil) l_mouseYString (volatile! nil)]
        (MouseActionScriptInputJPanel/jm_updateInputType_0 this)
        (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_setTime_1 (JR/s (JR/invoke (JR/fget this :mouseDelayJTextField) :jm_getText_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Button State: ") (JR/s (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0))) this "update")
        (if (JR/invoke (JR/fget this :button1JCheckBox) :jm_isSelected_0)
            (do
            (if (JR/eq (bit-and (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON1_MASK) 0)
                (do
                (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_setButtonClicks_1 (bit-or (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON1_MASK))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Button 1 Selected: ") (JR/s (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0))) this "update"))))
            (do
            (if (not (JR/eq (bit-and (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON1_MASK) 0))
                (do
                (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_setButtonClicks_1 (bit-xor (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON1_MASK))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Button 1 Deselected: ") (JR/s (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0))) this "update")))))
        (if (JR/invoke (JR/fget this :button2JCheckBox) :jm_isSelected_0)
            (do
            (if (JR/eq (bit-and (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON2_MASK) 0)
                (do
                (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_setButtonClicks_1 (bit-or (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON2_MASK))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Button 2 Selected: ") (JR/s (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0))) this "update"))))
            (do
            (if (not (JR/eq (bit-and (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON2_MASK) 0))
                (do
                (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_setButtonClicks_1 (bit-xor (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON2_MASK))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Button 2 Deselected: ") (JR/s (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getButtonClicks_0))) this "update")))))
        (vreset! l_mouseXString (JR/invoke (JR/fget this :mouseXJTextField) :jm_getText_0))
        (if (and (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_mouseXString)) (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 @l_mouseXString))
            (do
            (JR/fset (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getPoint_0) :x (java.lang.Integer/parseInt @l_mouseXString))))
        (vreset! l_mouseYString (JR/invoke (JR/fget this :mouseYJTextField) :jm_getText_0))
        (if (and (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_mouseYString)) (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 @l_mouseYString))
            (do
            (JR/fset (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_getPoint_0) :y (java.lang.Integer/parseInt @l_mouseYString))))
        (JR/invoke (JR/fget this :mouseActionScriptInputInterface) :jm_log_0)))

    
(defn jm_getMouseActionJDialog_0 [this]
  (let []
        (JR/fget this :mouseActionJDialog)))

    
(defn jm_setMouseActionJDialog_1 [this p_mouseActionJDialog]
  (let [ l_mouseActionJDialog p_mouseActionJDialog]
        (JR/fset this :mouseActionJDialog l_mouseActionJDialog)))
(JR/signature 'MouseActionScriptInputJPanel :jm_setMouseActionJDialog_1 "Ljavax/swing/JDialog;" 'jm_setMouseActionJDialog_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_mouseActionJDialogLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :mouseActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :titleJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :okJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel3 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :button1JCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :button2JCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :jLabel4 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :mouseXJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel5 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :mouseYJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :inputTypeJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :inputAutomationTypeJComboBox (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :jLabel6 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :mouseDelayJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :mouseActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :mouseActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 275 185))
        (JR/invoke (JR/fget this :titleJLabel) :jm_setText_1 "Mouse Input Options")
        (JR/invoke (JR/fget this :okJButton) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :okJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_okJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Buttons:")
        (JR/invoke (JR/fget this :jLabel3) :jm_setText_1 "Move To:")
        (JR/invoke (JR/fget this :button1JCheckBox) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ONE))
        (JR/invoke (JR/fget this :button1JCheckBox) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :button1JCheckBox) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :button2JCheckBox) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :TWO))
        (JR/invoke (JR/fget this :button2JCheckBox) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :button2JCheckBox) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :button2JCheckBox) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_button2JCheckBoxActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel4) :jm_setText_1 "x:")
        (JR/invoke (JR/fget this :mouseXJTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :jLabel5) :jm_setText_1 "y:")
        (JR/invoke (JR/fget this :mouseYJTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :inputTypeJLabel) :jm_setText_1 "Input Type:")
        (JR/invoke (JR/fget this :jLabel6) :jm_setText_1 "Delay:")
        (JR/invoke (JR/fget this :mouseDelayJTextField) :jm_setText_1 "100")
        (vreset! l_mouseActionJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :mouseActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :mouseActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_mouseActionJDialogLayout)
        (JR/invoke @l_mouseActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :inputTypeJLabel)) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addGap_3 25 25 25)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addComponent_1 (JR/fget this :jLabel6))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_5 (JR/fget this :mouseDelayJTextField) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 154 java.lang.Short/MAX_VALUE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addGap_3 45 45 45)) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :inputAutomationTypeJComboBox) 0 154 java.lang.Short/MAX_VALUE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :button1JCheckBox)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :button2JCheckBox))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :okJButton))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 5 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :mouseXJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 59 javax.swing.GroupLayout/PREFERRED_SIZE))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :mouseYJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 62 java.lang.Short/MAX_VALUE))))) :jm_addContainerGap_0)))
        (JR/invoke @l_mouseActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :inputTypeJLabel)) :jm_addComponent_4 (JR/fget this :inputAutomationTypeJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :jLabel2) javax.swing.GroupLayout/PREFERRED_SIZE 15 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :button1JCheckBox)) :jm_addComponent_1 (JR/fget this :button2JCheckBox)))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addComponent_4 (JR/fget this :mouseDelayJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_mouseActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addComponent_4 (JR/fget this :mouseYJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :mouseXJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :okJButton)) :jm_addContainerGap_0)))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 100 0))
        (JR/invoke (JR/fget this :mouseActionJButton) :jm_setText_1 "Edit")
        (JR/invoke (JR/fget this :mouseActionJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_mouseActionJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Mouse:")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 36 java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :mouseActionJButton))))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :mouseActionJButton))))))

    
(defn jm_button2JCheckBoxActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        nil))
(JR/signature 'MouseActionScriptInputJPanel :jm_button2JCheckBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_button2JCheckBoxActionPerformed_1)

    
(defn jm_okJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt l_e (volatile! nil)]
        (try (do
            (MouseActionScriptInputJPanel/jm_update_0 this)
            (JR/invoke (JR/invoke this :jm_getMouseActionJDialog_0) :jm_setVisible_1 false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "okButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'MouseActionScriptInputJPanel :jm_okJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okJButtonActionPerformed_1)

    
(defn jm_mouseActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (JR/invoke (JR/invoke this :jm_getMouseActionJDialog_0) :jm_setVisible_1 true)))
(JR/signature 'MouseActionScriptInputJPanel :jm_mouseActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_mouseActionJButtonActionPerformed_1)



