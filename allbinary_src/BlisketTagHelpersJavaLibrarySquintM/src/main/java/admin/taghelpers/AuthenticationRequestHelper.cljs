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

(ns AuthenticationRequestHelper (:require-macros [JR]))

(JR/register 'AuthenticationRequestHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :request nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0)))
  this)

(declare jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_]["Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_]] (rest jargs) jargs))

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'AuthenticationRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_ [this p_hashMap p_httpServletRequest]
  (let [ l_hashMap (volatile! p_hashMap) l_httpServletRequest (volatile! p_httpServletRequest)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_httpServletRequest))
        (JR/fset this :request @l_httpServletRequest))
  this)

    
(defn jm_generateNewPassword_0 [this]
  (let [ l_startIndex (volatile! nil)]
        (if (and (some? (JR/fget this :weblisketSession)) (some? (JR/invoke (JR/fget this :weblisketSession) :jm_getId_0)))
            (do
            (vreset! l_startIndex (JR/invoke (JR/invoke (JR/fget this :weblisketSession) :jm_getId_0) :jm_length_0))
            (if (>= @l_startIndex 8)
                (do
                (JR/invoke (JR/invoke (JR/fget this :weblisketSession) :jm_getId_0) :jm_substring_1 (int (JR/unchecked-subtract @l_startIndex 8))))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Error Generating New Password")))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Session Available For Generating New Password"))))))

    
(defn jm_newPassword_0 [this]
  (let [ l_userName (volatile! nil) l_email (volatile! nil) l_userEntityInterface (volatile! nil) l_userInterface (volatile! nil) l_newPassword (volatile! nil) l_newPasswordHashMap (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_userName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLEUSERNAME")))
            (vreset! l_email (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'UserData "MAINEMAIL")))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Generating New Password For: ") (JR/s @l_userName)) this "newPassword()")))
            (vreset! l_userEntityInterface (JR/scall 'UserEntityFactory :jm_getInstance_0))
            (vreset! l_userInterface (JR/invoke @l_userEntityInterface :jm_getUser_1 @l_userName))
            (if (not (== (JR/invoke (JR/invoke @l_userInterface :jm_getMainEmail_0) :jm_compareTo_1 @l_email) 0))
                (do
                (if (and (some? (JR/invoke @l_userInterface :jm_getSecondaryEmail_0)) (not (== (JR/invoke (JR/invoke @l_userInterface :jm_getSecondaryEmail_0) :jm_compareTo_1 @l_email) 0)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Requested Email Is Not In User Profile" this "newPassword()")))
                    (JR/jreturn false)))))
            (vreset! l_newPassword (JR/invoke this :jm_generateNewPassword_0))
            (JR/invoke @l_userInterface :jm_setPassword_1 @l_newPassword)
            (vreset! l_newPasswordHashMap (JR/invoke @l_userInterface :jm_toPasswordHashMap_0))
            (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_update_2 @l_userName @l_newPasswordHashMap)
            (JR/invoke (NewPasswordEmail/jnew_3 (JR/fget this :abeClientInformation) @l_userInterface @l_newPassword) :jm_process_0)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Generated New Password For: ") (JR/s @l_userName)) this "newPassword()")))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "newPassword()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_changePassword_0 [this]
  (let [ l_userName (volatile! nil) l_passwordString (volatile! nil) l_newPassword (volatile! nil) l_newReenteredPassword (volatile! nil) l_password (volatile! nil) l_sessionPassword (volatile! nil) l_userEntityInterface (volatile! nil) l_userInterface (volatile! nil) l_login (volatile! nil) l_newPasswordHashMap (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_userName (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLEUSERNAME")))
            (vreset! l_passwordString (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLEPASSWORD")))
            (vreset! l_newPassword (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLENEWPASSWORD")))
            (vreset! l_newReenteredPassword (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'WeblisketSessionData "REMOVABLEREENTERNEWPASSWORD")))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Changing Password For User: ") (JR/s @l_userName)) this "changePassword()")))
            (vreset! l_password (Password/jnew_1 @l_newPassword))
            (if (not (JR/invoke (JR/invoke @l_password :jm_isValid_0) :jm_booleanValue_0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New Password Is Not Valid" this "changePassword()")))
                (JR/jreturn false)))
            (if (not (== (JR/invoke @l_newPassword :jm_compareTo_1 @l_newReenteredPassword) 0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New Password Fields Do Not Match" this "changePassword()")))
                (JR/jreturn false)))
            (vreset! l_sessionPassword (JR/invoke (JR/fget this :weblisketSession) :jm_getPassword_0))
            (vreset! l_userEntityInterface (JR/scall 'UserEntityFactory :jm_getInstance_0))
            (vreset! l_userInterface (JR/invoke @l_userEntityInterface :jm_getUser_1 @l_userName))
            (vreset! l_login (JR/invoke @l_userEntityInterface :jm_login_2 @l_userName @l_passwordString))
            (if (== (JR/invoke @l_login :jm_compareTo_1 (JR/sget 'GLOBALS2 "LOGINSUCCESS")) 0)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Authentication Successful" this "changePassword()")))
                (vreset! l_newPasswordHashMap (JR/invoke @l_password :jm_toHashMap_1 nil))
                (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_update_2 @l_userName @l_newPasswordHashMap)
                (JR/invoke (NewPasswordEmail/jnew_3 (JR/fget this :abeClientInformation) @l_userInterface @l_newPassword) :jm_process_0)
                (JR/jreturn true)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Authentication Failed" this "changePassword()")))
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Authentication Failed" this "changePassword()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_isRoleValid_3 [this p_userName p_password p_roles]
  (let [ l_userName (volatile! p_userName) l_password (volatile! p_password) l_roles (volatile! p_roles) l_userEntityInterface (volatile! nil) l_userInterface (volatile! nil) l_basicUserRoleArray (volatile! nil) l_size (volatile! nil) l_nextRole (volatile! nil) l_index (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_userEntityInterface (JR/scall 'UserEntityFactory :jm_getInstance_0))
            (vreset! l_userInterface (JR/invoke @l_userEntityInterface :jm_getUser_1 @l_userName))
            (if (nil? (JR/invoke @l_userInterface :jm_getRole_0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Role is null: ") (JR/s (JR/invoke @l_userInterface :jm_getRole_0)))) (JR/s " Valid Roles: "))) (JR/s (JR/to-string-of @l_roles))) this "isRoleValid()")))
                (JR/jreturn false)))
            (vreset! l_basicUserRoleArray (JR/invoke @l_roles :jm_toArray_0))
            (vreset! l_size (JR/alen @l_basicUserRoleArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextRole (JR/aget* @l_basicUserRoleArray @l_index))
                (if (JR/invoke (JR/invoke (JR/invoke @l_userInterface :jm_getRole_0) :jm_getBasicUserRole_0) :jm_equals_1 @l_nextRole)
                    (do
                    (JR/invoke @l_userInterface :jm_validateSession_1 (JR/fget this :weblisketSession))
                    (JR/invoke (JR/fget this :request) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "REMOVABLEUSERNAME"))
                    (JR/invoke (JR/fget this :request) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "REMOVABLEPASSWORD"))
                    (JR/jreturn true)))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Role is not valid: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke @l_userInterface :jm_getRole_0)))
                (JR/invoke @l_stringBuffer :jm_append_1 " Valid Roles: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_roles))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "isRoleValid()")))
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isRoleValid()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'AuthenticationRequestHelper :jm_isRoleValid_3 "Ljava/lang/String;Ljava/lang/String;Lorg/allbinary/util/BasicArrayList;" 'jm_isRoleValid_3)



