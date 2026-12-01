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
;; package org.allbinary.input.automation.actions.script.condition.processors.input

(ns InputAutomationTypeDefaultComboBoxModelFactory (:require-macros [JR]))

(JR/register 'InputAutomationTypeDefaultComboBoxModelFactory nil '[])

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
  (let [o (JR/alloc 'InputAutomationTypeDefaultComboBoxModelFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil l_defaultComboBoxModel (volatile! nil) l_set (volatile! nil) l_nameArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_defaultComboBoxModel (JR/jvm-new javax.swing.DefaultComboBoxModel))
        (vreset! l_set (JR/invoke (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_get_0) :jm_keySet_0))
        (vreset! l_nameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_nameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 (JR/aget* @l_nameArray @l_index))))
        @l_defaultComboBoxModel))



