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
;; package org.allbinary.input.automation.module.actions.script.condition.processors.output

(ns ImageActionScriptOutputJPanel (:require-macros [JR]))

(JR/register 'ImageActionScriptOutputJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :capturedImageActionScriptOutputInterface nil)
  (JR/fdefault this :capturedImageActionJButton nil)
  (JR/fdefault this :capturedImageActionJDialog nil)
  (JR/fdefault this :displayJCheckBox nil)
  (JR/fdefault this :itemTypesJList nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jScrollPane1 nil)
  (JR/fdefault this :okJButton nil)
  (JR/fdefault this :saveJCheckBox nil)
  (JR/fdefault this :titleJLabel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_capturedImageActionScriptOutputInterface]
  (let [ l_capturedImageActionScriptOutputInterface p_capturedImageActionScriptOutputInterface]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (ImageActionScriptOutputJPanel/jm_initComponents_0 this)
        (JR/fset this :capturedImageActionScriptOutputInterface l_capturedImageActionScriptOutputInterface)
        (ImageActionScriptOutputJPanel/jm_set_0 this))
  this)

(defn jnew_1 [p_capturedImageActionScriptOutputInterface ]
  (let [o (JR/alloc 'ImageActionScriptOutputJPanel)] (jinit_1 o p_capturedImageActionScriptOutputInterface) o))

    
(defn jm_set_0 [this]
  (let [ l_imageTypes (volatile! nil) l_vector (volatile! nil) l_selectedArray (volatile! nil) l_size (volatile! nil) l_imageType (volatile! nil) l_index (volatile! nil)]
        (ImageActionScriptOutputJPanel/jm_setImageTypeJlistModel_0 this)
        (vreset! l_imageTypes (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_getImageTypes_0))
        (vreset! l_vector (JR/invoke @l_imageTypes :jm_getVector_0))
        (vreset! l_selectedArray (JR/anew "INT" 1 (JR/invoke @l_vector :jm_size_0)))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_imageType (JR/invoke @l_vector :jm_get_1 @l_index))
            (JR/aset* @l_selectedArray (JR/vinc l_index 1 :int true) (JR/invoke @l_imageType :jm_getIndex_0))))
        (JR/invoke (JR/fget this :itemTypesJList) :jm_setSelectedIndices_1 @l_selectedArray)
        (if (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_isSaved_0)
            (do
            (JR/invoke (JR/fget this :saveJCheckBox) :jm_setSelected_1 true)))
        (if (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_isSaved_0)
            (do
            (JR/invoke (JR/fget this :displayJCheckBox) :jm_setSelected_1 true)))
        (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_log_0)))

    
(defn jm_update_0 [this]
  (let [ l_anyType (volatile! nil) l_imageTypes (volatile! nil)]
        (vreset! l_anyType (JR/invoke (JR/fget this :itemTypesJList) :jm_getSelectedValues_0))
        (vreset! l_imageTypes (JR/scall 'ImageTypes :jm_valueOf_1 @l_anyType))
        (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_setImageTypes_1 @l_imageTypes)
        (if (JR/invoke (JR/fget this :saveJCheckBox) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_setSaved_1 true))
            (do
            (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_setSaved_1 false)))
        (if (JR/invoke (JR/fget this :displayJCheckBox) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_setDisplay_1 true))
            (do
            (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_setDisplay_1 false)))
        (JR/invoke (JR/fget this :capturedImageActionScriptOutputInterface) :jm_log_0)))

    
(defn jm_setImageTypeJlistModel_0 [this]
  (let [ l_defaultListModel (volatile! nil) l_vector (volatile! nil) l_size (volatile! nil) l_imageType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_defaultListModel (JR/jvm-new javax.swing.DefaultListModel))
        (vreset! l_vector (JR/scall 'InputImageType :jm_getAllAsVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_imageType (JR/invoke @l_vector :jm_get_1 @l_index))
            (JR/invoke @l_defaultListModel :jm_addElement_1 (JR/invoke @l_imageType :jm_getName_0))))
        (JR/invoke (JR/fget this :itemTypesJList) :jm_setModel_1 @l_defaultListModel)))

    
(defn jm_getCapturedImageActionJDialog_0 [this]
  (let []
        (JR/fget this :capturedImageActionJDialog)))

    
(defn jm_setCapturedImageActionJDialog_1 [this p_capturedImageActionJDialog]
  (let [ l_capturedImageActionJDialog p_capturedImageActionJDialog]
        (JR/fset this :capturedImageActionJDialog l_capturedImageActionJDialog)))
(JR/signature 'ImageActionScriptOutputJPanel :jm_setCapturedImageActionJDialog_1 "Ljavax/swing/JDialog;" 'jm_setCapturedImageActionJDialog_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_capturedImageActionJDialogLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :capturedImageActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :titleJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :okJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :saveJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :displayJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :jScrollPane1 (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :itemTypesJList (JR/jvm-new javax.swing.JList))
        (JR/fset this :capturedImageActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :capturedImageActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 250 250))
        (JR/invoke (JR/fget this :titleJLabel) :jm_setText_1 "Image Output Options")
        (JR/invoke (JR/fget this :okJButton) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :okJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_okJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :saveJCheckBox) :jm_setText_1 "Save To File")
        (JR/invoke (JR/fget this :saveJCheckBox) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :saveJCheckBox) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :displayJCheckBox) :jm_setText_1 "Display")
        (JR/invoke (JR/fget this :displayJCheckBox) :jm_setBorder_1 (javax.swing.BorderFactory/createEmptyBorder 0 0 0 0))
        (JR/invoke (JR/fget this :displayJCheckBox) :jm_setMargin_1 (JR/jvm-new java.awt.Insets 0 0 0 0))
        (JR/invoke (JR/fget this :displayJCheckBox) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_displayJCheckBoxActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :itemTypesJList) :jm_setModel_1 (let [ l_strings (volatile! nil) jthis (JR/anon javax.swing.AbstractListModel this {
            :jm_getSize_0 (fn [jthis] (let []
                (JR/alen @l_strings)))
            :jm_getElementAt_1 (fn [jthis p_i] (let [ l_i p_i]
                (JR/aget* @l_strings l_i)))} [])] (vreset! l_strings (JR/afrom "String" 1 ["Item 1" "Item 2" "Item 3" "Item 4" "Item 5"])) jthis))
        (JR/invoke (JR/fget this :jScrollPane1) :jm_setViewportView_1 (JR/fget this :itemTypesJList))
        (vreset! l_capturedImageActionJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :capturedImageActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :capturedImageActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_capturedImageActionJDialogLayout)
        (JR/invoke @l_capturedImageActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 61 61 61) :jm_addComponent_1 (JR/fget this :titleJLabel))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :displayJCheckBox)) :jm_addComponent_2 (JR/fget this :saveJCheckBox) javax.swing.GroupLayout$Alignment/TRAILING)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 84 84 84) :jm_addComponent_1 (JR/fget this :okJButton))))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_4 (JR/fget this :jScrollPane1) javax.swing.GroupLayout/DEFAULT_SIZE 216 java.lang.Short/MAX_VALUE))) :jm_addContainerGap_0)))
        (JR/invoke @l_capturedImageActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_capturedImageActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addGap_3 5 5 5) :jm_addComponent_4 (JR/fget this :jScrollPane1) javax.swing.GroupLayout/DEFAULT_SIZE 105 java.lang.Short/MAX_VALUE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :saveJCheckBox)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :displayJCheckBox)) :jm_addGap_3 9 9 9) :jm_addComponent_1 (JR/fget this :okJButton)) :jm_addContainerGap_0)))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 100 0))
        (JR/invoke (JR/fget this :capturedImageActionJButton) :jm_setText_1 "Edit")
        (JR/invoke (JR/fget this :capturedImageActionJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_capturedImageActionJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Capture Image:")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :capturedImageActionJButton))))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :capturedImageActionJButton))))))

    
(defn jm_displayJCheckBoxActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        nil))
(JR/signature 'ImageActionScriptOutputJPanel :jm_displayJCheckBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_displayJCheckBoxActionPerformed_1)

    
(defn jm_okJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (ImageActionScriptOutputJPanel/jm_update_0 this)
        (JR/invoke (JR/invoke this :jm_getCapturedImageActionJDialog_0) :jm_setVisible_1 false)))
(JR/signature 'ImageActionScriptOutputJPanel :jm_okJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okJButtonActionPerformed_1)

    
(defn jm_capturedImageActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (JR/invoke (JR/invoke this :jm_getCapturedImageActionJDialog_0) :jm_setVisible_1 true)))
(JR/signature 'ImageActionScriptOutputJPanel :jm_capturedImageActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_capturedImageActionJButtonActionPerformed_1)



