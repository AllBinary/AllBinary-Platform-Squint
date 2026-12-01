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
;; package org.allbinary.data.tables.user.commerce.money.payment

(ns PaymentEntity (:require-macros [JR]))

(JR/register 'PaymentEntity 'AbSqlBean '[PaymentEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tableName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :tableName "payment")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentEntity)] (jinit_0 o) o))

    
(defn jm_getLastId_1 [this p_userName]
  (let [ l_userName (volatile! p_userName)]
        (JR/invoke-super 'AbSqlBean this :jm_getLargestIntegerInColumnWhere_3 (JR/sget 'PaymentData "ID") (JR/sget 'UserData "USERNAME") @l_userName)))
(JR/signature 'PaymentEntity :jm_getLastId_1 "Ljava/lang/String;" 'jm_getLastId_1)

    
(defn jm_setDefault_2 [this p_userName p_index]
  (let [ l_userName (volatile! p_userName) l_index (volatile! p_index) l_updateKeyAndValue (volatile! nil) l_whereKeyAndValue (volatile! nil) l_paymentInterface (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_updateKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_whereKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
            (vreset! l_paymentInterface (JR/invoke this :jm_getDefault_1 @l_userName))
            (if (some? @l_paymentInterface)
                (do
                (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
                (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/sget 'PaymentData "ID") (JR/invoke @l_paymentInterface :jm_getId_0))
                (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_whereKeyAndValue @l_updateKeyAndValue)))
            (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT))
            (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/sget 'PaymentData "ID") (JR/to-string-of @l_index))
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_whereKeyAndValue @l_updateKeyAndValue)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "setDefault"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "setDefault" @l_e)))) :else (throw jt)))))))
(JR/signature 'PaymentEntity :jm_setDefault_2 "Ljava/lang/String;Ljava/lang/Integer;" 'jm_setDefault_2)

    
(defn jm_get_1 [this p_userName]
  (let [ l_userName (volatile! p_userName) l_paymentVector (volatile! nil) l_keyAndValue (volatile! nil) l_paymentList (volatile! nil) l_size (volatile! nil) l_paymentHashMap (volatile! nil) l_payment (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentVector (BasicArrayListD/jnew_0))
            (vreset! l_keyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keyAndValue :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
            (vreset! l_paymentList (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keyAndValue))
            (vreset! l_size (JR/invoke @l_paymentList :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_paymentHashMap (JR/invoke @l_paymentList :jm_get_1 @l_index))
                (vreset! l_payment (Payment/jnew_1 @l_paymentHashMap))
                (if (some? @l_payment)
                    (do
                    (JR/invoke @l_paymentVector :jm_add_1 @l_payment)))))
            (JR/jreturn @l_paymentVector))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'PaymentEntity :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_getDefault_1 [this p_userName]
  (let [ l_userName (volatile! p_userName) l_paymentHashMap (volatile! nil) l_updateKeyAndValue (volatile! nil) l_payment (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_updateKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT))
            (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
            (vreset! l_paymentHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_updateKeyAndValue))
            (if (some? @l_paymentHashMap)
                (do
                (vreset! l_payment (Payment/jnew_1 @l_paymentHashMap))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "getDefault")))
                (JR/jreturn @l_payment))
                (do
                (JR/jreturn nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "getDefault" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'PaymentEntity :jm_getDefault_1 "Ljava/lang/String;" 'jm_getDefault_1)

    
(defn jm_remove_2 [this p_userName p_index]
  (let [ l_userName (volatile! p_userName) l_index (volatile! p_index) l_whereHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'PaymentData "ID") (JR/to-string-of @l_index))
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_1 @l_whereHashMap)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "remove"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "remove" @l_e)))) :else (throw jt)))))))
(JR/signature 'PaymentEntity :jm_remove_2 "Ljava/lang/String;Ljava/lang/Integer;" 'jm_remove_2)

    
(defn jm_add_2 [this p_userName p_paymentInterface]
  (let [ l_userName (volatile! p_userName) l_paymentInterface (volatile! p_paymentInterface) l_vector (volatile! nil) l_random (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_vector (BasicArrayListD/jnew_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke (PaymentIdGenerator/jnew_0) :jm_getNext_0))
            (JR/invoke @l_vector :jm_add_1 @l_userName)
            (JR/invoke @l_vector :jm_add_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_paymentInterface :jm_getName_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_paymentInterface :jm_getType_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_paymentInterface :jm_getExpiration_0))
            (vreset! l_random (JR/invoke (JR/jvm-new java.util.Random) :jm_nextInt_1 (JR/sget 'SuperCrypt "KEYMAX")))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke (SuperCrypt/jnew_1 @l_random) :jm_encrypt_1 (JR/invoke @l_paymentInterface :jm_getNumber_0)))
            (JR/invoke @l_vector :jm_add_1 (JR/to-string-of (long @l_random)))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (JR/invoke @l_vector :jm_add_1 @l_time)
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_vector)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "add"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "add" @l_e)))) :else (throw jt)))))))
(JR/signature 'PaymentEntity :jm_add_2 "Ljava/lang/String;Lorg/allbinary/business/user/commerce/money/payment/PaymentInterface;" 'jm_add_2)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_entryData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_entryData (JR/scall 'EntryData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :tableName)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/sget 'PaymentData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "USERNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_entryData :DEFAULT)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'PaymentData "NAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'PaymentData "TYPE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'PaymentData "EXPIRATION")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'PaymentData "NUMBER")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_entryData :ENCRYPTION)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget @l_entryData :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/sget 'PaymentData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_drop_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))

    
(defn jm_insert_1 [this p_values]
  (let [ l_values (volatile! p_values)]
        (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)))
(JR/signature 'PaymentEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



