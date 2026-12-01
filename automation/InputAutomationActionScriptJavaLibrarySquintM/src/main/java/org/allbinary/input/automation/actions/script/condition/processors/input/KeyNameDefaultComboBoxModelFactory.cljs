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

(ns KeyNameDefaultComboBoxModelFactory (:require-macros [JR]))

(JR/register 'KeyNameDefaultComboBoxModelFactory nil '[])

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
  (let [o (JR/alloc 'KeyNameDefaultComboBoxModelFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil l_defaultComboBoxModel (volatile! nil) l_keyArray (volatile! nil) l_keyAsString (volatile! nil) l_index (volatile! nil)]
        (vreset! l_defaultComboBoxModel (JR/jvm-new javax.swing.DefaultComboBoxModel))
        (vreset! l_keyArray (JR/scall 'KeySingletonFactory :jm_getArray_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_keyArray)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_keyAsString (java.awt.event.KeyEvent/getKeyText (JR/aget* @l_keyArray @l_index)))
            (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 @l_keyAsString)))
        @l_defaultComboBoxModel))



