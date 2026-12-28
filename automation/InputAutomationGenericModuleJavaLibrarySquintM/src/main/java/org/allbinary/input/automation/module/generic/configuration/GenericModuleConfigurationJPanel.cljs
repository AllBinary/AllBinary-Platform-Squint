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
;; package org.allbinary.input.automation.module.generic.configuration

(ns GenericModuleConfigurationJPanel (:require-macros [JR]))

(JR/register 'GenericModuleConfigurationJPanel 'javax.swing.JPanel '[GenericModuleConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :genericProfiles nil)
  (JR/fdefault this :selectedGenericProfile nil)
  (JR/fdefault this :blankGenericProfileActionsJPanel nil)
  (JR/fdefault this :buttonGroup2 nil)
  (JR/fdefault this :captureComparisonJCheckBox nil)
  (JR/fdefault this :captureMotionAnalysisJCheckBox nil)
  (JR/fdefault this :deleteProfileJButton nil)
  (JR/fdefault this :genericJTabbedPane nil)
  (JR/fdefault this :genericProfilesJList nil)
  (JR/fdefault this :genericProfilesJPanel nil)
  (JR/fdefault this :genericProfilesJScrollPane nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jLabel3 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :newProfileJButton nil)
  (JR/fdefault this :newProfileJDialog nil)
  (JR/fdefault this :newProfileNameJLabel nil)
  (JR/fdefault this :newProfileNameJTextField nil)
  (JR/fdefault this :okNewProfileJButton nil)
  (JR/fdefault this :savedCaptureJRadioButton nil)
  (JR/fdefault this :screenCaptureJRadioButton nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (GenericModuleConfigurationJPanel/jm_initComponents_0 this)
        (GenericModuleConfigurationJPanel/jm_setGenericProfiles_1 this (GenericProfiles/jnew_1 (JR/sget 'GenericProfiles "DEFAULT_FILE")))
        (GenericModuleConfigurationJPanel/jm_selectFirstElement_0 this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GenericModuleConfigurationJPanel)] (jinit_0 o) o))

    
(defn jm_initComponents_0 [this]
  (let [ l_newProfileJDialogLayout (volatile! nil) l_jPanel1Layout (volatile! nil) l_genericProfilesJPanelLayout (volatile! nil) l_blankGenericProfileActionsJPanelLayout (volatile! nil)]
        (JR/fset this :newProfileJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :okNewProfileJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :newProfileNameJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :newProfileNameJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :buttonGroup2 (JR/jvm-new javax.swing.ButtonGroup))
        (JR/fset this :genericJTabbedPane (JR/jvm-new javax.swing.JTabbedPane))
        (JR/fset this :genericProfilesJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :genericProfilesJScrollPane (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :genericProfilesJList (JR/jvm-new javax.swing.JList))
        (JR/fset this :newProfileJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :deleteProfileJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jPanel1 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :screenCaptureJRadioButton (JR/jvm-new javax.swing.JRadioButton))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :savedCaptureJRadioButton (JR/jvm-new javax.swing.JRadioButton))
        (JR/fset this :captureMotionAnalysisJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :captureComparisonJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :jLabel3 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :blankGenericProfileActionsJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/invoke (JR/fget this :newProfileJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 250 150))
        (JR/invoke (JR/fget this :newProfileJDialog) :jm_setResizable_1 false)
        (JR/invoke (JR/fget this :okNewProfileJButton) :jm_setText_1 "Ok")
        (JR/invoke (JR/fget this :okNewProfileJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_okNewProfileJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :newProfileNameJLabel) :jm_setText_1 "New Profile Name")
        (vreset! l_newProfileJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :newProfileJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :newProfileJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_newProfileJDialogLayout)
        (JR/invoke @l_newProfileJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 80 80 80) :jm_addComponent_1 (JR/fget this :newProfileNameJLabel))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 30 30 30) :jm_addComponent_4 (JR/fget this :newProfileNameJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 180 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 100 100 100) :jm_addComponent_1 (JR/fget this :okNewProfileJButton)))) :jm_addContainerGap_2 35 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_newProfileJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_newProfileJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 10 10 10) :jm_addComponent_1 (JR/fget this :newProfileNameJLabel)) :jm_addGap_3 16 16 16) :jm_addComponent_4 (JR/fget this :newProfileNameJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addGap_3 20 20 20) :jm_addComponent_1 (JR/fget this :okNewProfileJButton))))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 400 300))
        (JR/invoke this :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 700 700))
        (JR/invoke (JR/fget this :genericJTabbedPane) :jm_setToolTipText_1 (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
        (JR/invoke (JR/fget this :genericJTabbedPane) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 800 600))
        (JR/invoke (JR/fget this :genericProfilesJPanel) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 400 300))
        (JR/invoke (JR/fget this :genericProfilesJPanel) :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 0 0))
        (JR/invoke (JR/fget this :genericProfilesJList) :jm_addListSelectionListener_1 (let [ jthis (JR/anon javax.swing.event.ListSelectionListener this {
            :jm_valueChanged_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_genericProfilesJListValueChanged_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :genericProfilesJScrollPane) :jm_setViewportView_1 (JR/fget this :genericProfilesJList))
        (JR/invoke (JR/fget this :newProfileJButton) :jm_setText_1 "New")
        (JR/invoke (JR/fget this :newProfileJButton) :jm_setToolTipText_1 "Creates a new profile")
        (JR/invoke (JR/fget this :newProfileJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_newProfileJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :deleteProfileJButton) :jm_setText_1 "Delete")
        (JR/invoke (JR/fget this :deleteProfileJButton) :jm_setToolTipText_1 "Deletes the selected profile")
        (JR/invoke (JR/fget this :deleteProfileJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_deleteProfileJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jPanel1) :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 1000 100))
        (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setText_1 "Screen Captures")
        (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setToolTipText_1 "Records the screen into memory for logical processing")
        (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_screenCaptureJRadioButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Profile Options")
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Process From:")
        (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_setText_1 "Saved Images")
        (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_setToolTipText_1 "Loads images from files for logical processing.  Usually for debugging your profile actions")
        (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_savedCaptureJRadioButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_setText_1 "Motion Analysis")
        (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_setToolTipText_1 "Uses image comparison and contraints to locate moving objects")
        (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_captureMotionAnalysisJCheckBoxActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_setText_1 "Comparison")
        (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_setToolTipText_1 "Compares the last two input images for multi image logic")
        (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_captureComparisonJCheckBoxActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel3) :jm_setText_1 "Image Processing:")
        (JR/invoke (JR/fget this :jLabel3) :jm_setToolTipText_1 "Turns on/off various extended image processing")
        (vreset! l_jPanel1Layout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :jPanel1)))
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 @l_jPanel1Layout)
        (JR/invoke @l_jPanel1Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :screenCaptureJRadioButton)) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_1 (JR/fget this :savedCaptureJRadioButton)) :jm_addComponent_1 (JR/fget this :captureMotionAnalysisJCheckBox)) :jm_addComponent_1 (JR/fget this :captureComparisonJCheckBox)) :jm_addComponent_1 (JR/fget this :jLabel3))) :jm_addContainerGap_2 22 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_jPanel1Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addGap_3 7 7 7) :jm_addComponent_1 (JR/fget this :screenCaptureJRadioButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :savedCaptureJRadioButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addGap_3 7 7 7) :jm_addComponent_1 (JR/fget this :captureComparisonJCheckBox)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :captureMotionAnalysisJCheckBox)) :jm_addContainerGap_2 106 java.lang.Short/MAX_VALUE)))
        (vreset! l_genericProfilesJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :genericProfilesJPanel)))
        (JR/invoke (JR/fget this :genericProfilesJPanel) :jm_setLayout_1 @l_genericProfilesJPanelLayout)
        (JR/invoke @l_genericProfilesJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :newProfileJButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :deleteProfileJButton))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :genericProfilesJScrollPane) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/DEFAULT_SIZE 119 java.lang.Short/MAX_VALUE))) :jm_addContainerGap_0)))
        (JR/invoke @l_genericProfilesJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :newProfileJButton)) :jm_addComponent_1 (JR/fget this :deleteProfileJButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_genericProfilesJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/DEFAULT_SIZE 246 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :genericProfilesJScrollPane) javax.swing.GroupLayout/DEFAULT_SIZE 246 java.lang.Short/MAX_VALUE))))
        (JR/invoke (JR/fget this :genericJTabbedPane) :jm_addTab_2 "Profiles" (JR/fget this :genericProfilesJPanel))
        (vreset! l_blankGenericProfileActionsJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :blankGenericProfileActionsJPanel)))
        (JR/invoke (JR/fget this :blankGenericProfileActionsJPanel) :jm_setLayout_1 @l_blankGenericProfileActionsJPanelLayout)
        (JR/invoke @l_blankGenericProfileActionsJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_blankGenericProfileActionsJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 395 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_blankGenericProfileActionsJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_blankGenericProfileActionsJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 275 java.lang.Short/MAX_VALUE))
        (JR/invoke (JR/fget this :genericJTabbedPane) :jm_addTab_2 "Actions" (JR/fget this :blankGenericProfileActionsJPanel))
        (JR/invoke this :jm_add_1 (JR/fget this :genericJTabbedPane))))

    
