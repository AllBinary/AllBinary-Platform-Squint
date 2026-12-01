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
;; package org.allbinary.data.tables.workflow

(ns WorkFlowEntity (:require-macros [JR]))

(JR/register 'WorkFlowEntity 'AbSqlBean '[WorkFlowEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :tableName nil)
  (JR/fdefault this :METHOD_GET nil)
  (JR/fdefault this :METHOD_UPDATE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
    (JR/fset this :tableName "workflows")
    (JR/fset this :METHOD_GET "get()")
    (JR/fset this :METHOD_UPDATE "update")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WorkFlowEntity)] (jinit_0 o) o))

    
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
(JR/signature 'WorkFlowEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_delete_2 [this p_name p_storeName]
  (let [ l_name (volatile! p_name) l_storeName (volatile! p_storeName) l_keysAndValues (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME) @l_name)
            (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_storeName)
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_1 @l_keysAndValues)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget (JR/fget this :commonStrings) :delete)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :delete) @l_e)))) :else (throw jt)))))))
(JR/signature 'WorkFlowEntity :jm_delete_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_delete_2)

    
(defn jm_get_2 [this p_name p_storeName]
  (let [ l_name (volatile! p_name) l_storeName (volatile! p_storeName) l_keysAndValues (volatile! nil) l_hashMap (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME) @l_name)
            (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_storeName)
            (vreset! l_hashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_keysAndValues))
            (JR/jreturn (JR/invoke (JR/scall 'DbWorkFlowFactory :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) @l_hashMap)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :METHOD_GET) @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :METHOD_GET) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'WorkFlowEntity :jm_get_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_get_2)

    
(defn jm_get_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_workFlowsVector (volatile! nil) l_keysAndValues (volatile! nil) l_hashMapVector (volatile! nil) l_size (volatile! nil) l_workFlowHashMap (volatile! nil) l_i (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_workFlowsVector (BasicArrayListD/jnew_0))
            (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_storeName)
            (vreset! l_hashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keysAndValues))
            (vreset! l_size (JR/invoke @l_hashMapVector :jm_size_0))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                (vreset! l_workFlowHashMap (JR/invoke @l_hashMapVector :jm_get_1 @l_i))
                (if (some? @l_workFlowHashMap)
                    (do
                    (JR/invoke @l_workFlowsVector :jm_add_1 (JR/invoke (JR/scall 'DbWorkFlowFactory :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) @l_workFlowHashMap))))))
            (JR/jreturn @l_workFlowsVector))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :METHOD_GET) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'WorkFlowEntity :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_update_1 [this p_updatedValues]
  (let [ l_updatedValues (volatile! p_updatedValues) l_wherekeysAndValues (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_wherekeysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_wherekeysAndValues :jm_put_2 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME) (JR/invoke @l_updatedValues :jm_get_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME)))
            (JR/invoke @l_wherekeysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/invoke @l_updatedValues :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_wherekeysAndValues @l_updatedValues))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :METHOD_UPDATE) @l_e)))) :else (throw jt)))))))
(JR/signature 'WorkFlowEntity :jm_update_1 "Ljava/util/HashMap;" 'jm_update_1)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_workFlowData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_workFlowData (JR/scall 'WorkFlowData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :tableName)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/fget @l_workFlowData :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'DynamicObjectData "NAME")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_workFlowData :DATA)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/fget @l_workFlowData :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



