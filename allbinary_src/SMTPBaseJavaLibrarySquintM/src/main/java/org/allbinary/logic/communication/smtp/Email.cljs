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
;; package org.allbinary.logic.communication.smtp

(ns Email (:require-macros [JR]))

(JR/register 'Email nil '[EmailInterface])

(def jsv_DEBUG (atom nil))
(def jsv_SMTP_HOST (atom nil))
(def jsv_SMTP_PORT (atom nil))
(def jsv_SMTP_USER (atom nil))
(def jsv_SMTP_RETURN_ADDRESS (atom nil))
(def jsv_SMTP_LOCAL_HOST (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DEBUG [] (JR/ensure-init jclinit-state jclinit) @jsv_DEBUG)
(defn jstatic_set_DEBUG [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEBUG v))
(defn jstatic_SMTP_HOST [] (JR/ensure-init jclinit-state jclinit) @jsv_SMTP_HOST)
(defn jstatic_set_SMTP_HOST [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SMTP_HOST v))
(defn jstatic_SMTP_PORT [] (JR/ensure-init jclinit-state jclinit) @jsv_SMTP_PORT)
(defn jstatic_set_SMTP_PORT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SMTP_PORT v))
(defn jstatic_SMTP_USER [] (JR/ensure-init jclinit-state jclinit) @jsv_SMTP_USER)
(defn jstatic_set_SMTP_USER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SMTP_USER v))
(defn jstatic_SMTP_RETURN_ADDRESS [] (JR/ensure-init jclinit-state jclinit) @jsv_SMTP_RETURN_ADDRESS)
(defn jstatic_set_SMTP_RETURN_ADDRESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SMTP_RETURN_ADDRESS v))
(defn jstatic_SMTP_LOCAL_HOST [] (JR/ensure-init jclinit-state jclinit) @jsv_SMTP_LOCAL_HOST)
(defn jstatic_set_SMTP_LOCAL_HOST [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SMTP_LOCAL_HOST v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DEBUG "mail.debug")
    (reset! jsv_SMTP_HOST "mail.smtp.host")
    (reset! jsv_SMTP_PORT "mail.smtp.port")
    (reset! jsv_SMTP_USER "mail.smtp.user")
    (reset! jsv_SMTP_RETURN_ADDRESS "mail.from")
    (reset! jsv_SMTP_LOCAL_HOST "mail.smtp.localhost")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :msg nil)
  (JR/fdefault this :properties nil)
  (JR/fdefault this :bs nil)
  (JR/fdefault this :isDebug false)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_7 [this p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase]
  (let [ l_from (volatile! p_from) l_to (volatile! p_to) l_subject (volatile! p_subject) l_server (volatile! p_server) l_textBody (volatile! p_textBody) l_htmlAttachment (volatile! p_htmlAttachment) l_contentBase (volatile! p_contentBase)]
    nil (jinitfields this)
        (JR/fset this :isDebug false)
        (JR/invoke this :jm_init_7 @l_from @l_to @l_subject @l_server @l_textBody @l_htmlAttachment @l_contentBase))
  this)

