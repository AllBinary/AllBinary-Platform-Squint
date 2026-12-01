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
;; package org.allbinary.data.tables.user

(ns UserEntity (:require-macros [JR]))

(JR/register 'UserEntity 'AbSqlBean '[UserEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tableName nil)
  (JR/fdefault this :COMMAND_SUCCESS_FOR_USER nil)
  (JR/fdefault this :PASSWORD_LABEL nil)
  (JR/fdefault this :EQUALS nil)
  (JR/fdefault this :COMMAND_SUCCESS_BUT_LOGIN_FAILED nil)
  (JR/fdefault this :INVALID_PASSWORD_LABEL nil)
  (JR/fdefault this :NOT_EQUAL nil)
  (JR/fdefault this :END_QUOTES nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :tableName "user")
    (JR/fset this :COMMAND_SUCCESS_FOR_USER "Command Success for user: ")
    (JR/fset this :PASSWORD_LABEL " Password: ")
    (JR/fset this :EQUALS "==")
    (JR/fset this :COMMAND_SUCCESS_BUT_LOGIN_FAILED "Command Success but login failed for user: ")
    (JR/fset this :INVALID_PASSWORD_LABEL " Password: \n\"")
    (JR/fset this :NOT_EQUAL "\"!=\"")
    (JR/fset this :END_QUOTES (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :QUOTE))
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserEntity)] (jinit_0 o) o))

    
(defn jm_insert_1 [this p_values]
  (let [ l_values (volatile! p_values) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget this :INSERT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :INSERT) @l_e)))) :else (throw jt)))))))
(JR/signature 'UserEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_getAdministrators_0 [this]
  (let []
        (JR/invoke this :jm_getUsersWithRole_1 (JR/fget (JR/scall 'UserRoleFactory :jm_getInstance_0) :ADMINISTRATOR))))

    
(defn jm_getStoreManagers_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_keysAndValues (volatile! nil) l_usersVector (volatile! nil) l_usersHashMapVector (volatile! nil) l_size (volatile! nil) l_userHashMap (volatile! nil) l_i (volatile! nil)]
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_usersVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/to-string-of (JR/sget 'UserRoleData "NAME")) (JR/to-string-of (JR/fget (JR/scall 'UserRoleFactory :jm_getInstance_0) :STOREMANAGER)))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/sget 'UserData "PERMISSIONS") (JR/invoke @l_storeFrontInterface :jm_getName_0))
        (vreset! l_usersHashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keysAndValues))
        (vreset! l_size (JR/invoke @l_usersHashMapVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_userHashMap (JR/invoke @l_usersHashMapVector :jm_get_1 @l_i))
            (if (some? @l_userHashMap)
                (do
                (JR/invoke @l_usersVector :jm_add_1 (User/jnew_1 @l_userHashMap))))))
        @l_usersVector))
(JR/signature 'UserEntity :jm_getStoreManagers_1 "Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_getStoreManagers_1)

    
(defn jm_getCustomers_0 [this]
  (let []
        (JR/invoke this :jm_getUsersWithRole_1 (JR/fget (JR/scall 'UserRoleFactory :jm_getInstance_0) :CUSTOMER))))

    
(defn jm_getUsersWithRole_1 [this p_userRole]
  (let [ l_userRole (volatile! p_userRole) l_keysAndValues (volatile! nil) l_usersVector (volatile! nil) l_usersHashMapVector (volatile! nil) l_size (volatile! nil) l_userHashMap (volatile! nil) l_index (volatile! nil)]
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_usersVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/to-string-of (JR/sget 'UserRoleData "NAME")) (JR/to-string-of @l_userRole))
        (vreset! l_usersHashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keysAndValues))
        (vreset! l_size (JR/invoke @l_usersHashMapVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_userHashMap (JR/invoke @l_usersHashMapVector :jm_get_1 @l_index))
            (if (some? @l_userHashMap)
                (do
                (JR/invoke @l_usersVector :jm_add_1 (User/jnew_1 @l_userHashMap))))))
        @l_usersVector))
(JR/signature 'UserEntity :jm_getUsersWithRole_1 "Lorg/allbinary/business/user/role/UserRole;" 'jm_getUsersWithRole_1)

    
(defn jm_getUsers_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_keysAndValues (volatile! nil) l_usersVector (volatile! nil) l_usersHashMapVector (volatile! nil) l_size (volatile! nil) l_userHashMap (volatile! nil) l_index (volatile! nil)]
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_usersVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/invoke @l_storeFrontInterface :jm_getName_0))
        (vreset! l_usersHashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keysAndValues))
        (vreset! l_size (JR/invoke @l_usersHashMapVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_userHashMap (JR/invoke @l_usersHashMapVector :jm_get_1 @l_index))
            (if (some? @l_userHashMap)
                (do
                (JR/invoke @l_usersVector :jm_add_1 (User/jnew_1 @l_userHashMap))))))
        @l_usersVector))
