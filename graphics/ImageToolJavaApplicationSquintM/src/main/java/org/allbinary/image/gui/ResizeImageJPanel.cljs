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

(ns ResizeImageJPanel (:require-macros [JR]))

(JR/register 'ResizeImageJPanel 'javax.swing.JPanel '[ImageProcessorInputCompositeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :imageProcessorInput nil)
  (JR/fdefault this :aboveJButton nil)
  (JR/fdefault this :adjustFor16AboveJButton nil)
  (JR/fdefault this :adjustFor16BelowJButton nil)
  (JR/fdefault this :floatPercentJTextField nil)
  (JR/fdefault this :jComboBox1 nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jLabel3 nil)
  (JR/fdefault this :jTextField1 nil)
  (JR/fdefault this :jTextField2 nil)
  (JR/fdefault this :updateJButton nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput) l_numberStringArray (volatile! nil) l_index (volatile! nil) l_araster (volatile! nil)]
        (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)
        (vreset! l_numberStringArray (JR/anew "String" 1 101))
        (JR/aset* @l_numberStringArray 0 (JR/s (int (JR/unchecked-negate (JR/c2i 1)))))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index 100) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_numberStringArray @l_index (JR/s @l_index))))
        (JR/invoke (JR/fget this :jComboBox1) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel @l_numberStringArray))
        (vreset! l_araster (JR/invoke (JR/aget* (JR/invoke (JR/fget this :imageProcessorInput) :jm_getBufferedImageArray_0) 0) :jm_getAlphaRaster_0))
        (if (nil? @l_araster)
            (do
            (JR/println* "there is no Alpha channel!!!!!!!!!"))
            (do
            (JR/println* "Alpha channel found !"))))
  this)

