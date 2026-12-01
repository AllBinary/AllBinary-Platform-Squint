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
;; package org.allbinary.graphics.j2me.dialog

(ns NewWorkAreaJDialog (:require-macros [JR]))

(JR/register 'NewWorkAreaJDialog 'javax.swing.JDialog '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :parent nil)
  (JR/fdefault this :dimension nil)
  (JR/fdefault this :xSizeJTextField nil)
  (JR/fdefault this :ySizeJTextField nil)
  (JR/fdefault this :nameJTextField nil)
  this)

    
(defn jinit_4 [this p_parent p_modal p_dimension p_newName]
  (let [ l_parent (volatile! p_parent) l_modal (volatile! p_modal) l_dimension (volatile! p_dimension) l_newName (volatile! p_newName) l_submitButton (volatile! nil) l_e (volatile! nil)]
        (JR/jsuper-init this 'javax.swing.JDialog [@l_parent @l_modal]) (jinitfields this)
        (try (do
            (JR/invoke this :jm_initComponents_0)
            (JR/fset this :parent @l_parent)
            (JR/fset this :xSizeJTextField (JR/jvm-new javax.swing.JTextField "12"))
            (JR/fset this :ySizeJTextField (JR/jvm-new javax.swing.JTextField "12"))
            (JR/fset this :nameJTextField (JR/jvm-new javax.swing.JTextField @l_newName))
            (JR/fset this :dimension @l_dimension)
            (vreset! l_submitButton (JR/jvm-new javax.swing.JButton "Ok"))
            (JR/invoke @l_submitButton :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
                :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
                    (try (do
                        (JR/invoke jthis :jm_disposeNewDialog_0))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        nil) :else (throw jt)))))))} [])))
            (JR/invoke this :jm_setSize_2 150 100)
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 5 2))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/jvm-new javax.swing.JLabel "Please enter"))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/jvm-new javax.swing.JLabel " the size."))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/jvm-new javax.swing.JLabel "Name:"))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/fget this :nameJTextField))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/jvm-new javax.swing.JLabel "X: "))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/fget this :xSizeJTextField))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/jvm-new javax.swing.JLabel "Y: "))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 (JR/fget this :ySizeJTextField))
            (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_add_1 @l_submitButton)
            (JR/invoke this :jm_show_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_4 [p_parent p_modal p_dimension p_newName ]
  (let [o (JR/alloc 'NewWorkAreaJDialog)] (jinit_4 o p_parent p_modal p_dimension p_newName) o))

    
(defn jm_disposeNewDialog_0 [this]
  (let [ l_canvasWidth (volatile! nil) l_canvasHeight (volatile! nil) l_newName (volatile! nil) l_workAreaJPanel (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_canvasWidth (long (JR/invoke (JR/fget this :xSizeJTextField) :jm_getText_0)))
            (vreset! l_canvasHeight (long (JR/invoke (JR/fget this :ySizeJTextField) :jm_getText_0)))
            (vreset! l_newName (JR/invoke (JR/fget this :nameJTextField) :jm_getText_0))
            (if (nil? @l_newName)
                (do
                (JR/jthrow (GraphicsException/jnew_3 "No Name" this "disposeNewDialog"))))
            (vreset! l_workAreaJPanel (WorkAreaJPanel/jnew_4 @l_newName (JR/fget this :dimension) (JR/invoke @l_canvasWidth :jm_intValue_0) (JR/invoke @l_canvasHeight :jm_intValue_0)))
            (JR/invoke @l_workAreaJPanel :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
            (JR/invoke (JR/fget this :parent) :jm_add_1 @l_workAreaJPanel)
            (JR/invoke this :jm_dispose_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt)))))))

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/invoke this :jm_addWindowListener_1 (let [] (JR/anon java.awt.event.WindowAdapter this {
            :jm_windowClosing_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_closeDialog_1 @l_evt)))} [])))
        (JR/invoke this :jm_pack_0)))

    
(defn jm_closeDialog_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_setVisible_1 false)
        (JR/invoke this :jm_dispose_0)))
(JR/signature 'NewWorkAreaJDialog :jm_closeDialog_1 "Ljava/awt/event/WindowEvent;" 'jm_closeDialog_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_e (volatile! nil)]
        (try (do
            (JR/invoke (NewWorkAreaJDialog/jnew_4 (MyFrame/jnew_0) true (JR/jvm-new java.awt.Dimension 100 100) "testing") :jm_show_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt)))))))



