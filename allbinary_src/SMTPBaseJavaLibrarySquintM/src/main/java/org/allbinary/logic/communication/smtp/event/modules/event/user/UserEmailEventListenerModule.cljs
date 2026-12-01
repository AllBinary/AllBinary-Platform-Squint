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
;; package org.allbinary.logic.communication.smtp.event.modules.event.user

(ns UserEmailEventListenerModule (:require-macros [JR]))

(JR/register 'UserEmailEventListenerModule nil '[UserEmailEventListenerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :userInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_userInterface]
  (let [ l_userInterface (volatile! p_userInterface)]
    nil (jinitfields this)
        (JR/fset this :userInterface @l_userInterface))
  this)

(defn jnew_1 [p_userInterface ]
  (let [o (JR/alloc 'UserEmailEventListenerModule)] (jinit_1 o p_userInterface) o))

    
(defn jm_onEmailSendFailure_1 [this p_emailEvent]
  (let [ l_emailEvent (volatile! p_emailEvent) l_to (volatile! nil) l_email (volatile! nil)]
        (vreset! l_to (JR/invoke (JR/fget this :userInterface) :jm_getSecondaryEmail_0))
        (vreset! l_email (BasicEmail/jnew_2 (JR/invoke @l_emailEvent :jm_getEmailInfo_0) @l_to))
        (JR/invoke (JR/scall 'EmailQueueFactory :jm_getInstance_0) :jm_offer_1 (JR/invoke @l_email :jm_getEmail_0))))
(JR/signature 'UserEmailEventListenerModule :jm_onEmailSendFailure_1 "Lorg/allbinary/logic/communication/smtp/event/EmailEvent;" 'jm_onEmailSendFailure_1)

    
(defn jm_onEmailSendRequest_1 [this p_emailEvent]
  (let [ l_emailEvent (volatile! p_emailEvent) l_to (volatile! nil) l_email (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Add Email To Que For Sending: ") (JR/s (JR/to-string-of @l_emailEvent))) this "onEmailSendRequest")))
        (vreset! l_to (JR/invoke (JR/fget this :userInterface) :jm_getMainEmail_0))
        (vreset! l_email (BasicEmail/jnew_2 (JR/invoke @l_emailEvent :jm_getEmailInfo_0) @l_to))
        (JR/invoke (JR/scall 'EmailQueueFactory :jm_getInstance_0) :jm_offer_1 (JR/invoke @l_email :jm_getEmail_0))))
(JR/signature 'UserEmailEventListenerModule :jm_onEmailSendRequest_1 "Lorg/allbinary/logic/communication/smtp/event/EmailEvent;" 'jm_onEmailSendRequest_1)



