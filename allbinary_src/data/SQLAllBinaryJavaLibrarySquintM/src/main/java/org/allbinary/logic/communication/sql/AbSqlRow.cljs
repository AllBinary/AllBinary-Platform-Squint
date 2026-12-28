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

(ns AbSqlRow (:require-macros [JR]))

(JR/register 'AbSqlRow 'AbSqlColumn '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :EQUAL_QUOTE nil)
  (JR/fdefault this :ESCAPE_QUOTES nil)
  (JR/fdefault this :GET_ROW nil)
  (JR/fdefault this :METHOD_GET_ROW nil)
  (JR/fdefault this :METHOD_GET_ROWS nil)
  (JR/fdefault this :METHOD_GET_ALL_ROWS nil)
  (JR/fdefault this :METHOD_UPDATE_WHERE nil)
  (JR/fdefault this :METHOD_GET_ROWS_WHERE_BETWEEN nil)
  (JR/fdefault this :METHOD_DELETE_WHERE nil)
  (JR/fdefault this :ROW_VALUE_LABEL nil)
  (JR/fdefault this :ROW_VALUES_LABEL nil)
  (JR/fdefault this :NO_RESULTS_IN_RESULT_SET nil)
  (JR/fdefault this :COLUMN_NAME_LABEL nil)
  (JR/fdefault this :INSERT_END nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :EQUAL_QUOTE "=\"")
    (JR/fset this :ESCAPE_QUOTES "\\\"")
    (JR/fset this :GET_ROW "Row Value: ")
    (JR/fset this :METHOD_GET_ROW "getRow()")
    (JR/fset this :METHOD_GET_ROWS "getRows()")
    (JR/fset this :METHOD_GET_ALL_ROWS "getAllRows()")
    (JR/fset this :METHOD_UPDATE_WHERE "updateWhere()")
    (JR/fset this :METHOD_GET_ROWS_WHERE_BETWEEN "getRowsWhereBetween()")
    (JR/fset this :METHOD_DELETE_WHERE "deleteWhere()")
    (JR/fset this :ROW_VALUE_LABEL "Row Value: ")
    (JR/fset this :ROW_VALUES_LABEL "Row Values: ")
    (JR/fset this :NO_RESULTS_IN_RESULT_SET "No Results in ResultSet")
    (JR/fset this :COLUMN_NAME_LABEL "columnName: ")
    (JR/fset this :INSERT_END "')")
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface p_databaseConnectionInfoInterface]
        (AbSqlColumn/jinit_1 this l_databaseConnectionInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'AbSqlRow)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jm_getValue_1 [this p_value]
  (let [ l_value p_value](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 l_value)
                (do
                (JR/jreturn (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
                (do
                (JR/jreturn l_value)))))))
(JR/signature 'AbSqlRow :jm_getValue_1 "Ljava/lang/String;" 'jm_getValue_1)

    
(defn jm_updateWhere_3 [this p_key p_value p_updatedKeyValuePairs]
  (let [ l_key p_key l_value p_value l_updatedKeyValuePairs p_updatedKeyValuePairs l_stringBuffer (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_columnName (volatile! nil) l_columnValue (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :UPDATE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SET))
            (try (do
                (vreset! l_keyArray (JR/invoke (JR/invoke l_updatedKeyValuePairs :jm_keySet_0) :jm_toArray_0))
                (vreset! l_size (JR/alen @l_keyArray))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_columnName (JR/to-string-of (JR/aget* @l_keyArray @l_i)))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_columnName)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :EQUAL_QUOTE))
                    (vreset! l_columnValue (JR/invoke l_updatedKeyValuePairs :jm_get_1 @l_columnName))
                    (if (nil? @l_columnValue)
                        (do
                        (vreset! l_columnValue (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
                        (do
                        (vreset! l_columnValue (JR/invoke (Replace/jnew_2 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE) (JR/fget this :ESCAPE_QUOTES)) :jm_all_1 @l_columnValue))))
                    (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this @l_columnValue))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                    (if (< @l_i (int (JR/unchecked-subtract @l_size 1)))
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COMMA))))))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
                (JR/invoke @l_stringBuffer :jm_append_1 l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this l_value))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
                (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_UPDATE_WHERE)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/add (JR/fget this :FAILED_SQL_STATEMENT) @l_stringBuffer) this (JR/fget this :METHOD_UPDATE_WHERE) @l_e)))) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_updateWhere_3 "Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;" 'jm_updateWhere_3)

    
