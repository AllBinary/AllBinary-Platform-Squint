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

(ns BasicProfileActionScriptProcessorNode (:require-macros [JR]))

(JR/register 'BasicProfileActionScriptProcessorNode nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_actionNode (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_actionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'GenericProfileActionScriptProcessorData "NAME") (JR/invoke @l_node :jm_getChildNodes_0))))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'BasicProfileActionScriptProcessorNode)] (jinit_1 o p_node) o))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicProfileActionScriptProcessorNode)] (jinit_0 o) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'GenericProfileActionScriptProcessorData "NAME")))
        @l_node))
(JR/signature 'BasicProfileActionScriptProcessorNode :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



