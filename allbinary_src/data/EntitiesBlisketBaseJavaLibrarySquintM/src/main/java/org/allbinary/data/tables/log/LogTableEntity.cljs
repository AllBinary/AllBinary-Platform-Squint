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
;; package org.allbinary.data.tables.log

(ns LogTableEntity (:require-macros [JR]))

(JR/register 'LogTableEntity 'AbSqlBean '[LogTableEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :tableName nil)
    (JR/fset this :tableName "log")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (LogDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LogTableEntity)] (jinit_0 o) o))

    
(defn jm_createTableStatement_0 [this]
  (let [ l_abeHttpRequestInfoData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_abeHttpRequestInfoData (JR/scall 'AbeHttpRequestInfoData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :tableName)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :ID)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_abeHttpRequestInfoData :HTTP_USER_AGENT)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_abeHttpRequestInfoData :REMOTE_HOST)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN)) :jm_append_1 (JR/fget @l_abeHttpRequestInfoData :REMOTE_ADDRESS)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_abeHttpRequestInfoData :REQUEST_FILE_PATH)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_abeHttpRequestInfoData :REMOTE_PORT)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :ID)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_deleteWhere_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value)]
        (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 @l_key @l_value)))
(JR/signature 'LogTableEntity :jm_deleteWhere_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_deleteWhere_2)

    
(defn jm_insert_1 [this p_values]
  (let [ l_values (volatile! p_values)]
        (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)))
(JR/signature 'LogTableEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



