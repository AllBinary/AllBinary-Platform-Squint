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
;; package org.allbinary.graphics.j2me

(ns MyFrame (:require-macros [JR]))

(JR/register 'MyFrame 'javax.swing.JFrame '[FileJDialogListenerInterface HashMapJDialogListenerInterface java.awt.event.KeyListener])

(def jsv_MAXWORKAREAS (atom 0))
(def jsv_numberOfWorkAreas (atom 0))
(def jsv_PATH (atom nil))
(def jsv_SAVE_PATH (atom nil))
(def jsv_TEMPLATE_EXPORT_PATH (atom nil))
(def jsv_statusJLabel (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAXWORKAREAS [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXWORKAREAS)
(defn jstatic_set_MAXWORKAREAS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXWORKAREAS v))
(defn jstatic_numberOfWorkAreas [] (JR/ensure-init jclinit-state jclinit) @jsv_numberOfWorkAreas)
(defn jstatic_set_numberOfWorkAreas [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_numberOfWorkAreas v))
(defn jstatic_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_PATH)
(defn jstatic_set_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PATH v))
(defn jstatic_SAVE_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_SAVE_PATH)
(defn jstatic_set_SAVE_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SAVE_PATH v))
(defn jstatic_TEMPLATE_EXPORT_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_TEMPLATE_EXPORT_PATH)
(defn jstatic_set_TEMPLATE_EXPORT_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TEMPLATE_EXPORT_PATH v))
(defn jstatic_statusJLabel [] (JR/ensure-init jclinit-state jclinit) @jsv_statusJLabel)
(defn jstatic_set_statusJLabel [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_statusJLabel v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAXWORKAREAS 10)
    (reset! jsv_numberOfWorkAreas 0)
    (reset! jsv_PATH "G:/mnt/bc/mydev/work/graphics/AllBinaryGraphicsJavaApplication")
    (reset! jsv_SAVE_PATH (str (JR/s (MyFrame/jstatic_PATH)) (JR/s "/save")))
    (reset! jsv_TEMPLATE_EXPORT_PATH (str (JR/s (MyFrame/jstatic_PATH)) (JR/s "/templates/export")))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :guiLog nil)
  (JR/fdefault this :xslHelper nil)
  (JR/fdefault this :JAVA_TEMPLATE nil)
  (JR/fdefault this :SAVEEXTENSION nil)
  (JR/fdefault this :JAVAEXTENSION nil)
  (JR/fdefault this :fileJDialog nil)
  (JR/fdefault this :rotateJDialog nil)
  (JR/fdefault this :animateJButton nil)
  (JR/fdefault this :autoDamageJMenuItem nil)
  (JR/fdefault this :autoExplodeJMenuItem nil)
  (JR/fdefault this :autoGrowJMenuItem nil)
  (JR/fdefault this :autoRotateGenerationJMenuItem nil)
  (JR/fdefault this :autoSheildMenuItem nil)
  (JR/fdefault this :autoShrinkJMenuItem nil)
  (JR/fdefault this :centerJMenuItem nil)
  (JR/fdefault this :copyJMenuItem1 nil)
  (JR/fdefault this :exitJMenuItem nil)
  (JR/fdefault this :explodeAllJMenuItem nil)
  (JR/fdefault this :exportJMenuItem1 nil)
  (JR/fdefault this :fileJMenu nil)
  (JR/fdefault this :frameJMenu nil)
  (JR/fdefault this :generateJMenu nil)
  (JR/fdefault this :insertAfterJMenuItem nil)
  (JR/fdefault this :insertBeforeJMenuItem nil)
  (JR/fdefault this :jButton1 nil)
  (JR/fdefault this :jButton2 nil)
  (JR/fdefault this :jButton3 nil)
  (JR/fdefault this :jButton4 nil)
  (JR/fdefault this :jButton41 nil)
  (JR/fdefault this :jButton5 nil)
  (JR/fdefault this :jMenu1 nil)
  (JR/fdefault this :jMenuItem1 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :jTabbedPane nil)
  (JR/fdefault this :jToolBar1 nil)
  (JR/fdefault this :mainJPanel nil)
  (JR/fdefault this :menuJMenuBar nil)
  (JR/fdefault this :newJMenuItem nil)
  (JR/fdefault this :nextFrameJMenuItem nil)
  (JR/fdefault this :objectJMenu nil)
  (JR/fdefault this :openJButton nil)
  (JR/fdefault this :openJMenuItem nil)
  (JR/fdefault this :playJButton nil)
  (JR/fdefault this :previousFrameJMenuItem nil)
  (JR/fdefault this :removeJMenuItem nil)
  (JR/fdefault this :saveAsJMenuItem nil)
  (JR/fdefault this :saveJButton nil)
  (JR/fdefault this :saveJMenuItem nil)
  (JR/fdefault this :statusJPanel nil)
  (JR/fdefault this :stopJjButton nil)
  (JR/fdefault this :viewJMenu nil)
  (JR/fdefault this :zoomInJMenuItem nil)
  (JR/fdefault this :zoomOutJMenuItem nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :guiLog (JR/scall 'GuiLog :jm_getInstance_0))
    (JR/fset this :xslHelper (JR/scall 'XslHelper :jm_getInstance_0))
    (JR/fset this :JAVA_TEMPLATE "svgExport.xsl")
    (JR/fset this :SAVEEXTENSION ".gxml")
    (JR/fset this :JAVAEXTENSION ".javax")
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JFrame []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/invoke this :jm_setSize_1 (JR/jvm-new java.awt.Dimension 550 400))
        (JR/invoke (JR/fget this :mainJPanel) :jm_setSize_1 (JR/jvm-new java.awt.Dimension 550 400))
        (JR/invoke (JR/fget this :jTabbedPane) :jm_setSize_1 (JR/jvm-new java.awt.Dimension 550 400))
        (JR/fset this :fileJDialog (FileJDialog/jnew_0))
        (JR/invoke (JR/fget this :fileJDialog) :jm_addFinishedListener_1 this)
        (JR/fset this :rotateJDialog (RotateJDialog/jnew_2 this false)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MyFrame)] (jinit_0 o) o))

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :jToolBar1 (JR/jvm-new javax.swing.JToolBar))
        (JR/fset this :jButton2 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :saveJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jButton1 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :openJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jButton3 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jButton4 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jButton41 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jButton5 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :animateJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :playJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :stopJjButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jPanel1 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :mainJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :jTabbedPane (JR/jvm-new javax.swing.JTabbedPane))
        (JR/fset this :statusJPanel (JR/jvm-new javax.swing.JPanel))
        (MyFrame/jstatic_set_statusJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :menuJMenuBar (JR/jvm-new javax.swing.JMenuBar))
        (JR/fset this :fileJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :newJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :openJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :saveJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :saveAsJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :exportJMenuItem1 (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :exitJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :viewJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :zoomInJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :zoomOutJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :objectJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :explodeAllJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :frameJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :previousFrameJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :nextFrameJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :removeJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :copyJMenuItem1 (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :insertAfterJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :insertBeforeJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :generateJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :centerJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :autoDamageJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :autoExplodeJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :autoGrowJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :jMenuItem1 (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :autoRotateGenerationJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :autoSheildMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :autoShrinkJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :jMenu1 (JR/jvm-new javax.swing.JMenu))
        (JR/invoke this :jm_addWindowListener_1 (let [] (JR/anon java.awt.event.WindowAdapter this {
            :jm_windowClosing_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_exitForm_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jButton2) :jm_setText_1 "New")
        (JR/invoke (JR/fget this :jButton2) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jButton2ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :jButton2))
        (JR/invoke (JR/fget this :saveJButton) :jm_setText_1 "Save")
        (JR/invoke (JR/fget this :saveJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_saveJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :saveJButton))
        (JR/invoke (JR/fget this :jButton1) :jm_setText_1 "Export")
        (JR/invoke (JR/fget this :jButton1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jButton1ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :jButton1))
        (JR/invoke (JR/fget this :openJButton) :jm_setText_1 "Open")
        (JR/invoke (JR/fget this :openJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_openJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :openJButton))
        (JR/invoke (JR/fget this :jButton3) :jm_setText_1 "Copy")
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :jButton3))
        (JR/invoke (JR/fget this :jButton4) :jm_setText_1 "Insert Before")
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :jButton4))
        (JR/invoke (JR/fget this :jButton41) :jm_setText_1 "Insert After")
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :jButton41))
        (JR/invoke (JR/fget this :jButton5) :jm_setText_1 "Delete")
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :jButton5))
        (JR/invoke (JR/fget this :animateJButton) :jm_setText_1 "AnimateEdit")
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :animateJButton))
        (JR/invoke (JR/fget this :playJButton) :jm_setText_1 "Play")
        (JR/invoke (JR/fget this :playJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_playJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :playJButton))
        (JR/invoke (JR/fget this :stopJjButton) :jm_setText_1 "Stop")
        (JR/invoke (JR/fget this :stopJjButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_stopJjButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jToolBar1) :jm_add_1 (JR/fget this :stopJjButton))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_2 (JR/fget this :jToolBar1) java.awt.BorderLayout/NORTH)
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (JR/fget this :mainJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (JR/fget this :jTabbedPane) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 550 400))
        (JR/invoke (JR/fget this :jTabbedPane) :jm_addChangeListener_1 (let [] (JR/anon javax.swing.event.ChangeListener this {
            :jm_stateChanged_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jTabbedPaneStateChanged_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :mainJPanel) :jm_add_1 (JR/fget this :jTabbedPane))
        (JR/invoke (JR/fget this :jPanel1) :jm_add_1 (JR/fget this :mainJPanel))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_2 (JR/fget this :jPanel1) java.awt.BorderLayout/CENTER)
        (JR/invoke (JR/fget this :statusJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (MyFrame/jstatic_statusJLabel) :jm_setText_1 "Status Bar")
        (JR/invoke (JR/fget this :statusJPanel) :jm_add_1 (MyFrame/jstatic_statusJLabel))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_2 (JR/fget this :statusJPanel) java.awt.BorderLayout/SOUTH)
        (JR/invoke (JR/fget this :fileJMenu) :jm_setText_1 "File")
        (JR/invoke (JR/fget this :fileJMenu) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_fileJMenuActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :newJMenuItem) :jm_setText_1 "New")
        (JR/invoke (JR/fget this :newJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_newJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :fileJMenu) :jm_add_1 (JR/fget this :newJMenuItem))
        (JR/invoke (JR/fget this :openJMenuItem) :jm_setText_1 "Open")
        (JR/invoke (JR/fget this :openJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_openJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :fileJMenu) :jm_add_1 (JR/fget this :openJMenuItem))
        (JR/invoke (JR/fget this :saveJMenuItem) :jm_setText_1 "Save")
        (JR/invoke (JR/fget this :saveJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_saveJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :fileJMenu) :jm_add_1 (JR/fget this :saveJMenuItem))
        (JR/invoke (JR/fget this :saveAsJMenuItem) :jm_setText_1 "SaveAs")
        (JR/invoke (JR/fget this :fileJMenu) :jm_add_1 (JR/fget this :saveAsJMenuItem))
        (JR/invoke (JR/fget this :exportJMenuItem1) :jm_setText_1 "Export")
        (JR/invoke (JR/fget this :exportJMenuItem1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_exportJMenuItem1ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :fileJMenu) :jm_add_1 (JR/fget this :exportJMenuItem1))
        (JR/invoke (JR/fget this :exitJMenuItem) :jm_setText_1 "Exit")
        (JR/invoke (JR/fget this :exitJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_exitJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :fileJMenu) :jm_add_1 (JR/fget this :exitJMenuItem))
        (JR/invoke (JR/fget this :menuJMenuBar) :jm_add_1 (JR/fget this :fileJMenu))
        (JR/invoke (JR/fget this :viewJMenu) :jm_setText_1 "View")
        (JR/invoke (JR/fget this :zoomInJMenuItem) :jm_setText_1 "Zoom In")
        (JR/invoke (JR/fget this :zoomInJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_zoomInJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :viewJMenu) :jm_add_1 (JR/fget this :zoomInJMenuItem))
        (JR/invoke (JR/fget this :zoomOutJMenuItem) :jm_setText_1 "Zoom Out")
        (JR/invoke (JR/fget this :zoomOutJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_zoomOutJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :viewJMenu) :jm_add_1 (JR/fget this :zoomOutJMenuItem))
        (JR/invoke (JR/fget this :menuJMenuBar) :jm_add_1 (JR/fget this :viewJMenu))
        (JR/invoke (JR/fget this :objectJMenu) :jm_setText_1 "Objects")
        (JR/invoke (JR/fget this :explodeAllJMenuItem) :jm_setText_1 "Explode All")
        (JR/invoke (JR/fget this :explodeAllJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_explodeAllJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :objectJMenu) :jm_add_1 (JR/fget this :explodeAllJMenuItem))
        (JR/invoke (JR/fget this :menuJMenuBar) :jm_add_1 (JR/fget this :objectJMenu))
        (JR/invoke (JR/fget this :frameJMenu) :jm_setText_1 "Frame")
        (JR/invoke (JR/fget this :frameJMenu) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_frameJMenuActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :previousFrameJMenuItem) :jm_setText_1 "Previous")
        (JR/invoke (JR/fget this :frameJMenu) :jm_add_1 (JR/fget this :previousFrameJMenuItem))
        (JR/invoke (JR/fget this :nextFrameJMenuItem) :jm_setText_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :NEXT))
        (JR/invoke (JR/fget this :frameJMenu) :jm_add_1 (JR/fget this :nextFrameJMenuItem))
        (JR/invoke (JR/fget this :removeJMenuItem) :jm_setText_1 "Remove")
        (JR/invoke (JR/fget this :frameJMenu) :jm_add_1 (JR/fget this :removeJMenuItem))
        (JR/invoke (JR/fget this :copyJMenuItem1) :jm_setText_1 "Copy")
        (JR/invoke (JR/fget this :frameJMenu) :jm_add_1 (JR/fget this :copyJMenuItem1))
        (JR/invoke (JR/fget this :insertAfterJMenuItem) :jm_setText_1 "Ins After")
        (JR/invoke (JR/fget this :frameJMenu) :jm_add_1 (JR/fget this :insertAfterJMenuItem))
        (JR/invoke (JR/fget this :insertBeforeJMenuItem) :jm_setText_1 "Ins Before")
        (JR/invoke (JR/fget this :frameJMenu) :jm_add_1 (JR/fget this :insertBeforeJMenuItem))
        (JR/invoke (JR/fget this :menuJMenuBar) :jm_add_1 (JR/fget this :frameJMenu))
        (JR/invoke (JR/fget this :generateJMenu) :jm_setText_1 "Generate")
        (JR/invoke (JR/fget this :centerJMenuItem) :jm_setText_1 "Center")
        (JR/invoke (JR/fget this :centerJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_centerJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :centerJMenuItem))
        (JR/invoke (JR/fget this :autoDamageJMenuItem) :jm_setText_1 "Damage")
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :autoDamageJMenuItem))
        (JR/invoke (JR/fget this :autoExplodeJMenuItem) :jm_setText_1 "Explode")
        (JR/invoke (JR/fget this :autoExplodeJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_autoExplodeJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :autoExplodeJMenuItem))
        (JR/invoke (JR/fget this :autoGrowJMenuItem) :jm_setText_1 "Grow")
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :autoGrowJMenuItem))
        (JR/invoke (JR/fget this :jMenuItem1) :jm_setText_1 "Mirror")
        (JR/invoke (JR/fget this :jMenuItem1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jMenuItem1ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :jMenuItem1))
        (JR/invoke (JR/fget this :autoRotateGenerationJMenuItem) :jm_setText_1 "Rotate")
        (JR/invoke (JR/fget this :autoRotateGenerationJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_autoRotateGenerationJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :autoRotateGenerationJMenuItem))
        (JR/invoke (JR/fget this :autoSheildMenuItem) :jm_setText_1 "Shield")
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :autoSheildMenuItem))
        (JR/invoke (JR/fget this :autoShrinkJMenuItem) :jm_setText_1 "Shrink")
        (JR/invoke (JR/fget this :generateJMenu) :jm_add_1 (JR/fget this :autoShrinkJMenuItem))
        (JR/invoke (JR/fget this :menuJMenuBar) :jm_add_1 (JR/fget this :generateJMenu))
        (JR/invoke (JR/fget this :jMenu1) :jm_setText_1 "Help")
        (JR/invoke (JR/fget this :menuJMenuBar) :jm_add_1 (JR/fget this :jMenu1))
        (JR/invoke this :jm_setJMenuBar_1 (JR/fget this :menuJMenuBar))
        (JR/invoke this :jm_pack_0)))

    
