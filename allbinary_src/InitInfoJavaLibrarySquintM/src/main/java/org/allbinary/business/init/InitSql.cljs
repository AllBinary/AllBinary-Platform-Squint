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
;; package org.allbinary.business.init

(ns InitSql (:require-macros [JR]))

(JR/register 'InitSql nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :sqlTypeStrings nil)
  (JR/fdefault this :sqlStrings nil)
  (JR/fdefault this :stdUtil nil)
  (JR/fdefault this :INSERT nil)
  (JR/fdefault this :UPDATE nil)
  (JR/fdefault this :databaseConnectionInfoInterface nil)
  (JR/fdefault this :userid nil)
  (JR/fdefault this :password nil)
  (JR/fdefault this :tableName nil)
  (JR/fdefault this :conn nil)
  (JR/fdefault this :useridAndPassword false)
  (JR/fdefault this :SUCCESS_SQL_STATEMENT nil)
  (JR/fdefault this :FAILED_SQL_STATEMENT nil)
  (JR/fdefault this :INIT_SQL nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :EQUAL_QUOTE nil)
  (JR/fdefault this :METHOD_GET_ROW nil)
  (JR/fdefault this :METHOD_UPDATE_WHERE nil)
  (JR/fdefault this :ROW_VALUE_LABEL nil)
  (JR/fdefault this :NO_RESULTS_IN_RESULT_SET nil)
  (JR/fdefault this :INSERT_END nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :sqlTypeStrings (JR/scall 'SqlTypeStrings :jm_getInstance_0))
    (JR/fset this :sqlStrings (JR/scall 'SqlStrings :jm_getInstance_0))
    (JR/fset this :stdUtil (JR/scall 'StdUtil :jm_getInstance_0))
    (JR/fset this :INSERT "insert")
    (JR/fset this :UPDATE "update")
    (JR/fset this :SUCCESS_SQL_STATEMENT "Success\nSQL Statement: ")
    (JR/fset this :FAILED_SQL_STATEMENT "Failed\nSQL Statement: ")
    (JR/fset this :INIT_SQL "InitSql")
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :EQUAL_QUOTE "=\"")
    (JR/fset this :METHOD_GET_ROW "getRow()")
    (JR/fset this :METHOD_UPDATE_WHERE "updateWhere()")
    (JR/fset this :ROW_VALUE_LABEL "Row Value: ")
    (JR/fset this :NO_RESULTS_IN_RESULT_SET "No Results in ResultSet")
    (JR/fset this :INSERT_END "')")
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface p_databaseConnectionInfoInterface]
    nil (jinitfields this)
        (JR/invoke this :jm_setDatabaseConnectionInfoInterface_1 l_databaseConnectionInfoInterface))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'InitSql)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jm_setTable_1 [this p_tableName]
  (let [ l_tableName p_tableName]
        (JR/fset this :tableName l_tableName)))
(JR/signature 'InitSql :jm_setTable_1 "Ljava/lang/String;" 'jm_setTable_1)

    
(defn jm_setDatabaseConnectionInfoInterface_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface p_databaseConnectionInfoInterface]
        (JR/fset this :databaseConnectionInfoInterface l_databaseConnectionInfoInterface)))
(JR/signature 'InitSql :jm_setDatabaseConnectionInfoInterface_1 "Lorg/allbinary/business/init/db/DbConnectionInfo;" 'jm_setDatabaseConnectionInfoInterface_1)

    
(defn jm_createTable_1 [this p_tableData]
  (let [ l_tableData p_tableData l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Creating Table: ")
            (JR/invoke @l_stringBuffer :jm_append_1 l_tableData)
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_stringBuffer) (JR/fget this :INIT_SQL) "createTable()")
            (JR/invoke this :jm_executeSQLStatement_1 l_tableData)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :INIT_SQL) "createTable()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'InitSql :jm_createTable_1 "Ljava/lang/String;" 'jm_createTable_1)

    
(defn jm_dropTable_0 [this]
  (let [ l_sqlStatement (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_sqlStatement (str (JR/s (JR/fget (JR/fget this :sqlStrings) :DROP_TABLE)) (JR/s (JR/fget this :tableName))))
        (try (do
            (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :INIT_SQL) "dropTables()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_getRow_1 [this p_keysAndValues]
  (let [ l_keysAndValues p_keysAndValues l_stringBuffer (volatile! nil) l_result (volatile! nil) l_set (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_resultSetMetaData (volatile! nil) l_columnCount (volatile! nil) l_columnName (volatile! nil) l_field (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT_ALL_FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
        (try (do
            (vreset! l_result nil)
            (vreset! l_set (JR/invoke l_keysAndValues :jm_keySet_0))
            (vreset! l_keyArray (JR/invoke @l_set :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                (vreset! l_key (JR/aget* @l_keyArray @l_i))
                (vreset! l_value (JR/new-string (JR/invoke l_keysAndValues :jm_get_1 @l_key)))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (InitSql/jm_getValue_1 this @l_value))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                (if (< @l_i (int (JR/unchecked-subtract @l_size 1)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))))))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL)) (JR/s @l_sqlStatement)) (JR/fget this :INIT_SQL) (JR/fget this :METHOD_GET_ROW))))
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (vreset! l_resultSetMetaData (JR/invoke @l_rset :jm_getMetaData_0))
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_result (JR/invoke (JR/fget this :stdUtil) :jm_createHashMap_0))
                (vreset! l_columnCount (JR/invoke @l_resultSetMetaData :jm_getColumnCount_0))
                (do (vreset! l_index 1)
                    (JR/jfor false false (<= @l_index @l_columnCount) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_columnName (JR/invoke @l_resultSetMetaData :jm_getColumnName_1 @l_index))
                    (vreset! l_field (JR/invoke @l_rset :jm_getString_1 @l_columnName))
                    (JR/invoke @l_result :jm_put_2 @l_columnName @l_field)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget this :ROW_VALUE_LABEL)) (JR/s (JR/to-string-of @l_result))) (JR/fget this :INIT_SQL) (JR/fget this :METHOD_GET_ROW))))
                (JR/jreturn @l_result))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (JR/fget this :NO_RESULTS_IN_RESULT_SET) (JR/fget this :INIT_SQL) (JR/fget this :METHOD_GET_ROW))))
            (JR/jreturn nil))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_stringBuffer)) (JR/fget this :INIT_SQL) (JR/fget this :METHOD_GET_ROW) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'InitSql :jm_getRow_1 "Ljava/util/HashMap;" 'jm_getRow_1)

    
