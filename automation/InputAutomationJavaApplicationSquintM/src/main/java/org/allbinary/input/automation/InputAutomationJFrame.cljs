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
;; package org.allbinary.input.automation

(ns InputAutomationJFrame (:require-macros [JR]))

(JR/register 'InputAutomationJFrame 'javax.swing.JFrame '[InputAutomationConfigurationModuleChangeListener InputAutomationRobotChangeListener javax.help.event.HelpSetListener])

(def jsv_INPUTAUTOMATION_JFRAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_INPUTAUTOMATION_JFRAME [] (JR/ensure-init jclinit-state jclinit) @jsv_INPUTAUTOMATION_JFRAME)
(defn jstatic_set_INPUTAUTOMATION_JFRAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INPUTAUTOMATION_JFRAME v))

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :inputAutomationModuleConfigurations nil)
  (JR/fdefault this :inputAutomationModuleFactory nil)
  (JR/fdefault this :inputAutomationModuleInterface nil)
  (JR/fdefault this :runnableInterface nil)
  (JR/fdefault this :thread nil)
  (JR/fdefault this :helpSet nil)
  (JR/fdefault this :uri nil)
  (JR/fdefault this :aboutJMenuItem nil)
  (JR/fdefault this :automationModuleConfigurationJPanel nil)
  (JR/fdefault this :gameRobotJTabbedPane nil)
  (JR/fdefault this :helpJMenuItem nil)
  (JR/fdefault this :inputAutomationModuleJList nil)
  (JR/fdefault this :inputAutomationModuleJPanel nil)
  (JR/fdefault this :jScrollPane1 nil)
  (JR/fdefault this :mainJMenuBar nil)
  (JR/fdefault this :modulesJMenuItem nil)
  (JR/fdefault this :noModuleSelectedJDialog nil)
  (JR/fdefault this :noModuleSelectedJLabel nil)
  (JR/fdefault this :optionsJMenu nil)
  (JR/fdefault this :processingJMenu nil)
  (JR/fdefault this :startJMenuItem nil)
  (JR/fdefault this :stopJMenuItem nil)
  (JR/fdefault this :stopOnFocusJCheckBoxMenuItem nil)
  (JR/fdefault this :subscriptionJMenuItem nil)
  (JR/fdefault this :toolsJMenu nil)
  (JR/fdefault this :updatesJMenuItem nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :inputAutomationModuleConfigurations (InputAutomationModuleConfigurations/jnew_0))
    (JR/fset this :uri (JR/jvm-new java.net.URI "http://geocities.com/allbinary/"))
  this)

    
