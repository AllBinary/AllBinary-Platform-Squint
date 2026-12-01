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
;; package org.allbinary.input.automation.module.generic.configuration.profile.actions

(ns GenericProfileActionJPanel (:require-macros [JR]))

(JR/register 'GenericProfileActionJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :genericProfileAction nil)
  (JR/fdefault this :genericProfileActionScriptJPanel nil)
  (JR/fdefault this :blankProfileActionScriptJPanel nil)
  (JR/fdefault this :genericProfileActionScriptJScrollPane nil)
  (JR/fdefault this :ifJLabel nil)
  (JR/fdefault this :newAlwaysJButton nil)
  (JR/fdefault this :newColorAtJButton nil)
  (JR/fdefault this :newTimeIntervalJButton nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GenericProfileActionJPanel)] (jinit_0 o) o))

    
(defn jm_updateProfileActionUI_0 [this]
  (let [ l_genericProfileActionScriptJPanel (volatile! nil) l_layout (volatile! nil)]
        (JR/invoke (JR/fget this :blankProfileActionScriptJPanel) :jm_removeAll_0)
        (vreset! l_genericProfileActionScriptJPanel (GenericProfileActionScriptJPanel/jnew_0))
        (JR/invoke (JR/scall 'JTreeInterfaceFactory :jm_getInstance_0) :jm_set_1 @l_genericProfileActionScriptJPanel)
        (JR/invoke this :jm_setGenericProfileActionScriptJPanel_1 @l_genericProfileActionScriptJPanel)
        (JR/invoke (JR/invoke this :jm_getGenericProfileActionScriptJPanel_0) :jm_setGenericProfileActionScript_1 (JR/invoke (JR/invoke this :jm_getGenericProfileAction_0) :jm_getGenericProfileActionScript_0))
        (JR/invoke (JR/invoke this :jm_getGenericProfileActionScriptJPanel_0) :jm_updateJTree_0)
        (vreset! l_layout (JR/invoke (JR/fget this :blankProfileActionScriptJPanel) :jm_getLayout_0))
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 395 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/invoke this :jm_getGenericProfileActionScriptJPanel_0) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 256 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/invoke this :jm_getGenericProfileActionScriptJPanel_0) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Updated UI" this "updateUI")))

    
(defn jm_getGenericProfileAction_0 [this]
  (let []
        (JR/fget this :genericProfileAction)))

    
(defn jm_setGenericProfileAction_1 [this p_genericProfileAction]
  (let [ l_genericProfileAction (volatile! p_genericProfileAction)]
        (JR/fset this :genericProfileAction @l_genericProfileAction)))
(JR/signature 'GenericProfileActionJPanel :jm_setGenericProfileAction_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileAction;" 'jm_setGenericProfileAction_1)

    
(defn jm_getGenericProfileActionScriptJPanel_0 [this]
  (let []
        (JR/fget this :genericProfileActionScriptJPanel)))

    
(defn jm_setGenericProfileActionScriptJPanel_1 [this p_genericProfileActionScriptJPanel]
  (let [ l_genericProfileActionScriptJPanel (volatile! p_genericProfileActionScriptJPanel)]
        (JR/fset this :genericProfileActionScriptJPanel @l_genericProfileActionScriptJPanel)))
(JR/signature 'GenericProfileActionJPanel :jm_setGenericProfileActionScriptJPanel_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/script/GenericProfileActionScriptJPanel;" 'jm_setGenericProfileActionScriptJPanel_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_blankProfileActionScriptJPanelLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :genericProfileActionScriptJScrollPane (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :blankProfileActionScriptJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :ifJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :newColorAtJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :newTimeIntervalJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :newAlwaysJButton (JR/jvm-new javax.swing.JButton))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 440 275))
        (JR/invoke this :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 440 275))
        (JR/invoke (JR/fget this :genericProfileActionScriptJScrollPane) :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 474 270))
        (JR/invoke (JR/fget this :blankProfileActionScriptJPanel) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 400 200))
        (vreset! l_blankProfileActionScriptJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :blankProfileActionScriptJPanel)))
        (JR/invoke (JR/fget this :blankProfileActionScriptJPanel) :jm_setLayout_1 @l_blankProfileActionScriptJPanelLayout)
        (JR/invoke @l_blankProfileActionScriptJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_blankProfileActionScriptJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 9996 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_blankProfileActionScriptJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_blankProfileActionScriptJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 9967 java.lang.Short/MAX_VALUE))
        (JR/invoke (JR/fget this :genericProfileActionScriptJScrollPane) :jm_setViewportView_1 (JR/fget this :blankProfileActionScriptJPanel))
        (JR/invoke (JR/fget this :ifJLabel) :jm_setText_1 "Conditions:")
        (JR/invoke (JR/fget this :newColorAtJButton) :jm_setText_1 "Color Range At")
        (JR/invoke (JR/fget this :newColorAtJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_newColorAtJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :newTimeIntervalJButton) :jm_setText_1 "Time Interval")
        (JR/invoke (JR/fget this :newTimeIntervalJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_newTimeIntervalJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :newAlwaysJButton) :jm_setText_1 "Always On/Off")
        (JR/invoke (JR/fget this :newAlwaysJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_newAlwaysJButtonActionPerformed_1 @l_evt)))} [])))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :ifJLabel)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :newColorAtJButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :newTimeIntervalJButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :newAlwaysJButton)) :jm_addContainerGap_2 61 java.lang.Short/MAX_VALUE)) :jm_addComponent_4 (JR/fget this :genericProfileActionScriptJScrollPane) javax.swing.GroupLayout/DEFAULT_SIZE 440 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_4 (JR/fget this :ifJLabel) javax.swing.GroupLayout/PREFERRED_SIZE 14 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :newColorAtJButton)) :jm_addComponent_1 (JR/fget this :newTimeIntervalJButton)) :jm_addComponent_1 (JR/fget this :newAlwaysJButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :genericProfileActionScriptJScrollPane) javax.swing.GroupLayout/DEFAULT_SIZE 246 java.lang.Short/MAX_VALUE)))))

    
