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

(ns ImageToolJFrame (:require-macros [JR]))

(JR/register 'ImageToolJFrame 'javax.swing.JFrame '[FileJDialogListenerInterface])

(def jsv_imageProcessorInputCompositeInterface (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_imageProcessorInputCompositeInterface [] (JR/ensure-init jclinit-state jclinit) @jsv_imageProcessorInputCompositeInterface)
(defn jstatic_set_imageProcessorInputCompositeInterface [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_imageProcessorInputCompositeInterface v))

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :fileJDialog nil)
  (JR/fdefault this :imageProcessorInput nil)
  (JR/fdefault this :analysisActionJDialog nil)
  (JR/fdefault this :analyzeJMenuItem nil)
  (JR/fdefault this :blueJLabel nil)
  (JR/fdefault this :colorRangeJLabel nil)
  (JR/fdefault this :createStripImageJMenuItem nil)
  (JR/fdefault this :fileJMenu nil)
  (JR/fdefault this :generateSpriteSplitterMenuItem nil)
  (JR/fdefault this :generateRotationMenuItem nil)
  (JR/fdefault this :generateMirrorSpriteMenuItem nil)
  (JR/fdefault this :generateRotationSpriteJMenuItem nil)
  (JR/fdefault this :greenJLabel nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :mainJMenuBar nil)
  (JR/fdefault this :maxBlueJTextField nil)
  (JR/fdefault this :maxGreenJTextField nil)
  (JR/fdefault this :maxJLabel nil)
  (JR/fdefault this :maxRedJTextField nil)
  (JR/fdefault this :minBlueJTextField nil)
  (JR/fdefault this :minGreenJTextField nil)
  (JR/fdefault this :minJLabel nil)
  (JR/fdefault this :minRedJTextField nil)
  (JR/fdefault this :mirrorJMenuItem nil)
  (JR/fdefault this :okJButton nil)
  (JR/fdefault this :openImageJMenuItem nil)
  (JR/fdefault this :processingJMenu nil)
  (JR/fdefault this :redJLabel nil)
  (JR/fdefault this :scaleImagesJMenuItem nil)
  (JR/fdefault this :canvasImagesJMenuItem nil)
  (JR/fdefault this :createIconImagesJMenuItem nil)
  (JR/fdefault this :titleJLabel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let [ l_commonPhoneStrings (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JFrame []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (vreset! l_commonPhoneStrings (JR/scall 'CommonPhoneStrings :jm_getInstance_0))
        (JR/invoke this :jm_setSize_2 640 480)
        (JR/invoke (JR/invoke this :jm_getMaxRedJTextField_0) :jm_setText_1 "255")
        (JR/invoke (JR/invoke this :jm_getMaxGreenJTextField_0) :jm_setText_1 "255")
        (JR/invoke (JR/invoke this :jm_getMaxBlueJTextField_0) :jm_setText_1 "255")
        (JR/invoke (JR/invoke this :jm_getMinRedJTextField_0) :jm_setText_1 (JR/fget @l_commonPhoneStrings :ZERO))
        (JR/invoke (JR/invoke this :jm_getMinGreenJTextField_0) :jm_setText_1 (JR/fget @l_commonPhoneStrings :ZERO))
        (JR/invoke (JR/invoke this :jm_getMinBlueJTextField_0) :jm_setText_1 (JR/fget @l_commonPhoneStrings :ZERO))
        (JR/fset this :fileJDialog (FileJDialog/jnew_0))
        (JR/invoke (JR/fget this :fileJDialog) :jm_addFinishedListener_1 this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageToolJFrame)] (jinit_0 o) o))

    
(defn jm_initComponents_0 [this]
  (let [ l_analysisActionJDialogLayout (volatile! nil)]
        (JR/fset this :analysisActionJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :titleJLabel (JR/jvm-new javax.swing.JLabel))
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
        (JR/fset this :jPanel1 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :mainJMenuBar (JR/jvm-new javax.swing.JMenuBar))
        (JR/fset this :fileJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :openImageJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :processingJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :analyzeJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :generateSpriteSplitterMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :generateRotationMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :generateMirrorSpriteMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :generateRotationSpriteJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :createStripImageJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :mirrorJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :scaleImagesJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :canvasImagesJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :createIconImagesJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/invoke (JR/fget this :analysisActionJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 350 250))
        (JR/invoke (JR/fget this :titleJLabel) :jm_setText_1 "              Color At Action Options            ")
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
        (vreset! l_analysisActionJDialogLayout (JR/new-converted "org.jdesktop.layout.GroupLayout" (JR/invoke (JR/fget this :analysisActionJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :analysisActionJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_analysisActionJDialogLayout)
        (JR/invoke @l_analysisActionJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createSequentialGroup_0) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/fget this :blueJLabel)) :jm_add_1 (JR/fget this :greenJLabel)) :jm_add_1 (JR/fget this :redJLabel)) :jm_add_1 (JR/fget this :colorRangeJLabel))) :jm_add_3 29 29 29) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_5 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING") (JR/fget this :minJLabel) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") 58 java.lang.Short/MAX_VALUE) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING") false) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/fget this :minBlueJTextField)) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/fget this :minGreenJTextField)) :jm_add_5 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/fget this :minRedJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") 42 java.lang.Short/MAX_VALUE) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/fget this :okJButton)))) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING")) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createSequentialGroup_0) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING") false) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/fget this :maxRedJTextField)) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createSequentialGroup_0) :jm_add_3 1 1 1) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/fget this :maxBlueJTextField)) :jm_add_4 (JR/fget this :maxGreenJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") 43 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE"))))) :jm_addPreferredGap_3 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED") 17 java.lang.Short/MAX_VALUE)) :jm_add_5 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING") (JR/fget this :maxJLabel) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") 61 java.lang.Short/MAX_VALUE)) :jm_addContainerGap_0)) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING") (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createSequentialGroup_0) :jm_add_1 (JR/fget this :titleJLabel)) :jm_add_3 25 25 25)))))
        (JR/invoke @l_analysisActionJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createSequentialGroup_0) :jm_add_1 (JR/fget this :titleJLabel)) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "BASELINE")) :jm_add_1 (JR/fget this :minJLabel)) :jm_add_1 (JR/fget this :colorRangeJLabel)) :jm_add_1 (JR/fget this :maxJLabel))) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING")) :jm_add_1 (JR/fget this :redJLabel)) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "BASELINE")) :jm_add_4 (JR/fget this :minRedJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_add_4 (JR/fget this :maxRedJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")))) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING")) :jm_add_1 (JR/fget this :greenJLabel)) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "BASELINE")) :jm_add_4 (JR/fget this :minGreenJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_add_4 (JR/fget this :maxGreenJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")))) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING")) :jm_add_1 (JR/fget this :blueJLabel)) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_analysisActionJDialogLayout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "BASELINE")) :jm_add_4 (JR/fget this :minBlueJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_add_4 (JR/fget this :maxBlueJTextField) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")))) :jm_add_3 16 16 16) :jm_add_1 (JR/fget this :okJButton)) :jm_addContainerGap_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE)))
        (JR/invoke this :jm_setDefaultCloseOperation_1 javax.swing.WindowConstants/EXIT_ON_CLOSE)
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/fget this :jPanel1))
        (JR/invoke (JR/fget this :fileJMenu) :jm_setText_1 "File")
        (JR/invoke (JR/fget this :fileJMenu) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_fileJMenuActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :openImageJMenuItem) :jm_setText_1 "Open")
        (JR/invoke (JR/fget this :openImageJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_openImageJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :fileJMenu) :jm_add_1 (JR/fget this :openImageJMenuItem))
        (JR/invoke (JR/fget this :mainJMenuBar) :jm_add_1 (JR/fget this :fileJMenu))
        (JR/invoke (JR/fget this :processingJMenu) :jm_setText_1 "Processing")
        (JR/invoke (JR/fget this :processingJMenu) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_processingJMenuActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :analyzeJMenuItem) :jm_setText_1 "Image Analyze")
        (JR/invoke (JR/fget this :analyzeJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_analyzeJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :analyzeJMenuItem))
        (JR/invoke (JR/fget this :generateMirrorSpriteMenuItem) :jm_setText_1 "Mirror Sprite Generator")
        (JR/invoke (JR/fget this :generateMirrorSpriteMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_generateMirrorSpriteMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :generateMirrorSpriteMenuItem))
        (JR/invoke (JR/fget this :generateRotationSpriteJMenuItem) :jm_setText_1 "Rotation Sprite Generator")
        (JR/invoke (JR/fget this :generateRotationSpriteJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_generateRotationSpriteJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :generateRotationSpriteJMenuItem))
        (JR/invoke (JR/fget this :generateSpriteSplitterMenuItem) :jm_setText_1 "Sprite Splitter Generator")
        (JR/invoke (JR/fget this :generateSpriteSplitterMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_generateSpriteSplitterMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :generateSpriteSplitterMenuItem))
        (JR/invoke (JR/fget this :generateRotationMenuItem) :jm_setText_1 "Rotate Image Generator")
        (JR/invoke (JR/fget this :generateRotationMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_generateRotationMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :generateRotationMenuItem))
        (JR/invoke (JR/fget this :createStripImageJMenuItem) :jm_setText_1 "Multi Image Unifier")
        (JR/invoke (JR/fget this :createStripImageJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_createStripImageJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :createStripImageJMenuItem))
        (JR/invoke (JR/fget this :mirrorJMenuItem) :jm_setText_1 "Mirror Image(s)")
        (JR/invoke (JR/fget this :mirrorJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_mirrorJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :mirrorJMenuItem))
        (JR/invoke (JR/fget this :scaleImagesJMenuItem) :jm_setText_1 "Scale Image(s)")
        (JR/invoke (JR/fget this :scaleImagesJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_scaleImagesJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :scaleImagesJMenuItem))
        (JR/invoke (JR/fget this :canvasImagesJMenuItem) :jm_setText_1 "Canvas Image(s)")
        (JR/invoke (JR/fget this :canvasImagesJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_canvasImagesJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :canvasImagesJMenuItem))
        (JR/invoke (JR/fget this :createIconImagesJMenuItem) :jm_setText_1 "Create Icon Image(s)")
        (JR/invoke (JR/fget this :createIconImagesJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_createIconsJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :createIconImagesJMenuItem))
        (JR/invoke (JR/fget this :mainJMenuBar) :jm_add_1 (JR/fget this :processingJMenu))
        (JR/invoke this :jm_setJMenuBar_1 (JR/fget this :mainJMenuBar))
        (JR/invoke this :jm_pack_0)))

    
