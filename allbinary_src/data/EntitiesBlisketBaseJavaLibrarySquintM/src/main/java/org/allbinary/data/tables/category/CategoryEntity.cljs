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
;; package org.allbinary.data.tables.category

(ns CategoryEntity (:require-macros [JR]))

(JR/register 'CategoryEntity 'AbSqlBean '[CategoryEntityInterface])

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
    (JR/fset this :tableName "categories")
  this)

    
(defn jinit_1 [this p_categoryFactoryInterface]
  (let [ l_categoryFactoryInterface (volatile! p_categoryFactoryInterface)]
        (AbSqlBean/jinit_1 this (InventoryDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_1 [p_categoryFactoryInterface ]
  (let [o (JR/alloc 'CategoryEntity)] (jinit_1 o p_categoryFactoryInterface) o))

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (InventoryDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CategoryEntity)] (jinit_0 o) o))

    
(defn jm_insert_1_oLorg_allbinary_business_category_Category_ [this p_category]
  (let [ l_category (volatile! p_category) l_categoryVector (volatile! nil) l_values (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_categoryVector (JR/invoke @l_category :jm_toVector_0))
            (vreset! l_values (BasicArrayListD/jnew_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_categoryVector :jm_get_1 0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke @l_categoryVector :jm_get_1 1))
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget this :INSERT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :INSERT) @l_e)))) :else (throw jt)))))))
(JR/signature 'CategoryEntity :jm_insert_1 "Lorg/allbinary/business/category/Category;" 'jm_insert_1_oLorg_allbinary_business_category_Category_)

(declare jm_insert_1_oLorg_allbinary_business_category_Category_ jm_insert_1_oLorg_allbinary_util_BasicArrayList_)
(defn jm_insert_1 [& jargs]
  (JR/overload "jm_insert_1" [["Lorg/allbinary/business/category/Category;" jm_insert_1_oLorg_allbinary_business_category_Category_]["Lorg/allbinary/util/BasicArrayList;" jm_insert_1_oLorg_allbinary_util_BasicArrayList_]] (rest jargs) jargs))

    
(defn jm_delete_1 [this p_value]
  (let [ l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME) @l_value)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget (JR/fget this :commonStrings) :delete)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :delete) @l_e)))) :else (throw jt)))))))
(JR/signature 'CategoryEntity :jm_delete_1 "Ljava/lang/String;" 'jm_delete_1)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :LEVEL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_update_1 [this p_updatedValues]
  (let [ l_updatedValues (volatile! p_updatedValues)]
        (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME) (JR/invoke @l_updatedValues :jm_get_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME)) @l_updatedValues)))
(JR/signature 'CategoryEntity :jm_update_1 "Ljava/util/HashMap;" 'jm_update_1)

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))

    
(defn jm_insert_1_oLorg_allbinary_util_BasicArrayList_ [this p_values]
  (let [ l_values (volatile! p_values)]
        (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)))
(JR/signature 'CategoryEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1_oLorg_allbinary_util_BasicArrayList_)



