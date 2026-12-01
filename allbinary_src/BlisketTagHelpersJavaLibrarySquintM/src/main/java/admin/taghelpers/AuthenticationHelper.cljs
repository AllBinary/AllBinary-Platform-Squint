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
;; package admin.taghelpers

(ns AuthenticationHelper (:require-macros [JR]))

(JR/register 'AuthenticationHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :authenticated nil)
  (JR/fdefault this :sessionUserName nil)
  (JR/fdefault this :role nil)
  (JR/fdefault this :timeout nil)
  (JR/fdefault this :attemptsInteger nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
        (jinit_2 this @l_hashMap (JR/invoke @l_pageContext :jm_getRequest_0)))
  this)

(declare jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_]["Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_]] (rest jargs) jargs))

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'AuthenticationHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_ [this p_hashMap p_httpServletRequest]
  (let [ l_hashMap (volatile! p_hashMap) l_httpServletRequest (volatile! p_httpServletRequest)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_httpServletRequest))
        (JR/invoke this :jm_getFormData_0)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke this :jm_outputSessionInfo_0) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :authenticated (JR/invoke (JR/fget this :weblisketSession) :jm_getAuthentication_0))
        (JR/fset this :sessionUserName (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0))
        (JR/fset this :role (JR/invoke (JR/fget this :weblisketSession) :jm_getRole_0))
        (JR/fset this :attemptsInteger (JR/invoke (JR/fget this :weblisketSession) :jm_getAttempts_0))
        (JR/fset this :timeout (JR/invoke (JR/fget this :weblisketSession) :jm_getTimeout_0))))

    
(defn jm_invalidateSession_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_clear_0)
            (JR/jreturn (long javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "invalidateSession()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_isSessionOld_0 [this]
  (let [ l_timeCreated (volatile! nil) l_sessionTimout (volatile! nil) l_calendar (volatile! nil) l_timeFirst (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (if (some? (JR/fget this :role))
            (do
            (vreset! l_timeCreated (JR/invoke (JR/fget this :weblisketSession) :jm_getCreationTime_0))
            (vreset! l_sessionTimout (JR/invoke (JR/fget this :role) :jm_getSessionTimeout_0))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_timeFirst (JR/unchecked-subtract (JR/invoke @l_calendar :jm_getTimeInMillis_0) @l_sessionTimout))
            (if (> @l_timeFirst @l_timeCreated)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Session Is Old - Timeout: ")
                    (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_sessionTimout)
                    (JR/invoke @l_stringBuffer :jm_append_1 " Eval: ")
                    (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_timeFirst)
                    (JR/invoke @l_stringBuffer :jm_append_1 " > ")
                    (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_timeCreated)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "isSessionOld()")))
                (JR/jreturn true))))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role Is Not In Session" this "isSessionOld()")))))
        (JR/invoke this :jm_isRarelyUsedSession_0))))

    
(defn jm_isRarelyUsedSession_0 [this]
  (let [ l_timeCreated (volatile! nil) l_lastAccess (volatile! nil) l_inactivityAllowed (volatile! nil) l_calendar (volatile! nil) l_timeFirst (volatile! nil) l_stringBuffer (volatile! nil)]
        (if (some? (JR/fget this :role))
            (do
            (vreset! l_timeCreated (JR/invoke (JR/fget this :weblisketSession) :jm_getCreationTime_0))
            (vreset! l_lastAccess (JR/invoke (JR/fget this :weblisketSession) :jm_getLastAccessedTime_0))
            (vreset! l_inactivityAllowed (JR/invoke (JR/fget this :role) :jm_getSessionInactivityTimeout_0))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_timeFirst (JR/unchecked-subtract (JR/invoke @l_calendar :jm_getTimeInMillis_0) @l_lastAccess))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Session Is Rarely Used - Timeout: ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_lastAccess)
                (JR/invoke @l_stringBuffer :jm_append_1 " Eval: ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_timeFirst)
                (JR/invoke @l_stringBuffer :jm_append_1 " > ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_inactivityAllowed)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "isRarelyUsedSession()"))))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role Is Not In Session" this "isRarelyUsedSession()")))))
        false))

    
(defn jm_validRole_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Trying New login<p/>")
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set valid role")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "validRole()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_invalidRole_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_setAuthenticated_1 false)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Sorry your username and password is invalid on this page. ")
            (JR/invoke @l_stringBuffer :jm_append_1 "Trying New login<p/>")
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set role invalid")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "invalidRole()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_isAuthenticated_0 [this]
  (let []
        (if (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_getFromString_1 (JR/fget this :authenticated))
            (do
            true)
            (do
            false))))

    
