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
;; package org.allbinary.graphics.j2me.workarea.properties

(ns PropertiesJPanel (:require-macros [JR]))

(JR/register 'PropertiesJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rotateJButton nil)
  (JR/fdefault this :copyVerticalJButton nil)
  (JR/fdefault this :leftJButton nil)
  (JR/fdefault this :rotateJPanel nil)
  (JR/fdefault this :angleJTextField nil)
  (JR/fdefault this :workAreaPropertiesJPanel nil)
  (JR/fdefault this :modifierJPanel nil)
  (JR/fdefault this :upJButton nil)
  (JR/fdefault this :jPanel8 nil)
  (JR/fdefault this :downJButton nil)
  (JR/fdefault this :jPanel7 nil)
  (JR/fdefault this :rightJButton nil)
  (JR/fdefault this :copyHorizontalJButton nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PropertiesJPanel)] (jinit_0 o) o))

    
(defn jm_set_1 [this p_panel]
  (let [ l_panel (volatile! p_panel)]
        (JR/invoke (JR/fget this :workAreaPropertiesJPanel) :jm_add_1 @l_panel)
        (JR/invoke this :jm_repaint_0)))
(JR/signature 'PropertiesJPanel :jm_set_1 "Ljavax/swing/JPanel;" 'jm_set_1)

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :workAreaPropertiesJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :modifierJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :copyVerticalJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :copyHorizontalJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :rotateJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :rotateJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :angleJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jPanel7 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :upJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :downJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jPanel8 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :leftJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :rightJButton (JR/jvm-new javax.swing.JButton))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 2 1))
        (JR/invoke (JR/fget this :workAreaPropertiesJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout))
        (JR/invoke this :jm_add_1 (JR/fget this :workAreaPropertiesJPanel))
        (JR/invoke (JR/fget this :modifierJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 6 0))
        (JR/invoke (JR/fget this :copyVerticalJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :copyVerticalJButton) :jm_setText_1 "Copy Vertical")
        (JR/invoke (JR/fget this :modifierJPanel) :jm_add_1 (JR/fget this :copyVerticalJButton))
        (JR/invoke (JR/fget this :copyHorizontalJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :copyHorizontalJButton) :jm_setText_1 "Copy Horizontal")
        (JR/invoke (JR/fget this :modifierJPanel) :jm_add_1 (JR/fget this :copyHorizontalJButton))
        (JR/invoke (JR/fget this :rotateJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 2))
        (JR/invoke (JR/fget this :rotateJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :rotateJButton) :jm_setText_1 "Rotate")
        (JR/invoke (JR/fget this :rotateJPanel) :jm_add_1 (JR/fget this :rotateJButton))
        (JR/invoke (JR/fget this :angleJTextField) :jm_setText_1 "Angle")
        (JR/invoke (JR/fget this :rotateJPanel) :jm_add_1 (JR/fget this :angleJTextField))
        (JR/invoke (JR/fget this :modifierJPanel) :jm_add_1 (JR/fget this :rotateJPanel))
        (JR/invoke (JR/fget this :jPanel7) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 2))
        (JR/invoke (JR/fget this :upJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :upJButton) :jm_setText_1 "Up")
        (JR/invoke (JR/fget this :jPanel7) :jm_add_1 (JR/fget this :upJButton))
        (JR/invoke (JR/fget this :downJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :downJButton) :jm_setText_1 "Down")
        (JR/invoke (JR/fget this :jPanel7) :jm_add_1 (JR/fget this :downJButton))
        (JR/invoke (JR/fget this :modifierJPanel) :jm_add_1 (JR/fget this :jPanel7))
        (JR/invoke (JR/fget this :jPanel8) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 2))
        (JR/invoke (JR/fget this :leftJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :leftJButton) :jm_setText_1 "Left")
        (JR/invoke (JR/fget this :jPanel8) :jm_add_1 (JR/fget this :leftJButton))
        (JR/invoke (JR/fget this :rightJButton) :jm_setFont_1 (JR/jvm-new java.awt.Font "Dialog" 0 10))
        (JR/invoke (JR/fget this :rightJButton) :jm_setText_1 "Right")
        (JR/invoke (JR/fget this :jPanel8) :jm_add_1 (JR/fget this :rightJButton))
        (JR/invoke (JR/fget this :modifierJPanel) :jm_add_1 (JR/fget this :jPanel8))
        (JR/invoke this :jm_add_1 (JR/fget this :modifierJPanel))))



