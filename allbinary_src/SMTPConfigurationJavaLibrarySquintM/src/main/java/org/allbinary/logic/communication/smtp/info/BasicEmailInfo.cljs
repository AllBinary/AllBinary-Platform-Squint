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
;; package org.allbinary.logic.communication.smtp.info

(ns BasicEmailInfo (:require-macros [JR]))

(JR/register 'BasicEmailInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :subject nil)
  (JR/fdefault this :textBody nil)
  (JR/fdefault this :emailServerConfigurationInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_subject p_textBody]
  (let [ l_subject (volatile! p_subject) l_textBody (volatile! p_textBody) l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :CONSTRUCTOR))))
        (JR/fset this :subject @l_subject)
        (JR/fset this :textBody @l_textBody))
  this)

(defn jnew_2 [p_subject p_textBody ]
  (let [o (JR/alloc 'BasicEmailInfo)] (jinit_2 o p_subject p_textBody) o))

    
(defn jm_getSubject_0 [this]
  (let []
        (JR/fget this :subject)))

    
(defn jm_getTextBody_0 [this]
  (let []
        (JR/fget this :textBody)))

    
(defn jm_getEmailServerConfigurationInterface_0 [this]
  (let []
        (JR/fget this :emailServerConfigurationInterface)))

    
(defn jm_setEmailServerConfigurationInterface_1 [this p_emailServerConfigurationInterface]
  (let [ l_emailServerConfigurationInterface (volatile! p_emailServerConfigurationInterface)]
        (JR/fset this :emailServerConfigurationInterface @l_emailServerConfigurationInterface)))
(JR/signature 'BasicEmailInfo :jm_setEmailServerConfigurationInterface_1 "Lorg/allbinary/logic/communication/smtp/configuration/server/EmailServerConfigurationInterface;" 'jm_setEmailServerConfigurationInterface_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getEmailServerConfigurationInterface_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "Subject: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getSubject_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nText Body: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTextBody_0))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_init_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))



