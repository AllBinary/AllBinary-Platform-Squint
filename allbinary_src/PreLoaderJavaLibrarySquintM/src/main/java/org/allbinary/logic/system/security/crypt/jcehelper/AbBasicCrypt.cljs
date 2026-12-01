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
;; package org.allbinary.logic.system.security.crypt.jcehelper

(ns AbBasicCrypt (:require-macros [JR]))

(JR/register 'AbBasicCrypt nil '[CryptInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :cipher nil)
  (JR/fdefault this :secretKey nil)
  (JR/fdefault this :algorithm nil)
  (JR/fdefault this :key nil)
  this)

    
(defn jinit_2 [this p_algorithm p_key]
  (let [ l_algorithm (volatile! p_algorithm) l_key (volatile! p_key) l_commonStrings (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (JR/fset this :algorithm @l_algorithm)
            (JR/fset this :key (JR/invoke @l_key :jm_getBytes_0))
            (JR/invoke this :jm_init_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget @l_commonStrings :EXCEPTION) this "AbCrypt(alg,key)" @l_e)) :else (throw jt))))))
  this)

(defn jnew_2 [p_algorithm p_key ]
  (let [o (JR/alloc 'AbBasicCrypt)] (jinit_2 o p_algorithm p_key) o))

    
(defn jm_init_0 [this]
  (let [ l_sunJce (volatile! nil) l_keySpec (volatile! nil) l_keyFactory (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_sunJce (SunJCE/jnew_0))
            (java.security.Security/addProvider @l_sunJce)
            (vreset! l_keySpec (JR/invoke (JR/scall 'KeySpecFactory :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :algorithm) (JR/fget this :key)))
            (vreset! l_keyFactory (javax.crypto.SecretKeyFactory/getInstance (JR/fget this :algorithm)))
            (JR/fset this :secretKey (JR/invoke @l_keyFactory :jm_generateSecret_1 @l_keySpec))
            (JR/fset this :cipher (javax.crypto.Cipher/getInstance (JR/fget this :algorithm))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/scall 'PreLogUtil :jm_putOE_4 "init Failed" this (JR/fget @l_commonStrings :INIT) @l_e)) :else (throw jt)))))))

    
(defn jm_encrypt_1 [this p_array]
  (let [ l_array (volatile! p_array) l_ivArray (volatile! nil) l_encrypted (volatile! nil) l_result (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :cipher) :jm_init_2 javax.crypto.Cipher/ENCRYPT_MODE (JR/fget this :secretKey))
            (vreset! l_ivArray (JR/invoke (JR/fget this :secretKey) :jm_getEncoded_0))
            (vreset! l_encrypted (JR/invoke (JR/fget this :cipher) :jm_doFinal_1 @l_array))
            (vreset! l_result (JR/anew "BYTE" 1 (int (JR/unchecked-add (JR/alen @l_ivArray) (JR/alen @l_encrypted)))))
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "ivArray Length: ") (JR/s (JR/alen @l_ivArray))) this "encrypt")
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_ivArray)) (do (JR/vinc l_index 1 :int false))
                (JR/aset* @l_result @l_index (JR/aget* @l_ivArray @l_index))))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_encrypted)) (do (JR/vinc l_index 1 :int false))
                (JR/aset* @l_result (int (JR/unchecked-add @l_index (JR/alen @l_ivArray))) (JR/aget* @l_encrypted @l_index))))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 "Encrypt Failed" this "encrypt" @l_e)
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AbBasicCrypt :jm_encrypt_1 "[B" 'jm_encrypt_1)

    
(defn jm_decrypt_1 [this p_array]
  (let [ l_array (volatile! p_array) l_ivArray (volatile! nil) l_index (volatile! nil) l_result (volatile! nil) l_decrypted (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :cipher) :jm_init_2 javax.crypto.Cipher/DECRYPT_MODE (JR/fget this :secretKey))
            (vreset! l_ivArray (JR/anew "BYTE" 1 8))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index 8) (do (JR/vinc l_index 1 :int false))
                (JR/aset* @l_ivArray @l_index (JR/aget* @l_array @l_index))))
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "ivArray Length: ") (JR/s (JR/alen @l_ivArray))) this "encrypt")
            (vreset! l_result (JR/anew "BYTE" 1 (int (JR/unchecked-subtract (JR/alen @l_array) (JR/alen @l_ivArray)))))
            (do (vreset! l_index (JR/alen @l_ivArray))
                (JR/jfor false false (< @l_index (JR/alen @l_array)) (do (JR/vinc l_index 1 :int false))
                (JR/aset* @l_result (int (JR/unchecked-subtract @l_index (JR/alen @l_ivArray))) (JR/aget* @l_array @l_index))))
            (vreset! l_decrypted (JR/invoke (JR/fget this :cipher) :jm_doFinal_1 @l_result))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 "decrypt Failed" this "decrypt" @l_e)
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AbBasicCrypt :jm_decrypt_1 "[B" 'jm_decrypt_1)



