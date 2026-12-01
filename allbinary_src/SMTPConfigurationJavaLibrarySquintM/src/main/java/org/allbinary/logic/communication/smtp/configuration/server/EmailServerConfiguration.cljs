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
;; package org.allbinary.logic.communication.smtp.configuration.server

(ns EmailServerConfiguration (:require-macros [JR]))

(JR/register 'EmailServerConfiguration nil '[EmailServerConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :accountName nil)
  (JR/fdefault this :password nil)
  (JR/fdefault this :smtpServer nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let [ l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :CONSTRUCTOR))))
        (JR/invoke this :jm_setSmtpServer_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'EmailServerConfiguration)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this "EmailServerConfiguration(HashMap)")))
        (JR/invoke this :jm_setAccountName_1 (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'EmailServerConfigurationData "ACCOUNT")))
        (JR/invoke this :jm_setPassword_1 (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'EmailServerConfigurationData "PASSWORD")))
        (JR/invoke this :jm_setSmtpServer_1 (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'EmailServerConfigurationData "SERVER")))
        (JR/invoke this :jm_log_0))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'EmailServerConfiguration)] (jinit_1 o p_hashMap) o))

    
(defn jinit_3 [this p_account p_password p_server]
  (let [ l_account (volatile! p_account) l_password (volatile! p_password) l_server (volatile! p_server) l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this "EmailServerConfiguration(HashMap)")))
        (JR/invoke this :jm_setAccountName_1 @l_account)
        (JR/invoke this :jm_setPassword_1 @l_password)
        (JR/invoke this :jm_setSmtpServer_1 @l_server)
        (JR/invoke this :jm_log_0))
  this)

(defn jnew_3 [p_account p_password p_server ]
  (let [o (JR/alloc 'EmailServerConfiguration)] (jinit_3 o p_account p_password p_server) o))

    
(defn jm_setSmtpServer_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :smtpServer @l_value)))
(JR/signature 'EmailServerConfiguration :jm_setSmtpServer_1 "Ljava/lang/String;" 'jm_setSmtpServer_1)

    
(defn jm_getSmtpServer_0 [this]
  (let []
        (JR/fget this :smtpServer)))

    
(defn jm_getAccountName_0 [this]
  (let []
        (JR/fget this :accountName)))

    
(defn jm_setAccountName_1 [this p_accountName]
  (let [ l_accountName (volatile! p_accountName)]
        (JR/fset this :accountName @l_accountName)))
(JR/signature 'EmailServerConfiguration :jm_setAccountName_1 "Ljava/lang/String;" 'jm_setAccountName_1)

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/fget this :password)))

    
(defn jm_setPassword_1 [this p_password]
  (let [ l_password (volatile! p_password)]
        (JR/fset this :password @l_password)))
(JR/signature 'EmailServerConfiguration :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_log_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of this) this "EmailServerConfiguration")))))

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Email Server Configuration:\n") (JR/s "Smtp Server: \n"))) (JR/s (JR/invoke this :jm_getSmtpServer_0)))) (JR/s "\nAccount Name: "))) (JR/s (JR/invoke this :jm_getAccountName_0)))) (JR/s "\nPassword: "))) (JR/s (JR/invoke this :jm_getPassword_0)))))



