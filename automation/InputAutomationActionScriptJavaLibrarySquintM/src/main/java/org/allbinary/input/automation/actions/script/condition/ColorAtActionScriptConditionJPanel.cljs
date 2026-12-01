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

(ns ColorAtActionScriptConditionJPanel (:require-macros [JR]))

(JR/register 'ColorAtActionScriptConditionJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :colorAtActionScriptConditionInterface nil)
  (JR/fdefault this :blueJLabel nil)
  (JR/fdefault this :colorAtActionJButton nil)
  (JR/fdefault this :colorAtActionJDialog nil)
  (JR/fdefault this :colorAtXJTextField nil)
  (JR/fdefault this :colorAtYJTextField nil)
  (JR/fdefault this :colorRangeJLabel nil)
  (JR/fdefault this :greenJLabel nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :locationJLabel nil)
  (JR/fdefault this :maxBlueJTextField nil)
  (JR/fdefault this :maxGreenJTextField nil)
  (JR/fdefault this :maxJLabel nil)
  (JR/fdefault this :maxRedJTextField nil)
  (JR/fdefault this :minBlueJTextField nil)
  (JR/fdefault this :minGreenJTextField nil)
  (JR/fdefault this :minJLabel nil)
  (JR/fdefault this :minRedJTextField nil)
  (JR/fdefault this :okJButton nil)
  (JR/fdefault this :redJLabel nil)
  (JR/fdefault this :titleJLabel nil)
  (JR/fdefault this :xJLabel nil)
  (JR/fdefault this :yJLabel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_colorAtActionScriptConditionInterface]
  (let [ l_colorAtActionScriptConditionInterface (volatile! p_colorAtActionScriptConditionInterface)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :colorAtActionScriptConditionInterface @l_colorAtActionScriptConditionInterface)
        (JR/invoke this :jm_set_0))
  this)

