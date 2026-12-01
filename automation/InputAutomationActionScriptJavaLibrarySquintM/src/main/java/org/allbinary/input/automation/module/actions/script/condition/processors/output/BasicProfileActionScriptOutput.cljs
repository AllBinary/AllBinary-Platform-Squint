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
;; package org.allbinary.input.automation.module.actions.script.condition.processors.output

(ns BasicProfileActionScriptOutput (:require-macros [JR]))

(JR/register 'BasicProfileActionScriptOutput 'BasicProfileActionScriptProcessor '[ProfileActionScriptOutputInterface])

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
        (BasicProfileActionScriptProcessor/jinit_2 this @l_label @l_node) (jinitfields this))
  this)

(defn jnew_2 [p_label p_node ]
  (let [o (JR/alloc 'BasicProfileActionScriptOutput)] (jinit_2 o p_label p_node) o))

    
(defn jinit_1 [this p_label]
  (let [ l_label (volatile! p_label)]
        (BasicProfileActionScriptProcessor/jinit_1 this @l_label) (jinitfields this))
  this)

(defn jnew_1 [p_label ]
  (let [o (JR/alloc 'BasicProfileActionScriptOutput)] (jinit_1 o p_label) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'GenericProfileActionScriptOutputData "NAME")))
        @l_node))
(JR/signature 'BasicProfileActionScriptOutput :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



