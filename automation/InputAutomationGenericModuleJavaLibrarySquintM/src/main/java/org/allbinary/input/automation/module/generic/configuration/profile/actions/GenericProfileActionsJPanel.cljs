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

(ns GenericProfileActionsJPanel (:require-macros [JR]))

(JR/register 'GenericProfileActionsJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :genericProfileActions nil)
  (JR/fdefault this :genericProfileActionJPanel nil)
  (JR/fdefault this :blankGenericProfileActionJPanel nil)
  (JR/fdefault this :deleteActionJButton nil)
  (JR/fdefault this :genericProfileActionsJList nil)
  (JR/fdefault this :genericProfileActionsJPanel nil)
  (JR/fdefault this :genericProfileActionsJScrollPane nil)
  (JR/fdefault this :newActionJButton nil)
  (JR/fdefault this :newProfileActionJDialog nil)
  (JR/fdefault this :newProfileActionJLabel nil)
  (JR/fdefault this :newProfileActionJTextField nil)
  (JR/fdefault this :okNewProfileActionJButton nil)
  (JR/fdefault this :saveJButton nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GenericProfileActionsJPanel)] (jinit_0 o) o))

    
(defn jm_initComponents_0 [this]
  (let [ l_newProfileActionJDialogLayout (volatile! nil) l_blankGenericProfileActionJPanelLayout (volatile! nil) l_genericProfileActionsJPanelLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :newProfileActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :newProfileActionJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :okNewProfileActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :newProfileActionJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :genericProfileActionsJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :genericProfileActionsJScrollPane (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :genericProfileActionsJList (JR/jvm-new javax.swing.JList))
        (JR/fset this :newActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :deleteActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :saveJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :blankGenericProfileActionJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/invoke (JR/fget this :newProfileActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 250 150))
        (JR/invoke (JR/fget this :newProfileActionJDialog) :jm_setResizable_1 false)
        (JR/invoke (JR/fget this :newProfileActionJLabel) :jm_setText_1 "New Action Name")
        (JR/invoke (JR/fget this :okNewProfileActionJButton) :jm_setText_1 "Ok")
        (JR/invoke (JR/fget this :okNewProfileActionJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_okNewProfileActionJButtonActionPerformed_1 @l_evt)))} [])))
        (vreset! l_newProfileActionJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :newProfileActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :newProfileActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_newProfileActionJDialogLayout)
        (JR/invoke @l_newProfileActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 93 93 93) :jm_addComponent_1 (JR/fget this :okNewProfileActionJButton))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 75 75 75) :jm_addComponent_1 (JR/fget this :newProfileActionJLabel))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 29 29 29) :jm_addComponent_4 (JR/fget this :newProfileActionJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 178 javax.swing.GroupLayout/PREFERRED_SIZE))) :jm_addContainerGap_2 34 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_newProfileActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_newProfileActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :newProfileActionJLabel)) :jm_addGap_3 21 21 21) :jm_addComponent_4 (JR/fget this :newProfileActionJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 20 java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :okNewProfileActionJButton)) :jm_addContainerGap_0)))
        (JR/invoke (JR/fget this :genericProfileActionsJPanel) :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 10000 10000))
        (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_addListSelectionListener_1 (let [] (JR/anon javax.swing.event.ListSelectionListener this {
            :jm_valueChanged_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_genericProfileActionsJListValueChanged_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :genericProfileActionsJScrollPane) :jm_setViewportView_1 (JR/fget this :genericProfileActionsJList))
        (JR/invoke (JR/fget this :newActionJButton) :jm_setText_1 "New")
        (JR/invoke (JR/fget this :newActionJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_newActionJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :deleteActionJButton) :jm_setText_1 "Delete")
        (JR/invoke (JR/fget this :deleteActionJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_deleteActionJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :saveJButton) :jm_setText_1 "Save")
        (JR/invoke (JR/fget this :saveJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_saveJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :blankGenericProfileActionJPanel) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 500 300))
        (vreset! l_blankGenericProfileActionJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :blankGenericProfileActionJPanel)))
        (JR/invoke (JR/fget this :blankGenericProfileActionJPanel) :jm_setLayout_1 @l_blankGenericProfileActionJPanelLayout)
        (JR/invoke @l_blankGenericProfileActionJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_blankGenericProfileActionJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 500 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_blankGenericProfileActionJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_blankGenericProfileActionJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 296 java.lang.Short/MAX_VALUE))
        (vreset! l_genericProfileActionsJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :genericProfileActionsJPanel)))
        (JR/invoke (JR/fget this :genericProfileActionsJPanel) :jm_setLayout_1 @l_genericProfileActionsJPanelLayout)
        (JR/invoke @l_genericProfileActionsJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_genericProfileActionsJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_genericProfileActionsJPanelLayout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :genericProfileActionsJScrollPane) javax.swing.GroupLayout/PREFERRED_SIZE 95 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :blankGenericProfileActionJPanel) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_genericProfileActionsJPanelLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :newActionJButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :deleteActionJButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :saveJButton)) :jm_addContainerGap_0)))
        (JR/invoke @l_genericProfileActionsJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_genericProfileActionsJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_genericProfileActionsJPanelLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_genericProfileActionsJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :newActionJButton)) :jm_addComponent_1 (JR/fget this :deleteActionJButton)) :jm_addComponent_1 (JR/fget this :saveJButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_genericProfileActionsJPanelLayout :jm_createParallelGroup_2 javax.swing.GroupLayout$Alignment/LEADING false) :jm_addComponent_4 (JR/fget this :blankGenericProfileActionJPanel) 0 296 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :genericProfileActionsJScrollPane) javax.swing.GroupLayout/DEFAULT_SIZE 296 java.lang.Short/MAX_VALUE)) :jm_addContainerGap_2 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :genericProfileActionsJPanel) javax.swing.GroupLayout/PREFERRED_SIZE 596 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addContainerGap_2 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :genericProfileActionsJPanel) javax.swing.GroupLayout/PREFERRED_SIZE 336 javax.swing.GroupLayout/PREFERRED_SIZE))))

    
