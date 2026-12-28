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

(ns AuthenticationTag (:require-macros [JR]))

(JR/register 'AuthenticationTag 'CustomTagSupport '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :command nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :password nil)
  (JR/fdefault this :newPassword nil)
  (JR/fdefault this :roles nil)
  (JR/fdefault this :propertiesHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let [ l_stringUtil (volatile! nil)]
    (CustomTagSupport/jinit_0 this) (jinitfields this)
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/fset this :userName (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/fset this :password (JR/fget @l_stringUtil :EMPTY_STRING)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AuthenticationTag)] (jinit_0 o) o))

    
(defn jm_setCommand_1 [this p_command]
  (let [ l_command p_command]
        (JR/fset this :command l_command)))
(JR/signature 'AuthenticationTag :jm_setCommand_1 "Ljava/lang/String;" 'jm_setCommand_1)

    
(defn jm_setUserName_1 [this p_userName]
  (let [ l_userName p_userName]
        (JR/fset this :userName l_userName)))
(JR/signature 'AuthenticationTag :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPassword_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :password l_value)))
(JR/signature 'AuthenticationTag :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_setNewPassword_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :newPassword l_value)))
(JR/signature 'AuthenticationTag :jm_setNewPassword_1 "Ljava/lang/String;" 'jm_setNewPassword_1)

    
(defn jm_setRoles_1 [this p_values]
  (let [ l_values p_values]
        (JR/fset this :roles l_values)))
(JR/signature 'AuthenticationTag :jm_setRoles_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setRoles_1)

    
(defn jm_changePassword_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "changePassword" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "changePassword()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_newPassword_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "newPassword" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "newPassword()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_invalidateSession_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_resultInteger (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "invalidateSession" nil))
            (vreset! l_resultInteger (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_resultInteger :jm_intValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "invalidateSession()" @l_e)))
            (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY)) :else (throw jt))))))))

    