(defn jm_updateWhere_3 [this p_key p_value p_updatedKeyValuePairs]
  (let [ l_key p_key l_value p_value l_updatedKeyValuePairs p_updatedKeyValuePairs l_stringBuffer (volatile! nil) l_columnArray (volatile! nil) l_size (volatile! nil) l_columnName (volatile! nil) l_columnValue (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :UPDATE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SET))
            (try (do
                (vreset! l_columnArray (JR/invoke (JR/invoke l_updatedKeyValuePairs :jm_keySet_0) :jm_toArray_0))
                (vreset! l_size (JR/alen @l_columnArray))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_columnName (JR/to-string-of (JR/aget* @l_columnArray @l_i)))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_columnName)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :EQUAL_QUOTE))
                    (vreset! l_columnValue (JR/invoke l_updatedKeyValuePairs :jm_get_1 @l_columnName))
                    (if (nil? @l_columnValue)
                        (do
                        (vreset! l_columnValue (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
                        (do
                        nil))
                    (JR/invoke @l_stringBuffer :jm_append_1 (InitSql/jm_getValue_1 this @l_columnValue))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                    (if (< @l_i (int (JR/unchecked-subtract @l_size 1)))
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COMMA))))))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
                (JR/invoke @l_stringBuffer :jm_append_1 l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (InitSql/jm_getValue_1 this l_value))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
                (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) (JR/fget this :INIT_SQL) (JR/fget this :METHOD_UPDATE_WHERE)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_stringBuffer)) (JR/fget this :INIT_SQL) (JR/fget this :METHOD_UPDATE_WHERE) @l_e)))) :else (throw jt))))))))
