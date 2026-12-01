;; Generated Code Do Not Modify
;; package org.allbinary.logic.control.crypt.file

(ns CryptFileReader (:require-macros [JR]))

(JR/register 'CryptFileReader nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_decryptedExtension p_encryptedExtension]
  (let [ l_decryptedExtension (volatile! p_decryptedExtension) l_encryptedExtension (volatile! p_encryptedExtension)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_2 [p_decryptedExtension p_encryptedExtension ]
  (let [o (JR/alloc 'CryptFileReader)] (jinit_2 o p_decryptedExtension p_encryptedExtension) o))

    
(defn jm_get_1 [this p_fileAbPath]
  (let [ l_fileAbPath (volatile! p_fileAbPath)]
        nil))
(JR/signature 'CryptFileReader :jm_get_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_get_1)

    
(defn jm_getInputStream_1 [this p_fileAbPath]
  (let [ l_fileAbPath (volatile! p_fileAbPath)]
        nil))
(JR/signature 'CryptFileReader :jm_getInputStream_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_getInputStream_1)



