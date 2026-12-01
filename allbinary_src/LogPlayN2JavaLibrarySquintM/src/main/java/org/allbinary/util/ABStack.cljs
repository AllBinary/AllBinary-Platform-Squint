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

(ns ABStack (:require-macros [JR]))

(JR/register 'ABStack 'java.util.Stack '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'java.util.Stack [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ABStack)] (jinit_0 o) o))

    
(defn jm_push_1 [this p_item]
  (let [ l_item (volatile! p_item)]
        (JR/invoke-super java.util.Stack this :jm_push_1 @l_item)))
(JR/signature 'ABStack :jm_push_1 "Lorg/allbinary/util/E;" 'jm_push_1)

    
(defn jm_pop_0 [this]
  (let []
        (JR/invoke-super java.util.Stack this :jm_pop_0)))

    
(defn jm_peek_0 [this]
  (let []
        (JR/invoke-super java.util.Stack this :jm_peek_0)))

    
(defn jm_empty_0 [this]
  (let []
        (JR/invoke-super java.util.Stack this :jm_empty_0)))

    
(defn jm_search_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Stack this :jm_search_1 @l_obj)))
(JR/signature 'ABStack :jm_search_1 "Ljava/lang/Object;" 'jm_search_1)

    
(defn jm_removeElement_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Stack this :jm_removeElement_1 @l_obj)))
(JR/signature 'ABStack :jm_removeElement_1 "Ljava/lang/Object;" 'jm_removeElement_1)