(defn jm_updateWhere_2 [this p_whereKeyValuePairs p_updatedKeyValuePairs]
  (let [ l_whereKeyValuePairs p_whereKeyValuePairs l_updatedKeyValuePairs p_updatedKeyValuePairs l_stringBuffer (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_columnName (volatile! nil) l_columnValue (volatile! nil) l_i (volatile! nil) l_set (volatile! nil) l_keyArray2 (volatile! nil) l_size2 (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_sqlStatement (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :UPDATE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SET))
            (try (do
                (vreset! l_keyArray (JR/invoke (JR/invoke l_updatedKeyValuePairs :jm_keySet_0) :jm_toArray_0))
                (vreset! l_size (JR/alen @l_keyArray))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_columnName (JR/to-string-of (JR/aget* @l_keyArray @l_i)))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_columnName)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :EQUAL_QUOTE))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :COLUMN_NAME_LABEL)) (JR/s @l_columnName)) this (JR/fget this :METHOD_UPDATE_WHERE))))
                    (vreset! l_columnValue (JR/invoke l_updatedKeyValuePairs :jm_get_1 @l_columnName))
                    (if (nil? @l_columnValue)
                        (do
                        (vreset! l_columnValue (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
                        (do
                        (vreset! l_columnValue (JR/invoke (Replace/jnew_2 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE) (JR/fget this :ESCAPE_QUOTES)) :jm_all_1 @l_columnValue))))
                    (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this @l_columnValue))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                    (if (< @l_i (int (JR/unchecked-subtract @l_size 1)))
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COMMA))))))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
                (vreset! l_set (JR/invoke l_whereKeyValuePairs :jm_keySet_0))
                (vreset! l_keyArray2 (JR/invoke @l_set :jm_toArray_0))
                (vreset! l_size2 (JR/alen @l_keyArray2))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_size2) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_key (JR/aget* @l_keyArray2 @l_i))
                    (vreset! l_value (JR/invoke l_whereKeyValuePairs :jm_get_1 @l_key))
                    (do
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                        (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this @l_value))
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                        (if (< @l_i (int (JR/unchecked-subtract @l_size2 1)))
                            (do
                            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND)))))))
                (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
                (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_UPDATE_WHERE)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/add (JR/fget this :FAILED_SQL_STATEMENT) @l_stringBuffer) this (JR/fget this :METHOD_UPDATE_WHERE) @l_e)))
                (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_updateWhere_2 "Ljava/util/HashMap;Ljava/util/HashMap;" 'jm_updateWhere_2)

    
(defn jm_deleteWhere_2 [this p_key p_value]
  (let [ l_key p_key l_value p_value l_stringBuffer (volatile! nil) l_sqlStatement (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :DELETE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
            (JR/invoke @l_stringBuffer :jm_append_1 l_key)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 l_value)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
            (try (do
                (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
                (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_DELETE_WHERE)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s (JR/to-string-of @l_stringBuffer))) this (JR/fget this :METHOD_DELETE_WHERE) @l_e)))) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_deleteWhere_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_deleteWhere_2)

    
