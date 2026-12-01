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

(ns CanvasImageJPanel (:require-macros [JR]))

(JR/register 'CanvasImageJPanel 'javax.swing.JPanel '[ImageProcessedVisitor])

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
  (JR/fdefault this :heightReductionTextField1 nil)
  (JR/fdefault this :jLabel4 nil)
  (JR/fdefault this :jLabel5 nil)
  (JR/fdefault this :jLabel6 nil)
  (JR/fdefault this :jLabel7 nil)
  (JR/fdefault this :jLabel8 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :jPanel2 nil)
  (JR/fdefault this :widthReductionTextField nil)
  (JR/fdefault this :widthReductionTextField1 nil)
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
  (let [o (JR/alloc 'CanvasImageJPanel)] (jinit_1 o p_imageProcessorInput) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_canvasTrimUtil (volatile! nil) l_canvasExpandUtil (volatile! nil) l_leftReduction (volatile! nil) l_topReduction (volatile! nil) l_widthReduction (volatile! nil) l_heightReduction (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_canvasTrimUtil (JR/scall 'CanvasTrimUtil :jm_getInstance_0))
                    (vreset! l_canvasExpandUtil (JR/scall 'CanvasExpandUtil :jm_getInstance_0))
                    (vreset! l_leftReduction (JR/s (JR/invoke (JR/fget jthis :widthReductionTextField1) :jm_getText_0)))
                    (vreset! l_topReduction (JR/s (JR/invoke (JR/fget jthis :heightReductionTextField1) :jm_getText_0)))
                    (vreset! l_widthReduction (JR/s (JR/invoke (JR/fget jthis :widthReductionTextField) :jm_getText_0)))
                    (vreset! l_heightReduction (JR/s (JR/invoke (JR/fget jthis :heightReductionTextField) :jm_getText_0)))
                    (if (or (or (or (<= @l_leftReduction 0) (<= @l_topReduction 0)) (<= @l_widthReduction 0)) (<= @l_heightReduction 0))
                        (do
                        (JR/invoke @l_canvasTrimUtil :jm_process_6 (JR/invoke (JR/enclosing jthis 'CanvasImageJPanel) :jm_getImageProcessorInput_0) (int (JR/unchecked-negate (JR/c2i @l_leftReduction))) (int (JR/unchecked-negate (JR/c2i @l_topReduction))) (int (JR/unchecked-negate (JR/c2i @l_widthReduction))) (int (JR/unchecked-negate (JR/c2i @l_heightReduction))) (JR/enclosing jthis 'CanvasImageJPanel)))
                        (do
                        (JR/invoke @l_canvasExpandUtil :jm_process_4 (JR/invoke (JR/enclosing jthis 'CanvasImageJPanel) :jm_getImageProcessorInput_0) @l_leftReduction @l_topReduction (JR/enclosing jthis 'CanvasImageJPanel)))))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_initComponents_0 [this]
  (let [ l_jPanel1Layout (volatile! nil) l_jPanel2Layout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :writeOverOriginalJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :jPanel1 (let [] (JR/anon javax.swing.JPanel this {
            :jm_paint_1 (fn [jthis p_graphics] (let [ l_graphics (volatile! p_graphics)]
                (if (some? (JR/fget (JR/enclosing jthis 'CanvasImageJPanel) :result))
                    (do
                    (JR/invoke @l_graphics :jm_drawImage_6 (JR/fget (JR/enclosing jthis 'CanvasImageJPanel) :result) 0 0 (JR/invoke (JR/fget (JR/enclosing jthis 'CanvasImageJPanel) :result) :jm_getWidth_1 nil) (JR/invoke (JR/fget (JR/enclosing jthis 'CanvasImageJPanel) :result) :jm_getHeight_1 nil) nil)))))} [])))
        (JR/fset this :generateJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel4 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jPanel2 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :jLabel5 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :widthReductionTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel6 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :heightReductionTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :widthReductionTextField1 (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel7 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel8 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :heightReductionTextField1 (JR/jvm-new javax.swing.JTextField))
        (JR/invoke (JR/fget this :writeOverOriginalJCheckBox) :jm_setSelected_1 true)
        (JR/invoke (JR/fget this :writeOverOriginalJCheckBox) :jm_setText_1 "Write Over Original")
        (JR/invoke (JR/fget this :writeOverOriginalJCheckBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_writeOverOriginalJCheckBoxActionPerformed_1 @l_evt)))} [])))
        (vreset! l_jPanel1Layout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :jPanel1)))
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 @l_jPanel1Layout)
        (JR/invoke @l_jPanel1Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 0 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_jPanel1Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 196 java.lang.Short/MAX_VALUE))
        (JR/invoke (JR/fget this :generateJButton) :jm_setText_1 "Generate")
        (JR/invoke (JR/fget this :generateJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_generateJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel4) :jm_setText_1 "Results:")
        (JR/invoke (JR/fget this :jLabel5) :jm_setText_1 "Right:")
        (JR/invoke (JR/fget this :widthReductionTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :widthReductionTextField) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_widthReductionTextFieldActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel6) :jm_setText_1 "Bottom")
        (JR/invoke (JR/fget this :heightReductionTextField) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :widthReductionTextField1) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/invoke (JR/fget this :widthReductionTextField1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_widthReductionTextField1ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel7) :jm_setText_1 "Top")
        (JR/invoke (JR/fget this :jLabel8) :jm_setText_1 "Left:")
        (JR/invoke (JR/fget this :heightReductionTextField1) :jm_setText_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (vreset! l_jPanel2Layout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :jPanel2)))
        (JR/invoke (JR/fget this :jPanel2) :jm_setLayout_1 @l_jPanel2Layout)
        (JR/invoke @l_jPanel2Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :jLabel8)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :widthReductionTextField1) javax.swing.GroupLayout/PREFERRED_SIZE 41 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :widthReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE 41 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel7)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :heightReductionTextField1) javax.swing.GroupLayout/PREFERRED_SIZE 46 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :heightReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE 46 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addContainerGap_2 140 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_jPanel2Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createSequentialGroup_0) :jm_addGap_3 0 16 java.lang.Short/MAX_VALUE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addComponent_4 (JR/fget this :heightReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel8)) :jm_addComponent_4 (JR/fget this :widthReductionTextField1) javax.swing.GroupLayout/PREFERRED_SIZE 22 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel7)) :jm_addComponent_4 (JR/fget this :heightReductionTextField1) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addComponent_4 (JR/fget this :widthReductionTextField) javax.swing.GroupLayout/PREFERRED_SIZE 22 javax.swing.GroupLayout/PREFERRED_SIZE)))))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :jPanel2) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addGap_3 78 78 78)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :writeOverOriginalJCheckBox)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :generateJButton)))) :jm_addGap_3 0 0 java.lang.Short/MAX_VALUE))) :jm_addContainerGap_0)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :jPanel2) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :generateJButton)) :jm_addComponent_1 (JR/fget this :writeOverOriginalJCheckBox))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)))))

    
(defn jm_writeOverOriginalJCheckBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'CanvasImageJPanel :jm_writeOverOriginalJCheckBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_writeOverOriginalJCheckBoxActionPerformed_1)

    
(defn jm_generateJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_process_0)))
(JR/signature 'CanvasImageJPanel :jm_generateJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_generateJButtonActionPerformed_1)

    
(defn jm_widthReductionTextFieldActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'CanvasImageJPanel :jm_widthReductionTextFieldActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_widthReductionTextFieldActionPerformed_1)

    
(defn jm_widthReductionTextField1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'CanvasImageJPanel :jm_widthReductionTextField1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_widthReductionTextField1ActionPerformed_1)

    
(defn jm_getImageProcessorInput_0 [this]
  (let []
        (JR/fget this :imageProcessorInput)))

    
(defn jm_setImageProcessorInput_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)))
(JR/signature 'CanvasImageJPanel :jm_setImageProcessorInput_1 "Lorg/allbinary/media/image/ImageProcessorInput;" 'jm_setImageProcessorInput_1)

    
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
        (vreset! l_isWritten (javax.imageio.ImageIO/write (JR/fget (JR/enclosing this 'CanvasImageJPanel) :result) (JR/fget (JR/fget this :imageStrings) :PNG) @l_file))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "File: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_file)) :jm_append_1 " Wrote: ") :jm_appendboolean_1 @l_isWritten)) this (JR/fget (JR/fget this :commonStrings) :RUN))))
(JR/signature 'CanvasImageJPanel :jm_visit_3 "Ljava/awt/image/BufferedImage;Ljava/lang/String;I" 'jm_visit_3)



