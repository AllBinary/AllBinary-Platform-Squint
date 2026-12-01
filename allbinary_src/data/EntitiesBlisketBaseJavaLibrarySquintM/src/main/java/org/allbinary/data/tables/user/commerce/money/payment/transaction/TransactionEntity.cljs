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

(ns TransactionEntity (:require-macros [JR]))

(JR/register 'TransactionEntity 'AbSqlBean '[TransactionEntityInterface])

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
    (JR/fset this :tableName "vtrans")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransactionEntity)] (jinit_0 o) o))

    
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
(JR/signature 'TransactionEntity :jm_remove_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_remove_2)

    
(defn jm_add_3 [this p_userName p_orderNumber p_paymentTransactionInterface]
  (let [ l_userName (volatile! p_userName) l_orderNumber (volatile! p_orderNumber) l_paymentTransactionInterface (volatile! p_paymentTransactionInterface) l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_values (BasicArrayListD/jnew_0))
            (JR/invoke @l_values :jm_add_1 @l_orderNumber)
            (JR/invoke @l_values :jm_add_1 @l_userName)
            (JR/invoke @l_values :jm_addAllList_1 (JR/invoke @l_paymentTransactionInterface :jm_toVector_0))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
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
(JR/signature 'TransactionEntity :jm_add_3 "Ljava/lang/String;Ljava/lang/String;Lorg/allbinary/business/user/commerce/money/payment/gateway/transaction/PaymentTransactionInterface;" 'jm_add_3)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_paymentTransactionKeysFactory (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_paymentTransactionKeysFactory (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'UserData "USERNAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :TRXTYPE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :TENDER))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ACCT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXPDATE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AMT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AUTHCODE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :MICR))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :CHECKNUM))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :NAME))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :STREET))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :CITY))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :STATE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ZIP))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :DL))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EMAIL))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :COMMENT1))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :COMMENT2))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ORIGID))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :PONUM))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :DESC))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :DESC1TO4))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :INVNUM))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SHIPTOZIP))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SWIPE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :TAXAMT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :COMMCARD))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :DUTYAMT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :FREIGHTAMT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ORDERDATE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :TAXEXEMPT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :COUNTRYCODE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :CUSTCODE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :CVV2))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ABA))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ACCTTYPE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :DISCOUNT))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :FIRSTNAME))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :LASTNAME))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SHIPFROMZIP))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :PRENOTE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :CHKTYPE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :DOB))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :PHONENUM))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SS))) :jm_append_1 " VARCHAR(30) NOT NULL,") :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :COMPANYNAME))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :COUNTRY))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SHIPTOCITY))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SHIPTOFIRSTNAME))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SHIPTOLASTNAME))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SHIPTOSTATE))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SHIPTOSTREET))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SPECIAL1))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SPECIAL2))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SPECIAL3))) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/sget 'OrderData "ID")) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