(defn jm_explodeAllJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/scall 'MyCanvasEventService :jm_fire_1 (MyCanvasEvent/jnew_1 (MyCanvasEventSource/jnew_2 (JR/sget 'MyCanvasEventService "EXPLODE") nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "explodeAllJMenuItemMousePressed" @l_e)) :else (throw jt)))))))
(JR/signature 'MyFrame :jm_explodeAllJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_explodeAllJMenuItemMousePressed_1)

    
(defn jm_autoExplodeJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/scall 'MyCanvasEventService :jm_fire_1 (MyCanvasEvent/jnew_1 (MyCanvasEventSource/jnew_2 (JR/sget 'MyCanvasEventService "AUTOEXPLODE") nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "autoExplodeJMenuItemMousePressed" @l_e)) :else (throw jt)))))))
(JR/signature 'MyFrame :jm_autoExplodeJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_autoExplodeJMenuItemMousePressed_1)

    
(defn jm_stopJjButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/invoke this :jm_getSelectedWorkArea_0) :jm_stop_0)))
(JR/signature 'MyFrame :jm_stopJjButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_stopJjButtonMousePressed_1)

    
(defn jm_playJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/invoke this :jm_getSelectedWorkArea_0) :jm_play_0)))
(JR/signature 'MyFrame :jm_playJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_playJButtonMousePressed_1)

    
(defn jm_autoRotateGenerationJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/fget this :rotateJDialog) :jm_setVisible_1 true)))
(JR/signature 'MyFrame :jm_autoRotateGenerationJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_autoRotateGenerationJMenuItemMousePressed_1)

    
(defn jm_zoomOutJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/invoke this :jm_getSelectedWorkArea_0) :jm_changeZoom_1 (int (JR/unchecked-negate (JR/c2i 1))))))
(JR/signature 'MyFrame :jm_zoomOutJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_zoomOutJMenuItemMousePressed_1)

    
(defn jm_zoomInJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/invoke this :jm_getSelectedWorkArea_0) :jm_changeZoom_1 1)))
(JR/signature 'MyFrame :jm_zoomInJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_zoomInJMenuItemMousePressed_1)

    
(defn jm_openJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_openGraphics_0)))
(JR/signature 'MyFrame :jm_openJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_openJMenuItemActionPerformed_1)

    
(defn jm_exportJMenuItem1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_export_0)))
(JR/signature 'MyFrame :jm_exportJMenuItem1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_exportJMenuItem1ActionPerformed_1)

    
(defn jm_saveJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_save_0)))
(JR/signature 'MyFrame :jm_saveJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_saveJMenuItemMousePressed_1)

    
(defn jm_jTabbedPaneStateChanged_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_updateSelectedWorkArea_0)))
(JR/signature 'MyFrame :jm_jTabbedPaneStateChanged_1 "Ljavax/swing/event/ChangeEvent;" 'jm_jTabbedPaneStateChanged_1)

    
(defn jm_frameJMenuActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'MyFrame :jm_frameJMenuActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_frameJMenuActionPerformed_1)

    
(defn jm_exitJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (java.lang.System/exit 0)))
(JR/signature 'MyFrame :jm_exitJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_exitJMenuItemActionPerformed_1)

    
(defn jm_newJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_newGraphics_0)))
(JR/signature 'MyFrame :jm_newJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_newJMenuItemActionPerformed_1)

    
(defn jm_fileJMenuActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'MyFrame :jm_fileJMenuActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_fileJMenuActionPerformed_1)

    
(defn jm_exitForm_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (java.lang.System/exit 0)))
(JR/signature 'MyFrame :jm_exitForm_1 "Ljava/awt/event/WindowEvent;" 'jm_exitForm_1)

    
(defn jm_openJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_openGraphics_0)))
(JR/signature 'MyFrame :jm_openJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_openJButtonActionPerformed_1)

    
(defn jm_jButton2ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_newGraphics_0)))
(JR/signature 'MyFrame :jm_jButton2ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jButton2ActionPerformed_1)

    
(defn jm_centerJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/scall 'MyCanvasEventService :jm_fire_1 (MyCanvasEvent/jnew_1 (MyCanvasEventSource/jnew_2 (JR/sget 'MyCanvasEventService "CENTER") nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "centerJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'MyFrame :jm_centerJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_centerJMenuItemActionPerformed_1)

    
(defn jm_saveJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_save_0)))
(JR/signature 'MyFrame :jm_saveJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_saveJButtonActionPerformed_1)

    
(defn jm_jButton1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_export_0)))
(JR/signature 'MyFrame :jm_jButton1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jButton1ActionPerformed_1)

    
(defn jm_jMenuItem1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/invoke this :jm_getSelectedWorkArea_0) :jm_autoMirror_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "centerJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'MyFrame :jm_jMenuItem1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jMenuItem1ActionPerformed_1)

    
(defn jm_onFiles_1 [this p_files]
  (let [ l_files (volatile! p_files) l_document (volatile! nil) l_workAreaJPanel (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Reading: ") (JR/s @l_files)) this "onFiles")
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_files)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_document (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_createDocument_1 (JR/aget* @l_files @l_index)))
                (vreset! l_workAreaJPanel (WorkAreaJPanel/jnew_2 (WorkAreaDom/jnew_1 @l_document) (JR/invoke this :jm_getSize_0)))
                (JR/invoke @l_workAreaJPanel :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
                (JR/invoke this :jm_add_1 @l_workAreaJPanel)))
            (JR/invoke (JR/fget this :fileJDialog) :jm_setVisible_1 false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onFiles" @l_e)) :else (throw jt)))))))
(JR/signature 'MyFrame :jm_onFiles_1 "[Ljava/io/File;" 'jm_onFiles_1)

    
(defn jm_newGraphics_0 [this]
  (let [ l_newName (volatile! nil) l_dim (volatile! nil) l_newDialog (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_newName (str (JR/s "graphic") (JR/s (MyFrame/jstatic_numberOfWorkAreas))))
            (vreset! l_dim (JR/invoke this :jm_getSize_0))
            (vreset! l_newDialog (NewWorkAreaJDialog/jnew_4 this false @l_dim @l_newName)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "MENUEVENT"))
                (do
                (JR/invoke (JR/fget this :guiLog) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "newJMenuItemActionPerformed" @l_e)))) :else (throw jt)))))))

    
