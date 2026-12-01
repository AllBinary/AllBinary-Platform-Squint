;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.osgi.framework

(ns NullServiceReference (:require-macros [JR]))

(JR/register 'NullServiceReference nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullServiceReference)] (jinit_0 o) o))

    
(defn jm_getProperty_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT)))
(JR/signature 'NullServiceReference :jm_getProperty_1 "Ljava/lang/String;" 'jm_getProperty_1)

    
(defn jm_getPropertyKeys_0 [this]
  (let []
        (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getArrayInstance_0)))

    
(defn jm_compareTo_1 [this p_o]
  (let [ l_o (volatile! p_o)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullServiceReference :jm_compareTo_1 "Ljava/lang/Object;" 'jm_compareTo_1)