(defn jnew_1 [p_colorAtActionScriptConditionInterface ]
  (let [o (JR/alloc 'ColorAtActionScriptConditionJPanel)] (jinit_1 o p_colorAtActionScriptConditionInterface) o))

    
(defn jm_set_0 [this]
  (let [ l_colorRangeInterface (volatile! nil)]
        (vreset! l_colorRangeInterface (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_getColorRangeInterface_0))
        (JR/invoke (JR/invoke this :jm_getMinRedJTextField_0) :jm_setText_1 (JR/s (JR/invoke @l_colorRangeInterface :jm_getMinRed_0)))
        (JR/invoke (JR/invoke this :jm_getMaxRedJTextField_0) :jm_setText_1 (JR/s (JR/invoke @l_colorRangeInterface :jm_getMaxRed_0)))
        (JR/invoke (JR/invoke this :jm_getMinGreenJTextField_0) :jm_setText_1 (JR/s (JR/invoke @l_colorRangeInterface :jm_getMinGreen_0)))
        (JR/invoke (JR/invoke this :jm_getMaxGreenJTextField_0) :jm_setText_1 (JR/s (JR/invoke @l_colorRangeInterface :jm_getMaxGreen_0)))
        (JR/invoke (JR/invoke this :jm_getMinBlueJTextField_0) :jm_setText_1 (JR/s (JR/invoke @l_colorRangeInterface :jm_getMinBlue_0)))
        (JR/invoke (JR/invoke this :jm_getMaxBlueJTextField_0) :jm_setText_1 (JR/s (JR/invoke @l_colorRangeInterface :jm_getMaxBlue_0)))
        (JR/invoke (JR/invoke this :jm_getColorAtXJTextField_0) :jm_setText_1 (JR/s (JR/fget (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_getPoint_0) :x)))
        (JR/invoke (JR/invoke this :jm_getColorAtYJTextField_0) :jm_setText_1 (JR/s (JR/fget (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_getPoint_0) :y)))
        (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_log_0)))

    
(defn jm_update_0 [this]
  (let [ l_colorRangeInterface (volatile! nil) l_xString (volatile! nil) l_yString (volatile! nil)]
        (vreset! l_colorRangeInterface (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_getColorRangeInterface_0))
        (JR/invoke @l_colorRangeInterface :jm_setMinRed_1 (JR/invoke (JR/s (JR/invoke (JR/invoke this :jm_getMinRedJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMaxRed_1 (JR/invoke (JR/s (JR/invoke (JR/invoke this :jm_getMaxRedJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMinGreen_1 (JR/invoke (JR/s (JR/invoke (JR/invoke this :jm_getMinGreenJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMaxGreen_1 (JR/invoke (JR/s (JR/invoke (JR/invoke this :jm_getMaxGreenJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMinBlue_1 (JR/invoke (JR/s (JR/invoke (JR/invoke this :jm_getMinBlueJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMaxBlue_1 (JR/invoke (JR/s (JR/invoke (JR/invoke this :jm_getMaxBlueJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (vreset! l_xString (JR/invoke (JR/invoke this :jm_getColorAtXJTextField_0) :jm_getText_0))
        (if (and (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_xString)) (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 @l_xString))
            (do
            (JR/fset (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_getPoint_0) :x (java.lang.Integer/parseInt @l_xString))))
        (vreset! l_yString (JR/invoke (JR/invoke this :jm_getColorAtYJTextField_0) :jm_getText_0))
        (if (and (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_yString)) (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 @l_yString))
            (do
            (JR/fset (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_getPoint_0) :y (java.lang.Integer/parseInt @l_xString))))
        (JR/invoke (JR/fget this :colorAtActionScriptConditionInterface) :jm_log_0)))

    
(defn jm_getColorAtXJTextField_0 [this]
  (let []
        (JR/fget this :colorAtXJTextField)))

    
(defn jm_setColorAtXJTextField_1 [this p_colorAtXJTextField]
  (let [ l_colorAtXJTextField (volatile! p_colorAtXJTextField)]
        (JR/fset this :colorAtXJTextField @l_colorAtXJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setColorAtXJTextField_1 "Ljavax/swing/JTextField;" 'jm_setColorAtXJTextField_1)

    
(defn jm_getColorAtYJTextField_0 [this]
  (let []
        (JR/fget this :colorAtYJTextField)))

    
(defn jm_setColorAtYJTextField_1 [this p_colorAtYJTextField]
  (let [ l_colorAtYJTextField (volatile! p_colorAtYJTextField)]
        (JR/fset this :colorAtYJTextField @l_colorAtYJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setColorAtYJTextField_1 "Ljavax/swing/JTextField;" 'jm_setColorAtYJTextField_1)

    
(defn jm_getMaxBlueJTextField_0 [this]
  (let []
        (JR/fget this :maxBlueJTextField)))

    
(defn jm_setMaxBlueJTextField_1 [this p_maxBlueJTextField]
  (let [ l_maxBlueJTextField (volatile! p_maxBlueJTextField)]
        (JR/fset this :maxBlueJTextField @l_maxBlueJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setMaxBlueJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMaxBlueJTextField_1)

    
(defn jm_getMaxGreenJTextField_0 [this]
  (let []
        (JR/fget this :maxGreenJTextField)))

    
(defn jm_setMaxGreenJTextField_1 [this p_maxGreenJTextField]
  (let [ l_maxGreenJTextField (volatile! p_maxGreenJTextField)]
        (JR/fset this :maxGreenJTextField @l_maxGreenJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setMaxGreenJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMaxGreenJTextField_1)

    
(defn jm_getMaxRedJTextField_0 [this]
  (let []
        (JR/fget this :maxRedJTextField)))

    
(defn jm_setMaxRedJTextField_1 [this p_maxRedJTextField]
  (let [ l_maxRedJTextField (volatile! p_maxRedJTextField)]
        (JR/fset this :maxRedJTextField @l_maxRedJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setMaxRedJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMaxRedJTextField_1)

    
(defn jm_getMinBlueJTextField_0 [this]
  (let []
        (JR/fget this :minBlueJTextField)))

    
(defn jm_setMinBlueJTextField_1 [this p_minBlueJTextField]
  (let [ l_minBlueJTextField (volatile! p_minBlueJTextField)]
        (JR/fset this :minBlueJTextField @l_minBlueJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setMinBlueJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMinBlueJTextField_1)

    
(defn jm_getMinGreenJTextField_0 [this]
  (let []
        (JR/fget this :minGreenJTextField)))

    
(defn jm_setMinGreenJTextField_1 [this p_minGreenJTextField]
  (let [ l_minGreenJTextField (volatile! p_minGreenJTextField)]
        (JR/fset this :minGreenJTextField @l_minGreenJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setMinGreenJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMinGreenJTextField_1)

    
(defn jm_getMinRedJTextField_0 [this]
  (let []
        (JR/fget this :minRedJTextField)))

    
(defn jm_setMinRedJTextField_1 [this p_minRedJTextField]
  (let [ l_minRedJTextField (volatile! p_minRedJTextField)]
        (JR/fset this :minRedJTextField @l_minRedJTextField)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setMinRedJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMinRedJTextField_1)

    
(defn jm_getYJLabel_0 [this]
  (let []
        (JR/fget this :yJLabel)))

    
(defn jm_setYJLabel_1 [this p_yJLabel]
  (let [ l_yJLabel (volatile! p_yJLabel)]
        (JR/fset this :yJLabel @l_yJLabel)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setYJLabel_1 "Ljavax/swing/JLabel;" 'jm_setYJLabel_1)

    
(defn jm_getColorAtActionJDialog_0 [this]
  (let []
        (JR/fget this :colorAtActionJDialog)))

    
(defn jm_setColorAtActionJDialog_1 [this p_colorAtActionJDialog]
  (let [ l_colorAtActionJDialog (volatile! p_colorAtActionJDialog)]
        (JR/fset this :colorAtActionJDialog @l_colorAtActionJDialog)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_setColorAtActionJDialog_1 "Ljavax/swing/JDialog;" 'jm_setColorAtActionJDialog_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_colorAtActionJDialogLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :colorAtActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :titleJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :locationJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :colorAtXJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :xJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :yJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :colorAtYJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :colorRangeJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :redJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :minJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :maxJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :greenJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :blueJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :minRedJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :maxRedJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :maxGreenJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :minBlueJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :maxBlueJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :okJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :minGreenJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :colorAtActionJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/invoke (JR/fget this :colorAtActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 350 250))
        (JR/invoke (JR/fget this :titleJLabel) :jm_setText_1 "              Color At Action Options            ")
        (JR/invoke (JR/fget this :locationJLabel) :jm_setText_1 "Location:")
        (JR/invoke (JR/fget this :xJLabel) :jm_setText_1 "X:")
        (JR/invoke (JR/fget this :yJLabel) :jm_setText_1 "Y:")
        (JR/invoke (JR/fget this :colorRangeJLabel) :jm_setText_1 "Color Range")
        (JR/invoke (JR/fget this :redJLabel) :jm_setText_1 "Red:")
        (JR/invoke (JR/fget this :minJLabel) :jm_setText_1 "Minimum")
        (JR/invoke (JR/fget this :maxJLabel) :jm_setText_1 "Maximum")
        (JR/invoke (JR/fget this :greenJLabel) :jm_setText_1 "Green:")
        (JR/invoke (JR/fget this :blueJLabel) :jm_setText_1 "Blue:")
        (JR/invoke (JR/fget this :okJButton) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :okJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_okJButtonActionPerformed_1 @l_evt)))} [])))
        (vreset! l_colorAtActionJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :colorAtActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :colorAtActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_colorAtActionJDialogLayout)
        (JR/invoke @l_colorAtActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addComponent_1 (JR/fget this :okJButton)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_2 javax.swing.GroupLayout$Alignment/LEADING false) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :blueJLabel)) :jm_addComponent_1 (JR/fget this :greenJLabel)) :jm_addComponent_1 (JR/fget this :redJLabel)) :jm_addComponent_1 (JR/fget this :colorRangeJLabel))) :jm_addGap_3 29 29 29)) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :locationJLabel)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :xJLabel)) :jm_addGap_3 18 18 18))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :minBlueJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 40 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :minGreenJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 40 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :minJLabel) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :minRedJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 40 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :colorAtXJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 40 java.lang.Short/MAX_VALUE)) :jm_addGap_3 16 16 16))) :jm_addGap_3 6 6 6) :jm_addComponent_1 (JR/fget this :yJLabel)) :jm_addGap_3 24 24 24) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addComponent_5 (JR/fget this :maxJLabel) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/LEADING (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 1 1 1) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_2 javax.swing.GroupLayout$Alignment/LEADING false) :jm_addComponent_2 (JR/fget this :maxBlueJTextField) javax.swing.GroupLayout$Alignment/TRAILING) :jm_addComponent_5 (JR/fget this :maxRedJTextField) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 43 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :maxGreenJTextField) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/PREFERRED_SIZE 43 javax.swing.GroupLayout/PREFERRED_SIZE))) :jm_addComponent_5 (JR/fget this :colorAtYJTextField) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 44 java.lang.Short/MAX_VALUE)) :jm_addGap_3 22 22 22)) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addGap_3 33 33 33)))))
        (JR/invoke @l_colorAtActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :titleJLabel)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 15 15 15) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :xJLabel)) :jm_addComponent_1 (JR/fget this :locationJLabel)) :jm_addComponent_4 (JR/fget this :colorAtXJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :yJLabel))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :minJLabel)) :jm_addComponent_1 (JR/fget this :colorRangeJLabel))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_4 (JR/fget this :minRedJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :redJLabel))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :greenJLabel)) :jm_addComponent_4 (JR/fget this :minGreenJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :blueJLabel)) :jm_addComponent_4 (JR/fget this :minBlueJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 17 java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :okJButton))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_colorAtActionJDialogLayout :jm_createSequentialGroup_0) :jm_addGap_3 14 14 14) :jm_addComponent_4 (JR/fget this :colorAtYJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :maxJLabel)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :maxRedJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :maxGreenJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :maxBlueJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))) :jm_addContainerGap_0)))
        (JR/invoke this :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 100 0))
        (JR/invoke (JR/fget this :colorAtActionJButton) :jm_setText_1 "Edit")
        (JR/invoke (JR/fget this :colorAtActionJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_colorAtActionJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Color At:")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 15 java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :colorAtActionJButton))))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :colorAtActionJButton))))))

    
(defn jm_okJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_update_0)
        (JR/invoke (JR/invoke this :jm_getColorAtActionJDialog_0) :jm_setVisible_1 false)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_okJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okJButtonActionPerformed_1)

    
(defn jm_colorAtActionJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/invoke this :jm_getColorAtActionJDialog_0) :jm_setVisible_1 true)))
(JR/signature 'ColorAtActionScriptConditionJPanel :jm_colorAtActionJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_colorAtActionJButtonActionPerformed_1)



