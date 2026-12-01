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

(ns AbSqlColumn (:require-macros [JR]))

(JR/register 'AbSqlColumn 'AbSqlTable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :LARGEST_INT_VALUE_IN_COLUMN nil)
  (JR/fdefault this :METHOD_GET_LARGETS_INTEGER_IN_COLUMN nil)
  (JR/fdefault this :METHOD_GET_COLUMN nil)
  (JR/fdefault this :METHOD_GET_COLUMN_WHERE nil)
  (JR/fdefault this :INVALID_RESULT nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :LARGEST_INT_VALUE_IN_COLUMN "\nLargest Int Value in column: ")
    (JR/fset this :METHOD_GET_LARGETS_INTEGER_IN_COLUMN "getLargestIntegerInColumn")
    (JR/fset this :METHOD_GET_COLUMN "getColumn")
    (JR/fset this :METHOD_GET_COLUMN_WHERE "getColumnWhere")
    (JR/fset this :INVALID_RESULT "-1")
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
        (AbSqlTable/jinit_1 this @l_databaseConnectionInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'AbSqlColumn)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jm_getLargestIntegerInColumnWhere_3 [this p_columnName p_key p_value]
  (let [ l_columnName (volatile! p_columnName) l_key (volatile! p_key) l_value (volatile! p_value) l_stringBuffer (volatile! nil) l_sqlStatement (volatile! nil) l_largest (volatile! nil) l_rset (volatile! nil) l_intValue (volatile! nil) l_largestAsString (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_columnName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
        (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
        (try (do
            (vreset! l_largest 0)
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_intValue (JR/invoke @l_rset :jm_getInt_1 @l_columnName))
                (if (> @l_intValue @l_largest)
                    (do
                    (vreset! l_largest @l_intValue))))
            (vreset! l_largestAsString (JR/to-string-of (long @l_largest)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_sqlStatement)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :LARGEST_INT_VALUE_IN_COLUMN))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_largestAsString)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET_LARGETS_INTEGER_IN_COLUMN))))
            (JR/jreturn @l_largestAsString))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_LARGETS_INTEGER_IN_COLUMN) @l_e)))
            (JR/jreturn (JR/fget this :INVALID_RESULT))) :else (throw jt))))))))
(JR/signature 'AbSqlColumn :jm_getLargestIntegerInColumnWhere_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_getLargestIntegerInColumnWhere_3)

    
(defn jm_getColumn_1 [this p_columnName]
  (let [ l_columnName (volatile! p_columnName) l_column (volatile! nil) l_stringBuffer (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_field (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_column (BasicArrayListD/jnew_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_columnName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
        (try (do
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_field (JR/to-string-of (JR/invoke @l_rset :jm_getObject_1 @l_columnName)))
                (JR/invoke @l_column :jm_add_1 @l_field))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_sqlStatement)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :COLUMN_VALUE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_column))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET_COLUMN))))
            (JR/jreturn @l_column))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_COLUMN) @l_e)))
            (JR/jreturn @l_column)) :else (throw jt))))))))
(JR/signature 'AbSqlColumn :jm_getColumn_1 "Ljava/lang/String;" 'jm_getColumn_1)

    
(defn jm_getColumnWhere_3 [this p_columnName p_key p_value]
  (let [ l_columnName (volatile! p_columnName) l_key (volatile! p_key) l_value (volatile! p_value) l_stringBuffer (volatile! nil) l_sqlStatement (volatile! nil) l_column (volatile! nil) l_rset (volatile! nil) l_field (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_columnName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
        (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
        (vreset! l_column (BasicArrayListD/jnew_0))
        (vreset! l_rset nil)
        (vreset! l_field nil)
        (try (do
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_field (JR/to-string-of (JR/invoke @l_rset :jm_getObject_1 @l_columnName)))
                (JR/invoke @l_column :jm_add_1 @l_field))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_sqlStatement)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :COLUMN_VALUE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_column))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET_COLUMN_WHERE))))
            (JR/jreturn @l_column))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_COLUMN_WHERE) @l_e)))
            (JR/jreturn @l_column)) :else (throw jt))))))))
(JR/signature 'AbSqlColumn :jm_getColumnWhere_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_getColumnWhere_3)



