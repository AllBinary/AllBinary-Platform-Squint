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

(ns KeyCharDefaultComboBoxModelFactory (:require-macros [JR]))

(JR/register 'KeyCharDefaultComboBoxModelFactory nil '[])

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
  (let [o (JR/alloc 'KeyCharDefaultComboBoxModelFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil l_defaultComboBoxModel (volatile! nil) l_keyArray (volatile! nil) l_nextKey (volatile! nil) l_keyStroke (volatile! nil) l_keyChar (volatile! nil) l_index (volatile! nil)]
        (vreset! l_defaultComboBoxModel (JR/jvm-new javax.swing.DefaultComboBoxModel))
        (vreset! l_keyArray (JR/scall 'KeySingletonFactory :jm_getArray_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_keyArray)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextKey (JR/aget* @l_keyArray @l_index))
            (vreset! l_keyStroke (javax.swing.KeyStroke/getKeyStroke (JR/invoke @l_nextKey :jm_intValue_0) 0))
            (vreset! l_keyChar (JR/scall 'KeyStrokeMap :jm_getChar_1 @l_keyStroke))
            (JR/invoke @l_defaultComboBoxModel :jm_addElement_1 (JR/cs @l_keyChar))))
        @l_defaultComboBoxModel))



