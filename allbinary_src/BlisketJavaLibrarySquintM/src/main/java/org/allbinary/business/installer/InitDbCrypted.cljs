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
;; package org.allbinary.business.installer

;;Warning you must have sql root access
(ns InitDbCrypted (:require-macros [JR]))

(JR/register 'InitDbCrypted 'AbDatabaseManagement '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :userDbInitInfo nil)
  (JR/fdefault this :inventoryDbInitInfo nil)
  (JR/fdefault this :historyDbInitInfo nil)
  (JR/fdefault this :staticpagesDbInitInfo nil)
  (JR/fdefault this :logDbInitInfo nil)
  (JR/fdefault this :SQL_FILE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :SQL_FILE "initWeblisket.sql")
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
        (AbDatabaseManagement/jinit_1 this @l_databaseConnectionInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'InitDbCrypted)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jm_addUsers_0 [this]
  (let [ l_CUSTOMERDB (volatile! nil) l_CUSTOMERDBUSER (volatile! nil) l_CUSTOMERDBPASSWORD (volatile! nil) l_INVENTORYDB (volatile! nil) l_INVENTORYDBUSER (volatile! nil) l_INVENTORYDBPASSWORD (volatile! nil) l_HISTORYDB (volatile! nil) l_HISTORYDBUSER (volatile! nil) l_HISTORYDBPASSWORD (volatile! nil) l_STATICPAGESDB (volatile! nil) l_STATICPAGESDBUSER (volatile! nil) l_STATICPAGESDBPASSWORD (volatile! nil) l_LOGDB (volatile! nil) l_LOGDBUSER (volatile! nil) l_LOGDBPASSWORD (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget this :METHOD_ADD_USERS))
            (JR/fset this :userDbInitInfo (UserDbInitInfo/jnew_0))
            (JR/fset this :inventoryDbInitInfo (InventoryDbInitInfo/jnew_0))
            (JR/fset this :historyDbInitInfo (HistoryDbInitInfo/jnew_0))
            (JR/fset this :staticpagesDbInitInfo (StaticPagesDbInitInfo/jnew_0))
            (JR/fset this :logDbInitInfo (LogDbInitInfo/jnew_0))
            (vreset! l_CUSTOMERDB (JR/invoke (JR/fget this :userDbInitInfo) :jm_getName_0))
            (vreset! l_CUSTOMERDBUSER (JR/invoke (JR/fget this :userDbInitInfo) :jm_getUserName_0))
            (vreset! l_CUSTOMERDBPASSWORD (JR/invoke (JR/fget this :userDbInitInfo) :jm_getPassword_0))
            (if (not (JR/invoke this :jm_addDbUser_3 @l_CUSTOMERDB @l_CUSTOMERDBUSER @l_CUSTOMERDBPASSWORD))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_USER)) (JR/s @l_CUSTOMERDBUSER)) this (JR/fget this :METHOD_ADD_USERS))
                (JR/jreturn false)))
            (vreset! l_INVENTORYDB (JR/invoke (JR/fget this :inventoryDbInitInfo) :jm_getName_0))
            (vreset! l_INVENTORYDBUSER (JR/invoke (JR/fget this :inventoryDbInitInfo) :jm_getUserName_0))
            (vreset! l_INVENTORYDBPASSWORD (JR/invoke (JR/fget this :inventoryDbInitInfo) :jm_getPassword_0))
            (if (not (JR/invoke this :jm_addDbUser_3 @l_INVENTORYDB @l_INVENTORYDBUSER @l_INVENTORYDBPASSWORD))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_USER)) (JR/s @l_INVENTORYDBUSER)) this (JR/fget this :METHOD_ADD_USERS))
                (JR/jreturn false)))
            (vreset! l_HISTORYDB (JR/invoke (JR/fget this :historyDbInitInfo) :jm_getName_0))
            (vreset! l_HISTORYDBUSER (JR/invoke (JR/fget this :historyDbInitInfo) :jm_getUserName_0))
            (vreset! l_HISTORYDBPASSWORD (JR/invoke (JR/fget this :historyDbInitInfo) :jm_getPassword_0))
            (if (not (JR/invoke this :jm_addDbUser_3 @l_HISTORYDB @l_HISTORYDBUSER @l_HISTORYDBPASSWORD))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_USER)) (JR/s @l_HISTORYDBUSER)) this (JR/fget this :METHOD_ADD_USERS))
                (JR/jreturn false)))
            (vreset! l_STATICPAGESDB (JR/invoke (JR/fget this :staticpagesDbInitInfo) :jm_getName_0))
            (vreset! l_STATICPAGESDBUSER (JR/invoke (JR/fget this :staticpagesDbInitInfo) :jm_getUserName_0))
            (vreset! l_STATICPAGESDBPASSWORD (JR/invoke (JR/fget this :staticpagesDbInitInfo) :jm_getPassword_0))
            (if (not (JR/invoke this :jm_addDbUser_3 @l_STATICPAGESDB @l_STATICPAGESDBUSER @l_STATICPAGESDBPASSWORD))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_USER)) (JR/s @l_STATICPAGESDBUSER)) this (JR/fget this :METHOD_ADD_USERS))
                (JR/jreturn false)))
            (vreset! l_LOGDB (JR/invoke (JR/fget this :logDbInitInfo) :jm_getName_0))
            (vreset! l_LOGDBUSER (JR/invoke (JR/fget this :logDbInitInfo) :jm_getUserName_0))
            (vreset! l_LOGDBPASSWORD (JR/invoke (JR/fget this :logDbInitInfo) :jm_getPassword_0))
            (if (not (JR/invoke this :jm_addDbUser_3 @l_LOGDB @l_LOGDBUSER @l_LOGDBPASSWORD))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_USER)) (JR/s @l_LOGDBUSER)) this (JR/fget this :METHOD_ADD_USERS))
                (JR/jreturn false)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :END) this (JR/fget this :METHOD_ADD_USERS))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :METHOD_ADD_USERS) @l_e)
            (JR/jreturn true)) :else (throw jt))))))))

    