(defn jm_deleteWhere_1 [this p_keysAndValues]
  (let [ l_keysAndValues p_keysAndValues l_stringBuffer (volatile! nil) l_set (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :DELETE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
            (try (do
                (vreset! l_set (JR/invoke l_keysAndValues :jm_keySet_0))
                (vreset! l_keyArray (JR/invoke @l_set :jm_toArray_0))
                (vreset! l_size (JR/alen @l_keyArray))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_key (JR/aget* @l_keyArray @l_i))
                    (vreset! l_value (JR/new-string (JR/invoke l_keysAndValues :jm_get_1 @l_key)))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                    (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this @l_value))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                    (if (< @l_i (int (JR/unchecked-subtract @l_size 1)))
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))))))
                (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
                (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_DELETE_WHERE)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s (JR/to-string-of @l_stringBuffer))) this (JR/fget this :METHOD_DELETE_WHERE) @l_e)))) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_deleteWhere_1 "Ljava/util/HashMap;" 'jm_deleteWhere_1)

    
(defn jm_insert_1 [this p_values]
  (let [ l_values p_values l_stringBuffer (volatile! nil) l_value (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_e (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :INSERT_INTO))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :VALUES))
        (try (do
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i (int (JR/unchecked-subtract (JR/invoke l_values :jm_size_0) 1))) (do (JR/vinc l_i 1 :int false))
                (vreset! l_value (AbSqlRow/jm_getValue_1 this (JR/invoke l_values :jm_get_1 @l_i)))
                (vreset! l_value (JR/invoke (Replace/jnew_2 (JR/fget (JR/fget this :sqlStrings) :ESCAPE) (JR/fget (JR/fget this :sqlStrings) :DOUBLE_ESCAPE)) :jm_all_1 @l_value))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SINGLE_QUOTE_COMMA_SEP))))
            (vreset! l_value (AbSqlRow/jm_getValue_1 this (JR/invoke l_values :jm_get_1 (int (JR/unchecked-subtract (JR/invoke l_values :jm_size_0) 1)))))
            (vreset! l_value (JR/invoke (Replace/jnew_2 (JR/fget (JR/fget this :sqlStrings) :ESCAPE) (JR/fget (JR/fget this :sqlStrings) :DOUBLE_ESCAPE)) :jm_all_1 @l_value))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :INSERT_END))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SUCCESS_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :INSERT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s (JR/to-string-of @l_stringBuffer))) this (JR/fget this :INSERT) @l_e)))) :else (throw jt)))))))
(JR/signature 'AbSqlRow :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_getRow_1 [this p_keysAndValues]
  (let [ l_keysAndValues p_keysAndValues l_stringBuffer (volatile! nil) l_result (volatile! nil) l_set (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_index (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_resultSetMetaData (volatile! nil) l_columnCount (volatile! nil) l_columnName (volatile! nil) l_field (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT_ALL_FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
        (try (do
            (vreset! l_result nil)
            (vreset! l_set (JR/invoke l_keysAndValues :jm_keySet_0))
            (vreset! l_keyArray (JR/invoke @l_set :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_key (JR/aget* @l_keyArray @l_index))
                (vreset! l_value (JR/new-string (JR/invoke l_keysAndValues :jm_get_1 @l_key)))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this @l_value))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                (if (< @l_index (int (JR/unchecked-subtract @l_size 1)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))))))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_ROW))))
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
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :ROW_VALUE_LABEL)) (JR/s (JR/to-string-of @l_result))) this (JR/fget this :METHOD_GET_ROW))))
                (JR/jreturn @l_result))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :NO_RESULTS_IN_RESULT_SET) this (JR/fget this :METHOD_GET_ROW))))
            (JR/jreturn nil))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/add (JR/fget this :FAILED_SQL_STATEMENT) @l_stringBuffer) this (JR/fget this :METHOD_GET_ROW) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_getRow_1 "Ljava/util/HashMap;" 'jm_getRow_1)

    
