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

(ns AbSqlBean (:require-macros [JR]))

(JR/register 'AbSqlBean 'AbSqlRow '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :METHOD_GET_FIELD nil)
  (JR/fdefault this :METHOD_IS_SUBSET_OF_ENTRY nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :METHOD_GET_FIELD "getField")
    (JR/fset this :METHOD_IS_SUBSET_OF_ENTRY "isSubsetOfEntry")
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
        (AbSqlRow/jinit_1 this @l_databaseConnectionInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'AbSqlBean)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jm_getField_3 [this p_key p_value p_requestedField]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value) l_requestedField (volatile! p_requestedField) l_stringBuffer (volatile! nil) l_sqlStatement (volatile! nil) l_field (volatile! nil) l_rset (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_requestedField)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
        (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
        (try (do
            (vreset! l_field (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_field (JR/invoke @l_rset :jm_getString_1 @l_requestedField))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_sqlStatement)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FIELD_VALUE))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_field)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET_FIELD))))
                (JR/jreturn @l_field))
            (JR/jreturn nil))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_FIELD) @l_e)))
            (JR/jreturn (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)))) :else (throw jt))))))))
(JR/signature 'AbSqlBean :jm_getField_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_getField_3)

    
(defn jm_getField_2 [this p_keysAndValues p_requestedField]
  (let [ l_keysAndValues (volatile! p_keysAndValues) l_requestedField (volatile! p_requestedField) l_stringBuffer (volatile! nil) l_field (volatile! nil) l_set (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_requestedField)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
        (try (do
            (vreset! l_field (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING))
            (vreset! l_set (JR/invoke @l_keysAndValues :jm_keySet_0))
            (vreset! l_keyArray (JR/invoke @l_set :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (vreset! l_key nil)
            (vreset! l_value nil)
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                (vreset! l_key (JR/aget* @l_keyArray @l_i))
                (vreset! l_value (JR/new-string (JR/invoke @l_keysAndValues :jm_get_1 @l_key)))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
                (if (< @l_i (int (JR/unchecked-subtract @l_size 1)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :AND))))))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_field (JR/invoke @l_rset :jm_getString_1 @l_requestedField))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SQL_STATEMENT_LABEL))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_sqlStatement)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FIELD_VALUE))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_field)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET_FIELD))))
                (JR/jreturn @l_field))
            (JR/jreturn nil))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_GET_FIELD) @l_e)))
            (JR/jreturn (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)))) :else (throw jt))))))))
(JR/signature 'AbSqlBean :jm_getField_2 "Ljava/util/HashMap;Ljava/lang/String;" 'jm_getField_2)

    
(defn jm_isSubsetOfEntry_3 [this p_key p_value p_columnsAndValues]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value) l_columnsAndValues (volatile! p_columnsAndValues) l_stringBuffer (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_i (volatile! nil) l_sqlStatement (volatile! nil) l_rset (volatile! nil) l_columnName (volatile! nil) l_field (volatile! nil) l_keyArray2 (volatile! nil) l_size2 (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :SELECT))
        (try (do
            (vreset! l_keyArray (JR/invoke (JR/invoke @l_columnsAndValues :jm_keySet_0) :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/aget* @l_keyArray @l_i)))))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :FROM))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :WHERE))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :EQUAL_QUOTE))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_value)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CLOSE_QUOTE))
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (vreset! l_rset (JR/invoke this :jm_executeSQLStatement_1 @l_sqlStatement))
            (vreset! l_columnName nil)
            (vreset! l_field nil)
            (JR/jwhile false false (JR/invoke @l_rset :jm_next_0)
                (vreset! l_keyArray2 (JR/invoke (JR/invoke @l_columnsAndValues :jm_keySet_0) :jm_toArray_0))
                (vreset! l_size2 (JR/alen @l_keyArray2))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_size2) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_columnName (JR/to-string-of (JR/aget* @l_keyArray2 @l_i)))
                    (vreset! l_field (JR/to-string-of (JR/invoke @l_rset :jm_getObject_1 @l_columnName)))
                    (if (not (== (JR/invoke @l_field :jm_compareTo_1 (JR/invoke @l_columnsAndValues :jm_get_1 @l_columnName)) 0))
                        (do
                        (JR/jreturn (JR/sget 'GLOBALS2 "NOTASUBSET")))))))
            (if (not (JR/eq (JR/invoke @l_rset :jm_getRow_0) 1))
                (do
                (JR/jreturn (JR/sget 'GLOBALS2 "NOTASUBSET")))
                (do
                (JR/jreturn (JR/sget 'GLOBALS2 "ISASUBSET")))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)) this (JR/fget this :METHOD_IS_SUBSET_OF_ENTRY) @l_e)))
            (JR/jreturn (str (JR/s (JR/fget this :FAILED_SQL_STATEMENT)) (JR/s @l_sqlStatement)))) :else (throw jt))))))))
(JR/signature 'AbSqlBean :jm_isSubsetOfEntry_3 "Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;" 'jm_isSubsetOfEntry_3)



