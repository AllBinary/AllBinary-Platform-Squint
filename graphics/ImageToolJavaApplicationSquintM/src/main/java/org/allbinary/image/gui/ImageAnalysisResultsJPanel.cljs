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

(ns ImageAnalysisResultsJPanel (:require-macros [JR]))

(JR/register 'ImageAnalysisResultsJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :avgBlueJTextField nil)
  (JR/fdefault this :avgGreenJTextField nil)
  (JR/fdefault this :avgRedJTextField nil)
  (JR/fdefault this :jComboBox1 nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel10 nil)
  (JR/fdefault this :jLabel11 nil)
  (JR/fdefault this :jLabel12 nil)
  (JR/fdefault this :jLabel13 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jLabel3 nil)
  (JR/fdefault this :jLabel4 nil)
  (JR/fdefault this :jLabel5 nil)
  (JR/fdefault this :jLabel6 nil)
  (JR/fdefault this :jLabel7 nil)
  (JR/fdefault this :jLabel8 nil)
  (JR/fdefault this :jLabel9 nil)
  (JR/fdefault this :matchingPixelsJTextField nil)
  (JR/fdefault this :maxBlueJTextField nil)
  (JR/fdefault this :maxGreenJTextField nil)
  (JR/fdefault this :maxRedJTextField nil)
  (JR/fdefault this :minBlueJTextField nil)
  (JR/fdefault this :minGreenJTextField nil)
  (JR/fdefault this :minRedJTextField nil)
  (JR/fdefault this :percentMatchingJTextField nil)
  (JR/fdefault this :totalPixelsJTextField nil)
  this)

    
