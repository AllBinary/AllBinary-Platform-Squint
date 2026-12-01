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
;; package org.allbinary.logic.communication.smtp.event.modules.log

(ns LogUserEmailEventListenerModule (:require-macros [JR]))

(JR/register 'LogUserEmailEventListenerModule nil '[UserEmailEventListenerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LogUserEmailEventListenerModule)] (jinit_0 o) o))

    
(defn jm_onEmailSendRequest_1 [this p_userEmailInfoEvent]
  (let [ l_userEmailInfoEvent (volatile! p_userEmailInfoEvent) l_message (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_message (str (JR/s "Logging EmailEvent - Temporary Listener for debugging.\n\n") (JR/s (JR/to-string-of @l_userEmailInfoEvent))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_message this "onEmailSendRequest")))))
(JR/signature 'LogUserEmailEventListenerModule :jm_onEmailSendRequest_1 "Lorg/allbinary/logic/communication/smtp/event/EmailEvent;" 'jm_onEmailSendRequest_1)



