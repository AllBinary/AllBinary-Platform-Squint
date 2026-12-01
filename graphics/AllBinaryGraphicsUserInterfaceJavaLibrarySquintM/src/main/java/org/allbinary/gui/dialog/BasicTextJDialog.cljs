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
;; package org.allbinary.gui.dialog

(ns BasicTextJDialog (:require-macros [JR]))

(JR/register 'BasicTextJDialog 'javax.swing.JDialog '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :closeListenerInterface nil)
  (JR/fdefault this :jButton1 nil)
  (JR/fdefault this :textJLabel nil)
  this)

    
(defn jinit_3 [this p_parent p_modal p_text]
  (let [ l_parent (volatile! p_parent) l_modal (volatile! p_modal) l_text (volatile! p_text)]
        (JR/jsuper-init this 'javax.swing.JDialog [@l_parent @l_modal]) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/invoke this :jm_setText_1 @l_text))
  this)

(defn jnew_3 [p_parent p_modal p_text ]
  (let [o (JR/alloc 'BasicTextJDialog)] (jinit_3 o p_parent p_modal p_text) o))

    
(defn jm_setText_1 [this p_text]
  (let [ l_text (volatile! p_text)]
        (JR/invoke (JR/fget this :textJLabel) :jm_setText_1 @l_text)))
(JR/signature 'BasicTextJDialog :jm_setText_1 "Ljava/lang/String;" 'jm_setText_1)

    
(defn jm_addCloseListener_1 [this p_closeListenerInterface]
  (let [ l_closeListenerInterface (volatile! p_closeListenerInterface)]
        (JR/fset this :closeListenerInterface @l_closeListenerInterface)))
(JR/signature 'BasicTextJDialog :jm_addCloseListener_1 "Lorg/allbinary/gui/dialog/CloseJDialogListenerInterface;" 'jm_addCloseListener_1)

    
(defn jinit_1 [this p_text]
  (let [ l_text (volatile! p_text)]
    (JR/jsuper-init this 'javax.swing.JDialog []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/invoke (JR/fget this :textJLabel) :jm_setText_1 @l_text))
  this)

(defn jnew_1 [p_text ]
  (let [o (JR/alloc 'BasicTextJDialog)] (jinit_1 o p_text) o))

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (JR/fset this :jButton1 (JR/jvm-new javax.swing.JButton))
        (JR/fset this :textJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/invoke this :jm_setDefaultCloseOperation_1 javax.swing.WindowConstants/DISPOSE_ON_CLOSE)
        (JR/invoke (JR/fget this :jButton1) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :jButton1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jButton1ActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :textJLabel) :jm_setText_1 "No Text Set")
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout (JR/invoke this :jm_getContentPane_0)))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGap_3 80 80 80) :jm_addComponent_1 (JR/fget this :jButton1))) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_4 (JR/fget this :textJLabel) javax.swing.GroupLayout/DEFAULT_SIZE 184 java.lang.Short/MAX_VALUE))) :jm_addContainerGap_0)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addGap_3 20 20 20) :jm_addComponent_4 (JR/fget this :textJLabel) javax.swing.GroupLayout/PREFERRED_SIZE 20 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addGap_3 30 30 30) :jm_addComponent_1 (JR/fget this :jButton1))))
        (JR/invoke this :jm_pack_0)))

    
(defn jm_jButton1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_setVisible_1 false)
        (if (some? (JR/fget this :closeListenerInterface))
            (do
            (JR/invoke (JR/fget this :closeListenerInterface) :jm_onClose_0)))))
(JR/signature 'BasicTextJDialog :jm_jButton1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jButton1ActionPerformed_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args)]
        (java.awt.EventQueue/invokeLater (let [] (JR/anon 'ARunnable nil {
            :jm_run_0 (fn [jthis] (let []
                (JR/invoke (BasicTextJDialog/jnew_3 (JR/jvm-new javax.swing.JFrame) true "Test") :jm_setVisible_1 true)))} [])))))



