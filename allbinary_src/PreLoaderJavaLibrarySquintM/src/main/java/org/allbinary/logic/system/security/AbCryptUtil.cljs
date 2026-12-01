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
;; package org.allbinary.logic.system.security

(ns AbCryptUtil (:require-macros [JR]))

(JR/register 'AbCryptUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbCryptUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :streamUtil nil)
    (JR/fset this :streamUtil (JR/scall 'StreamUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbCryptUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbCryptUtil)] (jinit_0 o) o))

    
(defn jm_decrypt_2 [this p_inputStream p_key]
  (let [ l_inputStream (volatile! p_inputStream) l_key (volatile! p_key) l_outputStream (volatile! nil) l_abCrypt (volatile! nil)](JR/method
        (vreset! l_outputStream nil)
        (try (do
            (vreset! l_outputStream (JR/invoke (JR/fget this :streamUtil) :jm_get_3 @l_inputStream (JR/jvm-new java.io.ByteArrayOutputStream) (JR/anew "BYTE" 1 16384)))
            (vreset! l_abCrypt (AbCrypt/jnew_1 (JR/fget (JR/scall 'KeySpecFactory :jm_getInstance_0) :DESEDE)))
            (JR/invoke @l_abCrypt :jm_init_1 @l_key)
            (JR/jreturn (JR/invoke @l_abCrypt :jm_decrypt_1 (JR/invoke @l_outputStream :jm_toByteArray_0))))
            (finally
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_outputStream)
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_inputStream))))))
(JR/signature 'AbCryptUtil :jm_decrypt_2 "Ljava/io/InputStream;Ljava/lang/String;" 'jm_decrypt_2)



