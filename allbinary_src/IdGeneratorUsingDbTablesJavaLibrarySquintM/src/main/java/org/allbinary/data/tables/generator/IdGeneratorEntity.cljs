;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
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
;; package org.allbinary.data.tables.generator

(ns IdGeneratorEntity (:require-macros [JR]))

(JR/register 'IdGeneratorEntity 'AbSqlBean '[IdGeneratorEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tableName nil)
  (JR/fdefault this :tableData nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :VALUE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :tableName "idgenerator")
    (JR/fset this :NAME "NAME")
    (JR/fset this :VALUE "VALUE")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/fset this :tableData (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :tableName)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/fget this :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget this :VALUE)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/fget this :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))))
        (JR/invoke-super 'AbSqlBean this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'IdGeneratorEntity)] (jinit_0 o) o))

    
(defn jm_get_1 [this p_name]
  (let [ l_name (volatile! p_name) l_keysAndValues (volatile! nil) l_hashMap (volatile! nil) l_value (volatile! nil)]
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget this :NAME) @l_name)
        (vreset! l_hashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_keysAndValues))
        (if (not (== (JR/invoke (JR/invoke @l_hashMap :jm_get_1 (JR/fget this :NAME)) :jm_compareTo_1 @l_name) 0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "results do not match"))))
        (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 (JR/fget this :VALUE)))
        (java.lang.Long/parseLong @l_value)))
(JR/signature 'IdGeneratorEntity :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_insert_1 [this p_values]
  (let [ l_values (volatile! p_values) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget this :INSERT)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget this :INSERT) @l_e)) :else (throw jt)))))))
(JR/signature 'IdGeneratorEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_delete_1 [this p_value]
  (let [ l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 (JR/fget this :NAME) @l_value)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget (JR/fget this :commonStrings) :delete)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :delete) @l_e)) :else (throw jt)))))))
(JR/signature 'IdGeneratorEntity :jm_delete_1 "Ljava/lang/String;" 'jm_delete_1)

    
(defn jm_update_2 [this p_name p_value]
  (let [ l_name (volatile! p_name) l_value (volatile! p_value) l_map (volatile! nil)]
        (vreset! l_map (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_map :jm_put_2 (JR/fget this :NAME) @l_name)
        (JR/invoke @l_map :jm_put_2 (JR/fget this :VALUE) (JR/to-string-of @l_value))
        (JR/invoke this :jm_update_1 @l_map)))
(JR/signature 'IdGeneratorEntity :jm_update_2 "Ljava/lang/String;Ljava/lang/Long;" 'jm_update_2)

    
(defn jm_update_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/fget this :NAME) (JR/invoke @l_hashMap :jm_get_1 (JR/fget this :NAME)) @l_hashMap)))
(JR/signature 'IdGeneratorEntity :jm_update_1 "Ljava/util/HashMap;" 'jm_update_1)

    
(defn jm_createTable_0 [this]
  (let [ l_returnStr (volatile! nil)]
        (vreset! l_returnStr (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/fget this :tableData)))
        @l_returnStr))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))

    
(defn jm_deleteWhere_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value)]
        (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 @l_key @l_value)))
(JR/signature 'IdGeneratorEntity :jm_deleteWhere_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_deleteWhere_2)



