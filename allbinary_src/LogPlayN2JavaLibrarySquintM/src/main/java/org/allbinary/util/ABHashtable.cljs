;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2026 AllBinary 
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
;; package org.allbinary.util

(ns ABHashtable (:require-macros [JR]))

(JR/register 'ABHashtable 'java.util.Hashtable '[])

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
        (JR/jsuper-init this 'java.util.Hashtable []) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ABHashtable)] (jinit_0 o) o))

    
(defn jm_size_0 [this]
  (let []
        (JR/invoke-super java.util.Hashtable this :jm_size_0)))

    
(defn jm_isEmpty_0 [this]
  (let []
        (JR/invoke-super java.util.Hashtable this :jm_isEmpty_0)))

    
(defn jm_elements_0 [this]
  (let []
        (JR/invoke-super java.util.Hashtable this :jm_elements_0)))

    
(defn jm_contains_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke-super java.util.Hashtable this :jm_contains_1 @l_value)))
(JR/signature 'ABHashtable :jm_contains_1 "Ljava/lang/Object;" 'jm_contains_1)

    
(defn jm_containsValue_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke-super java.util.Hashtable this :jm_containsValue_1 @l_value)))
(JR/signature 'ABHashtable :jm_containsValue_1 "Ljava/lang/Object;" 'jm_containsValue_1)

    
(defn jm_containsKey_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke-super java.util.Hashtable this :jm_containsKey_1 @l_key)))
(JR/signature 'ABHashtable :jm_containsKey_1 "Ljava/lang/Object;" 'jm_containsKey_1)

    
(defn jm_get_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke-super java.util.Hashtable this :jm_get_1 @l_key)))
(JR/signature 'ABHashtable :jm_get_1 "Ljava/lang/Object;" 'jm_get_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/invoke-super java.util.Hashtable this :jm_clear_0)))

    
(defn jm_clone_0 [this]
  (let []
        (JR/invoke-super java.util.Hashtable this :jm_clone_0)))

    
(defn jm_toString_0 [this]
  (let []
        (JR/invoke-super java.util.Hashtable this :jm_toString_0)))

    
(defn jm_equals_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Hashtable this :jm_equals_1 @l_obj)))
(JR/signature 'ABHashtable :jm_equals_1 "Ljava/lang/Object;" 'jm_equals_1)

    
(defn jm_hashCode_0 [this]
  (let []
        (JR/invoke-super java.util.Hashtable this :jm_hashCode_0)))