(defn jm_openGraphics_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "openImageJMenuItemActionPerformed")
            (JR/invoke (JR/fget this :fileJDialog) :jm_setVisible_1 true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "MENUEVENT"))
                (do
                (JR/invoke (JR/fget this :guiLog) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "open" @l_e)))) :else (throw jt)))))))

    
(defn jm_export_0 [this]
  (let [ l_workAreaJPanel (volatile! nil) l_file (volatile! nil) l_document (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_workAreaJPanel (JR/invoke (JR/fget this :jTabbedPane) :jm_getSelectedComponent_0))
            (vreset! l_file (JR/jvm-new java.io.File (str (JR/s (str (JR/s (str (JR/s (MyFrame/jstatic_SAVE_PATH)) (JR/s "/"))) (JR/s (JR/invoke @l_workAreaJPanel :jm_getName_0)))) (JR/s (JR/fget this :JAVAEXTENSION)))))
            (vreset! l_document (JR/invoke @l_workAreaJPanel :jm_toDocument_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Export: ") (JR/s (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_toString_1 @l_document))) this "exportJMenuItem1ActionPerformed")
            (JR/invoke (JR/fget this :xslHelper) :jm_export_3 @l_file (str (JR/s (str (JR/s (MyFrame/jstatic_TEMPLATE_EXPORT_PATH)) (JR/s "/"))) (JR/s (JR/fget this :JAVA_TEMPLATE))) @l_document))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "MENUEVENT"))
                (do
                (JR/invoke (JR/fget this :guiLog) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "export" @l_e)))) :else (throw jt)))))))

    
