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
;; package org.allbinary.data.tables.user.address

(ns StreetAddressesEntity (:require-macros [JR]))

(JR/register 'StreetAddressesEntity 'AbSqlBean '[StreetAddressesEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :userName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StreetAddressesEntity)] (jinit_0 o) o))

    
(defn jinit_1 [this p_userName]
  (let [ l_userName (volatile! p_userName)]
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/fset this :userName @l_userName))
  this)

(defn jnew_1 [p_userName ]
  (let [o (JR/alloc 'StreetAddressesEntity)] (jinit_1 o p_userName) o))

    
(defn jm_remove_1 [this p_index]
  (let [ l_index (volatile! p_index) l_whereHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'StreetAddressData "ID") (JR/to-string-of @l_index))
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_1 @l_whereHashMap)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "remove"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "remove" @l_e)))) :else (throw jt)))))))
(JR/signature 'StreetAddressesEntity :jm_remove_1 "Ljava/lang/Integer;" 'jm_remove_1)

    
(defn jm_add_1 [this p_address]
  (let [ l_address (volatile! p_address)]
        (JR/invoke this :jm_add_2 @l_address (JR/fget (JR/scall 'TableDataFactory :jm_getInstance_0) :INTEGER_MAX_VALUE_STRING))))
(JR/signature 'StreetAddressesEntity :jm_add_1 "Lorg/allbinary/business/user/address/StreetAddress;" 'jm_add_1)

    
(defn jm_add_2 [this p_address p_index]
  (let [ l_address (volatile! p_address) l_index (volatile! p_index) l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_values (BasicArrayListD/jnew_0))
            (JR/invoke @l_values :jm_add_1 @l_index)
            (JR/invoke @l_values :jm_add_1 (JR/fget this :userName))
            (JR/invoke @l_values :jm_add_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_address :jm_getName_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_address :jm_getStreet_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_address :jm_getCity_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_address :jm_getState_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_address :jm_getCode_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_address :jm_getCountry_0))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (JR/invoke @l_values :jm_add_1 @l_time)
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)
            (JR/invoke this :jm_setDefault_1 (JR/invoke this :jm_getLastId_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "add"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "add" @l_e)))) :else (throw jt)))))))
(JR/signature 'StreetAddressesEntity :jm_add_2 "Lorg/allbinary/business/user/address/StreetAddress;Ljava/lang/String;" 'jm_add_2)

    
(defn jm_update_1 [this p_address]
  (let [ l_address (volatile! p_address) l_addressHashMap (volatile! nil) l_whereKeyValuePairs (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_addressHashMap (JR/invoke @l_address :jm_toHashMap_0))
            (vreset! l_whereKeyValuePairs (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereKeyValuePairs :jm_put_2 (JR/sget 'StreetAddressData "ID") (JR/invoke @l_address :jm_getId_0))
            (JR/invoke @l_whereKeyValuePairs :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_whereKeyValuePairs @l_addressHashMap)
            (JR/invoke this :jm_setDefault_1 (JR/invoke @l_address :jm_getId_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "update"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "add" @l_e)))) :else (throw jt)))))))
(JR/signature 'StreetAddressesEntity :jm_update_1 "Lorg/allbinary/business/user/address/StreetAddress;" 'jm_update_1)

    
(defn jm_getLastId_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_getLargestIntegerInColumnWhere_3 (JR/sget 'StreetAddressData "ID") (JR/sget 'UserData "USERNAME") (JR/fget this :userName))))

    
(defn jm_get_0 [this]
  (let [ l_streetAddressVector (volatile! nil) l_keyAndValue (volatile! nil) l_addressList (volatile! nil) l_size (volatile! nil) l_addressHashMap (volatile! nil) l_streetAddress (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_streetAddressVector (BasicArrayListD/jnew_0))
            (vreset! l_keyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keyAndValue :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
            (vreset! l_addressList (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keyAndValue))
            (vreset! l_size (JR/invoke @l_addressList :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_addressHashMap (JR/invoke @l_addressList :jm_get_1 @l_index))
                (vreset! l_streetAddress (StreetAddress/jnew_1 @l_addressHashMap))
                (if (some? @l_streetAddress)
                    (do
                    (JR/invoke @l_streetAddressVector :jm_add_1 @l_streetAddress)))))
            (JR/jreturn @l_streetAddressVector))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_get_1 [this p_index]
  (let [ l_index (volatile! p_index) l_keyAndValue (volatile! nil) l_addressHashMap (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_keyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keyAndValue :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
            (JR/invoke @l_keyAndValue :jm_put_2 (JR/sget 'StreetAddressData "ID") (JR/to-string-of @l_index))
            (vreset! l_addressHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_keyAndValue))
            (if (some? @l_addressHashMap)
                (do
                (JR/jreturn (StreetAddress/jnew_1 @l_addressHashMap)))
                (do
                (JR/jreturn nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StreetAddressesEntity :jm_get_1 "Ljava/lang/Integer;" 'jm_get_1)

    
(defn jm_getDefault_0 [this]
  (let [ l_addressHashMap (volatile! nil) l_updateKeyAndValue (volatile! nil) l_streetAddress (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_addressHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_updateKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/sget 'StreetAddressData "DEFAULT") (JR/sget 'StreetAddressData "DEFAULT"))
            (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
            (vreset! l_addressHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_updateKeyAndValue))
            (if (some? @l_addressHashMap)
                (do
                (vreset! l_streetAddress (StreetAddress/jnew_1 @l_addressHashMap))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "getDefault")))
                (JR/jreturn @l_streetAddress))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "No Default Address Found" this "getDefault")))
                (JR/jreturn nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "getDefault" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_setDefault_1 [this p_value]
  (let [ l_value (volatile! p_value) l_updateKeyAndValue (volatile! nil) l_whereKeyAndValue (volatile! nil) l_streetAddress (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_updateKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_whereKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
            (vreset! l_streetAddress (JR/invoke this :jm_getDefault_0))
            (if (some? @l_streetAddress)
                (do
                (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/sget 'StreetAddressData "DEFAULT") (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
                (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/sget 'StreetAddressData "ID") (JR/invoke @l_streetAddress :jm_getId_0))
                (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_whereKeyAndValue @l_updateKeyAndValue)))
            (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/sget 'StreetAddressData "ID") @l_value)
            (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/sget 'StreetAddressData "DEFAULT") (JR/sget 'StreetAddressData "DEFAULT"))
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_whereKeyAndValue @l_updateKeyAndValue)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "setDefault"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "setShippingAddress" @l_e)))) :else (throw jt)))))))
(JR/signature 'StreetAddressesEntity :jm_setDefault_1 "Ljava/lang/String;" 'jm_setDefault_1)

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_createTableStatement_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/invoke this :jm_getTableName_0)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/sget 'StreetAddressData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "USERNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'StreetAddressData "DEFAULT")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'StreetAddressData "NAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'StreetAddressData "STREET")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'StreetAddressData "CITY")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'StreetAddressData "STATE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'StreetAddressData "CODE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/sget 'StreetAddressData "COUNTRY")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/sget 'StreetAddressData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_drop_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