(defn jm_getRows_1 [this p_keysAndValues]
  (let [ l_keysAndValues p_keysAndValues]
        (JR/invoke this :jm_getRows_2 l_keysAndValues (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
(JR/signature 'AbSqlRow :jm_getRows_1 "Ljava/util/HashMap;" 'jm_getRows_1)

    
(defn jm_getRows_2 [this p_keysAndValues p_more]
  (let [ l_keysAndValues p_keysAndValues l_more p_more l_stringBuffer (volatile! nil) l_rows (volatile! nil) l_set (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_index (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_resultSetMetaData (volatile! nil) l_result (volatile! nil) l_columnCount (volatile! nil) l_columnName (volatile! nil) l_field (volatile! nil) l_resultAsString (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT_ALL_FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
        (try (do
            (vreset! l_rows (BasicArrayListD/jnew_0))
            (vreset! l_set (JR/invoke l_keysAndValues :jm_keySet_0))
            (vreset! l_keyArray (JR/invoke @l_set :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_key (JR/aget* @l_keyArray @l_index))
                (vreset! l_value (JR/new-string (JR/invoke l_keysAndValues :jm_get_1 @l_key)))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this @l_value))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                (if (< @l_index (int (JR/unchecked-subtract @l_size 1)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL)) (JR/s @l_stringBuffer)) this (JR/fget this :METHOD_GET_ROWS))))
            (JR/invoke @l_stringBuffer :jm_append_1 l_more)
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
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
                (vreset! l_resultAsString (JR/to-string-of @l_result))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :GET_ROW)) (JR/s @l_resultAsString)) this (JR/fget this :METHOD_GET_ROWS))))
                (JR/invoke @l_rows :jm_add_1 @l_result))
            (JR/jreturn @l_rows))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/add (JR/fget this :FAILED_SQL_STATEMENT) @l_stringBuffer) this (JR/fget this :METHOD_GET_ROWS) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_getRows_2 "Ljava/util/HashMap;Ljava/lang/String;" 'jm_getRows_2)

    
(defn jm_getAllRows_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_rows (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_resultSetMetaData (volatile! nil) l_result (volatile! nil) l_columnCount (volatile! nil) l_columnName (volatile! nil) l_field (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT_ALL_FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL)) (JR/s @l_stringBuffer)) this (JR/fget this :METHOD_GET_ALL_ROWS))))
            (vreset! l_rows (BasicArrayListD/jnew_0))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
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
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :ROW_VALUES_LABEL)) (JR/s (JR/to-string-of @l_result))) this (JR/fget this :METHOD_GET_ALL_ROWS))))
                (JR/invoke @l_rows :jm_add_1 @l_result))
            (JR/jreturn @l_rows))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/add (JR/fget this :FAILED_SQL_STATEMENT) @l_stringBuffer) this (JR/fget this :METHOD_GET_ALL_ROWS) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getRowsWhereBetween_4 [this p_whereKeyValuePairs p_betweenColumn p_smallest p_largest]
  (let [ l_whereKeyValuePairs p_whereKeyValuePairs l_betweenColumn p_betweenColumn l_smallest p_smallest l_largest p_largest l_stringBuffer (volatile! nil) l_rows (volatile! nil) l_set (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_resultSetMetaData (volatile! nil) l_result (volatile! nil) l_columnNames (volatile! nil) l_columnCount (volatile! nil) l_columnName (volatile! nil) l_field (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT_ALL_FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (try (do
            (vreset! l_rows (BasicArrayListD/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
            (vreset! l_set (JR/invoke l_whereKeyValuePairs :jm_keySet_0))
            (vreset! l_key nil)
            (vreset! l_value nil)
            (vreset! l_keyArray (JR/invoke @l_set :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_key (JR/aget* @l_keyArray @l_index))
                (vreset! l_value (JR/invoke l_whereKeyValuePairs :jm_get_1 @l_key))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (AbSqlRow/jm_getValue_1 this @l_value))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))))
            (JR/invoke @l_stringBuffer :jm_append_1 l_betweenColumn)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :MORE_THAN_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 l_smallest)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))
            (JR/invoke @l_stringBuffer :jm_append_1 l_betweenColumn)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :LESS_THAN_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 l_largest)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_ROWS_WHERE_BETWEEN))))
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (vreset! l_resultSetMetaData (JR/invoke @l_rset :jm_getMetaData_0))
            (vreset! l_result nil)
            (vreset! l_columnNames nil)
            (vreset! l_columnCount 0)
            (vreset! l_columnName nil)
            (vreset! l_field nil)
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_result (JR/invoke (JR/fget this :stdUtil) :jm_createHashMap_0))
                (vreset! l_columnNames (BasicArrayListD/jnew_0))
                (vreset! l_columnCount (JR/invoke @l_resultSetMetaData :jm_getColumnCount_0))
                (do (vreset! l_index 1)
                    (JR/jfor false false (<= @l_index @l_columnCount) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_columnName (JR/invoke @l_resultSetMetaData :jm_getColumnName_1 @l_index))
                    (vreset! l_field (JR/invoke @l_rset :jm_getString_1 @l_columnName))
                    (JR/invoke @l_result :jm_put_2 @l_columnName @l_field)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :ROW_VALUE_LABEL)) (JR/s (JR/to-string-of @l_result))) this (JR/fget this :METHOD_GET_ROWS_WHERE_BETWEEN))))
                (JR/invoke @l_rows :jm_add_1 @l_result))
            (JR/jreturn @l_rows))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/add (JR/fget this :FAILED_SQL_STATEMENT) @l_stringBuffer) this (JR/fget this :METHOD_GET_ROWS_WHERE_BETWEEN) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_getRowsWhereBetween_4 "Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_getRowsWhereBetween_4)

    
