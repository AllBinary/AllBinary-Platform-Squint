;; Generated Code Do Not Modify
;; package org.allbinary.logic.control.crypt

(ns SuperCrypt (:require-macros [JR]))

(JR/register 'SuperCrypt nil '[])

(def jsv_KEYMAX (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_KEYMAX [] (JR/ensure-init jclinit-state jclinit) @jsv_KEYMAX)
(defn jstatic_set_KEYMAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_KEYMAX v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_KEYMAX 0)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_key]
  (let [ l_key (volatile! p_key)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_key ]
  (let [o (JR/alloc 'SuperCrypt)] (jinit_1 o p_key) o))

    
(defn jm_encrypt_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'SuperCrypt :jm_encrypt_1 "Ljava/lang/String;" 'jm_encrypt_1)

    
(defn jm_decrypt_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'SuperCrypt :jm_decrypt_1 "Ljava/lang/String;" 'jm_decrypt_1)



