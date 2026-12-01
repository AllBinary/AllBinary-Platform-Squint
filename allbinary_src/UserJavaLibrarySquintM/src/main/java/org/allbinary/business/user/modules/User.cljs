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
;; package org.allbinary.business.user.modules

(ns User (:require-macros [JR]))

(JR/register 'User nil '[UserInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :prefixName nil)
  (JR/fdefault this :firstName nil)
  (JR/fdefault this :lastName nil)
  (JR/fdefault this :middleName nil)
  (JR/fdefault this :suffixName nil)
  (JR/fdefault this :company nil)
  (JR/fdefault this :positionAtCompany nil)
  (JR/fdefault this :mainEmail nil)
  (JR/fdefault this :secondaryEmail nil)
  (JR/fdefault this :homePhone nil)
  (JR/fdefault this :cellPhone nil)
  (JR/fdefault this :workPhone nil)
  (JR/fdefault this :otherContact nil)
  (JR/fdefault this :electronicDevice nil)
  (JR/fdefault this :fax nil)
  (JR/fdefault this :role nil)
  (JR/fdefault this :encryption nil)
  (JR/fdefault this :secret nil)
  (JR/fdefault this :password nil)
  (JR/fdefault this :enable nil)
  (JR/fdefault this :permissions nil)
  (JR/fdefault this :userConfigurationInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :userConfigurationInterface (JR/scall 'UserConfigurationInterfaceFactory :jm_getInstance_0))
        (JR/fset this :password (Password/jnew_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'User)] (jinit_0 o) o))

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_request]
  (let [ l_request (volatile! p_request)]
    nil (jinitfields this)
        (JR/invoke this :jm_getFormData_1 (JR/invoke (RequestParams/jnew_1 @l_request) :jm_toHashMap_0))
        (JR/fset this :userConfigurationInterface (JR/scall 'UserConfigurationInterfaceFactory :jm_getInstance_1 (JR/invoke this :jm_getRole_0))))
  this)

(declare jinit_1_oLjavax_servlet_http_HttpServletRequest_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_request ]
  (let [o (JR/alloc 'User)] (jinit_1 o p_request) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_userHashMap]
  (let [ l_userHashMap (volatile! p_userHashMap)]
    nil (jinitfields this)
        (JR/invoke this :jm_getFormData_1 @l_userHashMap)
        (JR/fset this :userConfigurationInterface (JR/scall 'UserConfigurationInterfaceFactory :jm_getInstance_1 (JR/invoke this :jm_getRole_0))))
  this)

    
(defn jm_getFormData_1 [this p_userHashMap]
  (let [ l_userHashMap (volatile! p_userHashMap) l_stringUtil (volatile! nil) l_passwordString (volatile! nil) l_stringValidationUtil (volatile! nil) l_encryption (volatile! nil) l_secret (volatile! nil)]
        (JR/fset this :userName (JR/invoke (UserName/jnew_1 @l_userHashMap) :jm_get_0))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_passwordString (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "PASSWORD"))))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (and (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/fget this :userName)) (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_passwordString))
            (do
            (JR/fset this :userName (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'WeblisketSessionData "REMOVABLEUSERNAME"))))
            (vreset! l_passwordString (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'WeblisketSessionData "REMOVABLEPASSWORD"))))))
        (vreset! l_encryption (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENCRYPTION))))
        (vreset! l_secret (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "SECRET"))))
        (JR/fset this :password (Password/jnew_1 @l_passwordString))
        (JR/fset this :prefixName (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "PREFIXNAME"))))
        (JR/fset this :firstName (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "FIRSTNAME"))))
        (JR/fset this :lastName (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "LASTNAME"))))
        (JR/fset this :middleName (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "MIDDLENAME"))))
        (JR/fset this :suffixName (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "SUFFIXNAME"))))
        (JR/fset this :company (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "COMPANY"))))
        (JR/fset this :positionAtCompany (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "POSITIONATCOMPANY"))))
        (JR/fset this :mainEmail (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "MAINEMAIL"))))
        (JR/fset this :secondaryEmail (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "SECONDARYEMAIL"))))
        (JR/fset this :homePhone (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "HOMEPHONE"))))
        (JR/fset this :cellPhone (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "CELLPHONE"))))
        (JR/fset this :workPhone (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "WORKPHONE"))))
        (JR/fset this :otherContact (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "OTHERCONTACT"))))
        (JR/fset this :electronicDevice (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "ELECTRONICDEVICE"))))
        (JR/fset this :fax (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "FAX"))))
        (JR/fset this :role (JR/scall 'UserRoleB :jm_getRole_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME")))))
        (JR/fset this :permissions (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/sget 'UserData "PERMISSIONS"))))
        (if (and (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/fget this :permissions))) (== (JR/invoke (JR/fget this :permissions) :jm_compareTo_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) 0))
            (do
            (JR/fset this :permissions (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))))
            (if (nil? (JR/fget this :permissions))
            (do
            (JR/fset this :permissions "No Permissions"))))
        (JR/fset this :enable (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_userHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE))))))
