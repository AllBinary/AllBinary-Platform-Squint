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

(ns FileJDialog (:require-macros [JR]))

(JR/register 'FileJDialog 'javax.swing.JDialog '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :finishedListenerInterface nil)
  (JR/fdefault this :jFileChooser1 nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (JR/jsuper-init this 'javax.swing.JDialog []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/invoke (JR/invoke this :jm_getJFileChooser1_0) :jm_setMultiSelectionEnabled_1 true))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FileJDialog)] (jinit_0 o) o))

    
(defn jinit_2 [this p_parent p_modal]
  (let [ l_parent (volatile! p_parent) l_modal (volatile! p_modal)]
        (JR/jsuper-init this 'javax.swing.JDialog [@l_parent @l_modal]) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/invoke (JR/invoke this :jm_getJFileChooser1_0) :jm_setMultiSelectionEnabled_1 true))
  this)

(defn jnew_2 [p_parent p_modal ]
  (let [o (JR/alloc 'FileJDialog)] (jinit_2 o p_parent p_modal) o))

    
(defn jm_addFinishedListener_1 [this p_finishedListenerInterface]
  (let [ l_finishedListenerInterface (volatile! p_finishedListenerInterface)]
        (JR/fset this :finishedListenerInterface @l_finishedListenerInterface)))
(JR/signature 'FileJDialog :jm_addFinishedListener_1 "Lorg/allbinary/gui/dialog/FileJDialogListenerInterface;" 'jm_addFinishedListener_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (JR/fset this :jFileChooser1 (JR/jvm-new javax.swing.JFileChooser))
        (JR/invoke this :jm_setDefaultCloseOperation_1 javax.swing.WindowConstants/DISPOSE_ON_CLOSE)
        (JR/invoke (JR/fget this :jFileChooser1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jFileChooser1ActionPerformed_1 @l_evt)))} [])))
        (vreset! l_layout (JR/new-converted "org.jdesktop.layout.GroupLayout" (JR/invoke this :jm_getContentPane_0)))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING") (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE) :jm_add_4 (JR/fget this :jFileChooser1) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_addContainerGap_0)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_add_4 (JR/fget this :jFileChooser1) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") 357 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_addContainerGap_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE)))
        (JR/invoke this :jm_pack_0)))

    
(defn jm_jFileChooser1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_files (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Starting Action Command: ") (JR/s (JR/invoke @l_evt :jm_getActionCommand_0))) this "ActionPerformed")
        (vreset! l_files (JR/invoke (JR/invoke this :jm_getJFileChooser1_0) :jm_getSelectedFiles_0))
        (if (JR/eq (JR/invoke @l_evt :jm_getActionCommand_0) (JR/fget (JR/invoke this :jm_getJFileChooser1_0) :CANCEL_SELECTION))
            (do
            (JR/invoke this :jm_setVisible_1 false)))
        (if (JR/eq (JR/invoke @l_evt :jm_getActionCommand_0) (JR/fget (JR/invoke this :jm_getJFileChooser1_0) :APPROVE_SELECTION))
            (do
            (if (and (some? @l_files) (> (JR/alen @l_files) 0))
                (do
                (JR/invoke (JR/fget this :finishedListenerInterface) :jm_onFiles_1 @l_files)))))))
(JR/signature 'FileJDialog :jm_jFileChooser1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jFileChooser1ActionPerformed_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args)]
        (java.awt.EventQueue/invokeLater (let [] (JR/anon 'ARunnable nil {
            :jm_run_0 (fn [jthis] (let []
                (JR/invoke (FileJDialog/jnew_2 (JR/jvm-new javax.swing.JFrame) true) :jm_setVisible_1 true)))} [])))))

    
(defn jm_getJFileChooser1_0 [this]
  (let []
        (JR/fget this :jFileChooser1)))

    
(defn jm_setJFileChooser1_1 [this p_jFileChooser1]
  (let [ l_jFileChooser1 (volatile! p_jFileChooser1)]
        (JR/fset this :jFileChooser1 @l_jFileChooser1)))
(JR/signature 'FileJDialog :jm_setJFileChooser1_1 "Ljavax/swing/JFileChooser;" 'jm_setJFileChooser1_1)