(defn jinit_1 [this p_imageAnalysisResultsArray]
  (let [ l_imageAnalysisResultsArray p_imageAnalysisResultsArray l_imageAnalysisResults (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (ImageAnalysisResultsJPanel/jm_initComponents_0 this)
        (vreset! l_imageAnalysisResults (JR/aget* l_imageAnalysisResultsArray 0))
        (ImageAnalysisResultsJPanel/jm_updateImageColorRangeResults_1 this @l_imageAnalysisResults))
  this)

(defn jnew_1 [p_imageAnalysisResultsArray ]
  (let [o (JR/alloc 'ImageAnalysisResultsJPanel)] (jinit_1 o p_imageAnalysisResultsArray) o))

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel3 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :percentMatchingJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :totalPixelsJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :matchingPixelsJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jComboBox1 (JR/jvm-new javax.swing.JComboBox))
        (JR/fset this :jLabel4 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel5 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel6 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel7 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :avgRedJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :avgGreenJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :avgBlueJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :minGreenJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel8 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel9 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel10 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :minRedJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :minBlueJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel11 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel12 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jLabel13 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :maxRedJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :maxGreenJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :maxBlueJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Matching Pixels:")
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Total Pixels:")
        (JR/invoke (JR/fget this :jLabel3) :jm_setText_1 "Percent Matching:")
        (JR/invoke (JR/fget this :percentMatchingJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :totalPixelsJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :matchingPixelsJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :jComboBox1) :jm_setModel_1 (JR/jvm-new javax.swing.DefaultComboBoxModel (JR/afrom "String" 1 [(JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ONE)])))
        (JR/invoke (JR/fget this :jComboBox1) :jm_setEnabled_1 false)
        (JR/invoke (JR/fget this :jLabel4) :jm_setText_1 "Image:")
        (JR/invoke (JR/fget this :jLabel5) :jm_setText_1 "Average Red:")
        (JR/invoke (JR/fget this :jLabel6) :jm_setText_1 "Average Green:")
        (JR/invoke (JR/fget this :jLabel7) :jm_setText_1 "Average Blue:")
        (JR/invoke (JR/fget this :avgRedJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :avgGreenJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :avgBlueJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :minGreenJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :jLabel8) :jm_setText_1 "Min Red:")
        (JR/invoke (JR/fget this :jLabel9) :jm_setText_1 "Min Green:")
        (JR/invoke (JR/fget this :jLabel10) :jm_setText_1 "Min Blue:")
        (JR/invoke (JR/fget this :minRedJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :minBlueJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :jLabel11) :jm_setText_1 "Max Red:")
        (JR/invoke (JR/fget this :jLabel12) :jm_setText_1 "Max Green:")
        (JR/invoke (JR/fget this :jLabel13) :jm_setText_1 "Max Blue:")
        (JR/invoke (JR/fget this :maxRedJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :maxGreenJTextField) :jm_setEditable_1 false)
        (JR/invoke (JR/fget this :maxBlueJTextField) :jm_setEditable_1 false)
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addComponent_1 (JR/fget this :jLabel7)) :jm_addComponent_1 (JR/fget this :jLabel4))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :jComboBox1) javax.swing.GroupLayout/PREFERRED_SIZE 81 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :avgBlueJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 81 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :avgGreenJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 81 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :avgRedJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 81 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :totalPixelsJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 81 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :percentMatchingJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 81 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :matchingPixelsJTextField) javax.swing.GroupLayout/DEFAULT_SIZE 81 java.lang.Short/MAX_VALUE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :jLabel12)) :jm_addComponent_1 (JR/fget this :jLabel13)) :jm_addComponent_1 (JR/fget this :jLabel8)) :jm_addComponent_1 (JR/fget this :jLabel9)) :jm_addComponent_1 (JR/fget this :jLabel10)) :jm_addComponent_1 (JR/fget this :jLabel11))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_4 (JR/fget this :minRedJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 82 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :maxGreenJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 82 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :minGreenJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 82 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :minBlueJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 82 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :maxRedJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 82 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :maxBlueJTextField) javax.swing.GroupLayout/PREFERRED_SIZE 82 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addContainerGap_2 18 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel4)) :jm_addComponent_4 (JR/fget this :jComboBox1) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_4 (JR/fget this :matchingPixelsJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel8)) :jm_addComponent_4 (JR/fget this :minRedJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel2)) :jm_addComponent_4 (JR/fget this :totalPixelsJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel9)) :jm_addComponent_4 (JR/fget this :minGreenJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel3)) :jm_addComponent_4 (JR/fget this :percentMatchingJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel10)) :jm_addComponent_4 (JR/fget this :minBlueJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel5)) :jm_addComponent_4 (JR/fget this :avgRedJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel11)) :jm_addComponent_4 (JR/fget this :maxRedJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel6)) :jm_addComponent_4 (JR/fget this :avgGreenJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_4 (JR/fget this :maxGreenJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel12))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_1 (JR/fget this :jLabel7)) :jm_addComponent_4 (JR/fget this :avgBlueJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel13)) :jm_addComponent_4 (JR/fget this :maxBlueJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))))))

    
(defn jm_updateImageColorRangeResults_1 [this p_imageAnalysisResults]
  (let [ l_imageAnalysisResults p_imageAnalysisResults l_imageColorRangeResults (volatile! nil) l_imageColorResults (volatile! nil)]
        (vreset! l_imageColorRangeResults (JR/invoke l_imageAnalysisResults :jm_getImageColorRangeResults_0))
        (JR/invoke (JR/fget this :matchingPixelsJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke @l_imageColorRangeResults :jm_getMatchingPixelsChecked_0))))
        (JR/invoke (JR/fget this :totalPixelsJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke @l_imageColorRangeResults :jm_getTotalPixelsChecked_0))))
        (JR/invoke (JR/fget this :percentMatchingJTextField) :jm_setText_1 (JR/to-string-of (double (JR/invoke @l_imageColorRangeResults :jm_getPercent_0))))
        (vreset! l_imageColorResults (JR/invoke l_imageAnalysisResults :jm_getImageColorResults_0))
        (JR/invoke (JR/fget this :avgRedJTextField) :jm_setText_1 (JR/to-string-of (double (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorAverage_0) :jm_getAvgRed_0))))
        (JR/invoke (JR/fget this :avgGreenJTextField) :jm_setText_1 (JR/to-string-of (double (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorAverage_0) :jm_getAvgGreen_0))))
        (JR/invoke (JR/fget this :avgBlueJTextField) :jm_setText_1 (JR/to-string-of (double (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorAverage_0) :jm_getAvgBlue_0))))
        (JR/invoke (JR/fget this :minRedJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMinRed_0))))
        (JR/invoke (JR/fget this :minGreenJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMinGreen_0))))
        (JR/invoke (JR/fget this :minBlueJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMinBlue_0))))
        (JR/invoke (JR/fget this :maxRedJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMaxRed_0))))
        (JR/invoke (JR/fget this :maxGreenJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMaxGreen_0))))
        (JR/invoke (JR/fget this :maxBlueJTextField) :jm_setText_1 (JR/to-string-of (long (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMaxBlue_0))))))
(JR/signature 'ImageAnalysisResultsJPanel :jm_updateImageColorRangeResults_1 "Lorg/allbinary/media/image/analysis/ImageAnalysisResults;" 'jm_updateImageColorRangeResults_1)



