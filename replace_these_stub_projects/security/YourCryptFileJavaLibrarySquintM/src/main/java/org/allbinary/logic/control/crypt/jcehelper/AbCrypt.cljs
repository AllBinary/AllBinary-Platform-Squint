;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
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
;; package org.allbinary.logic.control.crypt.jcehelper

(ns AbCrypt (:require-macros [JR]))

(JR/register 'AbCrypt nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_algorithm p_key]
  (let [ l_algorithm (volatile! p_algorithm) l_key (volatile! p_key)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_2 [p_algorithm p_key ]
  (let [o (JR/alloc 'AbCrypt)] (jinit_2 o p_algorithm p_key) o))

    
(defn jm_encrypt_1 [this p_array]
  (let [ l_array (volatile! p_array)]
        nil))
(JR/signature 'AbCrypt :jm_encrypt_1 "[B" 'jm_encrypt_1)

    
(defn jm_decrypt_1 [this p_array]
  (let [ l_array (volatile! p_array)]
        nil))
(JR/signature 'AbCrypt :jm_decrypt_1 "[B" 'jm_decrypt_1)

    
(defn jm_mutilate_1 [this p_array]
  (let [ l_array (volatile! p_array)]
        nil))
(JR/signature 'AbCrypt :jm_mutilate_1 "[B" 'jm_mutilate_1)