(JR/signature 'User :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_stringValidationUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (if (not (JR/invoke (JR/invoke (JR/scall 'UserName :jm_getInstance_0) :jm_isValid_1 (JR/fget this :userName)) :jm_booleanValue_0))
                (do
                (vreset! l_valid false)))
            (if (not (JR/invoke (JR/invoke (JR/fget this :password) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (vreset! l_valid false)))
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :firstName) 1 (JR/sget 'UserData "MAXLEN")))
                (do
                (vreset! l_valid false)))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :lastName) 1 (JR/sget 'UserData "MAXLEN")))
                (do
                (vreset! l_valid false)))
            (if (or (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :mainEmail) 1 (JR/sget 'UserData "MAXLEN"))) (== (JR/invoke (JR/fget this :mainEmail) :jm_indexOf_1 "@") (int (JR/unchecked-negate (JR/c2i 1)))))
                (do
                (vreset! l_valid false)))
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VALIDATIONERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget @l_commonStrings :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringValidationUtil (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'UserName :jm_getValidationInfo_1 (JR/fget this :userName)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :password) :jm_getValidationInfo_0))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :firstName) 1 (JR/sget 'UserData "MAXLEN")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid First Name.<br />")))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :lastName) 1 (JR/sget 'UserData "MAXLEN")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid Last Name.<br />")))
            (if (or (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :mainEmail) 1 (JR/sget 'UserData "MAXLEN"))) (== (JR/invoke (JR/fget this :mainEmail) :jm_indexOf_1 "@") (int (JR/unchecked-negate (JR/c2i 1)))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid email address.<br />")))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_setUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userName @l_value)))
(JR/signature 'User :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPrefixName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :prefixName @l_value)))
(JR/signature 'User :jm_setPrefixName_1 "Ljava/lang/String;" 'jm_setPrefixName_1)

    
(defn jm_setFirstName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :firstName @l_value)))
(JR/signature 'User :jm_setFirstName_1 "Ljava/lang/String;" 'jm_setFirstName_1)

    
(defn jm_setLastName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :lastName @l_value)))
(JR/signature 'User :jm_setLastName_1 "Ljava/lang/String;" 'jm_setLastName_1)

    
(defn jm_setMiddleName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :middleName @l_value)))
(JR/signature 'User :jm_setMiddleName_1 "Ljava/lang/String;" 'jm_setMiddleName_1)

    
(defn jm_setSuffixName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :suffixName @l_value)))
(JR/signature 'User :jm_setSuffixName_1 "Ljava/lang/String;" 'jm_setSuffixName_1)

    
(defn jm_setCompany_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :company @l_value)))
(JR/signature 'User :jm_setCompany_1 "Ljava/lang/String;" 'jm_setCompany_1)

    
(defn jm_setPositionAtCompany_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :positionAtCompany @l_value)))
(JR/signature 'User :jm_setPositionAtCompany_1 "Ljava/lang/String;" 'jm_setPositionAtCompany_1)

    
(defn jm_setMainEmail_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :mainEmail @l_value)))
(JR/signature 'User :jm_setMainEmail_1 "Ljava/lang/String;" 'jm_setMainEmail_1)

    
(defn jm_setSecondaryEmail_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :secondaryEmail @l_value)))
(JR/signature 'User :jm_setSecondaryEmail_1 "Ljava/lang/String;" 'jm_setSecondaryEmail_1)

    
(defn jm_setHomePhone_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :homePhone @l_value)))
(JR/signature 'User :jm_setHomePhone_1 "Ljava/lang/String;" 'jm_setHomePhone_1)

    
(defn jm_setCellPhone_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :cellPhone @l_value)))
(JR/signature 'User :jm_setCellPhone_1 "Ljava/lang/String;" 'jm_setCellPhone_1)

    
(defn jm_setWorkPhone_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :workPhone @l_value)))
(JR/signature 'User :jm_setWorkPhone_1 "Ljava/lang/String;" 'jm_setWorkPhone_1)

    
(defn jm_setOtherContact_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :otherContact @l_value)))
(JR/signature 'User :jm_setOtherContact_1 "Ljava/lang/String;" 'jm_setOtherContact_1)

    
(defn jm_setElectronicContact_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :electronicDevice @l_value)))
(JR/signature 'User :jm_setElectronicContact_1 "Ljava/lang/String;" 'jm_setElectronicContact_1)

    
(defn jm_setFax_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :fax @l_value)))
(JR/signature 'User :jm_setFax_1 "Ljava/lang/String;" 'jm_setFax_1)

    
(defn jm_setRole_1 [this p_role]
  (let [ l_role (volatile! p_role)]
        (JR/fset this :role @l_role)))