(defn jm_isAuthenticationSessionValid_1 [this p_roles]
  (let [ l_roles (volatile! p_roles) l_basicUserRole (volatile! nil) l_basicUserRoleArray (volatile! nil) l_size (volatile! nil) l_mustBeOfRole (volatile! nil) l_userEntityInterface (volatile! nil) l_userInterface (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (some? (JR/fget this :role))
                (do
                (if (JR/invoke this :jm_isAuthenticated_0)
                    (do
                    (if (some? (JR/fget this :sessionUserName))
                        (do
                        (vreset! l_basicUserRole (JR/invoke (JR/fget this :role) :jm_getBasicUserRole_0))
                        (vreset! l_basicUserRoleArray (JR/invoke @l_roles :jm_toArray_0))
                        (vreset! l_size (JR/alen @l_basicUserRoleArray))
                        (do (vreset! l_index 0)
                            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                            (vreset! l_mustBeOfRole (JR/aget* @l_basicUserRoleArray @l_index))
                            (if (JR/invoke @l_basicUserRole :jm_equals_1 @l_mustBeOfRole)
                                (do
                                (if (JR/invoke @l_basicUserRole :jm_equals_1 (JR/fget (JR/scall 'UserRoleFactory :jm_getInstance_0) :CUSTOMER))
                                    (do
                                    (vreset! l_userEntityInterface (JR/scall 'UserEntityFactory :jm_getInstance_0))
                                    (vreset! l_userInterface (JR/invoke @l_userEntityInterface :jm_getUser_1 (JR/fget this :sessionUserName)))
                                    (if (not (JR/invoke (JR/invoke @l_userInterface :jm_isSessionValid_0) :jm_booleanValue_0))
                                        (do
                                        (JR/jreturn false)))))
                                (JR/jreturn true)))))))
                    (JR/jreturn false))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role Is Not In Session" this "isAuthenticationSessionValid()")))))
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isAuthenticatedSessionValid()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'AuthenticationHelper :jm_isAuthenticationSessionValid_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_isAuthenticationSessionValid_1)

    
(defn jm_nextAttempt_0 [this]
  (let []
        (if (and (some? (JR/fget this :attemptsInteger)) (> (JR/invoke (JR/fget this :attemptsInteger) :jm_intValue_0) 0))
            (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_setAttempts_1 (long (int (JR/unchecked-add (JR/invoke (JR/fget this :attemptsInteger) :jm_intValue_0) 1)))))
            (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_setAttempts_1 (long 1))))))

    
(defn jm_processIfNewLogin_2 [this p_userName p_password]
  (let [ l_userName (volatile! p_userName) l_password (volatile! p_password) l_login (volatile! nil) l_userEntityInterface (volatile! nil) l_userInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Starting: ") (JR/s @l_userName)) this "processIfNewLogin()")))
            (if (and (and (and (some? @l_userName) (not (== (JR/invoke @l_userName :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0))) (some? @l_password)) (not (== (JR/invoke @l_password :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0)))
                (do
                (vreset! l_login nil)
                (vreset! l_userEntityInterface (JR/scall 'UserEntityFactory :jm_getInstance_0))
                (vreset! l_login (JR/invoke @l_userEntityInterface :jm_login_2 @l_userName @l_password))
                (if (== (JR/invoke @l_login :jm_compareTo_1 (JR/sget 'GLOBALS2 "LOGINSUCCESS")) 0)
                    (do
                    (vreset! l_userInterface (JR/invoke @l_userEntityInterface :jm_getUser_1 @l_userName))
                    (if (JR/invoke (JR/invoke @l_userInterface :jm_isSessionValid_0) :jm_booleanValue_0)
                        (do
                        (JR/invoke (JR/fget this :weblisketSession) :jm_setAttempts_1 (long 0))
                        (JR/jreturn true)))))
                (JR/invoke this :jm_nextAttempt_0)
                (JR/jreturn false)))
            (JR/invoke this :jm_nextAttempt_0)
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processIfNewLogin()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'AuthenticationHelper :jm_processIfNewLogin_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_processIfNewLogin_2)

    
(defn jm_processInvalidation_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_getFromString_1 (JR/fget this :timeout))
                (do
                (JR/invoke this :jm_invalidateSession_0)
                (JR/jreturn true)))
            (do
                (JR/invoke (JR/fget this :weblisketSession) :jm_setTimeout_1 (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :TRUE_STRING))
                (JR/jreturn false)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processInvalidation()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_outputSessionInfo_0 [this]
  (let [ l_calendar (volatile! nil) l_timeCreated (volatile! nil) l_stringBuffer (volatile! nil) l_lastAccess (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_timeCreated (JR/invoke (JR/fget this :weblisketSession) :jm_getCreationTime_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_lastAccess (JR/invoke (JR/fget this :weblisketSession) :jm_getLastAccessedTime_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Time Since Last Access: ") (JR/s (JR/unchecked-subtract (JR/invoke @l_calendar :jm_getTimeInMillis_0) @l_lastAccess)))) (JR/s "<br/>\n")))
            (if (some? (JR/fget this :role))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Auth: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :authenticated))
                (JR/invoke @l_stringBuffer :jm_append_1 " UserName: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :sessionUserName))
                (JR/invoke @l_stringBuffer :jm_append_1 " Role: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :role)))
                (JR/invoke @l_stringBuffer :jm_append_1 "<br/>\n")
                (JR/invoke @l_stringBuffer :jm_append_1 "Time Left: ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/unchecked-subtract (JR/invoke (JR/fget this :role) :jm_getSessionTimeout_0) (JR/unchecked-subtract (JR/invoke @l_calendar :jm_getTimeInMillis_0) @l_timeCreated)))
                (JR/invoke @l_stringBuffer :jm_append_1 "<br/>\n")
                (JR/invoke @l_stringBuffer :jm_append_1 "Inactivity Time Allowed: ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke (JR/fget this :role) :jm_getSessionTimeout_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "<br/>\n")
                (JR/invoke @l_stringBuffer :jm_append_1 "Inactivity Time Allowed: ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke (JR/fget this :role) :jm_getSessionInactivityTimeout_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "<br/>\n"))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Role Is Not Set<br/>\n")))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn "Error")) :else (throw jt))))))))

    
(defn jm_getRole_0 [this]
  (let []
        (JR/fget this :role)))



