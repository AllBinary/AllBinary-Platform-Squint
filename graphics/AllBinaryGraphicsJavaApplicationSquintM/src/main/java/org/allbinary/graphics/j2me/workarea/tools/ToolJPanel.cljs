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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns ToolJPanel (:require-macros [JR]))

(JR/register 'ToolJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :arcJButton nil)
  (JR/fdefault this :charJButton nil)
  (JR/fdefault this :colorJList nil)
  (JR/fdefault this :colorJPanel nil)
  (JR/fdefault this :dottedArcJButton nil)
  (JR/fdefault this :dottedFillArcJButton nil)
  (JR/fdefault this :dottedFillRectJButton nil)
  (JR/fdefault this :dottedFillRountRectJButton nil)
  (JR/fdefault this :dottedLineJButton nil)
  (JR/fdefault this :dottedRectButton nil)
  (JR/fdefault this :fillArcJButton nil)
  (JR/fdefault this :fillRectJButton nil)
  (JR/fdefault this :fillRoundRectJButton nil)
  (JR/fdefault this :imageJButton nil)
  (JR/fdefault this :lineJButton nil)
  (JR/fdefault this :rectJButton nil)
  (JR/fdefault this :roundRectJButton nil)
  (JR/fdefault this :stringJButton nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ToolJPanel)] (jinit_0 o) o))

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :lineJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :rectJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :arcJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :stringJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :charJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :roundRectJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :imageJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :fillArcJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :fillRectJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :fillRoundRectJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :dottedLineJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :dottedRectButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :dottedArcJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :dottedFillRectJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :dottedFillArcJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :dottedFillRountRectJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :colorJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :colorJList (JR/jvm-new javax.swing.JList))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 17 1))
        (JR/invoke (JR/fget this :lineJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :lineJButton) :jm_setText_1 (JR/scall 'LinesGraphicItem :jm_getStaticName_0))
        (JR/invoke (JR/fget this :lineJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mouseClicked_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_lineJButtonMouseClicked_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :lineJButton))
        (JR/invoke (JR/fget this :rectJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :rectJButton) :jm_setText_1 "Rect")
        (JR/invoke (JR/fget this :rectJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mouseClicked_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_rectJButtonMouseClicked_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :rectJButton))
        (JR/invoke (JR/fget this :arcJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :arcJButton) :jm_setText_1 "Arc")
        (JR/invoke (JR/fget this :arcJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_arcJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :arcJButton))
        (JR/invoke (JR/fget this :stringJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :stringJButton) :jm_setText_1 "String")
        (JR/invoke (JR/fget this :stringJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_stringJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :stringJButton))
        (JR/invoke (JR/fget this :charJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :charJButton) :jm_setText_1 "Char")
        (JR/invoke (JR/fget this :charJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_charJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :charJButton))
        (JR/invoke (JR/fget this :roundRectJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :roundRectJButton) :jm_setText_1 "Round Rect")
        (JR/invoke (JR/fget this :roundRectJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_roundRectJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :roundRectJButton))
        (JR/invoke (JR/fget this :imageJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :imageJButton) :jm_setText_1 "Image")
        (JR/invoke (JR/fget this :imageJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_imageJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :imageJButton))
        (JR/invoke (JR/fget this :fillArcJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :fillArcJButton) :jm_setText_1 "Fill Arc")
        (JR/invoke (JR/fget this :fillArcJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_fillArcJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :fillArcJButton))
        (JR/invoke (JR/fget this :fillRectJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :fillRectJButton) :jm_setText_1 "Fill Rect")
        (JR/invoke (JR/fget this :fillRectJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_fillRectJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :fillRectJButton))
        (JR/invoke (JR/fget this :fillRoundRectJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :fillRoundRectJButton) :jm_setText_1 "Fill Rnd Rect")
        (JR/invoke (JR/fget this :fillRoundRectJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_fillRoundRectJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :fillRoundRectJButton))
        (JR/invoke (JR/fget this :dottedLineJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :dottedLineJButton) :jm_setText_1 "Dot Line")
        (JR/invoke (JR/fget this :dottedLineJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_dottedLineJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :dottedLineJButton))
        (JR/invoke (JR/fget this :dottedRectButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :dottedRectButton) :jm_setText_1 "Dot Rect")
        (JR/invoke (JR/fget this :dottedRectButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_dottedRectButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :dottedRectButton))
        (JR/invoke (JR/fget this :dottedArcJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :dottedArcJButton) :jm_setText_1 "Dot Arc")
        (JR/invoke (JR/fget this :dottedArcJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_dottedArcJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :dottedArcJButton))
        (JR/invoke (JR/fget this :dottedFillRectJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :dottedFillRectJButton) :jm_setText_1 "Dot Fill Rect")
        (JR/invoke (JR/fget this :dottedFillRectJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_dottedFillRectJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :dottedFillRectJButton))
        (JR/invoke (JR/fget this :dottedFillArcJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :dottedFillArcJButton) :jm_setText_1 "Dot Fill Arc")
        (JR/invoke (JR/fget this :dottedFillArcJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_dottedFillArcJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :dottedFillArcJButton))
        (JR/invoke (JR/fget this :dottedFillRountRectJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :dottedFillRountRectJButton) :jm_setText_1 "Dot Fill Rnd Rect")
        (JR/invoke (JR/fget this :dottedFillRountRectJButton) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_dottedFillRountRectJButtonMousePressed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :dottedFillRountRectJButton))
        (JR/invoke (JR/fget this :colorJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
        (JR/invoke (JR/fget this :colorJPanel) :jm_add_1 (JR/fget this :colorJList))
        (JR/invoke this :jm_add_1 (JR/fget this :colorJPanel))))

    
(defn jm_dottedFillRountRectJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :dottedFillRountRectJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_dottedFillRountRectJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_dottedFillRountRectJButtonMousePressed_1)

    
(defn jm_dottedFillArcJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :dottedFillArcJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_dottedFillArcJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_dottedFillArcJButtonMousePressed_1)

    
(defn jm_dottedFillRectJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :dottedFillRectJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_dottedFillRectJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_dottedFillRectJButtonMousePressed_1)

    
(defn jm_dottedArcJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :dottedArcJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_dottedArcJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_dottedArcJButtonMousePressed_1)

    
(defn jm_dottedRectButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :dottedRectButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_dottedRectButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_dottedRectButtonMousePressed_1)

    
(defn jm_dottedLineJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :dottedLineJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_dottedLineJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_dottedLineJButtonMousePressed_1)

    
(defn jm_fillRoundRectJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :fillRoundRectJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_fillRoundRectJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_fillRoundRectJButtonMousePressed_1)

    
(defn jm_fillRectJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :fillRectJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_fillRectJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_fillRectJButtonMousePressed_1)

    
(defn jm_fillArcJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :fillArcJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_fillArcJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_fillArcJButtonMousePressed_1)

    
(defn jm_imageJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :imageJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_imageJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_imageJButtonMousePressed_1)

    
(defn jm_roundRectJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :roundRectJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_roundRectJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_roundRectJButtonMousePressed_1)

    
(defn jm_charJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :charJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_charJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_charJButtonMousePressed_1)

    
(defn jm_stringJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :stringJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_stringJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_stringJButtonMousePressed_1)

    
(defn jm_arcJButtonMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :arcJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_arcJButtonMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_arcJButtonMousePressed_1)

    
(defn jm_rectJButtonMouseClicked_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :rectJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_rectJButtonMouseClicked_1 "Ljava/awt/event/MouseEvent;" 'jm_rectJButtonMouseClicked_1)

    
(defn jm_lineJButtonMouseClicked_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_setSelectedTool_1 (JR/invoke (JR/fget this :lineJButton) :jm_getText_0))))
(JR/signature 'ToolJPanel :jm_lineJButtonMouseClicked_1 "Ljava/awt/event/MouseEvent;" 'jm_lineJButtonMouseClicked_1)