(defn jm_savedCaptureJRadioButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_isSelected_0)
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Selected" this "savedCaptureJRadioButtonActionPerformed")
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_add_1 (JR/sget 'GenericProfileDataWorkerType "SAVED_CAPTURE"))
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_remove_1 (JR/sget 'GenericProfileDataWorkerType "SCREEN_CAPTURE"))
                (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setSelected_1 false)
                (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_save_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "savedCaptureJRadioButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_savedCaptureJRadioButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_savedCaptureJRadioButtonActionPerformed_1)

    
(defn jm_screenCaptureJRadioButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_isSelected_0)
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Selected" this "screenCaptureJRadioButtonActionPerformed")
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_add_1 (JR/sget 'GenericProfileDataWorkerType "SCREEN_CAPTURE"))
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_remove_1 (JR/sget 'GenericProfileDataWorkerType "SAVED_CAPTURE"))
                (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_setSelected_1 false)
                (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_save_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "screenCaptureJRadioButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_screenCaptureJRadioButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_screenCaptureJRadioButtonActionPerformed_1)

    
(defn jm_captureMotionAnalysisJCheckBoxActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_isSelected_0)
                (do
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_add_1 (JR/sget 'GenericProfileDataWorkerType "MOTION")))
                (do
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_remove_1 (JR/sget 'GenericProfileDataWorkerType "MOTION"))))
            (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_save_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "captureComparisonJCheckBoxActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_captureMotionAnalysisJCheckBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_captureMotionAnalysisJCheckBoxActionPerformed_1)

    
(defn jm_captureComparisonJCheckBoxActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_isSelected_0)
                (do
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_add_1 (JR/sget 'GenericProfileDataWorkerType "COMPARISON")))
                (do
                (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_remove_1 (JR/sget 'GenericProfileDataWorkerType "COMPARISON"))))
            (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_save_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "captureComparisonJCheckBoxActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_captureComparisonJCheckBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_captureComparisonJCheckBoxActionPerformed_1)

    
(defn jm_updateProfileUI_1 [this p_profileNameString]
  (let [ l_profileNameString p_profileNameString l_genericProfileActionsJPanel (volatile! nil) l_layout (volatile! nil)]
        (JR/invoke (JR/invoke this :jm_getBlankGenericProfileActionsJPanel_0) :jm_removeAll_0)
        (if (some? l_profileNameString)
            (do
            (vreset! l_genericProfileActionsJPanel (GenericProfileActionsJPanel/jnew_0))
            (JR/invoke this :jm_setSelectedGenericProfile_1 (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_get_1 l_profileNameString))
            (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_setGenericProfileActions_1 (GenericProfileActions/jnew_2 @l_genericProfileActionsJPanel l_profileNameString))
            (JR/invoke @l_genericProfileActionsJPanel :jm_setGenericProfileActions_1 (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_getGenericProfileActions_0))
            (JR/invoke @l_genericProfileActionsJPanel :jm_selectFirstElement_0)
            (vreset! l_layout (JR/invoke (JR/invoke this :jm_getBlankGenericProfileActionsJPanel_0) :jm_getLayout_0))
            (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 395 java.lang.Short/MAX_VALUE) :jm_addComponent_4 @l_genericProfileActionsJPanel javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
            (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 256 java.lang.Short/MAX_VALUE) :jm_addComponent_4 @l_genericProfileActionsJPanel javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
            (GenericModuleConfigurationJPanel/jm_updateProfileOptions_0 this)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Setting Configuration Profile JPanel" this "updateProfileUI"))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Null Configuration Profile" this "updateProfileUI")))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_updateProfileUI_1 "Ljava/lang/String;" 'jm_updateProfileUI_1)

    
(defn jm_selectFirstElement_0 [this]
  (let []
        (JR/invoke (JR/fget this :genericProfilesJList) :jm_setModel_1 (JR/invoke (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_getDefaultListModelHelper_0) :jm_getListModel_0))
        (if (> (JR/invoke (JR/invoke (JR/fget this :genericProfilesJList) :jm_getModel_0) :jm_getSize_0) 0)
            (do
            (JR/invoke (JR/fget this :genericProfilesJList) :jm_setSelectedValue_2 (JR/invoke (JR/invoke (JR/fget this :genericProfilesJList) :jm_getModel_0) :jm_getElementAt_1 0) true)
            (GenericModuleConfigurationJPanel/jm_updateProfileUI_1 this (JR/invoke (JR/invoke (JR/fget this :genericProfilesJList) :jm_getModel_0) :jm_getElementAt_1 0))))))

    
(defn jm_updateProfileOptions_0 [this]
  (let [ l_genericProfile (volatile! nil) l_vector (volatile! nil) l_size (volatile! nil) l_genericProfileDataWorkerType (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "updateProfileOptions")
        (vreset! l_genericProfile (JR/invoke this :jm_getSelectedGenericProfile_0))
        (vreset! l_vector (JR/invoke @l_genericProfile :jm_getGenericProfileDataWorkerTypeVector_0))
        (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setSelected_1 false)
        (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_setSelected_1 false)
        (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_setSelected_1 false)
        (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_setSelected_1 false)
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_genericProfileDataWorkerType (JR/invoke @l_vector :jm_get_1 @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (JR/invoke @l_genericProfile :jm_getName_0)) (JR/s " has GenericProfileDataWorkerType: "))) (JR/s (JR/to-string-of @l_genericProfileDataWorkerType))) this "updateProfileOptions")
            (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "SCREEN_CAPTURE"))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Screen Capture Selected" this "updateProfileOptions")
                (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setSelected_1 true))
                (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "SAVED_CAPTURE"))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Saved Capture Selected" this "updateProfileOptions")
                (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_setSelected_1 true))
                (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "COMPARISON"))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Checking Comparison Box" this "updateProfileOptions")
                (JR/invoke (JR/fget this :captureComparisonJCheckBox) :jm_setSelected_1 true))
                (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "MOTION"))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Checking Motion Box" this "updateProfileOptions")
                (JR/invoke (JR/fget this :captureMotionAnalysisJCheckBox) :jm_setSelected_1 true))))))))
        (if (and (not (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_isSelected_0)) (not (JR/invoke (JR/fget this :savedCaptureJRadioButton) :jm_isSelected_0)))
            (do
            (JR/invoke (JR/fget this :screenCaptureJRadioButton) :jm_setSelected_1 true)
            (JR/invoke (JR/invoke this :jm_getSelectedGenericProfile_0) :jm_add_1 (JR/sget 'GenericProfileDataWorkerType "SCREEN_CAPTURE"))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this "updateProfileOptions")))

    
(defn jm_getBlankGenericProfileActionsJPanel_0 [this]
  (let []
        (JR/fget this :blankGenericProfileActionsJPanel)))

    
(defn jm_setBlankGenericProfileActionsJPanel_1 [this p_blankGenericProfileActionsJPanel]
  (let [ l_blankGenericProfileActionsJPanel p_blankGenericProfileActionsJPanel]
        (JR/fset this :blankGenericProfileActionsJPanel l_blankGenericProfileActionsJPanel)))
(JR/signature 'GenericModuleConfigurationJPanel :jm_setBlankGenericProfileActionsJPanel_1 "Ljavax/swing/JPanel;" 'jm_setBlankGenericProfileActionsJPanel_1)

    
(defn jm_getGenericProfiles_0 [this]
  (let []
        (JR/fget this :genericProfiles)))

    
(defn jm_setGenericProfiles_1 [this p_genericProfiles]
  (let [ l_genericProfiles p_genericProfiles]
        (JR/fset this :genericProfiles l_genericProfiles)))
(JR/signature 'GenericModuleConfigurationJPanel :jm_setGenericProfiles_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/GenericProfiles;" 'jm_setGenericProfiles_1)

    
(defn jm_getSelectedGenericProfile_0 [this]
  (let []
        (JR/fget this :selectedGenericProfile)))

    
(defn jm_setSelectedGenericProfile_1 [this p_selectedGenericProfile]
  (let [ l_selectedGenericProfile p_selectedGenericProfile]
        (JR/fset this :selectedGenericProfile l_selectedGenericProfile)))
(JR/signature 'GenericModuleConfigurationJPanel :jm_setSelectedGenericProfile_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/GenericProfile;" 'jm_setSelectedGenericProfile_1)

    
(defn jm_genericProfilesJListValueChanged_1 [this p_evt]
  (let [ l_evt p_evt l_profileNameString (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_profileNameString (JR/invoke (JR/fget this :genericProfilesJList) :jm_getSelectedValue_0))
            (GenericModuleConfigurationJPanel/jm_updateProfileUI_1 this @l_profileNameString))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "genericProfilesJListValueChanged" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_genericProfilesJListValueChanged_1 "Ljavax/swing/event/ListSelectionEvent;" 'jm_genericProfilesJListValueChanged_1)

    
(defn jm_deleteProfileJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt l_anyType (volatile! nil) l_nextSelectedValueString (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_anyType (JR/invoke (JR/fget this :genericProfilesJList) :jm_getSelectedValues_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_anyType)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextSelectedValueString (JR/aget* @l_anyType @l_index))
                (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_remove_1 @l_nextSelectedValueString)))
            (GenericModuleConfigurationJPanel/jm_selectFirstElement_0 this))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "deleteProfileJButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_deleteProfileJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_deleteProfileJButtonActionPerformed_1)

    
(defn jm_okNewProfileJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt l_newProfileName (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_newProfileName (JR/invoke (JR/fget this :newProfileNameJTextField) :jm_getText_0))
            (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_add_1 @l_newProfileName)
            (JR/invoke (JR/fget this :genericProfilesJList) :jm_setModel_1 (JR/invoke (JR/invoke (GenericModuleConfigurationJPanel/jm_getGenericProfiles_0 this) :jm_getDefaultListModelHelper_0) :jm_getListModel_0))
            (JR/invoke (JR/fget this :genericProfilesJList) :jm_setSelectedValue_2 @l_newProfileName true)
            (JR/invoke (JR/fget this :newProfileJDialog) :jm_setVisible_1 false)
            (GenericModuleConfigurationJPanel/jm_updateProfileUI_1 this @l_newProfileName))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "okNewProfileJButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericModuleConfigurationJPanel :jm_okNewProfileJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okNewProfileJButtonActionPerformed_1)

    
(defn jm_newProfileJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (JR/invoke (JR/fget this :newProfileJDialog) :jm_setVisible_1 true)))
(JR/signature 'GenericModuleConfigurationJPanel :jm_newProfileJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_newProfileJButtonActionPerformed_1)



