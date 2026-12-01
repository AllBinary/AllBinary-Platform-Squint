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
;; package org.allbinary.input.automation.actions.script.condition

(ns ProfileActionScriptConditionFactory (:require-macros [JR]))

(JR/register 'ProfileActionScriptConditionFactory nil '[])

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
  (let [o (JR/alloc 'ProfileActionScriptConditionFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_node]
  (let [this nil l_node (volatile! p_node) l_profileActionScriptConditionInterface (volatile! nil)]
        (vreset! l_profileActionScriptConditionInterface nil)
        (if (some? (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/sget 'ColorAtActionScriptConditionData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
            (do
            (vreset! l_profileActionScriptConditionInterface (ColorAtActionScriptCondition/jnew_1 @l_node)))
            (if (some? (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/sget 'TimeIntervalActionScriptConditionData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
            (do
            (vreset! l_profileActionScriptConditionInterface (TimeIntervalActionScriptCondition/jnew_1 @l_node)))
            (if (some? (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/sget 'AlwaysActionScriptConditionData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
            (do
            (vreset! l_profileActionScriptConditionInterface (AlwaysActionScriptCondition/jnew_1 @l_node))))))
        @l_profileActionScriptConditionInterface))