(defn jnew_7 [p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase ]
  (let [o (JR/alloc 'Email)] (jinit_7 o p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase) o))

    
(defn jinit_8 [this p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase p_isDebug]
  (let [ l_from (volatile! p_from) l_to (volatile! p_to) l_subject (volatile! p_subject) l_server (volatile! p_server) l_textBody (volatile! p_textBody) l_htmlAttachment (volatile! p_htmlAttachment) l_contentBase (volatile! p_contentBase) l_isDebug (volatile! p_isDebug)]
    nil (jinitfields this)
        (JR/fset this :isDebug @l_isDebug)
        (JR/invoke this :jm_init_7 @l_from @l_to @l_subject @l_server @l_textBody @l_htmlAttachment @l_contentBase))
  this)

(defn jnew_8 [p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase p_isDebug ]
  (let [o (JR/alloc 'Email)] (jinit_8 o p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase p_isDebug) o))

    
(defn jm_init_7 [this p_from p_to p_subject p_server p_textBody p_htmlAttachment p_contentBase]
  (let [ l_from (volatile! p_from) l_to (volatile! p_to) l_subject (volatile! p_subject) l_server (volatile! p_server) l_textBody (volatile! p_textBody) l_htmlAttachment (volatile! p_htmlAttachment) l_contentBase (volatile! p_contentBase) l_stringValidationUtil (volatile! nil) l_mimeBodyParts (volatile! nil) l_internetHeaders (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (vreset! l_mimeBodyParts (JR/anew "Object" 1 (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_htmlAttachment)) 2 1)))
            (JR/aset* @l_mimeBodyParts 0 (JR/jvm-new javax.mail.internet.MimeBodyPart))
            (JR/invoke (JR/aget* @l_mimeBodyParts 0) :jm_setText_1 @l_textBody)
            (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_htmlAttachment))
                (do
                (vreset! l_internetHeaders (JR/jvm-new javax.mail.internet.InternetHeaders))
                (JR/invoke @l_internetHeaders :jm_addHeader_2 "Content-Type" "text/html")
                (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_contentBase))
                    (do
                    (JR/invoke @l_internetHeaders :jm_addHeader_2 "Content-Base" @l_contentBase)))
                (JR/aset* @l_mimeBodyParts 1 (JR/jvm-new javax.mail.internet.MimeBodyPart @l_internetHeaders (JR/invoke @l_htmlAttachment :jm_getBytes_0)))))
            (JR/invoke this :jm_init_8 @l_server nil (JR/afrom "Object" 1 [(JR/jvm-new javax.mail.internet.InternetAddress @l_from)]) (JR/afrom "Object" 1 [(JR/jvm-new javax.mail.internet.InternetAddress @l_to)]) nil nil @l_subject @l_mimeBodyParts))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "emailConstructor" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'Email :jm_init_7 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_init_7)

    
(defn jm_init_8 [this p_server p_authenticator p_addresses_from p_addresses_to p_addresses_cc p_addresses_bcc p_subject p_mimeBodyParts]
  (let [ l_server (volatile! p_server) l_authenticator (volatile! p_authenticator) l_addresses_from (volatile! p_addresses_from) l_addresses_to (volatile! p_addresses_to) l_addresses_cc (volatile! p_addresses_cc) l_addresses_bcc (volatile! p_addresses_bcc) l_subject (volatile! p_subject) l_mimeBodyParts (volatile! p_mimeBodyParts) l_hostName (volatile! nil) l_e (volatile! nil) l_session (volatile! nil) l_printStream (volatile! nil) l_mimeMultipart (volatile! nil) l_i (volatile! nil)]
        (JR/fset this :properties (JR/jvm-new java.util.Properties))
        (JR/invoke (JR/fget this :properties) :jm_put_2 (Email/jstatic_SMTP_HOST) @l_server)
        (try (do
            (vreset! l_hostName (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_hostName)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Unable to get HostName so using fake" this "init()")))
                (JR/invoke (JR/fget this :properties) :jm_put_2 (Email/jstatic_SMTP_LOCAL_HOST) "FakeHostName"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Continuing on Exception: Unable to get HostName" this "init()" @l_e)))
            (JR/invoke (JR/fget this :properties) :jm_put_2 (Email/jstatic_SMTP_LOCAL_HOST) "FakeHostName")) :else (throw jt)))))
        (if (JR/fget this :isDebug)
            (do
            (JR/invoke (JR/fget this :properties) :jm_put_2 (Email/jstatic_DEBUG) "true")))
        (vreset! l_session (javax.mail.Session/getInstance (JR/fget this :properties) @l_authenticator))
        (if (JR/fget this :isDebug)
            (do
            (JR/invoke @l_session :jm_setDebug_1 true)
            (JR/fset this :bs (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_printStream (JR/jvm-new java.io.PrintStream (JR/fget this :bs)))
            (JR/invoke @l_session :jm_setDebugOut_1 @l_printStream)))
        (JR/fset this :msg (JR/jvm-new javax.mail.internet.MimeMessage @l_session))
        (JR/invoke (JR/fget this :msg) :jm_addFrom_1 @l_addresses_from)
        (JR/invoke (JR/fget this :msg) :jm_setRecipients_2 javax.mail.Message$RecipientType/TO @l_addresses_to)
        (JR/invoke (JR/fget this :msg) :jm_setRecipients_2 javax.mail.Message$RecipientType/CC @l_addresses_cc)
        (JR/invoke (JR/fget this :msg) :jm_setRecipients_2 javax.mail.Message$RecipientType/BCC @l_addresses_bcc)
        (JR/invoke (JR/fget this :msg) :jm_setSubject_1 @l_subject)
        (vreset! l_mimeMultipart (JR/jvm-new javax.mail.internet.MimeMultipart))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i (JR/alen @l_mimeBodyParts)) (do (JR/vinc l_i 1 :int false))
            (JR/invoke @l_mimeMultipart :jm_addBodyPart_1 (JR/aget* @l_mimeBodyParts @l_i))))
        (JR/invoke (JR/fget this :msg) :jm_setContent_1 @l_mimeMultipart)))
(JR/signature 'Email :jm_init_8 "Ljava/lang/String;Ljavax/mail/Authenticator;[Ljavax/mail/internet/InternetAddress;[Ljavax/mail/internet/InternetAddress;[Ljavax/mail/internet/InternetAddress;[Ljavax/mail/internet/InternetAddress;Ljava/lang/String;[Ljavax/mail/internet/MimeBodyPart;" 'jm_init_8)

    
(defn jm_getMimeMessage_0 [this]
  (let []
        (JR/fget this :msg)))

    
(defn jm_getDebugInfo_0 [this]
  (let []
        (if (JR/fget this :isDebug)
            (do
            (str (JR/s "More Logging Before This To Standard Out: ") (JR/s (JR/new-string (JR/to-string-of (JR/fget this :bs))))))
            (do
            "Debugging Is Off"))))

    
(defn jm_log_0 [this]
  (let []
        (str (JR/s "\nHashMap: ") (JR/s (JR/to-string-of (JR/invoke this :jm_toHashMap_0))))))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_addresses (volatile! nil) l_index (volatile! nil) l_mimeMultipart (volatile! nil) l_content (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailData "SERVER") (JR/invoke (JR/fget this :properties) :jm_get_1 (Email/jstatic_SMTP_HOST)))
            (vreset! l_addresses (JR/invoke (JR/fget this :msg) :jm_getFrom_0))
            (if (some? @l_addresses)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen @l_addresses)) (do (JR/vinc l_index 1 :int false))
                    (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailData "FROM") (JR/to-string-of (JR/aget* @l_addresses @l_index)))))))
            (vreset! l_addresses (JR/invoke (JR/fget this :msg) :jm_getRecipients_1 javax.mail.Message$RecipientType/TO))
            (if (some? @l_addresses)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen @l_addresses)) (do (JR/vinc l_index 1 :int false))
                    (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailData "TO") (JR/to-string-of (JR/aget* @l_addresses @l_index)))))))
            (vreset! l_addresses (JR/invoke (JR/fget this :msg) :jm_getRecipients_1 javax.mail.Message$RecipientType/CC))
            (if (some? @l_addresses)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen @l_addresses)) (do (JR/vinc l_index 1 :int false))
                    (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailData "CC") (JR/to-string-of (JR/aget* @l_addresses @l_index)))))))
            (vreset! l_addresses (JR/invoke (JR/fget this :msg) :jm_getRecipients_1 javax.mail.Message$RecipientType/BCC))
            (if (some? @l_addresses)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen @l_addresses)) (do (JR/vinc l_index 1 :int false))
                    (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailData "BCC") (JR/to-string-of (JR/aget* @l_addresses @l_index)))))))
            (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailData "SUBJECT") (JR/invoke (JR/fget this :msg) :jm_getSubject_0))
            (vreset! l_mimeMultipart (JR/invoke (JR/fget this :msg) :jm_getContent_0))
            (if (some? @l_mimeMultipart)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/invoke @l_mimeMultipart :jm_getCount_0)) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_content (JR/invoke (JR/invoke @l_mimeMultipart :jm_getBodyPart_1 @l_index) :jm_getContent_0))
                    (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailData "CONTENT") @l_content)))))
            (JR/jreturn @l_hashMap))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toHashMap()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'EmailData "NAME") (JR/invoke this :jm_toHashMap_0)))
        @l_node))
(JR/signature 'Email :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :NOT_IMPLEMENTED)))))



