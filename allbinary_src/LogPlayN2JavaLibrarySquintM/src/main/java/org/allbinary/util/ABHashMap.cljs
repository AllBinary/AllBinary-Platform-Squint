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

(ns ABHashMap (:require-macros [JR]))

(JR/register 'ABHashMap 'java.util.HashMap '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'java.util.HashMap [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ABHashMap)] (jinit_0 o) o))

    
(defn jm_size_0 [this]
  (let []
        (JR/invoke-super java.util.HashMap this :jm_size_0)))

    
(defn jm_isEmpty_0 [this]
  (let []
        (JR/invoke-super java.util.HashMap this :jm_isEmpty_0)))

    
(defn jm_get_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke-super java.util.HashMap this :jm_get_1 @l_key)))
(JR/signature 'ABHashMap :jm_get_1 "Ljava/lang/Object;" 'jm_get_1)

    
(defn jm_containsKey_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke-super java.util.HashMap this :jm_containsKey_1 @l_key)))
(JR/signature 'ABHashMap :jm_containsKey_1 "Ljava/lang/Object;" 'jm_containsKey_1)

    
(defn jm_put_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value)]
        (JR/invoke-super java.util.HashMap this :jm_put_2 @l_key @l_value)))
(JR/signature 'ABHashMap :jm_put_2 "Lorg/allbinary/util/K;Lorg/allbinary/util/V;" 'jm_put_2)

    
(defn jm_putAll_1 [this p_map]
  (let [ l_map (volatile! p_map)]
        (JR/invoke-super java.util.HashMap this :jm_putAll_1 @l_map)))
(JR/signature 'ABHashMap :jm_putAll_1 "Ljava/util/Map;" 'jm_putAll_1)

    
(defn jm_remove_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke-super java.util.HashMap this :jm_remove_1 @l_key)))
(JR/signature 'ABHashMap :jm_remove_1 "Ljava/lang/Object;" 'jm_remove_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/invoke-super java.util.HashMap this :jm_clear_0)))

    
(defn jm_containsValue_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke-super java.util.HashMap this :jm_containsValue_1 @l_value)))
(JR/signature 'ABHashMap :jm_containsValue_1 "Ljava/lang/Object;" 'jm_containsValue_1)

    
(defn jm_keySet_0 [this]
  (let []
        (JR/invoke-super java.util.HashMap this :jm_keySet_0)))

    
(defn jm_entrySet_0 [this]
  (let []
        (JR/invoke-super java.util.HashMap this :jm_entrySet_0)))

    
(defn jm_getOrDefault_2 [this p_key p_defaultValue]
  (let [ l_key (volatile! p_key) l_defaultValue (volatile! p_defaultValue)]
        (JR/invoke-super java.util.HashMap this :jm_getOrDefault_2 @l_key @l_defaultValue)))
(JR/signature 'ABHashMap :jm_getOrDefault_2 "Ljava/lang/Object;Lorg/allbinary/util/V;" 'jm_getOrDefault_2)

    
(defn jm_putIfAbsent_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value)]
        (JR/invoke-super java.util.HashMap this :jm_putIfAbsent_2 @l_key @l_value)))
(JR/signature 'ABHashMap :jm_putIfAbsent_2 "Lorg/allbinary/util/K;Lorg/allbinary/util/V;" 'jm_putIfAbsent_2)

    
(defn jm_clone_0 [this]
  (let []
        (JR/invoke-super java.util.HashMap this :jm_clone_0)))



