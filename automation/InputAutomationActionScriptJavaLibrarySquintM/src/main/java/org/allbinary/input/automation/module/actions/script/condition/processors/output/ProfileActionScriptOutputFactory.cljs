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

(ns ProfileActionScriptOutputFactory (:require-macros [JR]))

(JR/register 'ProfileActionScriptOutputFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ProfileActionScriptOutputFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_node]
  (let [this nil l_node (volatile! p_node) l_profileActionScriptOutputInterface (volatile! nil)]
        (vreset! l_profileActionScriptOutputInterface nil)
        (if (some? (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/sget 'ImageActionScriptOutputData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
            (do
            (vreset! l_profileActionScriptOutputInterface (ImageActionScriptOutput/jnew_1 @l_node)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Such ActionScript Output"))))
        @l_profileActionScriptOutputInterface))



