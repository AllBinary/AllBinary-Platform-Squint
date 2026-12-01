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
;; package org.allbinary.data.tables.user.quoterequest

(ns QuoteRequestEntity (:require-macros [JR]))

(JR/register 'QuoteRequestEntity 'AbSqlBean '[QuoteRequestEntityInterface])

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
    (JR/fset this :tableName "quoterequest")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'QuoteRequestEntity)] (jinit_0 o) o))

    
(defn jm_insert_1 [this p_values]
  (let [ l_values (volatile! p_values) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget this :INSERT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :INSERT) @l_e)))) :else (throw jt)))))))
(JR/signature 'QuoteRequestEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_get_2 [this p_userName p_id]
  (let [ l_userName (volatile! p_userName) l_id (volatile! p_id) l_row (volatile! nil) l_quoteRequestHashMap (volatile! nil)]
        (vreset! l_row (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_row :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
        (JR/invoke @l_row :jm_put_2 (JR/fget (JR/scall 'QuoteRequestData :jm_getInstance_0) :ID) (JR/s @l_id))
        (vreset! l_quoteRequestHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_row))
        (if (some? @l_quoteRequestHashMap)
            (do
            (QuoteRequest/jnew_1 @l_quoteRequestHashMap))
            (do
            nil))))
(JR/signature 'QuoteRequestEntity :jm_get_2 "Ljava/lang/String;I" 'jm_get_2)

    
(defn jm_getIds_1 [this p_userName]
  (let [ l_userName (volatile! p_userName)]
        (JR/invoke-super 'AbSqlBean this :jm_getColumnWhere_3 (JR/fget (JR/scall 'QuoteRequestData :jm_getInstance_0) :ID) (JR/sget 'UserData "USERNAME") @l_userName)))
(JR/signature 'QuoteRequestEntity :jm_getIds_1 "Ljava/lang/String;" 'jm_getIds_1)

    
(defn jm_deleteWhere_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 @l_key @l_value)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this "deleteWhere"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "deleteWhere" @l_e)))) :else (throw jt)))))))
(JR/signature 'QuoteRequestEntity :jm_deleteWhere_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_deleteWhere_2)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_quoteRequestData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_quoteRequestData (JR/scall 'QuoteRequestData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :tableName)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START))
        (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_quoteRequestData :ID)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'UserData "USERNAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_quoteRequestData :PROJECT_INFO))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_quoteRequestData :CUSTOMER_COMMENTS))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_quoteRequestData :BUDGET))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_quoteRequestData :TIMEFRAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_quoteRequestData :COMMENTS))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_quoteRequestData :ID))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_dropTable_0 [this]
  (let [ l_result (volatile! nil)]
        (vreset! l_result (JR/new-string (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))
        @l_result))

    
(defn jm_update_2 [this p_userName p_updatedValues]
  (let [ l_userName (volatile! p_userName) l_updatedValues (volatile! p_updatedValues)]
        (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/sget 'UserData "USERNAME") @l_userName @l_updatedValues)))
(JR/signature 'QuoteRequestEntity :jm_update_2 "Ljava/lang/String;Ljava/util/HashMap;" 'jm_update_2)