(defn jm_addDatabases_0 [this]
  (let [ l_CUSTOMERDB (volatile! nil) l_INVENTORYDB (volatile! nil) l_HISTORYDB (volatile! nil) l_STATICPAGESDB (volatile! nil) l_LOGDB (volatile! nil) l_file (volatile! nil) l_idOutData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget this :METHOD_ADD_DATABASES))
            (JR/fset this :userDbInitInfo (UserDbInitInfo/jnew_0))
            (JR/fset this :inventoryDbInitInfo (InventoryDbInitInfo/jnew_0))
            (JR/fset this :historyDbInitInfo (HistoryDbInitInfo/jnew_0))
            (JR/fset this :staticpagesDbInitInfo (StaticPagesDbInitInfo/jnew_0))
            (JR/fset this :logDbInitInfo (LogDbInitInfo/jnew_0))
            (vreset! l_CUSTOMERDB (JR/invoke (JR/fget this :userDbInitInfo) :jm_getName_0))
            (if (not (JR/invoke this :jm_addDb_1 @l_CUSTOMERDB))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_DATABASE)) (JR/s @l_CUSTOMERDB)) this (JR/fget this :METHOD_ADD_DATABASES))
                (JR/jreturn false)))
            (vreset! l_INVENTORYDB (JR/invoke (JR/fget this :inventoryDbInitInfo) :jm_getName_0))
            (if (not (JR/invoke this :jm_addDb_1 @l_INVENTORYDB))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_DATABASE)) (JR/s @l_INVENTORYDB)) this (JR/fget this :METHOD_ADD_DATABASES))
                (JR/jreturn false)))
            (vreset! l_HISTORYDB (JR/invoke (JR/fget this :historyDbInitInfo) :jm_getName_0))
            (if (not (JR/invoke this :jm_addDb_1 @l_HISTORYDB))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_DATABASE)) (JR/s @l_HISTORYDB)) this (JR/fget this :METHOD_ADD_DATABASES))
                (JR/jreturn false)))
            (vreset! l_STATICPAGESDB (JR/invoke (JR/fget this :staticpagesDbInitInfo) :jm_getName_0))
            (if (not (JR/invoke this :jm_addDb_1 @l_STATICPAGESDB))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_DATABASE)) (JR/s @l_STATICPAGESDB)) this (JR/fget this :METHOD_ADD_DATABASES))
                (JR/jreturn false)))
            (vreset! l_LOGDB (JR/invoke (JR/fget this :logDbInitInfo) :jm_getName_0))
            (if (not (JR/invoke this :jm_addDb_1 @l_LOGDB))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_DATABASE)) (JR/s @l_LOGDB)) this (JR/fget this :METHOD_ADD_DATABASES))
                (JR/jreturn false)))
            (vreset! l_file (JR/invoke (JR/scall 'FileFactory :jm_getInstance_0) :jm_getInstance_1 (JR/fget this :SQL_FILE)))
            (JR/invoke @l_file :jm_createNewFile_0)
            (vreset! l_idOutData (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_file))
            (JR/invoke @l_idOutData :jm_writeBytes_1 (JR/to-string-of (JR/fget this :sqlCommandLog)))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :METHOD_ADD_DATABASES) @l_e)
            (JR/jreturn true)) :else (throw jt))))))))

    
(defn jm_addTables_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget this :METHOD_ADD_TABLES))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'StoreFrontsEntityFactory :jm_getInstance_0) :jm_getStoreFrontsEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'BillingAddressesEntityFactory :jm_getInstance_0) :jm_getInstance_1 (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'ShippingAddressesEntityFactory :jm_getInstance_0) :jm_getInstance_1 (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'OrderItemsEntityFactory :jm_getInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'TransactionEntityFactory :jm_getInstance_0) :jm_getTransactionEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'TransactionResultEntityFactory :jm_getInstance_0) :jm_getTransactionResultEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (InitInfoEntity/jnew_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'LogTableEntityFactory :jm_getInstance_0) :jm_getLogTableEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/scall 'StaticPagesEntityFactory :jm_getInstance_0) :jm_getStaticPagesEntityInstance_0) :jm_createTable_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0) :jm_createTable_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :ADD_TABLES_RESULTS_LABEL)) (JR/s (JR/to-string-of @l_stringBuffer))) this (JR/fget this :METHOD_ADD_TABLES))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :METHOD_ADD_TABLES) @l_e)
            (JR/jreturn false)) :else (throw jt))))))))



