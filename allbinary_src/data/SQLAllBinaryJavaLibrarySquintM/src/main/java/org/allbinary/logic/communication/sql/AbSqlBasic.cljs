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

(ns AbSqlBasic (:require-macros [JR]))

(JR/register 'AbSqlBasic nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :sqlConnectionPool nil)
  (JR/fdefault this :databaseConnectionInfoInterface nil)
  (JR/fdefault this :connectAttemptCounter 0)
  (JR/fdefault this :conn nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :stdUtil nil)
  (JR/fdefault this :sqlTypeStrings nil)
  (JR/fdefault this :sqlStrings nil)
  (JR/fdefault this :INSERT nil)
  (JR/fdefault this :UPDATE nil)
  (JR/fdefault this :FAILED_SQL_STATEMENT nil)
  (JR/fdefault this :SUCCESS_SQL_STATEMENT nil)
  (JR/fdefault this :METHOD_EXECUTED_SQL_STATEMENT nil)
  (JR/fdefault this :METHOD_CREATE nil)
  (JR/fdefault this :DATABASE_CREATED_LABEL nil)
  (JR/fdefault this :DATABASE_CREATION_FAILED_LABEL nil)
  (JR/fdefault this :SQL_CONNECTION_FAILED nil)
  (JR/fdefault this :SQL_CONNECTION_RETRYING nil)
  (JR/fdefault this :SQL_CONNECTION_RETRY nil)
  (JR/fdefault this :METHOD_CREATE_CONNECTION nil)
  (JR/fdefault this :METHOD_INITIALIZE nil)
  (JR/fdefault this :LOAD_JDBC_DRIVER_FAILED_LABEL nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :sqlConnectionPool (JR/scall 'SqlConnectionPool :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :stdUtil (JR/scall 'StdUtil :jm_getInstance_0))
    (JR/fset this :sqlTypeStrings (JR/scall 'SqlTypeStrings :jm_getInstance_0))
    (JR/fset this :sqlStrings (JR/scall 'SqlStrings :jm_getInstance_0))
    (JR/fset this :INSERT "insert")
    (JR/fset this :UPDATE "update")
    (JR/fset this :FAILED_SQL_STATEMENT "Failed\nSQL Statement: ")
    (JR/fset this :SUCCESS_SQL_STATEMENT "Success\nSQL Statement: ")
    (JR/fset this :METHOD_EXECUTED_SQL_STATEMENT "executedSQLStatement")
    (JR/fset this :METHOD_CREATE "create")
    (JR/fset this :DATABASE_CREATED_LABEL "Database Created: ")
    (JR/fset this :DATABASE_CREATION_FAILED_LABEL "Database Creation Failed: ")
    (JR/fset this :SQL_CONNECTION_FAILED "SQL Connection Failed")
    (JR/fset this :SQL_CONNECTION_RETRYING "SQL Connection Retrying")
    (JR/fset this :SQL_CONNECTION_RETRY "SQL Connection Retry")
    (JR/fset this :METHOD_CREATE_CONNECTION "createConnection()")
    (JR/fset this :METHOD_INITIALIZE "initialize")
    (JR/fset this :LOAD_JDBC_DRIVER_FAILED_LABEL "Load JDBC Driver Failed: ")
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
    nil (jinitfields this)
        (JR/fset this :databaseConnectionInfoInterface @l_databaseConnectionInfoInterface)
        (JR/fset this :connectAttemptCounter 0)
        (JR/fset this :conn nil))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'AbSqlBasic)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jm_executeSQLStatement_1 [this p_statement]
  (let [ l_statement (volatile! p_statement) l_stmt (volatile! nil) l_rset (volatile! nil) l_tempConnection (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_initialize_0)
            (vreset! l_stmt (JR/invoke (JR/fget this :conn) :jm_createStatement_0))
            (JR/invoke @l_stmt :jm_execute_1 @l_statement)
            (vreset! l_rset (JR/invoke @l_stmt :jm_getResultSet_0))
            (JR/invoke @l_stmt :jm_close_0)
            (vreset! l_tempConnection (JR/fget this :conn))
            (JR/fset this :conn nil)
            (JR/invoke (JR/fget this :sqlConnectionPool) :jm_add_2 (JR/invoke (JR/invoke this :jm_getDatabaseConnectionInfoInterface_0) :jm_getUrl_0) @l_tempConnection)
            (JR/jreturn @l_rset))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.sql.SQLException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_statement)) this (JR/fget this :METHOD_EXECUTED_SQL_STATEMENT) @l_e)))
            (JR/invoke (JR/fget this :conn) :jm_close_0)
            (JR/fset this :conn nil)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'AbSqlBasic :jm_executeSQLStatement_1 "Ljava/lang/String;" 'jm_executeSQLStatement_1)

    