(JR/signature 'User :jm_setRole_1 "Lorg/allbinary/business/user/role/UserRole;" 'jm_setRole_1)

    
(defn jm_setPermissions_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :permissions @l_value)))
(JR/signature 'User :jm_setPermissions_1 "Ljava/lang/String;" 'jm_setPermissions_1)

    
(defn jm_setEncryption_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :encryption @l_value)))
(JR/signature 'User :jm_setEncryption_1 "Ljava/lang/String;" 'jm_setEncryption_1)

    
(defn jm_setSecret_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :secret @l_value)))
(JR/signature 'User :jm_setSecret_1 "Ljava/lang/String;" 'jm_setSecret_1)

    
(defn jm_setPassword_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :password) :jm_set_1 @l_value)))
(JR/signature 'User :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_enable_0 [this]
  (let []
        (JR/invoke this :jm_setEnable_1 "Yes")))

    
(defn jm_disable_0 [this]
  (let []
        (JR/invoke this :jm_setEnable_1 "No")))

    
(defn jm_setEnable_1 [this p_enable]
  (let [ l_enable (volatile! p_enable)]
        (JR/fset this :enable @l_enable)))
(JR/signature 'User :jm_setEnable_1 "Ljava/lang/String;" 'jm_setEnable_1)

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_getPrefixName_0 [this]
  (let []
        (JR/fget this :prefixName)))

    
(defn jm_getFirstName_0 [this]
  (let []
        (JR/fget this :firstName)))

    
(defn jm_getLastName_0 [this]
  (let []
        (JR/fget this :lastName)))

    
(defn jm_getMiddleName_0 [this]
  (let []
        (JR/fget this :middleName)))

    
(defn jm_getSuffixName_0 [this]
  (let []
        (JR/fget this :suffixName)))

    
(defn jm_getCompany_0 [this]
  (let []
        (JR/fget this :company)))

    
(defn jm_getPositionAtCompany_0 [this]
  (let []
        (JR/fget this :positionAtCompany)))

    
(defn jm_getMainEmail_0 [this]
  (let []
        (JR/fget this :mainEmail)))

    
(defn jm_getSecondaryEmail_0 [this]
  (let []
        (JR/fget this :secondaryEmail)))

    
(defn jm_getHomePhone_0 [this]
  (let []
        (JR/fget this :homePhone)))

    
(defn jm_getCellPhone_0 [this]
  (let []
        (JR/fget this :cellPhone)))

    
(defn jm_getWorkPhone_0 [this]
  (let []
        (JR/fget this :workPhone)))

    
(defn jm_getOtherContact_0 [this]
  (let []
        (JR/fget this :otherContact)))

    
(defn jm_getElectronicContact_0 [this]
  (let []
        (JR/fget this :electronicDevice)))

    
(defn jm_getFax_0 [this]
  (let []
        (JR/fget this :fax)))

    
(defn jm_getRole_0 [this]
  (let []
        (JR/fget this :role)))

    
(defn jm_getPermissions_0 [this]
  (let []
        (JR/fget this :permissions)))

    
(defn jm_getEncryption_0 [this]
  (let []
        (JR/fget this :encryption)))

    
