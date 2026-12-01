;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.image.gui

(ns SpriteSplitterImageJPanel (:require-macros [JR]))

(JR/register 'SpriteSplitterImageJPanel 'javax.swing.JPanel '[ImageProcessedVisitor])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :imageStrings nil)
  (JR/fdefault this :imageProcessorInput nil)
  (JR/fdefault this :result nil)
  (JR/fdefault this :generateJButton nil)
  (JR/fdefault this :heightReductionTextField nil)
  (JR/fdefault this :increaseHeightTextField nil)
  (JR/fdefault this :increaseWidthTextField nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jLabel3 nil)
  (JR/fdefault this :jLabel4 nil)
  (JR/fdefault this :jLabel5 nil)
  (JR/fdefault this :jLabel6 nil)
  (JR/fdefault this :jLabel7 nil)
  (JR/fdefault this :jLabel8 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :jPanel2 nil)
  (JR/fdefault this :spriteTypeJComboBox nil)
  (JR/fdefault this :totalAnimationsJComboBox nil)
  (JR/fdefault this :totalFramesJComboBox nil)
  (JR/fdefault this :widthReductionTextField nil)
  (JR/fdefault this :writeOverOriginalJCheckBox nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :imageStrings (JR/scall 'ImageStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :imageProcessorInput @l_imageProcessorInput))
  this)

(defn jnew_1 [p_imageProcessorInput ]
  (let [o (JR/alloc 'SpriteSplitterImageJPanel)] (jinit_1 o p_imageProcessorInput) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_spriteSplitterUtil (volatile! nil) l_spriteType (volatile! nil) l_totalFrames (volatile! nil) l_totalAnimations (volatile! nil) l_widthReduction (volatile! nil) l_heightReduction (volatile! nil) l_increaseWidth (volatile! nil) l_increaseHeight (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_spriteSplitterUtil (JR/scall 'SpriteSplitterUtil :jm_getInstance_0))
                    (vreset! l_spriteType (JR/invoke (JR/fget jthis :spriteTypeJComboBox) :jm_getSelectedItem_0))
                    (vreset! l_totalFrames (JR/s (JR/invoke (JR/fget jthis :totalFramesJComboBox) :jm_getSelectedItem_0)))
                    (vreset! l_totalAnimations (JR/s (JR/invoke (JR/fget jthis :totalAnimationsJComboBox) :jm_getSelectedItem_0)))
                    (vreset! l_widthReduction (JR/s (JR/invoke (JR/fget jthis :widthReductionTextField) :jm_getText_0)))
                    (vreset! l_heightReduction (JR/s (JR/invoke (JR/fget jthis :heightReductionTextField) :jm_getText_0)))
                    (vreset! l_increaseWidth (JR/s (JR/invoke (JR/fget jthis :increaseWidthTextField) :jm_getText_0)))
                    (vreset! l_increaseHeight (JR/s (JR/invoke (JR/fget jthis :increaseHeightTextField) :jm_getText_0)))
                    (JR/invoke @l_spriteSplitterUtil :jm_process_9 (JR/invoke (JR/enclosing jthis 'SpriteSplitterImageJPanel) :jm_getImageProcessorInput_0) @l_totalFrames @l_totalAnimations @l_widthReduction @l_heightReduction @l_increaseWidth @l_increaseHeight @l_spriteType (JR/enclosing jthis 'SpriteSplitterImageJPanel)))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_initComponents_0 [this]
  (let [ l_size (volatile! nil) l_animationStringArray2 (volatile! nil) l_index (volatile! nil) l_animationStringArray (volatile! nil) l_jPanel1Layout (volatile! nil) l_jPanel2Layout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :writeOverOriginalJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :widthReductionTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel5 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jPanel1 (let [] (JR/anon javax.swing.JPanel this {
            :jm_paint_1 (fn [jthis p_graphics] (let [ l_graphics (volatile! p_graphics)]
                (if (some? (JR/fget (JR/enclosing jthis 'SpriteSplitterImageJPanel) :result))
                    (do
                    (JR/invoke @l_graphics :jm_drawImage_6 (JR/fget (JR/enclosing jthis 'SpriteSplitterImageJPanel) :result) 0 0 (JR/invoke (JR/fget (JR/enclosing jthis 'SpriteSplitterImageJPanel) :result) :jm_getWidth_1 nil) (JR/invoke (JR/fget (JR/enclosing jthis 'SpriteSplitterImageJPanel) :result) :jm_getHeight_1 nil) nil)))))} [])))
        (JR/fset this :jLabel4 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel6 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :heightReductionTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :generateJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jPanel2 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :totalFramesJComboBox (JR/jvm-new javax.swing.JComboBox))
        (vreset! l_size 70)
        (vreset! l_animationStringArray2 (JR/anew "String" 1 (int (JR/unchecked-subtract @l_size 1))))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_animationStringArray2 (int (JR/unchecked-subtract @l_index 1)) (JR/s @l_index))))
        (JR/invoke (JR/fget this :totalFramesJComboBox) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel @l_animationStringArray2))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :totalAnimationsJComboBox (JR/jvm-new javax.swing.JComboBox))
        (vreset! l_animationStringArray (JR/anew "String" 1 (int (JR/unchecked-subtract @l_size 1))))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_animationStringArray (int (JR/unchecked-subtract @l_index 1)) (JR/s @l_index))))
        (JR/invoke (JR/fget this :totalAnimationsJComboBox) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel @l_animationStringArray))
        (JR/fset this :jLabel3 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :spriteTypeJComboBox (JR/jvm-new javax.swing.JComboBox))
        (JR/invoke (JR/fget this :spriteTypeJComboBox) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel (JR/afrom "String" 1 [(JR/fget (JR/scall 'SpriteSplitterUtil :jm_getInstance_0) :DIRECTIONAL_ANIMATIONS) (JR/fget (JR/scall 'SpriteSplitterUtil :jm_getInstance_0) :HORIZONTAL_ANIMATIONS) (JR/fget (JR/scall 'SpriteSplitterUtil :jm_getInstance_0) :HORIZONTAL_SPRITE)])))
        (JR/fset this :jLabel7 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :increaseWidthTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel8 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :increaseHeightTextField (JR/jvm-new javax.swing.JTextField))
        (JR/invoke (JR/fget this :writeOverOriginalJCheckBox) :jm_setText_1 "Write Over Original")
        (JR/invoke (JR/fget this :writeOverOriginalJCheckBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_writeOverOriginalJCheckBoxActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :widthReductionTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :widthReductionTextField) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_widthReductionTextFieldActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel5) :jm_setText_1 "Less Width:")
        (JR/invoke (JR/fget this :jLabel4) :jm_setText_1 "Results:")
        (vreset! l_jPanel1Layout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :jPanel1)))
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 @l_jPanel1Layout)
        (JR/invoke @l_jPanel1Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addGap_3 0 0 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_jPanel1Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addGap_3 0 184 java.lang.Short/MAX_VALUE)))
        (JR/invoke (JR/fget this :jLabel6) :jm_setText_1 "Less Height:")
        (JR/invoke (JR/fget this :heightReductionTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :generateJButton) :jm_setText_1 "Generate")
        (JR/invoke (JR/fget this :generateJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_generateJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Row Total:")
        (JR/invoke (JR/fget this :totalFramesJComboBox) :jm_setSelectedIndex_1 1)
        (JR/invoke (JR/fget this :totalFramesJComboBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_totalFramesJComboBoxActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Column Total :")
        (JR/invoke (JR/fget this :totalAnimationsJComboBox) :jm_setSelectedIndex_1 3)
        (JR/invoke (JR/fget this :totalAnimationsJComboBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_totalAnimationsJComboBoxActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel3) :jm_setText_1 "Type:")
        (JR/invoke (JR/fget this :spriteTypeJComboBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_spriteTypeJComboBoxActionPerformed_1 @l_evt)))} [])))
        (vreset! l_jPanel2Layout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :jPanel2)))
        (JR/invoke (JR/fget this :jPanel2) :jm_setLayout_1 @l_jPanel2Layout)
        (JR/invoke @l_jPanel2Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :totalFramesJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE 48 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :totalAnimationsJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE 39 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :spriteTypeJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE 172 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addContainerGap_2 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_jPanel2Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createSequentialGroup_0) :jm_addContainerGap_2 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_4 (JR/fget this :totalFramesJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_4 (JR/fget this :totalAnimationsJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addComponent_4 (JR/fget this :spriteTypeJComboBox) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))))
        (JR/invoke (JR/fget this :jLabel7) :jm_setText_1 "More Width:")
        (JR/invoke (JR/fget this :increaseWidthTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :increaseWidthTextField) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_increaseWidthTextFieldActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel8) :jm_setText_1 "More Height:")
        (JR/invoke (JR/fget this :increaseHeightTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :jPanel2) javax.swing.GroupLayout/PREFERRED_SIZE 415 java.lang.Short/MAX_VALUE) :jm_addGap_3 78 78 78)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :writeOverOriginalJCheckBox)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :generateJButton))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :widthReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE 41 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :heightReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE 46 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel7)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :increaseWidthTextField) javax.swing.GroupLayout/PREFERRED_SIZE 41 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel8)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :increaseHeightTextField) javax.swing.GroupLayout/PREFERRED_SIZE 46 javax.swing.GroupLayout/PREFERRED_SIZE))) :jm_addGap_3 0 0 java.lang.Short/MAX_VALUE))) :jm_addContainerGap_0)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :jPanel2) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel7)) :jm_addComponent_4 (JR/fget this :increaseWidthTextField) javax.swing.GroupLayout/PREFERRED_SIZE 22 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel8)) :jm_addComponent_4 (JR/fget this :increaseHeightTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addComponent_4 (JR/fget this :widthReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE 22 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addComponent_4 (JR/fget this :heightReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :writeOverOriginalJCheckBox)) :jm_addComponent_1 (JR/fget this :generateJButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)))))

    
(defn jm_writeOverOriginalJCheckBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'SpriteSplitterImageJPanel :jm_writeOverOriginalJCheckBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_writeOverOriginalJCheckBoxActionPerformed_1)

    
(defn jm_generateJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_process_0)))
(JR/signature 'SpriteSplitterImageJPanel :jm_generateJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_generateJButtonActionPerformed_1)

    
(defn jm_spriteTypeJComboBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_spriteSplitterUtil (volatile! nil)]
        (vreset! l_spriteSplitterUtil (JR/scall 'SpriteSplitterUtil :jm_getInstance_0))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 (JR/aget* (JR/fget @l_spriteSplitterUtil :ANIMATIONS_LABELS) (JR/invoke (JR/fget this :spriteTypeJComboBox) :jm_getSelectedIndex_0)))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 (JR/aget* (JR/fget @l_spriteSplitterUtil :ANIMATIONS_LABELS) (int (JR/unchecked-add (JR/invoke (JR/fget this :spriteTypeJComboBox) :jm_getSelectedIndex_0) 1))))))
(JR/signature 'SpriteSplitterImageJPanel :jm_spriteTypeJComboBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_spriteTypeJComboBoxActionPerformed_1)

    
(defn jm_totalAnimationsJComboBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'SpriteSplitterImageJPanel :jm_totalAnimationsJComboBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_totalAnimationsJComboBoxActionPerformed_1)

    
(defn jm_totalFramesJComboBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'SpriteSplitterImageJPanel :jm_totalFramesJComboBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_totalFramesJComboBoxActionPerformed_1)

    
(defn jm_widthReductionTextFieldActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'SpriteSplitterImageJPanel :jm_widthReductionTextFieldActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_widthReductionTextFieldActionPerformed_1)

    
(defn jm_increaseWidthTextFieldActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'SpriteSplitterImageJPanel :jm_increaseWidthTextFieldActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_increaseWidthTextFieldActionPerformed_1)

    
(defn jm_getImageProcessorInput_0 [this]
  (let []
        (JR/fget this :imageProcessorInput)))

    
(defn jm_setImageProcessorInput_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)))
(JR/signature 'SpriteSplitterImageJPanel :jm_setImageProcessorInput_1 "Lorg/allbinary/media/image/ImageProcessorInput;" 'jm_setImageProcessorInput_1)

    
(defn jm_visit_3 [this p_generatedBufferedImage p_name p_index]
  (let [ l_generatedBufferedImage (volatile! p_generatedBufferedImage) l_name (volatile! p_name) l_index (volatile! p_index) l_file (volatile! nil) l_filePath (volatile! nil) l_extensionIndex (volatile! nil) l_isWritten (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :VISIT) this (JR/fget (JR/fget this :commonStrings) :VISIT))
        (JR/fset this :result @l_generatedBufferedImage)
        (JR/invoke (JR/invoke this :jm_getParent_0) :jm_repaint_0)
        (vreset! l_file (JR/aget* (JR/invoke (JR/fget this :imageProcessorInput) :jm_getFiles_0) @l_index))
        (if (not (JR/invoke (JR/fget this :writeOverOriginalJCheckBox) :jm_isSelected_0))
            (do
            (vreset! l_filePath (JR/invoke @l_file :jm_getAbsolutePath_0))
            (vreset! l_extensionIndex (JR/invoke @l_filePath :jm_indexOf_1 (JR/fget (JR/fget this :imageStrings) :PNG_EXTENSION)))
            (vreset! l_filePath (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_filePath :jm_substring_2 0 @l_extensionIndex)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :UNDERSCORE)) :jm_append_1 @l_name) :jm_append_1 (JR/fget (JR/fget this :imageStrings) :PNG_EXTENSION))))
            (vreset! l_file (JR/jvm-new java.io.File @l_filePath))))
        (vreset! l_isWritten (javax.imageio.ImageIO/write (JR/fget (JR/enclosing this 'SpriteSplitterImageJPanel) :result) (JR/fget (JR/fget this :imageStrings) :PNG) @l_file))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "File: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_file)) :jm_append_1 " Wrote: ") :jm_appendboolean_1 @l_isWritten)) this (JR/fget (JR/fget this :commonStrings) :RUN))))
(JR/signature 'SpriteSplitterImageJPanel :jm_visit_3 "Ljava/awt/image/BufferedImage;Ljava/lang/String;I" 'jm_visit_3)



