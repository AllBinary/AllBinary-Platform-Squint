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
;; package admin.tags

(ns FileAuthenticationTag (:require-macros [JR]))

(JR/register 'FileAuthenticationTag 'CustomTagSupport '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :attemptsInteger nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :command nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :password nil)
  (JR/fdefault this :newPassword nil)
  (JR/fdefault this :authenticated nil)
  (JR/fdefault this :sessionUserName nil)
  (JR/fdefault this :role nil)
  (JR/fdefault this :timeout nil)
  (JR/fdefault this :roles nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (CustomTagSupport/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FileAuthenticationTag)] (jinit_0 o) o))

    
(defn jm_setCommand_1 [this p_command]
  (let [ l_command p_command]
        (JR/fset this :command l_command)))
(JR/signature 'FileAuthenticationTag :jm_setCommand_1 "Ljava/lang/String;" 'jm_setCommand_1)

    
(defn jm_setUserName_1 [this p_userName]
  (let [ l_userName p_userName]
        (JR/fset this :userName l_userName)))
(JR/signature 'FileAuthenticationTag :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPassword_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :password l_value)))
(JR/signature 'FileAuthenticationTag :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_setNewPassword_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :newPassword l_value)))
(JR/signature 'FileAuthenticationTag :jm_setNewPassword_1 "Ljava/lang/String;" 'jm_setNewPassword_1)

    
(defn jm_setRoles_1 [this p_values]
  (let [ l_values p_values]
        (JR/fset this :roles l_values)))
(JR/signature 'FileAuthenticationTag :jm_setRoles_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setRoles_1)

    
(defn jm_makeSessionValid_2 [this p_storedRole p_userName]
  (let [ l_storedRole p_storedRole l_userName p_userName]
        (JR/invoke (JR/fget this :weblisketSession) :jm_setAuthenticated_0)
        (JR/invoke (JR/fget this :weblisketSession) :jm_setRole_1 l_storedRole)
        (JR/invoke (JR/fget this :weblisketSession) :jm_setUserName_1 l_userName)
        (JR/invoke (JR/fget this :request) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "REMOVABLEUSERNAME"))
        (JR/invoke (JR/fget this :request) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "REMOVABLEPASSWORD"))))
(JR/signature 'FileAuthenticationTag :jm_makeSessionValid_2 "Lorg/allbinary/business/user/role/BasicUserRole;Ljava/lang/String;" 'jm_makeSessionValid_2)

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :authenticated (JR/invoke (JR/fget this :weblisketSession) :jm_getAuthentication_0))
        (JR/fset this :sessionUserName (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0))
        (JR/fset this :role (JR/invoke (JR/fget this :weblisketSession) :jm_getRole_0))
        (JR/fset this :attemptsInteger (JR/invoke (JR/fget this :weblisketSession) :jm_getAttempts_0))
        (JR/fset this :timeout (JR/invoke (JR/fget this :weblisketSession) :jm_getTimeout_0))))

    
(defn jm_nextAttempt_0 [this]
  (let []
        (if (and (some? (JR/fget this :attemptsInteger)) (> (JR/invoke (JR/fget this :attemptsInteger) :jm_intValue_0) 0))
            (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_setAttempts_1 (long (int (JR/unchecked-add (JR/invoke (JR/fget this :attemptsInteger) :jm_intValue_0) 1)))))
            (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_setAttempts_1 (long 1))))))

    
