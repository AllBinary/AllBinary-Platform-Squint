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
;; package org.allbinary.data.tables.transform.info

(ns TransformInfoEntity (:require-macros [JR]))

(JR/register 'TransformInfoEntity 'AbSqlBean '[TransformInfoEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tableName nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :transformInfoFactoryInterface nil)
  (JR/fdefault this :transformInfoObjectConfigAndManipulatorFactoryInterface nil)
  (JR/fdefault this :transformInfoObjectConfigGeneratorFactoryInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :tableName "transforminfo")
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface]
  (let [ l_transformInfoObjectConfigGeneratorFactoryInterface (volatile! p_transformInfoObjectConfigGeneratorFactoryInterface) l_transformInfoObjectConfigAndManipulatorFactoryInterface (volatile! p_transformInfoObjectConfigAndManipulatorFactoryInterface) l_transformInfoFactoryInterface (volatile! p_transformInfoFactoryInterface)]
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName))
        (JR/fset this :transformInfoObjectConfigGeneratorFactoryInterface @l_transformInfoObjectConfigGeneratorFactoryInterface)
        (JR/fset this :transformInfoObjectConfigAndManipulatorFactoryInterface @l_transformInfoObjectConfigAndManipulatorFactoryInterface)
        (JR/fset this :transformInfoFactoryInterface @l_transformInfoFactoryInterface))
  this)

(defn jnew_3 [p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface ]
  (let [o (JR/alloc 'TransformInfoEntity)] (jinit_3 o p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface) o))

    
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
(JR/signature 'TransformInfoEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_delete_1 [this p_value]
  (let [ l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME) @l_value)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget (JR/fget this :commonStrings) :delete)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :delete) @l_e)))) :else (throw jt)))))))
(JR/signature 'TransformInfoEntity :jm_delete_1 "Ljava/lang/String;" 'jm_delete_1)

    
(defn jm_get_3 [this p_name p_propertiesHashMap p_pageContext]
  (let [ l_name (volatile! p_name) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_transformInfoData (volatile! nil) l_keysAndValues (volatile! nil) l_hashMap (volatile! nil) l_anyType (volatile! nil) l_string (volatile! nil) l_objectData (volatile! nil)]
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget @l_transformInfoData :NAME) @l_name)
        (vreset! l_hashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_keysAndValues))
        (if (some? @l_hashMap)
            (do
            (vreset! l_anyType (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTCONFIG)))
            (if (some? @l_anyType)
                (do
                (vreset! l_string @l_anyType)
                (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :OBJECTCONFIG) (JR/new-string (JR/scall 'Encoder :jm_decode_1 @l_string)))))
            (vreset! l_objectData (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :DATA)))
            (if (some? @l_objectData)
                (do
                (vreset! l_string @l_objectData)
                (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :DATA) (JR/new-string (JR/scall 'Encoder :jm_decode_1 @l_string)))))
            (JR/invoke (JR/fget this :transformInfoFactoryInterface) :jm_getInstance_3 @l_hashMap @l_propertiesHashMap @l_pageContext))
            (do
            nil))))
(JR/signature 'TransformInfoEntity :jm_get_3 "Ljava/lang/String;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_get_3)

    
(defn jm_getObjectConfigs_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_objectConfigVector (volatile! nil) l_objectConfigColumnVector (volatile! nil) l_size (volatile! nil) l_objectConfigString (volatile! nil) l_i (volatile! nil)]
        (vreset! l_objectConfigVector (BasicArrayListD/jnew_0))
        (vreset! l_objectConfigColumnVector (JR/invoke this :jm_getColumnWhere_3 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :OBJECTCONFIG) (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_storeName))
        (vreset! l_size (JR/invoke @l_objectConfigColumnVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_objectConfigString (JR/invoke @l_objectConfigColumnVector :jm_get_1 @l_i))
            (vreset! l_objectConfigString (JR/new-string (JR/scall 'Encoder :jm_decode_1 @l_objectConfigString)))
            (JR/invoke @l_objectConfigVector :jm_add_1 (JR/invoke (JR/fget this :transformInfoObjectConfigAndManipulatorFactoryInterface) :jm_getInstance_3 (JR/fget this :abeClientInformation) this (JR/scall 'DomDocumentHelper :jm_create_1 @l_objectConfigString)))))
        @l_objectConfigVector))
(JR/signature 'TransformInfoEntity :jm_getObjectConfigs_1 "Ljava/lang/String;" 'jm_getObjectConfigs_1)

    
(defn jm_getNames_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_viewNameVector (volatile! nil) l_columnVector (volatile! nil) l_size (volatile! nil) l_viewNameString (volatile! nil) l_i (volatile! nil)]
        (vreset! l_viewNameVector (BasicArrayListD/jnew_0))
        (vreset! l_columnVector (JR/invoke this :jm_getColumnWhere_3 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME) (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_storeName))
        (vreset! l_size (JR/invoke @l_columnVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_viewNameString (JR/invoke @l_columnVector :jm_get_1 @l_i))
            (JR/invoke @l_viewNameVector :jm_add_1 @l_viewNameString)))
        @l_viewNameVector))
(JR/signature 'TransformInfoEntity :jm_getNames_1 "Ljava/lang/String;" 'jm_getNames_1)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_transformInfoData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :OBJECTFILENAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :OBJECT))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :OBJECTCONFIGFILENAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :OBJECTCONFIG))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :TEMPLATEFILENAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :TEMPLATE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :DATAFILENAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :DATA))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoData :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_update_1 [this p_updatedValues]
  (let [ l_updatedValues (volatile! p_updatedValues)]
        (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME) (JR/invoke @l_updatedValues :jm_get_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME)) @l_updatedValues)))
(JR/signature 'TransformInfoEntity :jm_update_1 "Ljava/util/HashMap;" 'jm_update_1)

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))