(defn jinit_0 [this]
  (let [ l_url (volatile! nil) l_imageIcon (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JFrame []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (vreset! l_url (JR/invoke (JR/class-name this) :jm_getResource_1 "/help/Help.hs"))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "URL: ") (JR/s @l_url)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/fset this :helpSet (JR/invoke (JR/scall 'JavaHelpUtil :jm_getInstance_0) :jm_getHelpSet_1 @l_url))
        (vreset! l_url (JR/invoke (JR/class-name this) :jm_getResource_1 "/resources/allbinaryicon8bit.jpg"))
        (vreset! l_imageIcon (JR/jvm-new javax.swing.ImageIcon @l_url))
        (JR/invoke this :jm_setIconImage_1 (JR/invoke @l_imageIcon :jm_getImage_0))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationJFrame)] (jinit_0 o) o))

    
(defn jm_helpSetAdded_1 [this p_helpSetEvent]
  (let [ l_helpSetEvent (volatile! p_helpSetEvent)]
        (JR/invoke (JR/fget this :helpSet) :jm_add_1 (JR/invoke @l_helpSetEvent :jm_getHelpSet_0))))
(JR/signature 'InputAutomationJFrame :jm_helpSetAdded_1 "Ljavax/help/event/HelpSetEvent;" 'jm_helpSetAdded_1)

    
(defn jm_helpSetRemoved_1 [this p_helpSetEvent]
  (let [ l_helpSetEvent (volatile! p_helpSetEvent)]
        (JR/invoke (JR/fget this :helpSet) :jm_remove_1 (JR/invoke @l_helpSetEvent :jm_getHelpSet_0))))
(JR/signature 'InputAutomationJFrame :jm_helpSetRemoved_1 "Ljavax/help/event/HelpSetEvent;" 'jm_helpSetRemoved_1)

    
(defn jm_init_0 [this]
  (let [ l_inputAutomationConfigurationFactory (volatile! nil) l_inputAutomationModuleConfigurationList (volatile! nil)]
        (vreset! l_inputAutomationConfigurationFactory (JR/scall 'InputAutomationConfigurationFactory :jm_getInstance_0))
        (JR/invoke @l_inputAutomationConfigurationFactory :jm_init_1 (JR/scall 'InputAutomationClientInformationFactory :jm_getInstance_0))
        (vreset! l_inputAutomationModuleConfigurationList (JR/invoke (JR/fget @l_inputAutomationConfigurationFactory :inputAutomationConfiguration) :jm_getInputAutomationModuleConfigurationList_0))
        (if (nil? @l_inputAutomationModuleConfigurationList)
            (do
            nil)
            (do
            (JR/fset this :inputAutomationModuleConfigurations (InputAutomationModuleConfigurations/jnew_1 @l_inputAutomationModuleConfigurationList))))
        (JR/fset this :inputAutomationModuleFactory (InputAutomationModuleFactoryFactory/jnew_2 (JR/fget this :inputAutomationModuleConfigurations) this))
        (JR/invoke (JListSwingWorker/jnew_2 (JR/fget this :inputAutomationModuleJList) (JR/invoke (JR/fget this :inputAutomationModuleFactory) :jm_getListModel_0)) :jm_execute_0)
        (JR/invoke (JR/fget this :gameRobotJTabbedPane) :jm_setEnabledAt_2 1 false)
        (JR/invoke (JR/fget this :gameRobotJTabbedPane) :jm_setSelectedIndex_1 0)))

    
(defn jm_initComponents_0 [this]
  (let [ l_noModuleSelectedJDialogLayout (volatile! nil) l_inputAutomationModuleJPanelLayout (volatile! nil) l_automationModuleConfigurationJPanelLayout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :noModuleSelectedJDialog (JR/jvm-new javax.swing.JDialog))
        (JR/fset this :noModuleSelectedJLabel (JR/jvm-new javax.swing.JLabel))
        (JR/fset this :gameRobotJTabbedPane (JR/jvm-new javax.swing.JTabbedPane))
        (JR/fset this :inputAutomationModuleJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :jScrollPane1 (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :inputAutomationModuleJList (JR/jvm-new javax.swing.JList))
        (JR/fset this :automationModuleConfigurationJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :mainJMenuBar (JR/jvm-new javax.swing.JMenuBar))
        (JR/fset this :processingJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :startJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :stopJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :optionsJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :stopOnFocusJCheckBoxMenuItem (JR/jvm-new javax.swing.JCheckBoxMenuItem))
        (JR/fset this :toolsJMenu (JR/jvm-new javax.swing.JMenu))
        (JR/fset this :helpJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :updatesJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :subscriptionJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :modulesJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :aboutJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 200 100))
        (JR/invoke (JR/fget this :noModuleSelectedJLabel) :jm_setText_1 "Please Select A Module")
        (vreset! l_noModuleSelectedJDialogLayout (JR/jvm-new javax.swing.GroupLayout (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_getContentPane_0)))
        (JR/invoke (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_getContentPane_0) :jm_setLayout_1 @l_noModuleSelectedJDialogLayout)
        (JR/invoke @l_noModuleSelectedJDialogLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_noModuleSelectedJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_noModuleSelectedJDialogLayout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :noModuleSelectedJLabel)) :jm_addContainerGap_2 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_noModuleSelectedJDialogLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_noModuleSelectedJDialogLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_5 (JR/fget this :noModuleSelectedJLabel) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 48 java.lang.Short/MAX_VALUE))
        (JR/invoke this :jm_setDefaultCloseOperation_1 javax.swing.WindowConstants/EXIT_ON_CLOSE)
        (JR/invoke this :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 325 215))
        (JR/invoke this :jm_setResizable_1 false)
        (JR/invoke this :jm_addWindowFocusListener_1 (let [] (JR/anon java.awt.event.WindowFocusListener this {
            :jm_windowGainedFocus_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_formWindowGainedFocus_1 @l_evt)))
            :jm_windowLostFocus_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_formWindowLostFocus_1 @l_evt)))} [])))
        (JR/invoke this :jm_addFocusListener_1 (let [] (JR/anon java.awt.event.FocusAdapter this {
            :jm_focusGained_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_formFocusGained_1 @l_evt)))
            :jm_focusLost_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_formFocusLost_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :gameRobotJTabbedPane) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 320 200))
        (JR/invoke (JR/fget this :inputAutomationModuleJList) :jm_setMinimumSize_1 (JR/jvm-new java.awt.Dimension 200 0))
        (JR/invoke (JR/fget this :inputAutomationModuleJList) :jm_addListSelectionListener_1 (let [] (JR/anon javax.swing.event.ListSelectionListener this {
            :jm_valueChanged_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_inputAutomationModuleJListValueChanged_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :jScrollPane1) :jm_setViewportView_1 (JR/fget this :inputAutomationModuleJList))
        (vreset! l_inputAutomationModuleJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :inputAutomationModuleJPanel)))
        (JR/invoke (JR/fget this :inputAutomationModuleJPanel) :jm_setLayout_1 @l_inputAutomationModuleJPanelLayout)
        (JR/invoke @l_inputAutomationModuleJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_inputAutomationModuleJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_inputAutomationModuleJPanelLayout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :jScrollPane1) javax.swing.GroupLayout/PREFERRED_SIZE 199 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addContainerGap_2 367 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_inputAutomationModuleJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_inputAutomationModuleJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_inputAutomationModuleJPanelLayout :jm_createSequentialGroup_0) :jm_addComponent_4 (JR/fget this :jScrollPane1) javax.swing.GroupLayout/PREFERRED_SIZE 330 javax.swing.GroupLayout/PREFERRED_SIZE) :jm_addContainerGap_2 javax.swing.GroupLayout/DEFAULT_SIZE java.lang.Short/MAX_VALUE)))
        (JR/invoke (JR/fget this :gameRobotJTabbedPane) :jm_addTab_2 "Modules" (JR/fget this :inputAutomationModuleJPanel))
        (vreset! l_automationModuleConfigurationJPanelLayout (JR/jvm-new javax.swing.GroupLayout (JR/fget this :automationModuleConfigurationJPanel)))
        (JR/invoke (JR/fget this :automationModuleConfigurationJPanel) :jm_setLayout_1 @l_automationModuleConfigurationJPanelLayout)
        (JR/invoke @l_automationModuleConfigurationJPanelLayout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_automationModuleConfigurationJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 566 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_automationModuleConfigurationJPanelLayout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_automationModuleConfigurationJPanelLayout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 334 java.lang.Short/MAX_VALUE))
        (JR/invoke (JR/fget this :gameRobotJTabbedPane) :jm_addTab_2 "Configuration" (JR/fget this :automationModuleConfigurationJPanel))
        (JR/invoke (JR/fget this :processingJMenu) :jm_setText_1 "Processing")
        (JR/invoke (JR/fget this :processingJMenu) :jm_setToolTipText_1 "Set module processing state")
        (JR/invoke (JR/fget this :startJMenuItem) :jm_setText_1 (JR/fget (JR/fget this :commonStrings) :START))
        (JR/invoke (JR/fget this :startJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_startJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :startJMenuItem))
        (JR/invoke (JR/fget this :stopJMenuItem) :jm_setText_1 "Stop")
        (JR/invoke (JR/fget this :stopJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_stopJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :processingJMenu) :jm_add_1 (JR/fget this :stopJMenuItem))
        (JR/invoke (JR/fget this :mainJMenuBar) :jm_add_1 (JR/fget this :processingJMenu))
        (JR/invoke (JR/fget this :optionsJMenu) :jm_setText_1 "Options")
        (JR/invoke (JR/fget this :optionsJMenu) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_optionsJMenuActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :stopOnFocusJCheckBoxMenuItem) :jm_setSelected_1 true)
        (JR/invoke (JR/fget this :stopOnFocusJCheckBoxMenuItem) :jm_setEnabled_1 false)
        (JR/invoke (JR/fget this :stopOnFocusJCheckBoxMenuItem) :jm_setLabel_1 "Stop Module On Focus")
        (JR/invoke (JR/fget this :stopOnFocusJCheckBoxMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_stopOnFocusJCheckBoxMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :optionsJMenu) :jm_add_1 (JR/fget this :stopOnFocusJCheckBoxMenuItem))
        (JR/invoke (JR/fget this :mainJMenuBar) :jm_add_1 (JR/fget this :optionsJMenu))
        (JR/invoke (JR/fget this :toolsJMenu) :jm_setText_1 "Help")
        (JR/invoke (JR/fget this :helpJMenuItem) :jm_setText_1 "Help")
        (JR/invoke (JR/fget this :helpJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_helpJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :toolsJMenu) :jm_add_1 (JR/fget this :helpJMenuItem))
        (JR/invoke (JR/fget this :updatesJMenuItem) :jm_setText_1 "Updates")
        (JR/invoke (JR/fget this :updatesJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_updatesJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :toolsJMenu) :jm_add_1 (JR/fget this :updatesJMenuItem))
        (JR/invoke (JR/fget this :subscriptionJMenuItem) :jm_setText_1 "Subscription")
        (JR/invoke (JR/fget this :subscriptionJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_subscriptionJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :toolsJMenu) :jm_add_1 (JR/fget this :subscriptionJMenuItem))
        (JR/invoke (JR/fget this :modulesJMenuItem) :jm_setText_1 "Module Manager")
        (JR/invoke (JR/fget this :modulesJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_modulesJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :toolsJMenu) :jm_add_1 (JR/fget this :modulesJMenuItem))
        (JR/invoke (JR/fget this :aboutJMenuItem) :jm_setText_1 "About")
        (JR/invoke (JR/fget this :aboutJMenuItem) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_aboutJMenuItemActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :toolsJMenu) :jm_add_1 (JR/fget this :aboutJMenuItem))
        (JR/invoke (JR/fget this :mainJMenuBar) :jm_add_1 (JR/fget this :toolsJMenu))
        (JR/invoke this :jm_setJMenuBar_1 (JR/fget this :mainJMenuBar))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout (JR/invoke this :jm_getContentPane_0)))
        (JR/invoke (JR/invoke this :jm_getContentPane_0) :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_5 (JR/fget this :gameRobotJTabbedPane) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 571 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addComponent_5 (JR/fget this :gameRobotJTabbedPane) javax.swing.GroupLayout$Alignment/TRAILING javax.swing.GroupLayout/DEFAULT_SIZE 359 java.lang.Short/MAX_VALUE))
        (JR/invoke this :jm_pack_0)))

    