(defn jm_changePassword_0 [this]
  (let [ l_userName (volatile! nil) l_password (volatile! nil) l_newPassword (volatile! nil) l_newReenteredPassword (volatile! nil) l_installerInfo (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_userName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLEUSERNAME")))
            (vreset! l_password (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLEPASSWORD")))
            (vreset! l_newPassword (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLENEWPASSWORD")))
            (vreset! l_newReenteredPassword (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLEREENTERNEWPASSWORD")))
            (if (not (== (JR/invoke @l_newPassword :jm_compareTo_1 @l_newReenteredPassword) 0))
                (do
                (JR/jreturn false)))
            (vreset! l_installerInfo (InstallerInfo/jnew_0))
            (if (JR/invoke @l_installerInfo :jm_isValid_2 @l_userName @l_password)
                (do
                (JR/invoke @l_installerInfo :jm_setPassword_1 @l_newPassword)
                (JR/invoke @l_installerInfo :jm_write_0)
                (JR/invoke (JR/fget this :weblisketSession) :jm_setUserName_1 @l_userName)
                (JR/invoke (JR/fget this :weblisketSession) :jm_setPassword_1 @l_newPassword)
                (JR/jreturn true)))
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "invalidateSession()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_invalidateSession_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_clear_0)
            (JR/jreturn (JR/invoke (long javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE) :jm_intValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "invalidateSession()" @l_e)))
            (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY)) :else (throw jt))))))))

    
(defn jm_isSessionOld_0 [this]
  (let [ l_timeCreated (volatile! nil) l_sessionTimout (volatile! nil) l_calendar (volatile! nil) l_timeFirst (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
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
                    (JR/jreturn (JR/invoke true :jm_booleanValue_0)))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role Is Not In Session" this "isSessionOld()")))))
            (JR/jreturn (JR/invoke (FileAuthenticationTag/jm_isRarelyUsedSession_0 this) :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isSessionOld()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_isRarelyUsedSession_0 [this]
  (let [ l_timeCreated (volatile! nil) l_lastAccess (volatile! nil) l_timePassed (volatile! nil) l_calendar (volatile! nil) l_timeFirst (volatile! nil) l_stringBuffer (volatile! nil)]
        (if (some? (JR/fget this :role))
            (do
            (vreset! l_timeCreated (JR/invoke (JR/fget this :weblisketSession) :jm_getCreationTime_0))
            (vreset! l_lastAccess (JR/invoke (JR/fget this :weblisketSession) :jm_getLastAccessedTime_0))
            (vreset! l_timePassed (JR/invoke (JR/fget this :role) :jm_getSessionInactivityTimeout_0))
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
                (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_timePassed)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "isRarelyUsedSession()"))))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :AUTHENTICATION))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role Is Not In Session" this "isRarelyUsedSession()")))))
        false))

    
(defn jm_isRoleValid_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (FileAuthenticationTag/jm_makeSessionValid_2 this (JR/fget (JR/scall 'BasicUserRoleFactory :jm_getInstance_0) :INSTALLER) (JR/fget this :userName))
            (JR/jreturn (JR/invoke true :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isRoleValid()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validRole_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Trying New login<p>")
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set valid role")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "validRole()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_invalidRole_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :weblisketSession) :jm_setAuthenticated_1 false)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Sorry your username and password is invalid on this page.")
            (JR/invoke @l_stringBuffer :jm_append_1 "Trying New login<p>")
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set role invalid")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "invalidRole()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_isAuthenticationSessionValid_0 [this]
  (let [ l_size (volatile! nil) l_mustBeOfRole (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_getFromString_1 (JR/fget this :authenticated))
                (do
                (vreset! l_size (JR/invoke (JR/fget this :roles) :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_mustBeOfRole (JR/invoke (JR/fget this :roles) :jm_get_1 @l_index))
                    (if (and (some? (JR/fget this :sessionUserName)) (JR/invoke (JR/fget this :role) :jm_equals_1 @l_mustBeOfRole))
                        (do
                        (JR/jreturn (JR/invoke true :jm_booleanValue_0))))))
                (JR/jreturn (JR/invoke false :jm_booleanValue_0))))
            (JR/jreturn (JR/invoke false :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isAuthenticationSessionValid()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_processIfNewLogin_0 [this]
  (let [ l_login (volatile! nil) l_installerInfo (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Starting for User: ") (JR/s (JR/fget this :userName)))) (JR/s " Attempt: "))) (JR/s (JR/invoke (JR/fget this :weblisketSession) :jm_getAttempts_0))) this "processIfNewLogin()")))
            (if (and (and (and (some? (JR/fget this :userName)) (not (== (JR/invoke (JR/fget this :userName) :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0))) (some? (JR/fget this :password))) (not (== (JR/invoke (JR/fget this :password) :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0)))
                (do
                (vreset! l_login nil)
                (vreset! l_installerInfo (InstallerInfo/jnew_0))
                (if (JR/invoke @l_installerInfo :jm_isValid_2 (JR/fget this :userName) (JR/fget this :password))
                    (do
                    (vreset! l_login (JR/sget 'GLOBALS2 "LOGINSUCCESS")))
                    (do
                    (vreset! l_login (JR/sget 'GLOBALS2 "LOGINFAILED"))))
                (if (== (JR/invoke @l_login :jm_compareTo_1 (JR/sget 'GLOBALS2 "LOGINSUCCESS")) 0)
                    (do
                    (JR/invoke (JR/fget this :weblisketSession) :jm_setAttempts_1 (long 0))
                    (JR/jreturn (JR/invoke true :jm_booleanValue_0))))
                (JR/invoke this :jm_nextAttempt_0)
                (JR/jreturn (JR/invoke false :jm_booleanValue_0))))
            (JR/invoke this :jm_nextAttempt_0)
            (JR/jreturn (JR/invoke false :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processIfNewLogin()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_processInvalidation_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_getFromString_1 (JR/fget this :timeout))
                (do
                (FileAuthenticationTag/jm_invalidateSession_0 this)
                (JR/jreturn (JR/invoke true :jm_booleanValue_0))))
            (do
                (JR/invoke (JR/fget this :weblisketSession) :jm_setTimeout_1 (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :TRUE_STRING))
                (JR/jreturn (JR/invoke false :jm_booleanValue_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isSetToInvalidate()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_stringUtil (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
            (JR/fset this :request (JR/invoke (JR/fget this :pageContext) :jm_getRequest_0))
            (JR/fset this :weblisketSession (BasicWeblisketSession/jnew_1 (JR/fget this :pageContext)))
            (FileAuthenticationTag/jm_getFormData_0 this)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Started" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
            (if (some? (JR/fget this :command))
                (do
                (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "CHANGEPASSWORD")) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Change Password" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                    (if (not (FileAuthenticationTag/jm_changePassword_0 this))
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "Password Change Attempt Failed.<p>")
                        (JR/jreturn (JR/sget 'FileAuthenticationTag "EVAL_BODY_INCLUDE")))
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "Password Changed Successfully.<p>")
                        (JR/jreturn (JR/sget 'FileAuthenticationTag "SKIP_BODY")))))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'WeblisketSessionData "INVALIDATESESSION")) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "INVALIDATESESSION" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                    (JR/jreturn (FileAuthenticationTag/jm_invalidateSession_0 this)))
                    (do
                    (if (FileAuthenticationTag/jm_isSessionOld_0 this)
                        (do
                        (if (FileAuthenticationTag/jm_processInvalidation_0 this)
                            (do
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                                (do
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processing Invalidation" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "Please login again.<p>")
                            (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                                (do
                                (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY))
                                (do
                                (JR/jreturn javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE))))
                            (do
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                                (do
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Preparing session for invalidation" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                            (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                                (do
                                (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY))
                                (do
                                (JR/jreturn javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE)))))))
                    (if (and (and (and (or (nil? (JR/fget this :userName)) (== (JR/invoke (JR/fget this :userName) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)) (or (nil? (JR/fget this :password)) (== (JR/invoke (JR/fget this :password) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))) (some? (JR/fget this :roles))) (FileAuthenticationTag/jm_isAuthenticationSessionValid_0 this))
                        (do
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Authenticated session is valid" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                        (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                            (do
                            (JR/jreturn javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE))
                            (do
                            (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY)))))
                    (if (and (and (some? (JR/fget this :userName)) (some? (JR/fget this :password))) (FileAuthenticationTag/jm_processIfNewLogin_0 this))
                        (do
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processing new login." this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                        (if (FileAuthenticationTag/jm_isRoleValid_0 this)
                            (do
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                                (do
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role is valid - Processing new login" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (FileAuthenticationTag/jm_validRole_0 this))
                            (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                                (do
                                (JR/jreturn (JR/sget 'FileAuthenticationTag "EVAL_BODY_INCLUDE")))
                                (do
                                (JR/jreturn (JR/sget 'FileAuthenticationTag "SKIP_BODY")))))
                            (do
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                                (do
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role is not valid - Processing new login" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (FileAuthenticationTag/jm_invalidRole_0 this))
                            (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                                (do
                                (JR/jreturn (JR/sget 'FileAuthenticationTag "SKIP_BODY")))
                                (do
                                (JR/jreturn (JR/sget 'FileAuthenticationTag "EVAL_BODY_INCLUDE")))))))
                        (do
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Invalid Login" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                        (if (and (and (and (some? (JR/fget this :userName)) (not (== (JR/invoke (JR/fget this :userName) :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0))) (some? (JR/fget this :password))) (not (== (JR/invoke (JR/fget this :password) :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0)))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "Sorry your username and/or password is invalid.<p>")))))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "Major authentication error - userName: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :userName))
                        (JR/invoke @l_stringBuffer :jm_append_1 " Password: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :password))
                        (JR/invoke @l_stringBuffer :jm_append_1 " Command: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :command))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                        (do
                        (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY))
                        (do
                        (JR/jreturn javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE))))))))
            (JR/jreturn (JR/sget 'FileAuthenticationTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'FileAuthenticationTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'FileAuthenticationTag "SKIP_BODY"))) :else (throw jt))))))))



