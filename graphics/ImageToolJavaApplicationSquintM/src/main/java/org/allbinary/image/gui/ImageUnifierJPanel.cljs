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
;; package org.allbinary.image.gui

(ns ImageUnifierJPanel (:require-macros [JR]))

(JR/register 'ImageUnifierJPanel 'javax.swing.JPanel '[ImageProcessorInputCompositeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :imageStrings nil)
  (JR/fdefault this :imagesRatioUtil nil)
  (JR/fdefault this :imageProcessorInput nil)
  (JR/fdefault this :icon nil)
  (JR/fdefault this :imageUnifierProperties nil)
  (JR/fdefault this :result nil)
  (JR/fdefault this :isImageFillIn false)
  (JR/fdefault this :avgRatioJTextField nil)
  (JR/fdefault this :cellHeightJTextField nil)
  (JR/fdefault this :cellRatioJTextField nil)
  (JR/fdefault this :cellWidthJTextField nil)
  (JR/fdefault this :columnsJTextField nil)
  (JR/fdefault this :downJButton nil)
  (JR/fdefault this :fudgeItJButton nil)
  (JR/fdefault this :imageJList nil)
  (JR/fdefault this :jButton1 nil)
  (JR/fdefault this :jButton2 nil)
  (JR/fdefault this :jButtonOrder nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jLabel3 nil)
  (JR/fdefault this :jLabel4 nil)
  (JR/fdefault this :jLabel5 nil)
  (JR/fdefault this :jLabel6 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :jScrollPane1 nil)
  (JR/fdefault this :jScrollPane2 nil)
  (JR/fdefault this :rowsJTextField nil)
  (JR/fdefault this :upJButton nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :imageStrings (JR/scall 'ImageStrings :jm_getInstance_0))
    (JR/fset this :imagesRatioUtil (JR/scall 'ImagesRatioUtil :jm_getInstance_0))
    (JR/fset this :isImageFillIn true)
  this)

    
(defn jinit_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/invoke this :jm_setImageProcessorInput_1 @l_imageProcessorInput))
  this)

(defn jnew_1 [p_imageProcessorInput ]
  (let [o (JR/alloc 'ImageUnifierJPanel)] (jinit_1 o p_imageProcessorInput) o))

    
(defn jm_init_0 [this]
  (let [ l_imageProcessorInput (volatile! nil) l_bufferedImageArray (volatile! nil) l_defaultListModel (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_newWidth (volatile! nil) l_oldRatio (volatile! nil) l_newHeight (volatile! nil) l_iconBufferedImage (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_imageProcessorInput (JR/invoke this :jm_getImageProcessorInput_0))
            (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
            (JR/fset this :icon (JR/anew "Object" 1 (JR/alen @l_bufferedImageArray)))
            (vreset! l_defaultListModel (JR/jvm-new javax.swing.DefaultListModel))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_width (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getWidth_0))
                (vreset! l_height (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getHeight_0))
                (vreset! l_newWidth 52)
                (vreset! l_oldRatio (/ (double @l_width) @l_height))
                (vreset! l_newHeight (JR/d2i (/ (double (double (JR/c2i @l_newWidth))) @l_oldRatio)))
                (vreset! l_iconBufferedImage (JR/invoke (JR/scall 'ImageUtil :jm_getInstance_0) :jm_createBufferedImage_4 (JR/aget* @l_bufferedImageArray @l_index) @l_newWidth @l_newHeight true))
                (JR/aset* (JR/fget this :icon) @l_index (ImageIconUnique/jnew_2 @l_iconBufferedImage @l_index))
                (JR/invoke @l_defaultListModel :jm_addElement_1 (JR/aget* (JR/fget this :icon) @l_index))))
            (JR/invoke (JR/fget this :imageJList) :jm_setModel_1 @l_defaultListModel)
            (JR/invoke this :jm_updateOnPropertiesChange_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e)) :else (throw jt)))))))

    
(defn jm_updateImage_0 [this]
  (let [ l_bufferedImageArray (volatile! nil) l_tempBufferedImageArray (volatile! nil) l_indexedImageIcon (volatile! nil) l_bufferedImage (volatile! nil) l_index (volatile! nil) l_totalImages (volatile! nil) l_averageRatio (volatile! nil) l_averageRatioString (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_bufferedImageArray (JR/invoke (JR/invoke this :jm_getImageProcessorInput_0) :jm_getBufferedImageArray_0))
            (vreset! l_tempBufferedImageArray (JR/anew "Object" 1 (JR/alen @l_bufferedImageArray)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_indexedImageIcon (JR/invoke (JR/invoke (JR/fget this :imageJList) :jm_getModel_0) :jm_getElementAt_1 @l_index))
                (vreset! l_bufferedImage (JR/invoke (JR/scall 'ImageUtil :jm_getInstance_0) :jm_createBufferedImage_4 (JR/aget* @l_bufferedImageArray (JR/invoke @l_indexedImageIcon :jm_getId_0)) (JR/invoke (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getImageUnifierCell_0) :jm_getWidth_0) (JR/invoke (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getImageUnifierCell_0) :jm_getHeight_0) false))
                (JR/aset* @l_tempBufferedImageArray @l_index @l_bufferedImage)))
            (vreset! l_totalImages (* (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getRows_0) (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getColumns_0)))
            (vreset! l_averageRatio (JR/invoke (JR/fget this :imagesRatioUtil) :jm_getAverage_2 @l_tempBufferedImageArray @l_totalImages))
            (vreset! l_averageRatioString (JR/to-string-of (double @l_averageRatio)))
            (if (> (JR/slength @l_averageRatioString) 4)
                (do
                (vreset! l_averageRatioString (JR/invoke @l_averageRatioString :jm_substring_2 0 4))))
            (JR/invoke (JR/fget this :avgRatioJTextField) :jm_setText_1 @l_averageRatioString)
            (JR/invoke (JR/fget this :fudgeItJButton) :jm_setEnabled_1 false)
            (if (not (JR/invoke (JR/fget this :imagesRatioUtil) :jm_isEqual_2 @l_tempBufferedImageArray @l_totalImages))
                (do
                (if (JR/fget this :isImageFillIn)
                    (do
                    (JR/invoke (JR/fget this :fudgeItJButton) :jm_setEnabled_1 true)))))
            (JR/invoke this :jm_updateImage_1 @l_tempBufferedImageArray))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "updateImage" @l_e)) :else (throw jt)))))))

    
