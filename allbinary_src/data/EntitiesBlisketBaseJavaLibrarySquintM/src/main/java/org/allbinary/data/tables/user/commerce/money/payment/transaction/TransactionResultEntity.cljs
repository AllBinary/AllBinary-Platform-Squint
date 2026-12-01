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
;; package org.allbinary.data.tables.user.commerce.money.payment.transaction

(ns TransactionResultEntity (:require-macros [JR]))

(JR/register 'TransactionResultEntity 'AbSqlBean '[TransactionResultEntityInterface])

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
    (JR/fset this :tableName "vresults")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransactionResultEntity)] (jinit_0 o) o))

    
(defn jm_remove_2 [this p_userName p_orderNumber]
  (let [ l_userName (volatile! p_userName) l_orderNumber (volatile! p_orderNumber) l_whereHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'OrderData "ID") @l_orderNumber)
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_1 @l_whereHashMap)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "remove"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "remove" @l_e)))) :else (throw jt)))))))
(JR/signature 'TransactionResultEntity :jm_remove_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_remove_2)

    
(defn jm_add_3 [this p_userName p_orderNumber p_transactionResultInterface]
  (let [ l_userName (volatile! p_userName) l_orderNumber (volatile! p_orderNumber) l_transactionResultInterface (volatile! p_transactionResultInterface) l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_values (BasicArrayListD/jnew_0))
            (JR/invoke @l_values :jm_add_1 @l_orderNumber)
            (JR/invoke @l_values :jm_add_1 @l_userName)
            (JR/invoke @l_values :jm_addAllList_1 (JR/invoke @l_transactionResultInterface :jm_getValues_0))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0))))
            (JR/invoke @l_values :jm_add_1 @l_time)
            (JR/invoke @l_values :jm_add_1 @l_time)
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "add"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "add" @l_e)))) :else (throw jt)))))))
(JR/signature 'TransactionResultEntity :jm_add_3 "Ljava/lang/String;Ljava/lang/String;Lorg/allbinary/business/user/commerce/money/payment/gateway/transaction/TransactionResultInterface;" 'jm_add_3)

    
(defn jm_getTransactionResultInterface_1 [this p_orderNumber]
  (let [ l_orderNumber (volatile! p_orderNumber) l_resultHashMap (volatile! nil) l_updateKeyAndValue (volatile! nil) l_transactionResult (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_resultHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_updateKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_updateKeyAndValue :jm_put_2 (JR/sget 'OrderData "ID") @l_orderNumber)
            (vreset! l_resultHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_updateKeyAndValue))
            (if (some? @l_resultHashMap)
                (do
                (vreset! l_transactionResult (TransactionResult/jnew_1 @l_resultHashMap))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "getTransactionResultInterface")))
                (JR/jreturn @l_transactionResult))
                (do
                (JR/jreturn nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "getTransactionResultInterface" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'TransactionResultEntity :jm_getTransactionResultInterface_1 "Ljava/lang/String;" 'jm_getTransactionResultInterface_1)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_paymentTransactionKeysFactory (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_paymentTransactionKeysFactory (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :tableName)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/sget 'OrderData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "USERNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :RESULT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :PNREF))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :TWELVE_CHAR_COLUMN_NOT_NULL))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :RESPMSG))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AUTHCODE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :SIX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AVSADDR))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :ONE_CHAR_COLUMN_NOT_NULL))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AVSZIP))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :ONE_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ORIGRESULT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :STATUS))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :FRAUDCODE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :TWO_INT_NOT_NULL))
        (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :FRAUDMSG))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_INT_NOT_NULL))
        (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ERRCODE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_INT_NOT_NULL))
        (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SCORE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :THREE_INT_NOT_NULL))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :REASON1))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :REASON2))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :REASON3)))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION1))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION2))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION3))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION4))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION5))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION6))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION7))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :FOUR_INT_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/sget 'OrderData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



