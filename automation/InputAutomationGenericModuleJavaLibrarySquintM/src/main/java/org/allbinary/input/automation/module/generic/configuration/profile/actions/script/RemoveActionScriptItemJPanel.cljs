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
;; package org.allbinary.input.automation.module.generic.configuration.profile.actions.script

(ns RemoveActionScriptItemJPanel (:require-macros [JR]))

(JR/register 'RemoveActionScriptItemJPanel 'java.awt.Panel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :genericProfileActionJPanel nil)
  (JR/fdefault this :profileActionScriptConditionInterface nil)
  (JR/fdefault this :removeJButton nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_genericProfileActionJPanel p_profileActionScriptConditionInterface]
  (let [ l_genericProfileActionJPanel (volatile! p_genericProfileActionJPanel) l_profileActionScriptConditionInterface (volatile! p_profileActionScriptConditionInterface)]
    (JR/jsuper-init this 'java.awt.Panel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :genericProfileActionJPanel @l_genericProfileActionJPanel)
        (JR/fset this :profileActionScriptConditionInterface @l_profileActionScriptConditionInterface))
  this)

(defn jnew_2 [p_genericProfileActionJPanel p_profileActionScriptConditionInterface ]
  (let [o (JR/alloc 'RemoveActionScriptItemJPanel)] (jinit_2 o p_genericProfileActionJPanel p_profileActionScriptConditionInterface) o))

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :removeJButton (JR/jvm-new javax.swing.JButton))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout))
        (JR/invoke (JR/fget this :removeJButton) :jm_setText_1 "Remove")
        (JR/invoke (JR/fget this :removeJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_removeJButtonActionPerformed_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :removeJButton))))

    
(defn jm_removeJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_genericProfileAction (volatile! nil)](JR/method
        (vreset! l_genericProfileAction (JR/invoke (JR/fget this :genericProfileActionJPanel) :jm_getGenericProfileAction_0))
        (if (nil? @l_genericProfileAction)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "GenericProfileAction was null" this "removeJButtonActionPerformed")
            (JR/jreturn)))
        (JR/invoke (JR/invoke @l_genericProfileAction :jm_getGenericProfileActionScript_0) :jm_removeCondition_1 (JR/fget this :profileActionScriptConditionInterface))
        (JR/invoke (JR/fget this :genericProfileActionJPanel) :jm_updateProfileActionUI_0))))
(JR/signature 'RemoveActionScriptItemJPanel :jm_removeJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_removeJButtonActionPerformed_1)