(defn jm_subscriptionJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (java.awt.Desktop/getDesktop) :jm_browse_1 (JR/fget this :uri)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "subscriptionJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_subscriptionJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_subscriptionJMenuItemActionPerformed_1)

    
(defn jm_updatesJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (java.awt.Desktop/getDesktop) :jm_browse_1 (JR/fget this :uri)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "updatesJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_updatesJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_updatesJMenuItemActionPerformed_1)

    
(defn jm_aboutJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_textJDialog (volatile! nil)]
        (vreset! l_textJDialog (BasicTextJDialog/jnew_1 "Copyright (c) 2002-2007 AllBinary"))
        (JR/invoke @l_textJDialog :jm_setVisible_1 true)
        (JR/invoke @l_textJDialog :jm_setLocationRelativeTo_1 this)))
(JR/signature 'InputAutomationJFrame :jm_aboutJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_aboutJMenuItemActionPerformed_1)

    
(defn jm_modulesJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (DesktopBundle/jnew_0) :jm_start_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "modulesJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_modulesJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_modulesJMenuItemActionPerformed_1)

    
(defn jm_helpJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'JavaHelpUtil :jm_getInstance_0) :jm_show_1 (JR/fget this :helpSet))))
(JR/signature 'InputAutomationJFrame :jm_helpJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_helpJMenuItemActionPerformed_1)

    
(defn jm_stopOnFocusJCheckBoxMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'InputAutomationJFrame :jm_stopOnFocusJCheckBoxMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_stopOnFocusJCheckBoxMenuItemActionPerformed_1)

    
(defn jm_optionsJMenuActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'InputAutomationJFrame :jm_optionsJMenuActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_optionsJMenuActionPerformed_1)

    
(defn jm_formWindowLostFocus_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Nothing" this "focusLost")))
(JR/signature 'InputAutomationJFrame :jm_formWindowLostFocus_1 "Ljava/awt/event/WindowEvent;" 'jm_formWindowLostFocus_1)

    
(defn jm_formWindowGainedFocus_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (if (JR/invoke (JR/fget this :stopOnFocusJCheckBoxMenuItem) :jm_isSelected_0)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Stopping" this "focusGained")
            (if (some? (JR/fget this :runnableInterface))
                (do
                (JR/invoke (JR/fget this :runnableInterface) :jm_setRunning_1 false)))))))
(JR/signature 'InputAutomationJFrame :jm_formWindowGainedFocus_1 "Ljava/awt/event/WindowEvent;" 'jm_formWindowGainedFocus_1)

    
(defn jm_formFocusLost_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'InputAutomationJFrame :jm_formFocusLost_1 "Ljava/awt/event/FocusEvent;" 'jm_formFocusLost_1)

    
(defn jm_formFocusGained_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'InputAutomationJFrame :jm_formFocusGained_1 "Ljava/awt/event/FocusEvent;" 'jm_formFocusGained_1)

    
(defn jm_inputAutomationModuleJListValueChanged_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_gameAutomationRobotModuleNameString (volatile! nil) l_layout (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_gameAutomationRobotModuleNameString (JR/invoke (JR/fget this :inputAutomationModuleJList) :jm_getSelectedValue_0))
            (if (some? @l_gameAutomationRobotModuleNameString)
                (do
                (JR/fset this :inputAutomationModuleInterface (JR/invoke (JR/fget this :inputAutomationModuleFactory) :jm_getInstance_1 @l_gameAutomationRobotModuleNameString))
                (JR/invoke (JR/invoke this :jm_getAutomationModuleConfigurationJPanel_0) :jm_removeAll_0)
                (vreset! l_layout (JR/invoke (JR/invoke this :jm_getAutomationModuleConfigurationJPanel_0) :jm_getLayout_0))
                (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 395 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/invoke (JR/fget this :inputAutomationModuleInterface) :jm_getConfigurationJPanel_0) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
                (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGap_3 0 256 java.lang.Short/MAX_VALUE) :jm_addComponent_4 (JR/invoke (JR/fget this :inputAutomationModuleInterface) :jm_getConfigurationJPanel_0) javax.swing.GroupLayout/PREFERRED_SIZE javax.swing.GroupLayout/DEFAULT_SIZE javax.swing.GroupLayout/PREFERRED_SIZE))
                (JR/invoke (JR/fget this :gameRobotJTabbedPane) :jm_setEnabledAt_2 1 true)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Setting Module: ") (JR/s @l_gameAutomationRobotModuleNameString))) (JR/s " and Configuration JPanel")) this "gameAutomationRobotModuleJListValueChanged"))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Module name was null" this "gameAutomationRobotModuleJListValueChanged")
                (JR/invoke (JR/fget this :gameRobotJTabbedPane) :jm_setEnabledAt_2 1 false))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "gameAutomationRobotModuleJListValueChanged" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_inputAutomationModuleJListValueChanged_1 "Ljavax/swing/event/ListSelectionEvent;" 'jm_inputAutomationModuleJListValueChanged_1)

    
(defn jm_stopJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (if (some? (JR/fget this :runnableInterface))
            (do
            (JR/invoke (JR/fget this :runnableInterface) :jm_setRunning_1 false))
            (do
            (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_setVisible_1 true)
            (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_setLocationRelativeTo_1 this)))))
(JR/signature 'InputAutomationJFrame :jm_stopJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_stopJMenuItemActionPerformed_1)

    
(defn jm_startJMenuItemActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "startJMenuItemActionPerformed")
            (if (some? (JR/fget this :inputAutomationModuleInterface))
                (do
                (JR/fset this :runnableInterface (JR/invoke (JR/fget this :inputAutomationModuleInterface) :jm_getInstance_0))
                (if (some? (JR/fget this :runnableInterface))
                    (do
                    (JR/fset this :thread (JR/jvm-new java.lang.Thread (JR/fget this :runnableInterface)))
                    (JR/invoke (JR/fget this :thread) :jm_setPriority_1 (int (JR/unchecked-add java.lang.Thread/MIN_PRIORITY 1)))
                    (JR/invoke (JR/fget this :thread) :jm_start_0))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Runnnable was null" this "startJMenuItemActionPerformed")
                    (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_setVisible_1 true)
                    (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_setLocationRelativeTo_1 this))))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "InputAutomationModuleInterface was null" this "startJMenuItemActionPerformed")
                (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_setVisible_1 true)
                (JR/invoke (JR/fget this :noModuleSelectedJDialog) :jm_setLocationRelativeTo_1 this))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "startJMenuItemActionPerformed" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_startJMenuItemActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_startJMenuItemActionPerformed_1)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InputAutomationJFrame/jstatic_INPUTAUTOMATION_JFRAME)))

    