(defn jm_getRowsWhereBetween_3 [this p_betweenColumn p_smallest p_largest]
  (let [ l_betweenColumn p_betweenColumn l_smallest p_smallest l_largest p_largest l_stringBuffer (volatile! nil) l_rows (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_resultSetMetaData (volatile! nil) l_columnName (volatile! nil) l_field (volatile! nil) l_result (volatile! nil) l_columnNames (volatile! nil) l_columnCount (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT_ALL_FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (try (do
            (vreset! l_rows (BasicArrayListD/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
            (JR/invoke @l_stringBuffer :jm_append_1 l_betweenColumn)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :MORE_THAN_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 l_smallest)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))
            (JR/invoke @l_stringBuffer :jm_append_1 l_betweenColumn)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :LESS_THAN_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 l_largest)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_ROWS_WHERE_BETWEEN))))
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (vreset! l_resultSetMetaData (JR/invoke @l_rset :jm_getMetaData_0))
            (vreset! l_columnName nil)
            (vreset! l_field nil)
            (vreset! l_result nil)
            (vreset! l_columnNames nil)
            (vreset! l_columnCount 0)
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_result (JR/invoke (JR/fget this :stdUtil) :jm_createHashMap_0))
                (vreset! l_columnNames (BasicArrayListD/jnew_0))
                (vreset! l_columnCount (JR/invoke @l_resultSetMetaData :jm_getColumnCount_0))
                (do (vreset! l_index 1)
                    (JR/jfor false false (<= @l_index @l_columnCount) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_columnName (JR/invoke @l_resultSetMetaData :jm_getColumnName_1 @l_index))
                    (vreset! l_field (JR/invoke @l_rset :jm_getString_1 @l_columnName))
                    (JR/invoke @l_result :jm_put_2 @l_columnName @l_field)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :ROW_VALUE_LABEL)) (JR/s (JR/to-string-of @l_result))) this (JR/fget this :METHOD_GET_ROWS_WHERE_BETWEEN))))
                (JR/invoke @l_rows :jm_add_1 @l_result))
            (JR/jreturn @l_rows))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/add (JR/fget this :FAILED_SQL_STATEMENT) @l_stringBuffer) this (JR/fget this :METHOD_GET_ROWS_WHERE_BETWEEN) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'AbSqlRow :jm_getRowsWhereBetween_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_getRowsWhereBetween_3)