(defn jm_createStripImageJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_imageUnifierJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_imageUnifierJPanel (ImageUnifierJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_imageUnifierJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_imageUnifierJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "createStripImageJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_createStripImageJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_createStripImageJMenuItemActionPerformed_1)

    
(defn jm_okJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_imageAnalysisResultsArray (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "okJButtonActionPerformed")
            (vreset! l_imageAnalysisResultsArray (JR/invoke (JR/scall 'ImageAnalysis :jm_getInstance_0) :jm_process_2 (JR/invoke (JR/fget this :imageProcessorInput) :jm_getBufferedImageArray_0) (JR/invoke this :jm_getColorRangeInterface_0)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 (ImageAnalysisResultsJPanel/jnew_1 @l_imageAnalysisResultsArray))
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (JR/invoke (JR/fget this :analysisActionJDialog) :jm_setVisible_1 false)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface nil))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "okJButtonActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_okJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_okJButtonActionPerformed_1)

    
(defn jm_processingJMenuActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'ImageToolJFrame :jm_processingJMenuActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_processingJMenuActionPerformed_1)

    
(defn jm_openImageJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "openImageJMenuItemActionPerformed")
            (JR/invoke (JR/fget this :fileJDialog) :jm_setVisible_1 true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "openImageJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_openImageJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_openImageJMenuItemActionPerformed_1)

    
(defn jm_onFiles_1 [this p_files]
  (let [ l_files (volatile! p_files) l_bufferedImageArray (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Reading ") (JR/s (JR/alen @l_files)))) (JR/s " files.")) this "onFiles")
            (java.util.Arrays/sort @l_files (let [] (JR/anon java.util.Comparator this {
                :jm_compare_2 (fn [jthis p_file1 p_file2] (let [ l_file1 (volatile! p_file1) l_file2 (volatile! p_file2) l_fileNameIndexValue1 (volatile! nil) l_fileNameIndexValue2 (volatile! nil)]
                    (vreset! l_fileNameIndexValue1 (JR/invoke jthis :jm_extractIndexNumberIfAnyFromFileName_1 (JR/invoke @l_file1 :jm_getName_0)))
                    (vreset! l_fileNameIndexValue2 (JR/invoke jthis :jm_extractIndexNumberIfAnyFromFileName_1 (JR/invoke @l_file2 :jm_getName_0)))
                    (int (JR/unchecked-subtract @l_fileNameIndexValue1 @l_fileNameIndexValue2))))
                :jm_extractIndexNumberIfAnyFromFileName_1 (fn [jthis p_name] (let [ l_name (volatile! p_name) l_i (volatile! nil) l_start (volatile! nil) l_end (volatile! nil) l_number (volatile! nil) l_e (volatile! nil)]
                    (vreset! l_i 0)
                    (try (do
                        (vreset! l_start (int (JR/unchecked-add (JR/invoke @l_name :jm_lastIndexOf_1 \_) 1)))
                        (vreset! l_end (JR/invoke @l_name :jm_lastIndexOf_1 \.))
                        (vreset! l_number (JR/invoke @l_name :jm_substring_2 @l_start @l_end))
                        (vreset! l_i (java.lang.Integer/parseInt @l_number)))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        (vreset! l_i 0)) :else (throw jt)))))
                    @l_i))} [])))
            (vreset! l_bufferedImageArray (JR/anew "Object" 1 (JR/alen @l_files)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_files)) (do (JR/vinc l_index 1 :int false))
                (JR/aset* @l_bufferedImageArray @l_index (javax.imageio.ImageIO/read (JR/aget* @l_files @l_index)))
                (if (nil? (JR/aget* @l_bufferedImageArray @l_index))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Unable to read file: ") (JR/s (JR/invoke (JR/aget* @l_files @l_index) :jm_getPath_0)))))))))
            (JR/fset this :imageProcessorInput (ImageProcessorInput/jnew_2 @l_files @l_bufferedImageArray))
            (JR/invoke (JR/fget this :fileJDialog) :jm_setVisible_1 false)
            (if (some? (ImageToolJFrame/jstatic_imageProcessorInputCompositeInterface))
                (do
                (JR/invoke (ImageToolJFrame/jstatic_imageProcessorInputCompositeInterface) :jm_setImageProcessorInput_1 (JR/fget this :imageProcessorInput)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onFiles" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_onFiles_1 "[Ljava/io/File;" 'jm_onFiles_1)

    
(defn jm_fileJMenuActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'ImageToolJFrame :jm_fileJMenuActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_fileJMenuActionPerformed_1)

    
(defn jm_analyzeJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "analyzeJMenuItemActionPerformed")
            (JR/invoke (JR/fget this :analysisActionJDialog) :jm_setVisible_1 true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "analyzeJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_analyzeJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_analyzeJMenuItemActionPerformed_1)

    
(defn jm_generateRotationSpriteJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_spriteImageJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "generateRotationSpriteJMenuItemActionPerformed")
            (vreset! l_spriteImageJPanel (RotationSpriteImageJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_spriteImageJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_spriteImageJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateRotationSpriteJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_generateRotationSpriteJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_generateRotationSpriteJMenuItemActionPerformed_1)

    
(defn jm_generateSpriteSplitterMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_imageJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "generateRotationSpriteJMenuItemActionPerformed")
            (vreset! l_imageJPanel (SpriteSplitterImageJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_imageJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_imageJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateRotationMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_generateSpriteSplitterMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_generateSpriteSplitterMenuItemActionPerformed_1)

    
(defn jm_generateRotationMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_rotationImageJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "generateRotationSpriteJMenuItemActionPerformed")
            (vreset! l_rotationImageJPanel (RotationImageJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_rotationImageJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_rotationImageJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateRotationMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_generateRotationMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_generateRotationMenuItemActionPerformed_1)

    
(defn jm_scaleImagesJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_resizeImageJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "scaleImagesJMenuItemActionPerformed")
            (vreset! l_resizeImageJPanel (ResizeImageJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_resizeImageJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_resizeImageJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "scaleImagesJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_scaleImagesJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_scaleImagesJMenuItemActionPerformed_1)

    
(defn jm_createIconsJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_createIconImagesJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "createIconsJMenuItemActionPerformed")
            (vreset! l_createIconImagesJPanel (CreateIconImagesJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_createIconImagesJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_createIconImagesJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "scaleImagesJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_createIconsJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_createIconsJMenuItemActionPerformed_1)

    
(defn jm_canvasImagesJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_resizeImageJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "canvasImagesJMenuItemActionPerformed")
            (vreset! l_resizeImageJPanel (CanvasImageJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_resizeImageJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_resizeImageJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "scaleImagesJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_canvasImagesJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_canvasImagesJMenuItemActionPerformed_1)

    
(defn jm_generateMirrorSpriteMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_spriteImageJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "generateMirrorSpriteJMenuItemActionPerformed")
            (vreset! l_spriteImageJPanel (MirrorSpriteImageJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_spriteImageJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_spriteImageJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateMirrorSpriteJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_generateMirrorSpriteMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_generateMirrorSpriteMenuItemActionPerformed_1)

    
(defn jm_mirrorJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_mirrorImageJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "generateMirrorJMenuItemActionPerformed")
            (vreset! l_mirrorImageJPanel (MirrorImageJPanel/jnew_1 (JR/fget this :imageProcessorInput)))
            (JR/invoke (JR/fget this :jPanel1) :jm_removeAll_0)
            (JR/invoke (JR/fget this :jPanel1) :jm_add_1 @l_mirrorImageJPanel)
            (JR/invoke (JR/fget this :jPanel1) :jm_updateUI_0)
            (ImageToolJFrame/jstatic_set_imageProcessorInputCompositeInterface @l_mirrorImageJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateMirrorJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'ImageToolJFrame :jm_mirrorJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_mirrorJMenuItemActionPerformed_1)

    
(defn jm_getColorRangeInterface_0 [this]
  (let [ l_colorRangeInterface (volatile! nil)]
        (vreset! l_colorRangeInterface (ColorRange/jnew_0))
        (JR/invoke @l_colorRangeInterface :jm_setMinRed_1 (JR/invoke (long (JR/invoke (JR/invoke this :jm_getMinRedJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMaxRed_1 (JR/invoke (long (JR/invoke (JR/invoke this :jm_getMaxRedJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMinGreen_1 (JR/invoke (long (JR/invoke (JR/invoke this :jm_getMinGreenJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMaxGreen_1 (JR/invoke (long (JR/invoke (JR/invoke this :jm_getMaxGreenJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMinBlue_1 (JR/invoke (long (JR/invoke (JR/invoke this :jm_getMinBlueJTextField_0) :jm_getText_0)) :jm_intValue_0))
        (JR/invoke @l_colorRangeInterface :jm_setMaxBlue_1 (JR/invoke (long (JR/invoke (JR/invoke this :jm_getMaxBlueJTextField_0) :jm_getText_0)) :jm_intValue_0))
        @l_colorRangeInterface))

    
(defn jm_getMaxBlueJTextField_0 [this]
  (let []
        (JR/fget this :maxBlueJTextField)))

    
(defn jm_setMaxBlueJTextField_1 [this p_maxBlueJTextField]
  (let [ l_maxBlueJTextField (volatile! p_maxBlueJTextField)]
        (JR/fset this :maxBlueJTextField (JR/fget this :maxBlueJTextField))))
(JR/signature 'ImageToolJFrame :jm_setMaxBlueJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMaxBlueJTextField_1)

    
(defn jm_getMaxGreenJTextField_0 [this]
  (let []
        (JR/fget this :maxGreenJTextField)))

    
(defn jm_setMaxGreenJTextField_1 [this p_maxGreenJTextField]
  (let [ l_maxGreenJTextField (volatile! p_maxGreenJTextField)]
        (JR/fset this :maxGreenJTextField (JR/fget this :maxGreenJTextField))))
(JR/signature 'ImageToolJFrame :jm_setMaxGreenJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMaxGreenJTextField_1)

    
(defn jm_getMaxRedJTextField_0 [this]
  (let []
        (JR/fget this :maxRedJTextField)))

    
(defn jm_setMaxRedJTextField_1 [this p_maxRedJTextField]
  (let [ l_maxRedJTextField (volatile! p_maxRedJTextField)]
        (JR/fset this :maxRedJTextField (JR/fget this :maxRedJTextField))))
(JR/signature 'ImageToolJFrame :jm_setMaxRedJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMaxRedJTextField_1)

    
(defn jm_getMinBlueJTextField_0 [this]
  (let []
        (JR/fget this :minBlueJTextField)))

    
(defn jm_setMinBlueJTextField_1 [this p_minBlueJTextField]
  (let [ l_minBlueJTextField (volatile! p_minBlueJTextField)]
        (JR/fset this :minBlueJTextField (JR/fget this :minBlueJTextField))))
(JR/signature 'ImageToolJFrame :jm_setMinBlueJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMinBlueJTextField_1)

    
(defn jm_getMinGreenJTextField_0 [this]
  (let []
        (JR/fget this :minGreenJTextField)))

    
(defn jm_setMinGreenJTextField_1 [this p_minGreenJTextField]
  (let [ l_minGreenJTextField (volatile! p_minGreenJTextField)]
        (JR/fset this :minGreenJTextField (JR/fget this :minGreenJTextField))))
(JR/signature 'ImageToolJFrame :jm_setMinGreenJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMinGreenJTextField_1)

    
(defn jm_getMinRedJTextField_0 [this]
  (let []
        (JR/fget this :minRedJTextField)))

    
(defn jm_setMinRedJTextField_1 [this p_minRedJTextField]
  (let [ l_minRedJTextField (volatile! p_minRedJTextField)]
        (JR/fset this :minRedJTextField (JR/fget this :minRedJTextField))))
(JR/signature 'ImageToolJFrame :jm_setMinRedJTextField_1 "Ljavax/swing/JTextField;" 'jm_setMinRedJTextField_1)