(defn jm_save_0 [this]
  (let [ l_workAreaJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_workAreaJPanel (JR/invoke (JR/fget this :jTabbedPane) :jm_getSelectedComponent_0))
            (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_save_2 (JR/jvm-new java.io.File (str (JR/s (str (JR/s (str (JR/s (MyFrame/jstatic_SAVE_PATH)) (JR/s "/"))) (JR/s (JR/invoke @l_workAreaJPanel :jm_getName_0)))) (JR/s (JR/fget this :SAVEEXTENSION)))) (JR/invoke @l_workAreaJPanel :jm_toDocument_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "MENUEVENT"))
                (do
                (JR/invoke (JR/fget this :guiLog) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :SAVE) @l_e)))) :else (throw jt)))))))

    
(defn jm_onHashMap_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_angleIncrementInteger (volatile! nil) l_totalRotationInteger (volatile! nil)]
        (vreset! l_angleIncrementInteger (JR/invoke @l_hashMap :jm_get_1 (JR/s 0)))
        (vreset! l_totalRotationInteger (JR/invoke @l_hashMap :jm_get_1 (JR/s 1)))
        (JR/invoke (JR/invoke this :jm_getSelectedWorkArea_0) :jm_autoRotate_2 (JR/invoke @l_angleIncrementInteger :jm_intValue_0) (JR/invoke @l_totalRotationInteger :jm_intValue_0))))
