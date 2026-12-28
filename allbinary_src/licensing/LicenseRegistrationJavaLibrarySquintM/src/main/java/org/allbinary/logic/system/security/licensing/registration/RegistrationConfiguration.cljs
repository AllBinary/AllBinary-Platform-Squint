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
;; package org.allbinary.logic.system.security.licensing.registration

(ns RegistrationConfiguration (:require-macros [JR]))

(JR/register 'RegistrationConfiguration nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (RegistrationConfiguration/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :registrationCode nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :FILE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :registrationCode "No Registration Code")
    (JR/fset this :NAME "registrationid")
    (JR/fset this :FILE "Registration.dat")
  this)

    
(defn jinit_0 [this]
  (let [ l_commonStrings (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (if (JR/invoke (JR/scall 'FileFactory :jm_getInstance_0) :jm_isFile_1 (JR/fget this :FILE))
                (do
                (RegistrationConfiguration/jm_read_0 this))
                (do
                (JR/invoke this :jm_write_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :CONSTRUCTOR) @l_e)) :else (throw jt))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RegistrationConfiguration)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RegistrationConfiguration/jstatic_SINGLETON)))

    
(defn jm_read_0 [this]
  (let [ l_fileInputStreamFactory (volatile! nil) l_fileInputStream (volatile! nil) l_dataInputStream (volatile! nil)]
        (vreset! l_fileInputStreamFactory (JR/scall 'FileStreamFactory :jm_getInstance_0))
        (vreset! l_fileInputStream (JR/invoke @l_fileInputStreamFactory :jm_getFileInputStreamInstance_2 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget this :FILE)))
        (vreset! l_dataInputStream (JR/jvm-new java.io.DataInputStream @l_fileInputStream))
        (JR/invoke this :jm_setRegistrationCode_1 (JR/invoke @l_dataInputStream :jm_readUTF_0))
        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Read Configuration: ") :jm_append_1 (JR/to-string-of this))) this "read")))

    
(defn jm_write_0 [this]
  (let [ l_dataOutputStream (volatile! nil) l_fileInputStreamFactory (volatile! nil) l_fileOutputStream (volatile! nil)]
        (vreset! l_dataOutputStream nil)
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Write Configuration: ") :jm_append_1 (JR/to-string-of this))) this "write")
            (vreset! l_fileInputStreamFactory (JR/scall 'FileStreamFactory :jm_getInstance_0))
            (vreset! l_fileOutputStream (JR/invoke @l_fileInputStreamFactory :jm_getFileOutputStreamInstance_2 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget this :FILE)))
            (vreset! l_dataOutputStream (AbDataOutputStream/jnew_1 @l_fileOutputStream))
            (JR/invoke @l_dataOutputStream :jm_writeUTF_1 (JR/invoke this :jm_getRegistrationCode_0))
            (JR/invoke @l_dataOutputStream :jm_flush_0))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataOutputStream)))))

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Registration Code: ") :jm_append_1 (JR/invoke this :jm_getRegistrationCode_0)))))

    
(defn jm_setRegistrationCode_1 [this p_registrationCode]
  (let [ l_registrationCode p_registrationCode]
        (JR/fset this :registrationCode l_registrationCode)))
(JR/signature 'RegistrationConfiguration :jm_setRegistrationCode_1 "Ljava/lang/String;" 'jm_setRegistrationCode_1)

    
(defn jm_getRegistrationCode_0 [this]
  (let []
        (JR/fget this :registrationCode)))