(JR/signature 'InitSql :jm_updateWhere_3 "Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;" 'jm_updateWhere_3)

    
(defn jm_insert_1 [this p_values]
  (let [ l_values p_values l_stringBuffer (volatile! nil) l_size (volatile! nil) l_value (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_e (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :INSERT_INTO))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :VALUES))
        (try (do
            (vreset! l_size (JR/invoke l_values :jm_size_0))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i (int (JR/unchecked-subtract @l_size 1))) (do (JR/vinc l_i 1 :int false))
                (vreset! l_value (InitSql/jm_getValue_1 this (JR/invoke l_values :jm_get_1 @l_i)))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SINGLE_QUOTE_COMMA_SEP))))
            (vreset! l_value (InitSql/jm_getValue_1 this (JR/invoke l_values :jm_get_1 (int (JR/unchecked-subtract (JR/invoke l_values :jm_size_0) 1)))))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :INSERT_END))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) (JR/fget this :INIT_SQL) (JR/fget this :INSERT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s (JR/to-string-of @l_stringBuffer))) (JR/fget this :INIT_SQL) (JR/fget this :INSERT) @l_e)))) :else (throw jt)))))))
(JR/signature 'InitSql :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_getValue_1 [this p_value]
  (let [ l_value p_value](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 l_value)
                (do
                (JR/jreturn (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
                (do
                (JR/jreturn l_value)))))))
(JR/signature 'InitSql :jm_getValue_1 "Ljava/lang/String;" 'jm_getValue_1)

    
(defn jm_executeSQLStatement_1 [this p_statement]
  (let [ l_statement p_statement l_stmt (volatile! nil) l_rset (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (nil? (JR/fget this :conn))
                (do
                (InitSql/jm_initialize_0 this)))
            (vreset! l_stmt (JR/invoke (JR/fget this :conn) :jm_createStatement_0))
            (JR/invoke @l_stmt :jm_execute_1 l_statement)
            (vreset! l_rset (JR/invoke @l_stmt :jm_getResultSet_0))
            (JR/invoke @l_stmt :jm_close_0)
            (JR/jreturn @l_rset))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.sql.SQLException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :INIT_SQL) "executeSQLStatement()" @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :INIT_SQL) "executeSQLStatement()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'InitSql :jm_executeSQLStatement_1 "Ljava/lang/String;" 'jm_executeSQLStatement_1)

    
(defn jm_createConnection_0 [this]
  (let [ l_se (volatile! nil)]
        (try (do
            (if (= (JR/fget this :useridAndPassword) true)
                (do
                (JR/fset this :conn (java.sql.DriverManager/getConnection (JR/invoke (JR/fget this :databaseConnectionInfoInterface) :jm_getUrl_0) (JR/fget this :userid) (JR/fget this :password))))
                (do
                (JR/fset this :conn (java.sql.DriverManager/getConnection (JR/invoke (JR/fget this :databaseConnectionInfoInterface) :jm_getUrl_0))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.sql.SQLException) (do (vreset! l_se je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :INIT_SQL) "createConnection()" @l_se)
            (JR/jthrow @l_se)) :else (throw jt)))))))

    
(defn jm_initialize_0 [this]
  (let [ l_jdbcDriver (volatile! nil) l_e (volatile! nil) l_se (volatile! nil)]
        (try (do
            (try (do
                (vreset! l_jdbcDriver (JR/invoke (JR/fget this :databaseConnectionInfoInterface) :jm_getJdbcDriver_0))
                (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Loading DbConnnectionInfo: ") :jm_append_1 (JR/class-name (JR/fget this :databaseConnectionInfoInterface))) :jm_append_1 " Driver: ") :jm_append_1 @l_jdbcDriver)) (JR/fget this :INIT_SQL) "initialize()")
                (JR/invoke (JR/for-name @l_jdbcDriver) :jm_newInstance_0))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s "LoadDriver Failed: ") (JR/s (JR/invoke (JR/fget this :databaseConnectionInfoInterface) :jm_getJdbcDriver_0))) (JR/fget this :INIT_SQL) "initialize()" @l_e)))
                (JR/jthrow @l_e)) :else (throw jt)))))
            (if (and (nil? (JR/fget this :userid)) (nil? (JR/fget this :password)))
                (do
                (JR/fset this :useridAndPassword true)))
            (InitSql/jm_createConnection_0 this))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_se je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :INIT_SQL) "initialize()" @l_se)))
            (JR/jthrow @l_se)) :else (throw jt)))))))

    
(defn jm_getDatabaseConnectionInfoInterface_0 [this]
  (let []
        (JR/fget this :databaseConnectionInfoInterface)))



