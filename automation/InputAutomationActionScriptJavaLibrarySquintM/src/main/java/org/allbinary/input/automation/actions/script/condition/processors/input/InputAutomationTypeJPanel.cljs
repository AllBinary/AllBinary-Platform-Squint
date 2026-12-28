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

(ns InputAutomationTypeJPanel (:require-macros [JR]))

(JR/register 'InputAutomationTypeJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputAutomationTypeJComboBox nil)
  (JR/fdefault this :jLabel1 nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (InputAutomationTypeJPanel/jm_initComponents_0 this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationTypeJPanel)] (jinit_0 o) o))

    
(defn jm_getInputAutomationTypeJComboBox_0 [this]
  (let []
        (JR/fget this :inputAutomationTypeJComboBox)))

    
(defn jm_setInputAutomationTypeJComboBox_1 [this p_inputAutomationTypeJComboBox]
  (let [ l_inputAutomationTypeJComboBox p_inputAutomationTypeJComboBox]
        (JR/fset this :inputAutomationTypeJComboBox l_inputAutomationTypeJComboBox)))
(JR/signature 'InputAutomationTypeJPanel :jm_setInputAutomationTypeJComboBox_1 "Ljavax/swing/JComboBox;" 'jm_setInputAutomationTypeJComboBox_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (JR/fset this :inputAutomationTypeJComboBox (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :inputAutomationTypeJComboBox) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel (JR/afrom "String" 1 ["DirectX" "DirectX 8" "Low Level" "Java Robot"])))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Input Type:")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :inputAutomationTypeJComboBox) 0 98 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_4 (JR/fget this :inputAutomationTypeJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)))))