(defn jm_create_1 [this p_databaseName]
  (let [ l_databaseName (volatile! p_databaseName) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_executeSQLStatement_1 (str (JR/s (JR/fget (JR/fget this :sqlStrings) :CREATE_DATABASE)) (JR/s @l_databaseName)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :DATABASE_CREATED_LABEL)) (JR/s @l_databaseName)) this (JR/fget this :METHOD_CREATE))))
            (JR/jreturn (str (JR/s @l_databaseName) (JR/s (JR/fget (JR/fget this :sqlStrings) :CREATE_RETURN)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :DATABASE_CREATION_FAILED_LABEL)) (JR/s @l_databaseName)) this (JR/fget this :METHOD_CREATE) @l_e)))
            (JR/jreturn (str (JR/s (JR/fget this :DATABASE_CREATION_FAILED_LABEL)) (JR/s @l_databaseName)))) :else (throw jt))))))))
(JR/signature 'AbSqlBasic :jm_create_1 "Ljava/lang/String;" 'jm_create_1)

    
(defn jm_createConnection_0 [this]
  (let [ l_e (volatile! nil) l_se (volatile! nil)]
        (try (do
            (JR/fset this :conn (JR/invoke (JR/fget this :sqlConnectionPool) :jm_get_1 (JR/invoke (JR/invoke this :jm_getDatabaseConnectionInfoInterface_0) :jm_getUrl_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.sql.SQLException) (do (vreset! l_se je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget this :SQL_CONNECTION_RETRYING) this (JR/fget this :METHOD_CREATE_CONNECTION) @l_se)))
            (try (do
                (JR/invoke (java.lang.Thread/currentThread) :jm_sleep_1 2000)
                (if (< (JR/fget this :connectAttemptCounter) 10)
                    (do
                    (JR/finc this :connectAttemptCounter 1 :int false)
                    (JR/invoke this :jm_initialize_0))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :SQL_CONNECTION_RETRY)) (JR/s (JR/invoke @l_se :jm_getMessage_0))) this (JR/fget this :METHOD_CREATE_CONNECTION) @l_e)))) :else (throw jt)))))) :else (throw jt)))))))

    
(defn jm_initialize_0 [this]
  (let [ l_loader (volatile! nil) l_jdbcDriverClass (volatile! nil) l_e (volatile! nil) l_se (volatile! nil)]
        (try (do
            (do
                (try (do
                    (vreset! l_loader (JR/invoke (java.lang.Thread/currentThread) :jm_getContextClassLoader_0))
                    (vreset! l_jdbcDriverClass (JR/invoke @l_loader :jm_loadClass_1 (JR/invoke (JR/invoke this :jm_getDatabaseConnectionInfoInterface_0) :jm_getJdbcDriver_0)))
                    (JR/invoke @l_jdbcDriverClass :jm_newInstance_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :LOAD_JDBC_DRIVER_FAILED_LABEL)) (JR/s (JR/invoke (JR/invoke this :jm_getDatabaseConnectionInfoInterface_0) :jm_getJdbcDriver_0))) this (JR/fget this :METHOD_INITIALIZE) @l_e)))) :else (throw jt))))))
            (JR/invoke this :jm_createConnection_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_se je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget this :SQL_CONNECTION_FAILED) this (JR/fget this :METHOD_INITIALIZE) @l_se)))) :else (throw jt)))))))

    
(defn jm_getDatabaseConnectionInfoInterface_0 [this]
  (let []
        (JR/fget this :databaseConnectionInfoInterface)))

    
(defn jm_setDatabaseConnectionInfoInterface_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
        (JR/fset this :databaseConnectionInfoInterface @l_databaseConnectionInfoInterface)))
(JR/signature 'AbSqlBasic :jm_setDatabaseConnectionInfoInterface_1 "Lorg/allbinary/business/init/db/DbConnectionInfo;" 'jm_setDatabaseConnectionInfoInterface_1)



