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

(ns AbEmail (:require-macros [JR]))

(JR/register 'AbEmail nil '[EmailInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :email nil)
  this)

    
(defn jinit_7 [this p_server p_from p_to p_subject p_textBody p_htmlAttachment p_contentBase]
  (let [ l_server (volatile! p_server) l_from (volatile! p_from) l_to (volatile! p_to) l_subject (volatile! p_subject) l_textBody (volatile! p_textBody) l_htmlAttachment (volatile! p_htmlAttachment) l_contentBase (volatile! p_contentBase)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
            (do
            (JR/fset this :email (Email/jnew_8 @l_from @l_to @l_subject @l_server @l_textBody @l_htmlAttachment @l_contentBase true)))
            (do
            (JR/fset this :email (Email/jnew_7 @l_from @l_to @l_subject @l_server @l_textBody @l_htmlAttachment @l_contentBase)))))
  this)

(defn jnew_7 [p_server p_from p_to p_subject p_textBody p_htmlAttachment p_contentBase ]
  (let [o (JR/alloc 'AbEmail)] (jinit_7 o p_server p_from p_to p_subject p_textBody p_htmlAttachment p_contentBase) o))

    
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
(JR/signature 'AbEmail :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getEmail_0 [this]
  (let []
        (JR/fget this :email)))

    
(defn jm_toXmlDoc_0 [this]
  (let []
        (JR/invoke (JR/fget this :email) :jm_toXmlDoc_0)))



