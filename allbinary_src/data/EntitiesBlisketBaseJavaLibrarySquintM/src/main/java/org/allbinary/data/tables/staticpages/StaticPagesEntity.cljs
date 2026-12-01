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
;; package org.allbinary.data.tables.staticpages

(ns StaticPagesEntity (:require-macros [JR]))

(JR/register 'StaticPagesEntity 'AbSqlBean '[StaticPagesEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :TABLENAME nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
    (JR/fset this :TABLENAME "staticpages")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (StaticPagesDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :TABLENAME)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StaticPagesEntity)] (jinit_0 o) o))

    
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
(JR/signature 'StaticPagesEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_getFile_2 [this p_store p_keywords]
  (let [ l_store (volatile! p_store) l_keywords (volatile! p_keywords) l_whereHashMap (volatile! nil) l_file (volatile! nil)]
        (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_whereHashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_store)
        (JR/invoke @l_whereHashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :KEYWORDS) @l_keywords)
        (vreset! l_file (JR/invoke-super 'AbSqlBean this :jm_getField_2 @l_whereHashMap (JR/sget 'SearchData "PAGE")))
        @l_file))
(JR/signature 'StaticPagesEntity :jm_getFile_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getFile_2)

    
(defn jm_delete_1 [this p_keywords]
  (let [ l_keywords (volatile! p_keywords)]
        (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 (JR/fget (JR/fget this :basicItemData) :KEYWORDS) @l_keywords)))
(JR/signature 'StaticPagesEntity :jm_delete_1 "Ljava/lang/String;" 'jm_delete_1)

    
(defn jm_dropTable_0 [this]
  (let [ l_returnStr (volatile! nil)]
        (vreset! l_returnStr (JR/invoke-super 'AbSqlBean this :jm_dropTable_0))
        @l_returnStr))

    
(defn jm_update_1 [this p_updatedValues]
  (let [ l_updatedValues (volatile! p_updatedValues)]
        (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/fget (JR/fget this :basicItemData) :KEYWORDS) (JR/invoke @l_updatedValues :jm_get_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS)) @l_updatedValues)))
(JR/signature 'StaticPagesEntity :jm_update_1 "Ljava/util/HashMap;" 'jm_update_1)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE)) :jm_append_1 (JR/fget this :TABLENAME)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START)) :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :SIXTY_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/sget 'SearchData "PAGE")) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA_SEP)) :jm_append_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))