(defn jm_getSecret_0 [this]
  (let []
        (JR/fget this :secret)))

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/invoke (JR/fget this :password) :jm_get_0)))

    
(defn jm_toVector_0 [this]
  (let [ l_values (volatile! nil) l_userConfigurationDomDocumentMapping (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_values (BasicArrayListD/jnew_0))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :userName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :prefixName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :firstName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :lastName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :middleName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :suffixName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :company))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :positionAtCompany))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :mainEmail))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :secondaryEmail))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :homePhone))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :cellPhone))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :workPhone))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :otherContact))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :electronicDevice))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :fax))
        (JR/invoke @l_values :jm_add_1 (JR/to-string-of (JR/invoke this :jm_getRole_0)))
        (vreset! l_userConfigurationDomDocumentMapping (UserConfigurationDomDocumentMapping/jnew_1 (JR/invoke this :jm_getUserConfigurationInterface_0)))
        (JR/invoke @l_values :jm_add_1 (JR/invoke @l_userConfigurationDomDocumentMapping :jm_toDomDocumentString_0))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :permissions))
        (JR/invoke @l_values :jm_addAllList_1 (JR/invoke (JR/fget this :password) :jm_toVector_1 (JR/fget this :secret)))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :enable))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_add_1 @l_time)
        (JR/invoke @l_values :jm_add_1 @l_time)
        @l_values))

    
(defn jm_toHashMap_0 [this]
  (let [ l_values (volatile! nil) l_userConfigurationDomDocumentMapping (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_values (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "PREFIXNAME") (JR/fget this :prefixName))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "FIRSTNAME") (JR/fget this :firstName))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "LASTNAME") (JR/fget this :lastName))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "MIDDLENAME") (JR/fget this :middleName))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "SUFFIXNAME") (JR/fget this :suffixName))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "COMPANY") (JR/fget this :company))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "POSITIONATCOMPANY") (JR/fget this :positionAtCompany))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "MAINEMAIL") (JR/fget this :mainEmail))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "SECONDARYEMAIL") (JR/fget this :secondaryEmail))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "HOMEPHONE") (JR/fget this :homePhone))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "CELLPHONE") (JR/fget this :cellPhone))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "WORKPHONE") (JR/fget this :workPhone))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "OTHERCONTACT") (JR/fget this :otherContact))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "ELECTRONICDEVICE") (JR/fget this :electronicDevice))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "FAX") (JR/fget this :fax))
        (if (some? (JR/invoke this :jm_getRole_0))
            (do
            (JR/invoke @l_values :jm_put_2 (JR/to-string-of (JR/sget 'UserRoleData "NAME")) (JR/to-string-of (JR/invoke this :jm_getRole_0)))))
        (vreset! l_userConfigurationDomDocumentMapping (UserConfigurationDomDocumentMapping/jnew_1 (JR/invoke this :jm_getUserConfigurationInterface_0)))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "CONFIGURATION") (JR/invoke @l_userConfigurationDomDocumentMapping :jm_toDomDocumentString_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "PERMISSIONS") (JR/fget this :permissions))
        (JR/invoke @l_values :jm_putAll_1 (JR/invoke (JR/fget this :password) :jm_toHashMap_1 (JR/fget this :secret)))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE) (JR/fget this :enable))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_values))

    
(defn jm_toPasswordHashMap_0 [this]
  (let []
        (JR/invoke (JR/fget this :password) :jm_toHashMap_1 (JR/fget this :secret))))

    
(defn jm_validateSession_1 [this p_weblisketSession]
  (let [ l_weblisketSession (volatile! p_weblisketSession)]
        (JR/invoke @l_weblisketSession :jm_setAuthenticated_0)
        (JR/invoke @l_weblisketSession :jm_setRole_1 (JR/invoke this :jm_getRole_0))
        (JR/invoke @l_weblisketSession :jm_setUserName_1 (JR/invoke this :jm_getUserName_0))))
(JR/signature 'User :jm_validateSession_1 "Lorg/allbinary/logic/communication/http/request/session/WeblisketSessionInterface;" 'jm_validateSession_1)

    
(defn jm_updateSession_1 [this p_weblisketSession]
  (let [ l_weblisketSession (volatile! p_weblisketSession)]
        nil))
(JR/signature 'User :jm_updateSession_1 "Lorg/allbinary/logic/communication/http/request/session/WeblisketSessionInterface;" 'jm_updateSession_1)

    
(defn jm_isSessionValid_0 [this]
  (let []
        true))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'User :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getUserConfigurationInterface_0 [this]
  (let []
        (JR/fget this :userConfigurationInterface)))

    
(defn jm_setUserConfigurationInterface_1 [this p_userConfigurationInterface]
  (let [ l_userConfigurationInterface (volatile! p_userConfigurationInterface)]
        (JR/fset this :userConfigurationInterface @l_userConfigurationInterface)))
(JR/signature 'User :jm_setUserConfigurationInterface_1 "Lorg/allbinary/business/user/modules/configuration/UserConfigurationInterface;" 'jm_setUserConfigurationInterface_1)