(JR/signature 'MyFrame :jm_onHashMap_1 "Ljava/util/HashMap;" 'jm_onHashMap_1)

    
(defn jm_getSelectedWorkArea_0 [this]
  (let []
        (JR/invoke (JR/fget this :jTabbedPane) :jm_getSelectedComponent_0)))

    
(defn jm_updateSelectedWorkArea_0 [this]
  (let [ l_numberOfTabs (volatile! nil) l_workAreaJPanel (volatile! nil) l_index (volatile! nil)]
        (vreset! l_numberOfTabs (JR/invoke (JR/fget this :jTabbedPane) :jm_getTabCount_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfTabs) (do (JR/vinc l_index 1 :int false))
            (vreset! l_workAreaJPanel (JR/invoke (JR/fget this :jTabbedPane) :jm_getComponentAt_1 @l_index))
            (JR/invoke @l_workAreaJPanel :jm_deselect_0)))
        (vreset! l_workAreaJPanel (JR/invoke (JR/fget this :jTabbedPane) :jm_getSelectedComponent_0))
        (if (some? @l_workAreaJPanel)
            (do
            (JR/invoke @l_workAreaJPanel :jm_select_0)))))

    
(defn jm_add_1 [this p_newCanvasInterface]
  (let [ l_newCanvasInterface (volatile! p_newCanvasInterface) l_animationThread (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/ginc (fn [] (MyFrame/jstatic_numberOfWorkAreas)) (fn [v] (MyFrame/jstatic_set_numberOfWorkAreas v)) 1 :int false)
            (if (== (MyFrame/jstatic_numberOfWorkAreas) (MyFrame/jstatic_MAXWORKAREAS))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception))))
            (JR/invoke (JR/fget this :jTabbedPane) :jm_addTab_2 (JR/invoke @l_newCanvasInterface :jm_getName_0) @l_newCanvasInterface)
            (JR/invoke (JR/fget this :jTabbedPane) :jm_setSelectedComponent_1 @l_newCanvasInterface)
            (vreset! l_animationThread (JR/jvm-new java.lang.Thread @l_newCanvasInterface))
            (JR/invoke @l_animationThread :jm_start_0)
            (JR/invoke this :jm_updateSelectedWorkArea_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "GRAPHICSCREATION"))
                (do
                (JR/invoke (JR/fget this :guiLog) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "addNewCanvas" @l_e)))) :else (throw jt)))))))
(JR/signature 'MyFrame :jm_add_1 "Lorg/allbinary/graphics/j2me/workarea/WorkAreaJPanelInterface;" 'jm_add_1)

    
(defn jm_keyPressed_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        (JR/invoke (JR/invoke this :jm_getSelectedWorkArea_0) :jm_keyPressed_1 @l_keyEvent)))
(JR/signature 'MyFrame :jm_keyPressed_1 "Ljava/awt/event/KeyEvent;" 'jm_keyPressed_1)

    
(defn jm_keyReleased_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'MyFrame :jm_keyReleased_1 "Ljava/awt/event/KeyEvent;" 'jm_keyReleased_1)

    
(defn jm_keyTyped_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'MyFrame :jm_keyTyped_1 "Ljava/awt/event/KeyEvent;" 'jm_keyTyped_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_logUtil (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/scall 'AngleFactory :jm_getInstance_0)
            (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_init_0)
            (JR/invoke (MyFrame/jnew_0) :jm_show_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :EXCEPTION) nil "main" @l_e)) :else (throw jt)))))))



