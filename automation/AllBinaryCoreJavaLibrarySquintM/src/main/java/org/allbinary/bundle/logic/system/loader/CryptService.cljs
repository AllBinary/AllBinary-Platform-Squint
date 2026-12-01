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
;; package org.allbinary.bundle.logic.system.loader

(ns CryptService (:require-macros [JR]))

(JR/register 'CryptService nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :abCryptUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :abCryptUtil (JR/scall 'AbCryptUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke (JR/scall 'Globals :jm_getInstance_0) :jm_init_2 (JR/invoke (JR/class-name this) :jm_getClassLoader_0) "./")
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Set Globals: ") (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CryptService)] (jinit_0 o) o))

    
(defn jm_getDecryptedInputStream_3 [this p_abeClientInformation p_name p_inputStream]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_name (volatile! p_name) l_inputStream (volatile! p_inputStream) l_key (volatile! nil) l_decrypted (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_key (JR/invoke (JR/scall 'AbKeys :jm_getInstance_0) :jm_getKey_2 @l_abeClientInformation @l_name))
            (vreset! l_decrypted (JR/invoke (JR/fget this :abCryptUtil) :jm_decrypt_2 @l_inputStream @l_key))
            (JR/jreturn (JR/jvm-new java.io.ByteArrayInputStream @l_decrypted)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/invoke this :jm_showLicenseDialog_2 @l_abeClientInformation @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke this :jm_showLicenseDialog_2 @l_abeClientInformation @l_e)) :else (throw jt)))))
        nil)))
(JR/signature 'CryptService :jm_getDecryptedInputStream_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;Ljava/io/InputStream;" 'jm_getDecryptedInputStream_3)

    
(defn jm_showLicenseDialog_2 [this p_abeClientInformation p_e]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_e (volatile! p_e) l_basicTextJDialog (volatile! nil) l_abeLicenseInterface (volatile! nil) l_e2 (volatile! nil) l_e3 (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e)
            (vreset! l_basicTextJDialog (BasicTextJDialog/jnew_1 (JR/invoke @l_e :jm_getMessage_0)))
            (try (do
                (vreset! l_abeLicenseInterface (JR/invoke (JR/scall 'AbeLicenseInterfaceFactory :jm_getInstance_0) :jm_getLicenseInstance_1 @l_abeClientInformation))
                (if (not (JR/eq @l_abeLicenseInterface (JR/scall 'AbeNoLicense :jm_getInstance_0)))
                    (do
                    (if (JR/invoke @l_abeLicenseInterface :jm_isValid_0)
                        (do
                        (JR/invoke @l_basicTextJDialog :jm_setText_1 "Subscription Invalid"))))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je 'LicensingException) (do (vreset! l_e2 je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e2)) :else (throw jt)))))
            (JR/invoke @l_basicTextJDialog :jm_addCloseListener_1 (ExitCloseListener/jnew_0))
            (JR/invoke @l_basicTextJDialog :jm_setVisible_1 true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e3 je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e3)) :else (throw jt)))))))
(JR/signature 'CryptService :jm_showLicenseDialog_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/Exception;" 'jm_showLicenseDialog_2)



