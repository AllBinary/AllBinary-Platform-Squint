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
;; package org.allbinary.logic.communication.smtp.email

(ns NewPasswordEmail (:require-macros [JR]))

(JR/register 'NewPasswordEmail nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :userInterface nil)
  (JR/fdefault this :newPassword nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_abeClientInformation p_userInterface p_newPassword]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_userInterface (volatile! p_userInterface) l_newPassword (volatile! p_newPassword)]
    nil (jinitfields this)
        (JR/fset this :abeClientInformation @l_abeClientInformation)
        (JR/fset this :userInterface @l_userInterface)
        (JR/fset this :newPassword @l_newPassword))
  this)

(defn jnew_3 [p_abeClientInformation p_userInterface p_newPassword ]
  (let [o (JR/alloc 'NewPasswordEmail)] (jinit_3 o p_abeClientInformation p_userInterface p_newPassword) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke this :jm_notifyStoreAdmin_0)
        (JR/invoke this :jm_notifyUser_0)))

    
(defn jm_notifyStoreAdmin_0 [this]
  (let [ l_emailSubject (volatile! nil) l_emailBody (volatile! nil) l_basicEmailInfo (volatile! nil) l_emailInfo (volatile! nil) l_adminUserEmailEventHandler (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "notifyStoreAdmin" this "notifyStoreAdmin")))
            (vreset! l_emailSubject (str (JR/s "New Password For User: ") (JR/s (JR/invoke (JR/fget this :userInterface) :jm_getUserName_0))))
            (vreset! l_emailBody (str (JR/s "New Password: ") (JR/s (JR/fget this :newPassword))))
            (vreset! l_basicEmailInfo (AdminEmailInfo/jnew_2 @l_emailSubject @l_emailBody))
            (vreset! l_emailInfo (EmailInfo/jnew_1 @l_basicEmailInfo))
            (vreset! l_adminUserEmailEventHandler (JR/invoke (JR/scall 'AdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) (JR/sget 'UserEmailEventNameData "NEWPASSWORD")))
            (JR/invoke @l_adminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "NEWPASSWORD") @l_emailInfo))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "emailAdmin" @l_e)))) :else (throw jt)))))))

    
(defn jm_notifyUser_0 [this]
  (let [ l_subject (volatile! nil) l_body (volatile! nil) l_basicEmailInfo (volatile! nil) l_emailInfo (volatile! nil) l_userEmailEventHandler (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Email User" this "notifyUser()")))
            (vreset! l_subject "New Password")
            (vreset! l_body (str (JR/s "New Password: ") (JR/s (JR/fget this :newPassword))))
            (vreset! l_basicEmailInfo (AdminEmailInfo/jnew_2 @l_subject @l_body))
            (vreset! l_emailInfo (EmailInfo/jnew_1 @l_basicEmailInfo))
            (vreset! l_userEmailEventHandler (JR/invoke (JR/scall 'UserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) (JR/sget 'UserEmailEventNameData "NEWPASSWORD") (JR/fget this :userInterface)))
            (JR/invoke @l_userEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "NEWPASSWORD") @l_emailInfo))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "notifyUser" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))



