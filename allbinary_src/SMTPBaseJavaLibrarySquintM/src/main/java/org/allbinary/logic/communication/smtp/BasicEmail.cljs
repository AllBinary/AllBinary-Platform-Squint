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

(ns BasicEmail (:require-macros [JR]))

(JR/register 'BasicEmail nil '[EmailInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :email nil)
  this)

    
(defn jinit_2 [this p_emailInfo p_to]
  (let [ l_emailInfo (volatile! p_emailInfo) l_to (volatile! p_to) l_basicEmailInfo (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_basicEmailInfo (JR/invoke @l_emailInfo :jm_getBasicEmailInfo_0))
        (JR/fset this :email (AbEmail/jnew_7 (JR/invoke (JR/invoke @l_basicEmailInfo :jm_getEmailServerConfigurationInterface_0) :jm_getSmtpServer_0) (JR/invoke (JR/invoke @l_basicEmailInfo :jm_getEmailServerConfigurationInterface_0) :jm_getAccountName_0) @l_to (JR/invoke @l_basicEmailInfo :jm_getSubject_0) (JR/invoke @l_basicEmailInfo :jm_getTextBody_0) (JR/invoke @l_emailInfo :jm_getHtmlAttachment_0) (JR/invoke @l_emailInfo :jm_getContentBase_0))))
  this)

(defn jnew_2 [p_emailInfo p_to ]
  (let [o (JR/alloc 'BasicEmail)] (jinit_2 o p_emailInfo p_to) o))

    
(defn jm_getEmail_0 [this]
  (let []
        (JR/invoke (JR/fget this :email) :jm_getEmail_0)))

    
(defn jm_getMimeMessage_0 [this]
  (let []
        (JR/invoke (JR/fget this :email) :jm_getMimeMessage_0)))

    
(defn jm_getDebugInfo_0 [this]
  (let []
        (JR/invoke (JR/fget this :email) :jm_getDebugInfo_0)))

    
(defn jm_log_0 [this]
  (let []
        (JR/invoke (JR/fget this :email) :jm_log_0)))

    
(defn jm_toHashMap_0 [this]
  (let []
        (JR/invoke (JR/fget this :email) :jm_toHashMap_0)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/invoke (JR/fget this :email) :jm_toXmlNode_1 @l_document)))
(JR/signature 'BasicEmail :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let []
        (JR/invoke (JR/fget this :email) :jm_toXmlDoc_0)))