(defn jm_updateImageWithFudgedImages_0 [this]
  (let [ l_bufferedImageArray (volatile! nil) l_tempBufferedImageArray (volatile! nil) l_indexedImageIcon (volatile! nil) l_bufferedImage (volatile! nil) l_index (volatile! nil) l_totalImages (volatile! nil) l_averageRatio (volatile! nil) l_fudgedBufferedImageArray (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_bufferedImageArray (JR/invoke (JR/invoke this :jm_getImageProcessorInput_0) :jm_getBufferedImageArray_0))
            (vreset! l_tempBufferedImageArray (JR/anew "Object" 1 (JR/alen @l_bufferedImageArray)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_indexedImageIcon (JR/invoke (JR/invoke (JR/fget this :imageJList) :jm_getModel_0) :jm_getElementAt_1 @l_index))
                (vreset! l_bufferedImage (JR/invoke (JR/scall 'ImageUtil :jm_getInstance_0) :jm_createBufferedImage_4 (JR/aget* @l_bufferedImageArray (JR/invoke @l_indexedImageIcon :jm_getId_0)) (JR/invoke (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getImageUnifierCell_0) :jm_getWidth_0) (JR/invoke (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getImageUnifierCell_0) :jm_getHeight_0) false))
                (JR/aset* @l_tempBufferedImageArray @l_index @l_bufferedImage)))
            (vreset! l_totalImages (* (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getRows_0) (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getColumns_0)))
            (vreset! l_averageRatio (JR/invoke (JR/fget this :imagesRatioUtil) :jm_getAverage_2 @l_tempBufferedImageArray @l_totalImages))
            (vreset! l_fudgedBufferedImageArray (JR/invoke (JR/fget this :imagesRatioUtil) :jm_fudge_3 @l_tempBufferedImageArray @l_totalImages @l_averageRatio))
            (JR/invoke this :jm_updateImage_1 @l_fudgedBufferedImageArray))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "updateImageWithFudgedImages" @l_e)) :else (throw jt)))))))

    
