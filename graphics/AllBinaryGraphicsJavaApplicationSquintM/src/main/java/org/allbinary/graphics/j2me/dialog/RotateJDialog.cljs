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

(ns RotateJDialog (:require-macros [JR]))

(JR/register 'RotateJDialog 'javax.swing.JDialog '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :hashMap nil)
  (JR/fdefault this :angleIncrementJTextField nil)
  (JR/fdefault this :jButton1 nil)
  (JR/fdefault this :jLabel1 nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :totalRotationJTextField nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
  this)

    
(defn jinit_2 [this p_parent p_modal]
  (let [ l_parent (volatile! p_parent) l_modal (volatile! p_modal)]
        (JR/jsuper-init this 'javax.swing.JDialog [@l_parent @l_modal]) (jinitfields this)
        (JR/invoke this :jm_initComponents_0))
  this)

(defn jnew_2 [p_parent p_modal ]
  (let [o (JR/alloc 'RotateJDialog)] (jinit_2 o p_parent p_modal) o))

    
(defn jm_initComponents_0 [this]
  (let [ l_jPanel1Layout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :angleIncrementJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel1 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :totalRotationJTextField (JR/jvm-new javax.swing.JTextField))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :jPanel1 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :jButton1 (JR/jvm-new javax.swing.JButton))
        (JR/invoke this :jm_setDefaultCloseOperation_1 javax.swing.WindowConstants/DISPOSE_ON_CLOSE)
        (JR/invoke (JR/fget this :angleIncrementJTextField) :jm_setText_1 "36")
        (JR/invoke (JR/fget this :jLabel1) :jm_setText_1 "Angle Increment:")
        (JR/invoke (JR/fget this :totalRotationJTextField) :jm_setText_1 "360")
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Total Angular Rotation:")
        (JR/invoke (JR/fget this :jButton1) :jm_setText_1 "OK")
        (JR/invoke (JR/fget this :jButton1) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_jButton1ActionPerformed_1 @l_evt)))} [])))
        (vreset! l_jPanel1Layout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :jPanel1)))
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 @l_jPanel1Layout)
        (JR/invoke @l_jPanel1Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createSequentialGroup_0) :jm_addGap_3 62 62 62) :jm_addComponent_1 (JR/fget this :jButton1)) :jm_addContainerGap_2 62 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_jPanel1Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_1 (JR/fget this :jButton1)))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout (JR/invoke this :jm_getContentPane_0)))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/TRAILING) :jm_addComponent_1 (JR/fget this :jLabel1)) :jm_addComponent_1 (JR/fget this :jLabel2))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/UNRELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_5 (JR/fget this :totalRotationJTextField) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 31 java.lang.Short/MAX_VALUE) :jm_addComponent_5 (JR/fget this :angleIncrementJTextField) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/PREFERRED_SIZE 31 javax.swing.GroupLayout/PREFERRED_SIZE)) :jm_addContainerGap_0)) :jm_addComponent_5 (JR/fget this :jPanel1) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_4 (JR/fget this :angleIncrementJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel1))) :jm_addPreferredGap_1 javax.swing.LayoutStyle$ComponentPlacement/RELATED) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/BASELINE) :jm_addComponent_4 (JR/fget this :totalRotationJTextField) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addComponent_1 (JR/fget this :jLabel2))) :jm_addPreferredGap_3 javax.swing.LayoutStyle$ComponentPlacement/RELATED 16 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/fget this :jPanel1) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addContainerGap_0)))
        (JR/invoke this :jm_pack_0)))

    
(defn jm_jButton1ActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :hashMap) :jm_put_2 (JR/s 0) (JR/s (JR/invoke (JR/fget this :angleIncrementJTextField) :jm_getText_0)))
            (JR/invoke (JR/fget this :hashMap) :jm_put_2 (JR/s 1) (JR/s (JR/invoke (JR/fget this :totalRotationJTextField) :jm_getText_0)))
            (JR/invoke (JR/invoke this :jm_getParent_0) :jm_onHashMap_1 (JR/fget this :hashMap))
            (JR/invoke this :jm_setVisible_1 false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :EXCEPTION) this "jButton1ActionPerformed")) :else (throw jt)))))))
(JR/signature 'RotateJDialog :jm_jButton1ActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_jButton1ActionPerformed_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args)]
        (java.awt.EventQueue/invokeLater (let [] (JR/anon 'ARunnable nil {
            :jm_run_0 (fn [jthis] (let [ l_dialog (volatile! nil)]
                (vreset! l_dialog (RotateJDialog/jnew_2 (JR/jvm-new javax.swing.JFrame) true))
                (JR/invoke @l_dialog :jm_addWindowListener_1 (let [] (JR/anon java.awt.event.WindowAdapter jthis {
                    :jm_windowClosing_1 (fn [jthis p_e] (let [ l_e (volatile! p_e)]
                        (java.lang.System/exit 0)))} [])))
                (JR/invoke @l_dialog :jm_setVisible_1 true)))} [])))))