(defn jm_setModel_0 [this]
  (let [ l_defaultListModelHelper (volatile! nil)]
        (vreset! l_defaultListModelHelper (JR/invoke (JR/invoke this :jm_getGenericProfileActions_0) :jm_getDefaultListModelHelper_0))
        (if (> (JR/invoke (JR/invoke @l_defaultListModelHelper :jm_getListModel_0) :jm_getSize_0) 0)
            (do
            (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_setModel_1 (JR/invoke @l_defaultListModelHelper :jm_getListModel_0))))))

    
(defn jm_saveJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/invoke this :jm_getGenericProfileActions_0) :jm_save_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "saveJButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericProfileActionsJPanel :jm_saveJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_saveJButtonActionPerformed_1)

    
(defn jm_updateProfileActionUI_1 [this p_profileActionNameString]
  (let [ l_profileActionNameString (volatile! p_profileActionNameString) l_genericProfileAction (volatile! nil) l_layout (volatile! nil)]
        (JR/invoke (JR/fget this :blankGenericProfileActionJPanel) :jm_removeAll_0)
        (if (some? @l_profileActionNameString)
            (do
            (vreset! l_genericProfileAction (JR/invoke (JR/invoke this :jm_getGenericProfileActions_0) :jm_getAction_1 @l_profileActionNameString))
            (JR/invoke this :jm_setGenericProfileActionJPanel_1 (GenericProfileActionJPanel/jnew_0))
            (JR/invoke (JR/invoke this :jm_getGenericProfileActionJPanel_0) :jm_setGenericProfileAction_1 @l_genericProfileAction)
            (JR/invoke (JR/invoke this :jm_getGenericProfileActionJPanel_0) :jm_updateProfileActionUI_0)
            (vreset! l_layout (JR/invoke (JR/fget this :blankGenericProfileActionJPanel) :jm_getLayout_0))
            (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 395 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/invoke this :jm_getGenericProfileActionJPanel_0) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
            (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 256 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/invoke this :jm_getGenericProfileActionJPanel_0) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Setting Configuration Profile Actions JPanel" this "genericProfileActionsJListValueChanged")))))
(JR/signature 'GenericProfileActionsJPanel :jm_updateProfileActionUI_1 "Ljava/lang/String;" 'jm_updateProfileActionUI_1)

    
(defn jm_genericProfileActionsJListValueChanged_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_profileActionNameString (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_profileActionNameString (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_getSelectedValue_0))
            (JR/invoke this :jm_updateProfileActionUI_1 @l_profileActionNameString))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "genericProfileActionsJListValueChanged" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericProfileActionsJPanel :jm_genericProfileActionsJListValueChanged_1 "Ljavax/swing/event/ListSelectionEvent;" 'jm_genericProfileActionsJListValueChanged_1)

    
(defn jm_okNewProfileActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_newActionName (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_newActionName (JR/invoke (JR/fget this :newProfileActionJTextField) :jm_getText_0))
            (JR/invoke (JR/invoke this :jm_getGenericProfileActions_0) :jm_add_1 @l_newActionName)
            (JR/invoke this :jm_setModel_0)
            (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_setSelectedValue_2 @l_newActionName true)
            (JR/invoke (JR/fget this :newProfileActionJDialog) :jm_setVisible_1 false)
            (JR/invoke this :jm_updateProfileActionUI_1 @l_newActionName))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "okNewProfileActionJButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericProfileActionsJPanel :jm_okNewProfileActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okNewProfileActionJButtonActionPerformed_1)

    
(defn jm_deleteActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_anyType (volatile! nil) l_nextSelectedValueString (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_anyType (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_getSelectedValues_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_anyType)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextSelectedValueString (JR/aget* @l_anyType @l_index))
                (JR/invoke (JR/invoke this :jm_getGenericProfileActions_0) :jm_remove_1 @l_nextSelectedValueString)))
            (JR/invoke this :jm_selectFirstElement_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "deleteActionJButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'GenericProfileActionsJPanel :jm_deleteActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_deleteActionJButtonActionPerformed_1)

    
(defn jm_selectFirstElement_0 [this]
  (let []
        (JR/invoke this :jm_setModel_0)
        (if (> (JR/invoke (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_getModel_0) :jm_getSize_0) 0)
            (do
            (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_setSelectedValue_2 (JR/invoke (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_getModel_0) :jm_getElementAt_1 0) true)
            (JR/invoke this :jm_updateProfileActionUI_1 (JR/invoke (JR/invoke (JR/fget this :genericProfileActionsJList) :jm_getModel_0) :jm_getElementAt_1 0)))
            (do
            (JR/invoke (JR/fget this :blankGenericProfileActionJPanel) :jm_removeAll_0)
            (JR/invoke (JR/fget this :blankGenericProfileActionJPanel) :jm_repaint_0)))))

    
(defn jm_getGenericProfileActionJPanel_0 [this]
  (let []
        (JR/fget this :genericProfileActionJPanel)))

    
(defn jm_setGenericProfileActionJPanel_1 [this p_genericProfileActionJPanel]
  (let [ l_genericProfileActionJPanel (volatile! p_genericProfileActionJPanel)]
        (JR/fset this :genericProfileActionJPanel @l_genericProfileActionJPanel)))
(JR/signature 'GenericProfileActionsJPanel :jm_setGenericProfileActionJPanel_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActionJPanel;" 'jm_setGenericProfileActionJPanel_1)

    
(defn jm_getGenericProfileActions_0 [this]
  (let []
        (JR/fget this :genericProfileActions)))

    
(defn jm_setGenericProfileActions_1 [this p_genericProfileActions]
  (let [ l_genericProfileActions (volatile! p_genericProfileActions)]
        (JR/fset this :genericProfileActions @l_genericProfileActions)))
(JR/signature 'GenericProfileActionsJPanel :jm_setGenericProfileActions_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActions;" 'jm_setGenericProfileActions_1)

    
(defn jm_newActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/fget this :newProfileActionJDialog) :jm_setVisible_1 true)))
(JR/signature 'GenericProfileActionsJPanel :jm_newActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_newActionJButtonActionPerformed_1)



