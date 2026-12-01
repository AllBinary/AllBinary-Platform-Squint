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
;; package org.allbinary.input.automation.module.generic.configuration.profile.actions.script

(ns ActionScriptItemJPanel (:require-macros [JR]))

(JR/register 'ActionScriptItemJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :childActionScriptConditionJPanel nil)
  (JR/fdefault this :newActionScriptConditionJPanel nil)
  (JR/fdefault this :newActionScriptInputJPanel nil)
  (JR/fdefault this :removeJPanel nil)
  (JR/fdefault this :scriptItemJPanel nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ActionScriptItemJPanel)] (jinit_0 o) o))

    
(defn jm_getNewActionScriptInputJPanel_0 [this]
  (let []
        (JR/fget this :newActionScriptInputJPanel)))

    
(defn jm_setNewActionScriptInputJPanel_1 [this p_newActionScriptInputJPanel]
  (let [ l_newActionScriptInputJPanel (volatile! p_newActionScriptInputJPanel)]
        (JR/fset this :newActionScriptInputJPanel @l_newActionScriptInputJPanel)))
(JR/signature 'ActionScriptItemJPanel :jm_setNewActionScriptInputJPanel_1 "Ljavax/swing/JPanel;" 'jm_setNewActionScriptInputJPanel_1)

    
(defn jm_getRemoveJPanel_0 [this]
  (let []
        (JR/fget this :removeJPanel)))

    
(defn jm_setRemoveJPanel_1 [this p_removeJPanel]
  (let [ l_removeJPanel (volatile! p_removeJPanel)]
        (JR/fset this :removeJPanel @l_removeJPanel)))
(JR/signature 'ActionScriptItemJPanel :jm_setRemoveJPanel_1 "Ljavax/swing/JPanel;" 'jm_setRemoveJPanel_1)

    
(defn jm_getScriptItemJPanel_0 [this]
  (let []
        (JR/fget this :scriptItemJPanel)))

    
(defn jm_setScriptItemJPanel_1 [this p_scriptItemJPanel]
  (let [ l_scriptItemJPanel (volatile! p_scriptItemJPanel)]
        (JR/fset this :scriptItemJPanel @l_scriptItemJPanel)))
(JR/signature 'ActionScriptItemJPanel :jm_setScriptItemJPanel_1 "Ljavax/swing/JPanel;" 'jm_setScriptItemJPanel_1)

    
(defn jm_getNewActionScriptConditionJPanel_0 [this]
  (let []
        (JR/fget this :newActionScriptConditionJPanel)))

    
(defn jm_setNewActionScriptConditionJPanel_1 [this p_newActionScriptConditionJPanel]
  (let [ l_newActionScriptConditionJPanel (volatile! p_newActionScriptConditionJPanel)]
        (JR/fset this :newActionScriptConditionJPanel @l_newActionScriptConditionJPanel)))
(JR/signature 'ActionScriptItemJPanel :jm_setNewActionScriptConditionJPanel_1 "Ljavax/swing/JPanel;" 'jm_setNewActionScriptConditionJPanel_1)

    
(defn jm_getChildActionScriptConditionJPanel_0 [this]
  (let []
        (JR/fget this :childActionScriptConditionJPanel)))

    
(defn jm_setChildActionScriptConditionJPanel_1 [this p_childActionScriptConditionJPanel]
  (let [ l_childActionScriptConditionJPanel (volatile! p_childActionScriptConditionJPanel)]
        (JR/fset this :childActionScriptConditionJPanel @l_childActionScriptConditionJPanel)))
(JR/signature 'ActionScriptItemJPanel :jm_setChildActionScriptConditionJPanel_1 "Ljavax/swing/JPanel;" 'jm_setChildActionScriptConditionJPanel_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_childActionScriptConditionJPanelLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :newActionScriptInputJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :childActionScriptConditionJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :newActionScriptConditionJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :scriptItemJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :removeJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/invoke (JR/fget this :newActionScriptInputJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (vreset! l_childActionScriptConditionJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :childActionScriptConditionJPanel)))
        (JR/invoke (JR/fget this :childActionScriptConditionJPanel) :jm_setLayout_1 @l_childActionScriptConditionJPanelLayout)
        (JR/invoke @l_childActionScriptConditionJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_childActionScriptConditionJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 229 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_childActionScriptConditionJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_childActionScriptConditionJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 8 java.lang.Short/MAX_VALUE))
        (JR/invoke (JR/fget this :newActionScriptConditionJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (JR/fget this :scriptItemJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
        (JR/invoke (JR/fget this :removeJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
        (JR/invoke (JR/fget this :removeJPanel) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 30 20))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :scriptItemJPanel) javax.swing.GroupLayout/PREFERRED_SIZE 167 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :removeJPanel) javax.swing.GroupLayout/DEFAULT_SIZE 56 java.lang.Short/MAX_VALUE)) :jm_addComponent_4 (JR/fget this :newActionScriptInputJPanel) javax.swing.GroupLayout/DEFAULT_SIZE 229 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :newActionScriptConditionJPanel) javax.swing.GroupLayout/DEFAULT_SIZE 229 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :childActionScriptConditionJPanel) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :scriptItemJPanel) javax.swing.GroupLayout/DEFAULT_SIZE 31 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :removeJPanel) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 31 java.lang.Short/MAX_VALUE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :childActionScriptConditionJPanel) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :newActionScriptConditionJPanel) javax.swing.GroupLayout/PREFERRED_SIZE 28 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :newActionScriptInputJPanel) javax.swing.GroupLayout/PREFERRED_SIZE 30 javax.swing.GroupLayout/PREFERRED_SIZE)))))



