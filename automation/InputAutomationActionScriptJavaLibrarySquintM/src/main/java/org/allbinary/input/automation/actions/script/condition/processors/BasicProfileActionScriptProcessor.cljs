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
;; package org.allbinary.input.automation.actions.script.condition.processors

(ns BasicProfileActionScriptProcessor (:require-macros [JR]))

(JR/register 'BasicProfileActionScriptProcessor 'ProfileActionScriptItem '[ProfileActionScriptProcessorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_label p_node]
  (let [ l_label (volatile! p_label) l_node (volatile! p_node)]
        (ProfileActionScriptItem/jinit_2 this @l_label @l_node) (jinitfields this))
  this)

(defn jnew_2 [p_label p_node ]
  (let [o (JR/alloc 'BasicProfileActionScriptProcessor)] (jinit_2 o p_label p_node) o))

    
(defn jinit_1 [this p_label]
  (let [ l_label (volatile! p_label)]
        (ProfileActionScriptItem/jinit_1 this @l_label) (jinitfields this))
  this)

(defn jnew_1 [p_label ]
  (let [o (JR/alloc 'BasicProfileActionScriptProcessor)] (jinit_1 o p_label) o))

    
(defn jm_actionPerformed_1 [this p_actionEvent]
  (let [ l_actionEvent (volatile! p_actionEvent) l_profileActionScriptConditionInterface (volatile! nil)]
        (JR/invoke-super 'ProfileActionScriptItem this :jm_actionPerformed_1 @l_actionEvent)
        (if (== (JR/invoke (JR/invoke @l_actionEvent :jm_getActionCommand_0) :jm_compareTo_1 (JR/sget 'BasicProfileActionScriptProcessor "DELETE")) 0)
            (do
            (if (JR/instance-of (JR/invoke this :jm_getParent_0) 'ProfileActionScriptConditionInterface)
                (do
                (vreset! l_profileActionScriptConditionInterface (JR/invoke this :jm_getParent_0))
                (JR/invoke @l_profileActionScriptConditionInterface :jm_removeProcessor_1 this)
                (JR/invoke (JR/invoke (JR/scall 'JTreeInterfaceFactory :jm_getInstance_0) :jm_getJTreeInterface_0) :jm_updateJTree_0)))))))
(JR/signature 'BasicProfileActionScriptProcessor :jm_actionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_actionPerformed_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'GenericProfileActionScriptProcessorData "NAME")))
        @l_node))
(JR/signature 'BasicProfileActionScriptProcessor :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