(defn jm_isSessionOld_0 [this]
  (let [ l_anyType (volatile! nil) l_helperClass (volatile! nil) l_method (volatile! nil) l_resultBoolean (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_helperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "isSessionOld" nil))
            (vreset! l_resultBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_resultBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isSessionOld()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_isRoleValid_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_methodParams (volatile! nil) l_method (volatile! nil) l_methodArgs (volatile! nil) l_resultBoolean (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_methodParams (JR/afrom "Object" 1 [(JR/class-name (JR/fget this :userName)) (JR/class-name (JR/fget this :password)) (JR/class-name (JR/fget this :roles))]))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "isRoleValid" @l_methodParams))
            (vreset! l_methodArgs (JR/afrom "Object" 1 [(JR/fget this :userName) (JR/fget this :password) (JR/fget this :roles)]))
            (vreset! l_resultBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType @l_methodArgs))
            (JR/jreturn (JR/invoke @l_resultBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isRoleValid()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validRole_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "validRole" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set valid role")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "validRole()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_invalidRole_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "invalidRole" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set role invalid")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "invalidRole()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_isAuthenticationSessionValid_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_methodParams (volatile! nil) l_method (volatile! nil) l_methodArgs (volatile! nil) l_resultBoolean (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_methodParams (JR/afrom "Object" 1 [(JR/class-name (JR/fget this :roles))]))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "isAuthenticationSessionValid" @l_methodParams))
            (vreset! l_methodArgs (JR/afrom "Object" 1 [(JR/fget this :roles)]))
            (vreset! l_resultBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType @l_methodArgs))
            (JR/jreturn (JR/invoke @l_resultBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isAuthenticationSessionValid()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_processIfNewLogin_0 [this]
  (let [ l_anyType (volatile! nil) l_helperClass (volatile! nil) l_methodParams (volatile! nil) l_method (volatile! nil) l_methodArgs (volatile! nil) l_resultBoolean (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_helperClass (JR/class-name @l_anyType))
            (vreset! l_methodParams (JR/afrom "Object" 1 [(JR/class-name (JR/fget this :userName)) (JR/class-name (JR/fget this :password))]))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "processIfNewLogin" @l_methodParams))
            (vreset! l_methodArgs (JR/afrom "Object" 1 [(JR/fget this :userName) (JR/fget this :password)]))
            (vreset! l_resultBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType @l_methodArgs))
            (JR/jreturn (JR/invoke @l_resultBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "processIfNewLogin()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_processInvalidation_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_resultBoolean (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (AuthenticationHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "processInvalidation" nil))
            (vreset! l_resultBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_resultBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isSetToInvalidate()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_stringUtil (volatile! nil) l_request (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (vreset! l_request (JR/invoke (JR/fget this :pageContext) :jm_getRequest_0))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " Request URI: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_request :jm_getRequestURI_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
            (if (some? (JR/fget this :command))
                (do
                (JR/fset this :propertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
                (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "NEWPASSWORD")) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New Password" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                    (if (not (AuthenticationTag/jm_newPassword_0 this))
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "New Password Request Failed.<p/>")
                        (JR/jreturn (JR/sget 'AuthenticationTag "EVAL_BODY_INCLUDE")))
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "New Password Was Sent.<p/>")
                        (JR/jreturn (JR/sget 'AuthenticationTag "SKIP_BODY")))))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "CHANGEPASSWORD")) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Change Password" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                    (if (not (AuthenticationTag/jm_changePassword_0 this))
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "Password Change Attempt Failed.<p/>")
                        (JR/jreturn (JR/sget 'AuthenticationTag "EVAL_BODY_INCLUDE")))
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "Password Changed Successfully.<p/>")
                        (JR/jreturn (JR/sget 'AuthenticationTag "SKIP_BODY")))))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'WeblisketSessionData "INVALIDATESESSION")) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "INVALIDATESESSION" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                    (JR/jreturn (AuthenticationTag/jm_invalidateSession_0 this)))
                    (do
                    (if (AuthenticationTag/jm_isSessionOld_0 this)
                        (do
                        (if (AuthenticationTag/jm_processInvalidation_0 this)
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
                    (if (and (and (and (or (nil? (JR/fget this :userName)) (== (JR/invoke (JR/fget this :userName) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)) (or (nil? (JR/fget this :password)) (== (JR/invoke (JR/fget this :password) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))) (some? (JR/fget this :roles))) (AuthenticationTag/jm_isAuthenticationSessionValid_0 this))
                        (do
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Authenticated session is valid" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                        (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                            (do
                            (JR/jreturn javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE))
                            (do
                            (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY)))))
                    (if (and (and (some? (JR/fget this :userName)) (some? (JR/fget this :password))) (AuthenticationTag/jm_processIfNewLogin_0 this))
                        (do
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Processing new login." this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                        (if (AuthenticationTag/jm_isRoleValid_0 this)
                            (do
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                                (do
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role is valid - Processing new login" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (AuthenticationTag/jm_validRole_0 this))
                            (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                                (do
                                (JR/jreturn (JR/sget 'AuthenticationTag "EVAL_BODY_INCLUDE")))
                                (do
                                (JR/jreturn (JR/sget 'AuthenticationTag "SKIP_BODY")))))
                            (do
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                                (do
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Role is not valid - Processing new login" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (AuthenticationTag/jm_invalidRole_0 this))
                            (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                                (do
                                (JR/jreturn (JR/sget 'AuthenticationTag "SKIP_BODY")))
                                (do
                                (JR/jreturn (JR/sget 'AuthenticationTag "EVAL_BODY_INCLUDE")))))))
                        (do
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Invalid Login" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                        (if (and (and (and (some? (JR/fget this :userName)) (not (== (JR/invoke (JR/fget this :userName) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))) (some? (JR/fget this :password))) (not (== (JR/invoke (JR/fget this :password) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 "Sorry your username and/or password is invalid.<p/>")))))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Major authentication error - userName: ") :jm_append_1 (JR/fget this :userName)) :jm_append_1 " Password: ") :jm_append_1 (JR/fget this :password)) :jm_append_1 " Command: ") :jm_append_1 (JR/fget this :command))) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "PROCESSBODYIFAUTHENTICATED")) 0)
                        (do
                        (JR/jreturn javax.servlet.jsp.tagext.TagSupport/SKIP_BODY))
                        (do
                        (JR/jreturn javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE)))))))))
            (JR/jreturn (JR/sget 'AuthenticationTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'AuthenticationTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'AuthenticationTag "SKIP_BODY"))) :else (throw jt))))))))