(defn jm_updateImage_1 [this p_tempBufferedImageArray]
  (let [ l_tempBufferedImageArray (volatile! p_tempBufferedImageArray) l_image (volatile! nil) l_label (volatile! nil)]
        (JR/fset this :result (JR/invoke (JR/scall 'ImageUnifierUtil :jm_getInstance_0) :jm_getImage_2 @l_tempBufferedImageArray (JR/fget this :imageUnifierProperties)))
        (vreset! l_image (JR/jvm-new javax.swing.ImageIcon (JR/fget this :result)))
        (vreset! l_label (JR/jvm-new javax.swing.JLabel @l_image))
        (JR/invoke (JR/invoke (JR/fget this :jScrollPane2) :jm_getViewport_0) :jm_add_1 @l_label)
        (JR/invoke this :jm_updateUI_0)))
(JR/signature 'ImageUnifierJPanel :jm_updateImage_1 "[Ljava/awt/image/BufferedImage;" 'jm_updateImage_1)

    
(defn jm_updateOnPropertiesChange_0 [this]
  (let [ l_imageUnifierCell (volatile! nil) l_cellRatio (volatile! nil) l_cellRatioString (volatile! nil)]
        (if (and (and (and (> (JR/invoke (JR/invoke (JR/fget this :rowsJTextField) :jm_getText_0) :jm_length_0) 0) (> (JR/invoke (JR/invoke (JR/fget this :columnsJTextField) :jm_getText_0) :jm_length_0) 0)) (> (JR/invoke (JR/invoke (JR/fget this :cellWidthJTextField) :jm_getText_0) :jm_length_0) 0)) (> (JR/invoke (JR/invoke (JR/fget this :cellHeightJTextField) :jm_getText_0) :jm_length_0) 0))
            (do
            (JR/fset this :imageUnifierProperties (ImageUnifierProperties/jnew_0))
            (JR/invoke (JR/fget this :imageUnifierProperties) :jm_setRows_1 (long (JR/invoke (JR/fget this :rowsJTextField) :jm_getText_0)))
            (JR/invoke (JR/fget this :imageUnifierProperties) :jm_setColumns_1 (long (JR/invoke (JR/fget this :columnsJTextField) :jm_getText_0)))
            (vreset! l_imageUnifierCell (ImageUnifierCell/jnew_2 (long (JR/invoke (JR/fget this :cellWidthJTextField) :jm_getText_0)) (long (JR/invoke (JR/fget this :cellHeightJTextField) :jm_getText_0))))
            (JR/invoke (JR/fget this :imageUnifierProperties) :jm_setImageUnifierCell_1 @l_imageUnifierCell)
            (vreset! l_cellRatio (/ (double (double (JR/c2i (JR/invoke @l_imageUnifierCell :jm_getWidth_0)))) (JR/invoke @l_imageUnifierCell :jm_getHeight_0)))
            (vreset! l_cellRatioString (JR/to-string-of (double @l_cellRatio)))
            (if (> (JR/slength @l_cellRatioString) 4)
                (do
                (vreset! l_cellRatioString (JR/invoke @l_cellRatioString :jm_substring_2 0 4))))
            (JR/invoke (JR/fget this :cellRatioJTextField) :jm_setText_1 @l_cellRatioString)
            (JR/invoke this :jm_updateImage_0)))))

    
(defn jm_initComponents_0 [this]
  (let [ l_commonPhoneStrings (volatile! nil) l_jPanel1Layout (volatile! nil) l_layout (volatile! nil)]
        (vreset! l_commonPhoneStrings (JR/scall 'CommonPhoneStrings :jm_getInstance_0))
        (JR/fset this :jScrollPane1 (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :imageJList (JR/jvm-new javax.swing.JList))
        (JR/fset this :jScrollPane2 (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :jPanel1 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :jButton1 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :upJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :downJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :fudgeItJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :columnsJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :rowsJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel3 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :cellWidthJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel4 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :cellHeightJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel5 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :cellRatioJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel6 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :avgRatioJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jButton2 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jButtonOrder (JR/jvm-new javax.swing.JButton))
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 500 375))
        (JR/invoke this :jm_setPreferredSize_1 (JR/jvm-new java.awt.Dimension 0 0))
        (JR/invoke (JR/fget this :imageJList) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 50 0))
        (JR/invoke (JR/fget this :jScrollPane1) :jm_setViewportView_1 (JR/fget this :imageJList))
        (JR/invoke (JR/fget this :jButton1) :jm_setText_1 "Save")
        (JR/invoke (JR/fget this :jButton1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jButton1ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :upJButton) :jm_setText_1 "Up")
        (JR/invoke (JR/fget this :upJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_upJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :downJButton) :jm_setText_1 "Down")
        (JR/invoke (JR/fget this :downJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_downJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :fudgeItJButton) :jm_setText_1 "Fudge It!")
        (JR/invoke (JR/fget this :fudgeItJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_fudgeItJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Columns:")
        (JR/invoke (JR/fget this :columnsJTextField) :jm_setText_1 (JR/fget @l_commonPhoneStrings :TWO))
        (JR/invoke (JR/fget this :columnsJTextField) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_columnsJTextFieldActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :columnsJTextField) :jm_addPropertyChangeListener_1 (let [] (JR/anon java.beans.PropertyChangeListener this {
            :jm_propertyChange_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_columnsJTextFieldPropertyChange_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :columnsJTextField) :jm_addKeyListener_1 (let [] (JR/anon java.awt.event.KeyAdapter this {
            :jm_keyPressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_columnsJTextFieldKeyPressed_1 @l_evt)))
            :jm_keyTyped_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_columnsJTextFieldKeyTyped_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Rows:")
        (JR/invoke (JR/fget this :rowsJTextField) :jm_setText_1 (JR/fget @l_commonPhoneStrings :TWO))
        (JR/invoke (JR/fget this :rowsJTextField) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_rowsJTextFieldActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel3) :jm_setText_1 "Cell Width:")
        (JR/invoke (JR/fget this :cellWidthJTextField) :jm_setText_1 "200")
        (JR/invoke (JR/fget this :cellWidthJTextField) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_cellWidthJTextFieldActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel4) :jm_setText_1 "Cell Height:")
        (JR/invoke (JR/fget this :cellHeightJTextField) :jm_setText_1 "150")
        (JR/invoke (JR/fget this :cellHeightJTextField) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_cellHeightJTextFieldActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jLabel5) :jm_setText_1 "Cell Ratio:")
        (JR/invoke (JR/fget this :cellRatioJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :jLabel6) :jm_setText_1 "Avg Image Ratio:")
        (JR/invoke (JR/fget this :avgRatioJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :jButton2) :jm_setText_1 (JR/fget (JR/fget this :commonStrings) :UPDATE))
        (JR/invoke (JR/fget this :jButton2) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jButton2ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jButtonOrder) :jm_setText_1 "Order")
        (JR/invoke (JR/fget this :jButtonOrder) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jButtonOrderActionPerformed_1 @l_evt)))} [])))
        (vreset! l_jPanel1Layout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :jPanel1)))
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 @l_jPanel1Layout)
        (JR/invoke @l_jPanel1Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addComponent_4 (JR/fget this :jButton1) javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :upJButton) javax.swing.GroupLayout/PREFERRED_SIZE 71 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 10 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :downJButton) javax.swing.GroupLayout/PREFERRED_SIZE 70 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addComponent_5 (JR/fget this :fudgeItJButton) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/LEADING (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 99 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/LEADING (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 96 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addComponent_5 (JR/fget this :avgRatioJTextField) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :jLabel6) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :cellRatioJTextField) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :jLabel5) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :cellHeightJTextField) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :cellWidthJTextField) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :jButton2) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/LEADING (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_1 (JR/fget this :jLabel1))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :rowsJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 103 java.lang.Short/MAX_VALUE) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :columnsJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 102 java.lang.Short/MAX_VALUE) :jm_addGap_3 1 1 1)))) :jm_addComponent_4 (JR/fget this :jButtonOrder) javax.swing.GroupLayout/DEFAULT_SIZE 151 java.lang.Short/MAX_VALUE)) :jm_addContainerGap_0)))
        (JR/invoke @l_jPanel1Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :jButton1)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :upJButton)) :jm_addComponent_1 (JR/fget this :downJButton))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jButtonOrder)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :fudgeItJButton)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_4 (JR/fget this :columnsJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_4 (JR/fget this :rowsJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :cellWidthJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :cellHeightJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jButton2)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :cellRatioJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addGap_3 7 7 7) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :avgRatioJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addGap_3 66 66 66)))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :jScrollPane1) javax.swing.GroupLayout/PREFERRED_SIZE 84 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addComponent_4 (JR/fget this :jScrollPane2) javax.swing.GroupLayout/DEFAULT_SIZE 527 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_2 javax.swing.GroupLayout$Alignment/TRAILING (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addComponent_5 (JR/fget this :jPanel1) javax.swing.GroupLayout$Alignment/LEADING 0 445 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :jScrollPane2) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 445 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :jScrollPane1) javax.swing.GroupLayout$Alignment/LEADING javax.swing.GroupLayout/DEFAULT_SIZE 445 java.lang.Short/MAX_VALUE)) :jm_addContainerGap_0)))))

    
