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
;; package org.allbinary.logic.communication.http.request.session

(ns BasicWeblisketSession (:require-macros [JR]))

(JR/register 'BasicWeblisketSession nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :session nil)
  (JR/fdefault this :pageContext nil)
  this)

    
(defn jinit_1 [this p_pageContext]
  (let [ l_pageContext (volatile! p_pageContext) l_request (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :pageContext @l_pageContext)
        (vreset! l_request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/fset this :session (JR/invoke @l_request :jm_getSession_1 true)))
  this)

(defn jnew_1 [p_pageContext ]
  (let [o (JR/alloc 'BasicWeblisketSession)] (jinit_1 o p_pageContext) o))

    
(defn jm_setRole_1 [this p_aRole]
  (let [ l_aRole (volatile! p_aRole)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/to-string-of (JR/sget 'BasicUserRoleData "NAME")) @l_aRole)))
(JR/signature 'BasicWeblisketSession :jm_setRole_1 "Lorg/allbinary/business/user/role/BasicUserRole;" 'jm_setRole_1)

    
(defn jm_getRole_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/to-string-of (JR/sget 'BasicUserRoleData "NAME")))))

    
(defn jm_setPassword_1 [this p_password]
  (let [ l_password (volatile! p_password)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'UserData "PASSWORD") @l_password)))
(JR/signature 'BasicWeblisketSession :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_setUserName_1 [this p_userName]
  (let [ l_userName (volatile! p_userName)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'UserData "USERNAME") @l_userName)))
(JR/signature 'BasicWeblisketSession :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPaymentMethod_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) @l_value)))
(JR/signature 'BasicWeblisketSession :jm_setPaymentMethod_1 "Ljava/lang/String;" 'jm_setPaymentMethod_1)

    
(defn jm_setAuthenticated_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "AUTHENTICATED") (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :TRUE_STRING))))

    
(defn jm_setAttempts_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "ATTEMPTS") @l_value)))
(JR/signature 'BasicWeblisketSession :jm_setAttempts_1 "Ljava/lang/Integer;" 'jm_setAttempts_1)

    
(defn jm_setTimeout_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "TIMEOUT") @l_value)))
(JR/signature 'BasicWeblisketSession :jm_setTimeout_1 "Ljava/lang/String;" 'jm_setTimeout_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_value)))
(JR/signature 'BasicWeblisketSession :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_getWebAppPath_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'GLOBALS2 "WEBAPPPATH"))))

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'UserData "USERNAME"))))

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'UserData "PASSWORD"))))

    
(defn jm_getPaymentMethod_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")))))

    
(defn jm_getAuthentication_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'WeblisketSessionData "AUTHENTICATED"))))

    
(defn jm_getAttempts_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'WeblisketSessionData "ATTEMPTS"))))

    
(defn jm_getTimeout_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'WeblisketSessionData "TIMEOUT"))))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))))

    
(defn jm_setAuthenticated_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "AUTHENTICATED") (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE_STRING))))
(JR/signature 'BasicWeblisketSession :jm_setAuthenticated_1 "Z" 'jm_setAuthenticated_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "AUTHENTICATED"))
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "TIMEOUT"))
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/to-string-of (JR/sget 'BasicUserRoleData "NAME")))
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/sget 'UserData "USERNAME"))))

    
(defn jm_getCreationTime_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getCreationTime_0)))

    
(defn jm_getLastAccessedTime_0 [this]
  (let [ l_lastAccessedTime (volatile! nil)]
        (vreset! l_lastAccessedTime (JR/invoke (JR/fget this :session) :jm_getLastAccessedTime_0))
        @l_lastAccessedTime))



