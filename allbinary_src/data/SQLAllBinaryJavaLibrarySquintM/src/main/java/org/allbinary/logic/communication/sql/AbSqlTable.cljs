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
;; package org.allbinary.logic.communication.sql

(ns AbSqlTable (:require-macros [JR]))

(JR/register 'AbSqlTable 'AbSqlBasic '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tableName nil)
  (JR/fdefault this :METHOD_CREATED_TABLE nil)
  (JR/fdefault this :METHOD_DROP_TABLE nil)
  (JR/fdefault this :TABLE_CREATION_SUCCESS nil)
  (JR/fdefault this :DROPPED_SUCCESS nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :METHOD_CREATED_TABLE "createTable()")
    (JR/fset this :METHOD_DROP_TABLE "dropTable()")
    (JR/fset this :TABLE_CREATION_SUCCESS "Table Creation Successful: ")
    (JR/fset this :DROPPED_SUCCESS " Dropped Successfully")
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface p_databaseConnectionInfoInterface]
        (AbSqlBasic/jinit_1 this l_databaseConnectionInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'AbSqlTable)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jm_setTableName_1 [this p_tableName]
  (let [ l_tableName p_tableName]
        (JR/fset this :tableName l_tableName)))
(JR/signature 'AbSqlTable :jm_setTableName_1 "Ljava/lang/String;" 'jm_setTableName_1)

    
(defn jm_getTableName_0 [this]
  (let []
        (JR/fget this :tableName)))

    
(defn jm_createTable_1 [this p_data]
  (let [ l_data p_data l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/invoke this :jm_executeSQLStatement_1 l_data)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (JR/fget this :TABLE_CREATION_SUCCESS)) (JR/s (JR/fget this :tableName)))) (JR/s " with statement: "))) (JR/s l_data)) this (JR/fget this :METHOD_CREATED_TABLE))))
                (JR/jreturn (str (JR/s (JR/fget this :tableName)) (JR/s (JR/fget (JR/fget this :sqlStrings) :CREATE_RETURN)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (str (JR/s (str (JR/s "Table Creation Failed: ") (JR/s (JR/fget this :tableName)))) (JR/s " with statement: "))) (JR/s l_data)) this (JR/fget this :METHOD_CREATED_TABLE) @l_e)))
                (JR/jreturn (str (JR/s (str (JR/s "Failed to Create ") (JR/s (JR/fget this :tableName)))) (JR/s " table.")))) :else (throw jt)))))))))
(JR/signature 'AbSqlTable :jm_createTable_1 "Ljava/lang/String;" 'jm_createTable_1)

    
(defn jm_dropTable_0 [this]
  (let [ l_sqlStatement (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_sqlStatement (str (JR/s (JR/fget (JR/fget this :sqlStrings) :DROP_TABLE)) (JR/s (JR/fget this :tableName))))
            (try (do
                (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_DROP_TABLE))))
                (JR/jreturn (str (JR/s (JR/fget this :tableName)) (JR/s (JR/fget this :DROPPED_SUCCESS)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_DROP_TABLE) @l_e)))
                (JR/jreturn (str (JR/s (str (JR/s "Failed to Drop ") (JR/s (JR/fget this :tableName)))) (JR/s " table.")))) :else (throw jt)))))))))