(defn jm_jButton2ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateOnPropertiesChange_0)))
(JR/signature 'ImageUnifierJPanel :jm_jButton2ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jButton2ActionPerformed_1)

    
(defn jm_columnsJTextFieldKeyPressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'ImageUnifierJPanel :jm_columnsJTextFieldKeyPressed_1 "Ljava/awt/event/KeyEvent;" 'jm_columnsJTextFieldKeyPressed_1)

    
(defn jm_columnsJTextFieldKeyTyped_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'ImageUnifierJPanel :jm_columnsJTextFieldKeyTyped_1 "Ljava/awt/event/KeyEvent;" 'jm_columnsJTextFieldKeyTyped_1)

    
(defn jm_columnsJTextFieldPropertyChange_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'ImageUnifierJPanel :jm_columnsJTextFieldPropertyChange_1 "Ljava/beans/PropertyChangeEvent;" 'jm_columnsJTextFieldPropertyChange_1)

    
(defn jm_fudgeItJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateImageWithFudgedImages_0)))
(JR/signature 'ImageUnifierJPanel :jm_fudgeItJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_fudgeItJButtonActionPerformed_1)

    
(defn jm_cellHeightJTextFieldActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateOnPropertiesChange_0)))
(JR/signature 'ImageUnifierJPanel :jm_cellHeightJTextFieldActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_cellHeightJTextFieldActionPerformed_1)

    
(defn jm_cellWidthJTextFieldActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateOnPropertiesChange_0)))
(JR/signature 'ImageUnifierJPanel :jm_cellWidthJTextFieldActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_cellWidthJTextFieldActionPerformed_1)

    
(defn jm_columnsJTextFieldActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateOnPropertiesChange_0)))
(JR/signature 'ImageUnifierJPanel :jm_columnsJTextFieldActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_columnsJTextFieldActionPerformed_1)

    
(defn jm_rowsJTextFieldActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateOnPropertiesChange_0)))
(JR/signature 'ImageUnifierJPanel :jm_rowsJTextFieldActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_rowsJTextFieldActionPerformed_1)

    
(defn jm_jButton1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_fileArray (volatile! nil) l_file (volatile! nil) l_filePath (volatile! nil) l_extensionIndex (volatile! nil) l_outputFile (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_fileArray (JR/invoke (JR/fget this :imageProcessorInput) :jm_getFiles_0))
            (vreset! l_file (JR/aget* @l_fileArray 0))
            (vreset! l_filePath (JR/invoke @l_file :jm_getAbsolutePath_0))
            (vreset! l_extensionIndex (JR/invoke @l_filePath :jm_indexOf_1 (JR/fget (JR/fget this :imageStrings) :PNG_EXTENSION)))
            (vreset! l_filePath (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_filePath :jm_substring_2 0 @l_extensionIndex)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :UNDERSCORE)) :jm_appendint_1 (JR/i32 (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getColumns_0))) :jm_append_1 "_By_") :jm_appendint_1 (JR/i32 (JR/invoke (JR/fget this :imageUnifierProperties) :jm_getRows_0))) :jm_append_1 "_Unified") :jm_append_1 (JR/fget (JR/fget this :imageStrings) :PNG_EXTENSION))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "New File Path: ") (JR/s @l_filePath)) this (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (vreset! l_outputFile (JR/jvm-new java.io.File @l_filePath))
            (JR/invoke (JR/scall 'ImagePersistanceUtil :jm_getInstance_0) :jm_saveWithBatik_2 (JR/scall 'FileWrapperUtil :jm_wrapFile_1 @l_outputFile) (JR/fget this :result)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "jButton1ActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageUnifierJPanel :jm_jButton1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jButton1ActionPerformed_1)

    
(defn jm_downJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_index (volatile! nil) l_defaultListModel (volatile! nil) l_indexedImageIcon (volatile! nil)]
        (vreset! l_index (JR/invoke (JR/fget this :imageJList) :jm_getSelectedIndex_0))
        (vreset! l_defaultListModel (JR/invoke (JR/fget this :imageJList) :jm_getModel_0))
        (if (and (>= @l_index 0) (< (int (JR/unchecked-add @l_index 1)) (JR/invoke @l_defaultListModel :jm_size_0)))
            (do
            (vreset! l_indexedImageIcon (JR/remove-at @l_defaultListModel (int @l_index)))
            (JR/invoke @l_defaultListModel :jm_insertElementAt_2 @l_indexedImageIcon (int (JR/unchecked-add @l_index 1)))
            (JR/invoke (JR/fget this :imageJList) :jm_setSelectedIndex_1 (int (JR/unchecked-add @l_index 1)))
            (JR/invoke this :jm_updateImage_0)))))
