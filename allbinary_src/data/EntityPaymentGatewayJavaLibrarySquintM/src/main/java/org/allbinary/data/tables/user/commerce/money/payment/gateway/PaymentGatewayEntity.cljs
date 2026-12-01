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
;; package org.allbinary.data.tables.user.commerce.money.payment.gateway

(ns PaymentGatewayEntity (:require-macros [JR]))

(JR/register 'PaymentGatewayEntity 'AbSqlBean '[PaymentGatewayEntityInterface])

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
    (JR/fset this :tableName "paymentgateways")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentGatewayEntity)] (jinit_0 o) o))

    
(defn jm_add_1 [this p_paymentGatewayInterface]
  (let [ l_paymentGatewayInterface (volatile! p_paymentGatewayInterface) l_vector (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "add")))
            (vreset! l_vector (BasicArrayListD/jnew_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke (PaymentGatewayIdGenerator/jnew_0) :jm_getNext_0))
            (JR/invoke @l_vector :jm_addAllList_1 (JR/invoke (PaymentGatewayEncryptedMapping/jnew_1 @l_paymentGatewayInterface) :jm_toVector_0))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (JR/invoke @l_vector :jm_add_1 @l_time)
            (JR/invoke @l_vector :jm_add_1 @l_time)
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_vector)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this "add"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "add" @l_e)))) :else (throw jt)))))))
(JR/signature 'PaymentGatewayEntity :jm_add_1 "Lorg/allbinary/business/user/commerce/money/payment/gateway/PaymentGatewayInterface;" 'jm_add_1)

    
(defn jm_update_1 [this p_paymentGatewayInterface]
  (let [ l_paymentGatewayInterface (volatile! p_paymentGatewayInterface) l_calendar (volatile! nil) l_time (volatile! nil) l_whereKeyValuePairs (volatile! nil) l_updateHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (JR/invoke @l_paymentGatewayInterface :jm_setLastModified_1 @l_time)
            (vreset! l_whereKeyValuePairs (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereKeyValuePairs :jm_put_2 (JR/to-string-of (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) (JR/invoke @l_paymentGatewayInterface :jm_getStoreName_0))
            (JR/invoke @l_whereKeyValuePairs :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) (JR/invoke @l_paymentGatewayInterface :jm_getName_0))
            (if (some? (JR/invoke @l_whereKeyValuePairs :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Don't update TimeCreated for update"))))
            (vreset! l_updateHashMap (JR/invoke (PaymentGatewayEncryptedMapping/jnew_1 @l_paymentGatewayInterface) :jm_toHashMap_0))
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_whereKeyValuePairs @l_updateHashMap)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "update"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "update" @l_e)))) :else (throw jt)))))))
(JR/signature 'PaymentGatewayEntity :jm_update_1 "Lorg/allbinary/business/user/commerce/money/payment/gateway/PaymentGatewayInterface;" 'jm_update_1)

    
(defn jm_getPaymentGatewayInterface_2 [this p_storeName p_paymentType]
  (let [ l_storeName (volatile! p_storeName) l_paymentType (volatile! p_paymentType) l_paymentGatewayHashMap (volatile! nil) l_whereKeyAndValue (volatile! nil) l_userName (volatile! nil) l_password (volatile! nil) l_special1 (volatile! nil) l_special2 (volatile! nil) l_special3 (volatile! nil) l_special4 (volatile! nil) l_special5 (volatile! nil) l_special6 (volatile! nil) l_special7 (volatile! nil) l_special8 (volatile! nil) l_special9 (volatile! nil) l_superCrypt (volatile! nil) l_paymentGatewayInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentGatewayHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_whereKeyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/to-string-of (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) @l_storeName)
            (JR/invoke @l_whereKeyAndValue :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) (JR/invoke @l_paymentType :jm_getName_0))
            (vreset! l_paymentGatewayHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_whereKeyAndValue))
            (if (some? @l_paymentGatewayHashMap)
                (do
                (vreset! l_userName (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'UserData "USERNAME"))))
                (vreset! l_password (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'UserData "PASSWORD"))))
                (vreset! l_special1 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL1"))))
                (vreset! l_special2 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL2"))))
                (vreset! l_special3 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL3"))))
                (vreset! l_special4 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL4"))))
                (vreset! l_special5 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL5"))))
                (vreset! l_special6 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL6"))))
                (vreset! l_special7 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL7"))))
                (vreset! l_special8 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL8"))))
                (vreset! l_special9 (JR/invoke @l_paymentGatewayHashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL9"))))
                (vreset! l_superCrypt (SuperCrypt/jnew_1 (JR/sget 'PaymentGatewayData "CRYPTNUM")))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserData "USERNAME")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_userName))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserData "PASSWORD")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_password))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL1")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special1))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL2")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special2))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL3")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special3))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL4")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special4))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL5")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special5))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL6")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special6))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL7")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special7))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL8")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special8))
                (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL9")) (JR/invoke @l_superCrypt :jm_decrypt_1 @l_special9))
                (vreset! l_paymentGatewayInterface (JR/invoke (PaymentGatewayInterfaceFactory/jnew_0) :jm_getInstance_1 @l_paymentGatewayHashMap))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "getPaymentGatewayInterface()")))
                (JR/jreturn @l_paymentGatewayInterface))
                (do
                (JR/jreturn (JR/invoke (PaymentGatewayInterfaceFactory/jnew_0) :jm_getInstance_1 @l_paymentType)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Command Failed for paymentType: ") (JR/s (JR/invoke @l_paymentType :jm_getName_0))) this "getPaymentGatewayInterface" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'PaymentGatewayEntity :jm_getPaymentGatewayInterface_2 "Ljava/lang/String;Lorg/allbinary/business/user/commerce/money/payment/types/BasicPaymentType;" 'jm_getPaymentGatewayInterface_2)

    
(defn jm_findPaymentTypeVectorByStore_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_paymentGatewayNameVector (volatile! nil) l_paymentGatewayVector (volatile! nil) l_size (volatile! nil) l_paymentTypeString (volatile! nil) l_paymentType (volatile! nil) l_i (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentGatewayNameVector (BasicArrayListD/jnew_0))
            (vreset! l_paymentGatewayNameVector (JR/invoke-super 'AbSqlBean this :jm_getColumnWhere_3 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) (JR/to-string-of (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) @l_storeName))
            (if (some? @l_paymentGatewayNameVector)
                (do
                (vreset! l_paymentGatewayVector (BasicArrayListD/jnew_0))
                (vreset! l_size (JR/invoke @l_paymentGatewayNameVector :jm_size_0))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_paymentTypeString (JR/invoke @l_paymentGatewayNameVector :jm_get_1 @l_i))
                    (vreset! l_paymentType (JR/invoke (JR/scall 'BasicPaymentTypeUtil :jm_getInstance_0) :jm_get_1 @l_paymentTypeString))
                    (JR/invoke @l_paymentGatewayVector :jm_add_1 @l_paymentType)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "findPaymentTypeVectorByStore()")))
                (JR/jreturn @l_paymentGatewayVector))
                (do
                (JR/jreturn (BasicArrayListD/jnew_0)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "findPaymentTypeVectorByStore" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'PaymentGatewayEntity :jm_findPaymentTypeVectorByStore_1 "Ljava/lang/String;" 'jm_findPaymentTypeVectorByStore_1)

    
(defn jm_remove_2 [this p_storeName p_paymentType]
  (let [ l_storeName (volatile! p_storeName) l_paymentType (volatile! p_paymentType) l_whereHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/to-string-of (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) @l_storeName)
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) (JR/invoke @l_paymentType :jm_getName_0))
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_1 @l_whereHashMap)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "remove"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "remove" @l_e)))) :else (throw jt)))))))
(JR/signature 'PaymentGatewayEntity :jm_remove_2 "Ljava/lang/String;Lorg/allbinary/business/user/commerce/money/payment/types/BasicPaymentType;" 'jm_remove_2)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "ID")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'PaymentData "METHOD"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "MODE")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPROTOCOL")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTSERVER")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPORT")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPATH")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPROTOCOL")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVER")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPORT")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPATH")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'UserData "USERNAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'UserData "PASSWORD"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TIMEOUT")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPROTOCOL")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYSERVER")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPORT")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPATH")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYUSERNAME")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPASSWORD")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYTIMEOUT")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL1")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL2")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL3")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL4")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL5")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL6")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL7")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL8")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL9")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "ID")))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