(defn jm_newTimeIntervalJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New Time Interval Action Condition" this "newTimeIntervalJButtonActionPerformed")
        (JR/invoke (JR/invoke (JR/invoke this :jm_getGenericProfileAction_0) :jm_getGenericProfileActionScript_0) :jm_addCondition_1 (TimeIntervalActionScriptCondition/jnew_0))
        (JR/invoke this :jm_updateProfileActionUI_0)))
(JR/signature 'GenericProfileActionJPanel :jm_newTimeIntervalJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_newTimeIntervalJButtonActionPerformed_1)

    
(defn jm_newAlwaysJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New EveryTime Action Condition" this "newEveryTimeJButtonActionPerformed")
        (JR/invoke (JR/invoke (JR/invoke this :jm_getGenericProfileAction_0) :jm_getGenericProfileActionScript_0) :jm_addCondition_1 (AlwaysActionScriptCondition/jnew_0))
        (JR/invoke this :jm_updateProfileActionUI_0)))
(JR/signature 'GenericProfileActionJPanel :jm_newAlwaysJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_newAlwaysJButtonActionPerformed_1)

    
(defn jm_newColorAtJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New Color At Action Condition" this "newColorAtJButtonActionPerformed")
        (JR/invoke (JR/invoke (JR/invoke this :jm_getGenericProfileAction_0) :jm_getGenericProfileActionScript_0) :jm_addCondition_1 (ColorAtActionScriptCondition/jnew_0))
        (JR/invoke this :jm_updateProfileActionUI_0)))
(JR/signature 'GenericProfileActionJPanel :jm_newColorAtJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_newColorAtJButtonActionPerformed_1)



