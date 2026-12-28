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

(ns TimeIntervalActionScriptConditionJPanel (:require-macros [JR]))

(JR/register 'TimeIntervalActionScriptConditionJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :timeIntervalActionScriptConditionInterface nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :okJButton nil)
  (JR/fdefault this :timeIntervalActionJButton nil)
  (JR/fdefault this :timeIntervalActionJDialog nil)
  (JR/fdefault this :timeIntervalJTextField nil)
  (JR/fdefault this :titleJLabel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_timeIntervalActionScriptConditionInterface]
  (let [ l_timeIntervalActionScriptConditionInterface p_timeIntervalActionScriptConditionInterface]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (TimeIntervalActionScriptConditionJPanel/jm_initComponents_0 this)
        (JR/fset this :timeIntervalActionScriptConditionInterface l_timeIntervalActionScriptConditionInterface)
        (TimeIntervalActionScriptConditionJPanel/jm_set_0 this))
  this)

(defn jnew_1 [p_timeIntervalActionScriptConditionInterface ]
  (let [o (JR/alloc 'TimeIntervalActionScriptConditionJPanel)] (jinit_1 o p_timeIntervalActionScriptConditionInterface) o))

    
(defn jm_set_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getTimeIntervalJTextField_0) :jm_setText_1 (JR/s (JR/fget (JR/invoke (JR/fget this :timeIntervalActionScriptConditionInterface) :jm_getTimeDelayHelper_0) :delay)))
        (JR/invoke (JR/fget this :timeIntervalActionScriptConditionInterface) :jm_log_0)))

    
(defn jm_update_0 [this]
  (let []
        (JR/fset (JR/invoke (JR/fget this :timeIntervalActionScriptConditionInterface) :jm_getTimeDelayHelper_0) :delay (JR/s (JR/invoke (JR/invoke this :jm_getTimeIntervalJTextField_0) :jm_getText_0)))
        (JR/invoke (JR/fget this :timeIntervalActionScriptConditionInterface) :jm_log_0)))

    
(defn jm_getTimeIntervalJTextField_0 [this]
  (let []
        (JR/fget this :timeIntervalJTextField)))

    
(defn jm_setTimeIntervalJTextField_1 [this p_timeIntervalJTextField]
  (let [ l_timeIntervalJTextField p_timeIntervalJTextField]
        (JR/fset this :timeIntervalJTextField l_timeIntervalJTextField)))
(JR/signature 'TimeIntervalActionScriptConditionJPanel :jm_setTimeIntervalJTextField_1 "Ljavax/swing/JTextField;" 'jm_setTimeIntervalJTextField_1)

    
(defn jm_getTimeIntervalActionJDialog_0 [this]
  (let []
        (JR/fget this :timeIntervalActionJDialog)))

    
(defn jm_setTimeIntervalActionJDialog_1 [this p_timeIntervalActionJDialog]
  (let [ l_timeIntervalActionJDialog p_timeIntervalActionJDialog]
        (JR/fset this :timeIntervalActionJDialog l_timeIntervalActionJDialog)))
(JR/signature 'TimeIntervalActionScriptConditionJPanel :jm_setTimeIntervalActionJDialog_1 "Ljavax/swing/JDialog;" 'jm_setTimeIntervalActionJDialog_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_timeIntervalActionJDialogLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :timeIntervalActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :titleJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :okJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :timeIntervalJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :timeIntervalActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :timeIntervalActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 250 150))
        (JR/invoke (JR/fget this :titleJLabel) :jm_setText_1 "Time Interval Condition Options")
        (JR/invoke (JR/fget this :okJButton) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :okJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_okJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Time (ms):")
        (vreset! l_timeIntervalActionJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :timeIntervalActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :timeIntervalActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_timeIntervalActionJDialogLayout)
        (JR/invoke @l_timeIntervalActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/LEADING (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 82 82 82) :jm_addComponent_1 (JR/fget this :okJButton))) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/LEADING (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 32 32 32) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addGap_3 16 16 16) :jm_addComponent_4 (JR/fget this :timeIntervalJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 85 java.lang.Short/MAX_VALUE)) :jm_addComponent_1 (JR/fget this :titleJLabel))))) :jm_addContainerGap_2 36 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_timeIntervalActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addGap_3 20 20 20) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_timeIntervalActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_4 (JR/fget this :timeIntervalJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGap_3 15 15 15) :jm_addComponent_1 (JR/fget this :okJButton)) :jm_addContainerGap_0)))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 100 0))
        (JR/invoke (JR/fget this :timeIntervalActionJButton) :jm_setText_1 "Edit")
        (JR/invoke (JR/fget this :timeIntervalActionJButton) :jm_addActionListener_1 (let [ jthis (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt p_evt]
                (JR/invoke jthis :jm_timeIntervalActionJButtonActionPerformed_1 l_evt)))} [])] jthis))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Time Interval:")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :timeIntervalActionJButton))))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :timeIntervalActionJButton))))))

    
(defn jm_okJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (TimeIntervalActionScriptConditionJPanel/jm_update_0 this)
        (JR/invoke (JR/invoke this :jm_getTimeIntervalActionJDialog_0) :jm_setVisible_1 false)))
(JR/signature 'TimeIntervalActionScriptConditionJPanel :jm_okJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okJButtonActionPerformed_1)

    
(defn jm_timeIntervalActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt p_evt]
        (JR/invoke (JR/invoke this :jm_getTimeIntervalActionJDialog_0) :jm_setVisible_1 true)))
(JR/signature 'TimeIntervalActionScriptConditionJPanel :jm_timeIntervalActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_timeIntervalActionJButtonActionPerformed_1)



