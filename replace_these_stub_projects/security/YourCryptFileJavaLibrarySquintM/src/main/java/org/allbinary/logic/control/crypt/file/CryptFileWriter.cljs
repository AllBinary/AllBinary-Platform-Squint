;; Generated Code Do Not Modify
;; package org.allbinary.logic.control.crypt.file

(ns CryptFileWriter (:require-macros [JR]))

(JR/register 'CryptFileWriter nil '[])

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
  (let [o (JR/alloc 'CryptFileWriter)] (jinit_2 o p_decryptedExtension p_encryptedExtension) o))

    
(defn jm_write_2 [this p_fileAbPath p_document]
  (let [ l_fileAbPath (volatile! p_fileAbPath) l_document (volatile! p_document)]
        nil))
(JR/signature 'CryptFileWriter :jm_write_2 "Lorg/allbinary/logic/io/path/AbPath;Lorg/w3c/dom/Document;" 'jm_write_2)