(JR/signature 'ImageUnifierJPanel :jm_downJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_downJButtonActionPerformed_1)

    
(defn jm_upJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_index (volatile! nil) l_defaultListModel (volatile! nil) l_indexedImageIcon (volatile! nil)]
        (vreset! l_index (JR/invoke (JR/fget this :imageJList) :jm_getSelectedIndex_0))
        (if (> @l_index 0)
            (do
            (vreset! l_defaultListModel (JR/invoke (JR/fget this :imageJList) :jm_getModel_0))
            (vreset! l_indexedImageIcon (JR/remove-at @l_defaultListModel (int @l_index)))
            (JR/invoke @l_defaultListModel :jm_insertElementAt_2 @l_indexedImageIcon (int (JR/unchecked-subtract @l_index 1)))
            (JR/invoke (JR/fget this :imageJList) :jm_setSelectedIndex_1 (int (JR/unchecked-subtract @l_index 1)))
            (JR/invoke this :jm_updateImage_0)))))
(JR/signature 'ImageUnifierJPanel :jm_upJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_upJButtonActionPerformed_1)

    
(defn jm_jButtonOrderActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_defaultListModel (volatile! nil) l_size (volatile! nil) l_last (volatile! nil) l_indexedImageIcon (volatile! nil) l_index (volatile! nil)]
        (vreset! l_defaultListModel (JR/invoke (JR/fget this :imageJList) :jm_getModel_0))
        (vreset! l_size (JR/invoke @l_defaultListModel :jm_size_0))
        (vreset! l_last (int (JR/unchecked-subtract @l_size 1)))
        (do (vreset! l_index @l_last)
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_indexedImageIcon (JR/remove-at @l_defaultListModel (int @l_last)))
            (JR/invoke @l_defaultListModel :jm_insertElementAt_2 @l_indexedImageIcon (int (JR/unchecked-subtract @l_last @l_index)))))
        (if (> @l_size 0)
            (do
            (JR/invoke (JR/fget this :imageJList) :jm_setSelectedIndex_1 0)
            (JR/invoke this :jm_updateImage_0)))))
(JR/signature 'ImageUnifierJPanel :jm_jButtonOrderActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jButtonOrderActionPerformed_1)

    
(defn jm_getImageProcessorInput_0 [this]
  (let []
        (JR/fget this :imageProcessorInput)))

    
(defn jm_setImageProcessorInput_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)
        (JR/invoke this :jm_init_0)))
(JR/signature 'ImageUnifierJPanel :jm_setImageProcessorInput_1 "Lorg/allbinary/media/image/ImageProcessorInput;" 'jm_setImageProcessorInput_1)