(defn jm_destroy_0 []
  (let [this nil]
        (JR/invoke (InputAutomationJFrame/jstatic_INPUTAUTOMATION_JFRAME) :jm_setVisible_1 false)))

    
(defn jm_create_1 [p_inputAutomationBundleActivatorListenerInterface]
  (let [this nil l_inputAutomationBundleActivatorListenerInterface (volatile! p_inputAutomationBundleActivatorListenerInterface) l_appUrlGlobals (volatile! nil)]
        (JR/scall 'LogConfigTypeFactory :jm_getInstance_0)
        (vreset! l_appUrlGlobals (AppUrlGlobals/jnew_0))
        (JR/invoke @l_appUrlGlobals :jm_setWebappPath_1 "G:/mnt/bc/mydev/work_automation/automation/run/")
        (JR/scall 'URLGLOBALS :jm_init_1 @l_appUrlGlobals)
        (JR/scall 'WebappClassLoaderInfo :jm_setLoader_1 (JR/invoke (JR/class-name @l_appUrlGlobals) :jm_getClassLoader_0))
        (java.awt.EventQueue/invokeLater (let [] (JR/anon 'ARunnable nil {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (try (do
                    (JR/invoke @l_logUtil :jm_putF_3 "Running" jthis (JR/fget @l_commonStrings :RUN))
                    (InputAutomationJFrame/jstatic_set_INPUTAUTOMATION_JFRAME (InputAutomationJFrame/jnew_0))
                    (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_addListener_1 (InputAutomationJFrame/jm_getInstance_0))
                    (if (some? @l_inputAutomationBundleActivatorListenerInterface)
                        (do
                        (JR/invoke @l_inputAutomationBundleActivatorListenerInterface :jm_registerAsService_0)
                        (JR/invoke @l_inputAutomationBundleActivatorListenerInterface :jm_useServices_0)))
                    (JR/invoke (InputAutomationJFrame/jstatic_INPUTAUTOMATION_JFRAME) :jm_setVisible_1 true))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) jthis (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))} [])))))

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args)]
        (InputAutomationJFrame/jm_create_1 nil)))

    