(defn jnew_1 [p_imageProcessorInput ]
  (let [o (JR/alloc 'ResizeImageJPanel)] (jinit_1 o p_imageProcessorInput) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_imageUtil (volatile! nil) l_percent (volatile! nil) l_percentAsFloat (volatile! nil) l_imageProcessorInput (volatile! nil) l_files (volatile! nil) l_generatedBufferedImageArray (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_araster (volatile! nil) l_imagePersistanceUtil (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
                    (vreset! l_percent (JR/s (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jComboBox1) :jm_getSelectedItem_0)))
                    (vreset! l_percentAsFloat (java.lang.Float/parseFloat (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :floatPercentJTextField) :jm_getText_0)))
                    (vreset! l_imageProcessorInput (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getImageProcessorInput_0))
                    (vreset! l_files (JR/invoke @l_imageProcessorInput :jm_getFiles_0))
                    (vreset! l_generatedBufferedImageArray nil)
                    (if (not (== (JR/invoke @l_percentAsFloat :jm_intValue_0) (int (JR/unchecked-negate (JR/c2i 1)))))
                        (do
                        (vreset! l_generatedBufferedImageArray (JR/invoke @l_imageUtil :jm_createBufferedImage2_3 (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0) @l_percentAsFloat true)))
                        (if (not (== (JR/invoke @l_percent :jm_intValue_0) (int (JR/unchecked-negate (JR/c2i 1)))))
                        (do
                        (vreset! l_generatedBufferedImageArray (JR/invoke @l_imageUtil :jm_createBufferedImageForResize_3 (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0) @l_percent true)))
                        (do
                        (vreset! l_width (JR/s (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField1) :jm_getText_0)))
                        (vreset! l_height (JR/s (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField2) :jm_getText_0)))
                        (vreset! l_generatedBufferedImageArray (JR/invoke @l_imageUtil :jm_createBufferedImage3_4 (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0) @l_width @l_height true)))))
                    (vreset! l_araster (JR/invoke (JR/aget* @l_generatedBufferedImageArray 0) :jm_getAlphaRaster_0))
                    (if (nil? @l_araster)
                        (do
                        (JR/println* "No Alpha Channel In Result"))
                        (do
                        (JR/println* "Found Alpha Channel In Result")))
                    (vreset! l_imagePersistanceUtil (JR/scall 'ImagePersistanceUtil :jm_getInstance_0))
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (JR/alen @l_generatedBufferedImageArray)) (do (JR/vinc l_index 1 :int false))
                        (JR/invoke @l_imagePersistanceUtil :jm_saveWithBatik_2 (JR/scall 'FileWrapperUtil :jm_wrapFile_1 (JR/aget* @l_files @l_index)) (JR/aget* @l_generatedBufferedImageArray @l_index))))
                    (JR/invoke (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getParent_0) :jm_repaint_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_update_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_imageProcessorInput (volatile! nil) l_size (volatile! nil) l_bufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_imageProcessorInput (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getImageProcessorInput_0))
                    (vreset! l_size (JR/alen (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0)))
                    (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
                    (vreset! l_bufferedImage nil)
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray 0))
                        (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField1) :jm_setText_1 (JR/s (JR/invoke @l_bufferedImage :jm_getWidth_0)))
                        (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField2) :jm_setText_1 (JR/s (JR/invoke @l_bufferedImage :jm_getHeight_0)))))
                    (JR/invoke (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getParent_0) :jm_repaint_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_updateFor16Above_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_imageProcessorInput (volatile! nil) l_size (volatile! nil) l_bufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_imageProcessorInput (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getImageProcessorInput_0))
                    (vreset! l_size (JR/alen (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0)))
                    (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
                    (vreset! l_bufferedImage nil)
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray 0))
                        (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField1) :jm_setText_1 (JR/s (JR/imul (JR/idiv (JR/invoke @l_bufferedImage :jm_getWidth_0) 16) 16)))
                        (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField2) :jm_setText_1 (JR/s (JR/imul (JR/idiv (JR/invoke @l_bufferedImage :jm_getHeight_0) 16) 16)))))
                    (JR/invoke (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getParent_0) :jm_repaint_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_updateFor16Below_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_imageProcessorInput (volatile! nil) l_size (volatile! nil) l_bufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_imageProcessorInput (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getImageProcessorInput_0))
                    (vreset! l_size (JR/alen (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0)))
                    (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
                    (vreset! l_bufferedImage nil)
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray 0))
                        (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField1) :jm_setText_1 (JR/s (JR/imul (int (JR/unchecked-add (JR/idiv (JR/invoke @l_bufferedImage :jm_getWidth_0) 16) 1)) 16)))
                        (JR/invoke (JR/fget (JR/enclosing jthis 'ResizeImageJPanel) :jTextField2) :jm_setText_1 (JR/s (JR/imul (int (JR/unchecked-add (JR/idiv (JR/invoke @l_bufferedImage :jm_getHeight_0) 16) 1)) 16)))))
                    (JR/invoke (JR/invoke (JR/enclosing jthis 'ResizeImageJPanel) :jm_getParent_0) :jm_repaint_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_getImageProcessorInput_0 [this]
  (let []
        (JR/fget this :imageProcessorInput)))

    
(defn jm_setImageProcessorInput_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)))
(JR/signature 'ResizeImageJPanel :jm_setImageProcessorInput_1 "Lorg/allbinary/media/image/ImageProcessorInput;" 'jm_setImageProcessorInput_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jComboBox1 (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :aboveJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jTextField1 (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel3 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jTextField2 (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :updateJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :floatPercentJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :adjustFor16AboveJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :adjustFor16BelowJButton (JR/jvm-new javax.swing.JButton))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Percent:")
        (JR/invoke (JR/fget this :jComboBox1) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel (JR/afrom "String" 1 ["Item 1" "Item 2" "Item 3" "Item 4"])))
        (JR/invoke (JR/fget this :aboveJButton) :jm_setText_1 "Process")
        (JR/invoke (JR/fget this :aboveJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_aboveJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Width:")
        (JR/invoke (JR/fget this :jLabel3) :jm_setText_1 "Height:")
        (JR/invoke (JR/fget this :updateJButton) :jm_setText_1 "Update")
        (JR/invoke (JR/fget this :updateJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_updateJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :floatPercentJTextField) :jm_setText_1 "-1.000000")
        (JR/invoke (JR/fget this :floatPercentJTextField) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 120 22))
        (JR/invoke (JR/fget this :adjustFor16AboveJButton) :jm_setText_1 "Adjust for 16 Above")
        (JR/invoke (JR/fget this :adjustFor16AboveJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_adjustFor16AboveJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :adjustFor16BelowJButton) :jm_setText_1 "Adjust for 16 Below")
        (JR/invoke (JR/fget this :adjustFor16BelowJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_adjustFor16BelowJButtonActionPerformed_1 @l_evt)))} [])))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_1 (JR/fget this :jLabel3))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_2 javax.swing.GroupLayout$Alignment/LEADING false) :jm_addComponent_4 (JR/fget this :jComboBox1) 0 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_1 (JR/fget this :jTextField1)) :jm_addComponent_1 (JR/fget this :jTextField2))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/UNRELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :floatPercentJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :adjustFor16AboveJButton)) :jm_addComponent_1 (JR/fget this :adjustFor16BelowJButton))) :jm_addContainerGap_2 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :updateJButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :aboveJButton)) :jm_addGap_3 0 250 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_4 (JR/fget this :jComboBox1) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :floatPercentJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_4 (JR/fget this :jTextField1) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_1 (JR/fget this :adjustFor16AboveJButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addComponent_4 (JR/fget this :jTextField2) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :adjustFor16BelowJButton))) :jm_addGap_3 18 18 18) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :aboveJButton)) :jm_addComponent_1 (JR/fget this :updateJButton))) :jm_addContainerGap_2 175 java.lang.Short/MAX_VALUE)))))

    
(defn jm_aboveJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_process_0)))
(JR/signature 'ResizeImageJPanel :jm_aboveJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_aboveJButtonActionPerformed_1)

    
(defn jm_updateJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_update_0)))
(JR/signature 'ResizeImageJPanel :jm_updateJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_updateJButtonActionPerformed_1)

    
(defn jm_adjustFor16AboveJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateFor16Above_0)))
(JR/signature 'ResizeImageJPanel :jm_adjustFor16AboveJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_adjustFor16AboveJButtonActionPerformed_1)

    
(defn jm_adjustFor16BelowJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateFor16Below_0)))
(JR/signature 'ResizeImageJPanel :jm_adjustFor16BelowJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_adjustFor16BelowJButtonActionPerformed_1)



