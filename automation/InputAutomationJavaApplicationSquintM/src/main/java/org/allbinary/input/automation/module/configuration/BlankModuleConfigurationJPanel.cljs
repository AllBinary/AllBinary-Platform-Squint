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
;; package org.allbinary.input.automation.module.configuration

(ns BlankModuleConfigurationJPanel (:require-macros [JR]))

(JR/register 'BlankModuleConfigurationJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :jLabel1 nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (BlankModuleConfigurationJPanel/jm_initComponents_0 this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BlankModuleConfigurationJPanel)] (jinit_0 o) o))

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "No Configuration Available")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_2 231 java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addGap_3 225 225 225)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addContainerGap_2 362 java.lang.Short/MAX_VALUE)))))