(defn jm_getAutomationModuleConfigurationJPanel_0 [this]
  (let []
        (JR/fget this :automationModuleConfigurationJPanel)))

    
(defn jm_setAutomationModuleConfigurationJPanel_1 [this p_automationModuleConfigurationJPanel]
  (let [ l_automationModuleConfigurationJPanel (volatile! p_automationModuleConfigurationJPanel)]
        (JR/fset this :automationModuleConfigurationJPanel @l_automationModuleConfigurationJPanel)))
(JR/signature 'InputAutomationJFrame :jm_setAutomationModuleConfigurationJPanel_1 "Ljavax/swing/JPanel;" 'jm_setAutomationModuleConfigurationJPanel_1)

    
(defn jm_onAdd_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_ [this p_inputAutomationRobotChangeEvent]
  (let [ l_inputAutomationRobotChangeEvent (volatile! p_inputAutomationRobotChangeEvent) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "onAdd")
            (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_add_1 (JR/invoke (JR/invoke @l_inputAutomationRobotChangeEvent :jm_getInputAutomationRobotInterfaceWrapper_0) :jm_getInputRobotInterface_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onAdd" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_onAdd_1 "Lorg/allbinary/input/automation/robot/osgi/InputAutomationRobotChangeEvent;" 'jm_onAdd_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_)

(declare jm_onAdd_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_ jm_onAdd_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_)
(defn jm_onAdd_1 [& jargs]
  (JR/overload "jm_onAdd_1" [["Lorg/allbinary/input/automation/robot/osgi/InputAutomationRobotChangeEvent;" jm_onAdd_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_]["Lorg/allbinary/input/automation/configuration/InputAutomationConfigurationModuleChangeEvent;" jm_onAdd_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_]] (rest jargs) jargs))

    
(defn jm_onRemove_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_ [this p_inputAutomationRobotChangeEvent]
  (let [ l_inputAutomationRobotChangeEvent (volatile! p_inputAutomationRobotChangeEvent) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "onRemove")
            (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_add_1 (JR/invoke (JR/invoke @l_inputAutomationRobotChangeEvent :jm_getInputAutomationRobotInterfaceWrapper_0) :jm_getInputRobotInterface_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onRemove" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_onRemove_1 "Lorg/allbinary/input/automation/robot/osgi/InputAutomationRobotChangeEvent;" 'jm_onRemove_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_)

(declare jm_onRemove_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_ jm_onRemove_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_)
(defn jm_onRemove_1 [& jargs]
  (JR/overload "jm_onRemove_1" [["Lorg/allbinary/input/automation/robot/osgi/InputAutomationRobotChangeEvent;" jm_onRemove_1_oLorg_allbinary_input_automation_robot_osgi_InputAutomationRobotChangeEvent_]["Lorg/allbinary/input/automation/configuration/InputAutomationConfigurationModuleChangeEvent;" jm_onRemove_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_]] (rest jargs) jargs))

    
(defn jm_onAdd_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_ [this p_inputAutomationConfigurationChangeEvent]
  (let [ l_inputAutomationConfigurationChangeEvent (volatile! p_inputAutomationConfigurationChangeEvent) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "onAdd")
            (JR/invoke (JR/fget this :inputAutomationModuleConfigurations) :jm_add_1 (JR/invoke @l_inputAutomationConfigurationChangeEvent :jm_getInputAutomationModuleConfiguration_0))
            (JR/invoke this :jm_init_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onAdd" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_onAdd_1 "Lorg/allbinary/input/automation/configuration/InputAutomationConfigurationModuleChangeEvent;" 'jm_onAdd_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_)

    
(defn jm_onRemove_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_ [this p_inputAutomationConfigurationChangeEvent]
  (let [ l_inputAutomationConfigurationChangeEvent (volatile! p_inputAutomationConfigurationChangeEvent) l_inputAutomationConfiguration (volatile! nil) l_inputAutomationModuleConfigurationList (volatile! nil) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_inputAutomationModuleConfigurations (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "onRemove")
            (vreset! l_inputAutomationConfiguration (JR/fget (JR/scall 'InputAutomationConfigurationFactory :jm_getInstance_0) :inputAutomationConfiguration))
            (vreset! l_inputAutomationModuleConfigurationList (JR/invoke @l_inputAutomationConfiguration :jm_getInputAutomationModuleConfigurationList_0))
            (if (nil? @l_inputAutomationModuleConfigurationList)
                (do
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s "inputAutomationModuleConfigurationList: ") (JR/s @l_inputAutomationModuleConfigurationList)) this (JR/fget @l_commonStrings :INIT))
                (JR/jthrow (JR/jvm-new java.lang.Exception))))
            (vreset! l_inputAutomationModuleConfigurations (InputAutomationModuleConfigurations/jnew_1 (JR/invoke @l_inputAutomationConfiguration :jm_getInputAutomationModuleConfigurationList_0)))
            (JR/invoke @l_inputAutomationModuleConfigurations :jm_remove_1 (JR/invoke @l_inputAutomationConfigurationChangeEvent :jm_getInputAutomationModuleConfiguration_0))
            (JR/invoke this :jm_init_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onRemove" @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationJFrame :jm_onRemove_1 "Lorg/allbinary/input/automation/configuration/InputAutomationConfigurationModuleChangeEvent;" 'jm_onRemove_1_oLorg_allbinary_input_automation_configuration_InputAutomationConfigurationModuleChangeEvent_)