(JR/signature 'UserEntity :jm_getUsers_1 "Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_getUsers_1)

    
(defn jm_getUser_1 [this p_userName]
  (let [ l_userName (volatile! p_userName) l_row (volatile! nil) l_userHashMap (volatile! nil)]
        (vreset! l_row (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_row :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
        (vreset! l_userHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_row))
        (if (some? @l_userHashMap)
            (do
            (JR/scall 'CreateUserFactory :jm_getInstance_1 @l_userHashMap))
            (do
            nil))))
(JR/signature 'UserEntity :jm_getUser_1 "Ljava/lang/String;" 'jm_getUser_1)

    
(defn jm_deleteWhere_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 @l_key @l_value)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "deleteWhere"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "deleteWhere" @l_e)))) :else (throw jt)))))))
(JR/signature 'UserEntity :jm_deleteWhere_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_deleteWhere_2)

    
(defn jm_login_2 [this p_userName p_password]
  (let [ l_userName (volatile! p_userName) l_password (volatile! p_password) l_isUserNameAndPasswordCorrect (volatile! nil) l_result (volatile! nil) l_encryption (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_isUserNameAndPasswordCorrect 0)
            (vreset! l_result (JR/invoke-super 'AbSqlBean this :jm_getField_3 (JR/sget 'UserData "USERNAME") @l_userName (JR/sget 'UserData "PASSWORD")))
            (vreset! l_encryption (JR/invoke-super 'AbSqlBean this :jm_getField_3 (JR/sget 'UserData "USERNAME") @l_userName (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENCRYPTION)))
            (if (and (some? @l_encryption) (not (== (JR/invoke @l_encryption :jm_compareTo_1 (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)) 0)))
                (do
                (vreset! l_isUserNameAndPasswordCorrect (JR/invoke @l_result :jm_compareTo_1 (JR/invoke (SuperCrypt/jnew_1 (JR/invoke (long @l_encryption) :jm_intValue_0)) :jm_encrypt_1 @l_password))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Command Success but login failed for user: ") (JR/s @l_userName))) (JR/s " because user did not exist")) this "login")))
                (JR/jreturn (JR/sget 'GLOBALS2 "LOGINFAILED"))))
            (if (== @l_isUserNameAndPasswordCorrect 0)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :COMMAND_SUCCESS_FOR_USER))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_userName)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :PASSWORD_LABEL))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_password)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :EQUALS))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_result)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "login")))
                (JR/jreturn (JR/sget 'GLOBALS2 "LOGINSUCCESS")))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :COMMAND_SUCCESS_BUT_LOGIN_FAILED))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_userName)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :INVALID_PASSWORD_LABEL))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (SuperCrypt/jnew_1 (JR/invoke (long @l_encryption) :jm_intValue_0)) :jm_encrypt_1 @l_password))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NOT_EQUAL))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_result)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :END_QUOTES))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "login")))
                (JR/jreturn (JR/sget 'GLOBALS2 "LOGINFAILED")))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "login" @l_e)))
            (JR/jreturn "Error")) :else (throw jt))))))))
(JR/signature 'UserEntity :jm_login_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_login_2)

    
(defn jm_update_2 [this p_userName p_updatedValues]
  (let [ l_userName (volatile! p_userName) l_updatedValues (volatile! p_updatedValues)]
        (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/sget 'UserData "USERNAME") @l_userName @l_updatedValues)))
(JR/signature 'UserEntity :jm_update_2 "Ljava/lang/String;Ljava/util/HashMap;" 'jm_update_2)

    
(defn jm_dropTables_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))

    
(defn jm_createTableStatement_0 [this]
  (let [ l_entryData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_entryData (JR/scall 'EntryData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :tableName)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/sget 'UserData "USERNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "PREFIXNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "FIRSTNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "LASTNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "MIDDLENAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "SUFFIXNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "COMPANY")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "POSITIONATCOMPANY")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "MAINEMAIL")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "SECONDARYEMAIL")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "HOMEPHONE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "CELLPHONE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "WORKPHONE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "OTHERCONTACT")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "ELECTRONICDEVICE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "FAX")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME"))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "CONFIGURATION")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "PERMISSIONS")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/fget @l_entryData :ENCRYPTION)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "SECRET")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'UserData "PASSWORD")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_entryData :ENABLE)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/fget @l_entryData :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget @l_entryData :LASTMODIFIED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/sget 'UserData "USERNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



