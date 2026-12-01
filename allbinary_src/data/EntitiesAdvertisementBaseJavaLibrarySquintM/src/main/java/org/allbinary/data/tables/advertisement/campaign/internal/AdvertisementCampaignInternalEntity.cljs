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
;; package org.allbinary.data.tables.advertisement.campaign.internal

(ns AdvertisementCampaignInternalEntity (:require-macros [JR]))

(JR/register 'AdvertisementCampaignInternalEntity 'AbSqlBean '[AdvertisementCampaignInternalEntityInterface])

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
    (JR/fset this :tableName "adCampaignInternal")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AdvertisementCampaignInternalEntity)] (jinit_0 o) o))

    
(defn jm_delete_1 [this p_value]
  (let [ l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'AbSqlBean this :jm_deleteWhere_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_value)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget (JR/fget this :commonStrings) :delete)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :delete) @l_e)))) :else (throw jt)))))))
(JR/signature 'AdvertisementCampaignInternalEntity :jm_delete_1 "Ljava/lang/String;" 'jm_delete_1)

    
(defn jm_getCampaignsInStore_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_keysAndValues (volatile! nil) l_hashMapVector (volatile! nil) l_vector (volatile! nil) l_size (volatile! nil) l_hashMap (volatile! nil) l_index (volatile! nil)]
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_storeName)
        (vreset! l_hashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keysAndValues))
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_hashMapVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_hashMap (JR/invoke @l_hashMapVector :jm_get_1 @l_index))
            (if (some? @l_hashMap)
                (do
                (JR/invoke @l_vector :jm_add_1 (AdvertisementCampaign/jnew_1 @l_hashMap))))))
        (AdvertisementCampaigns/jnew_1 @l_vector)))
(JR/signature 'AdvertisementCampaignInternalEntity :jm_getCampaignsInStore_1 "Ljava/lang/String;" 'jm_getCampaignsInStore_1)

    
(defn jm_get_2 [this p_storeName p_name]
  (let [ l_storeName (volatile! p_storeName) l_name (volatile! p_name) l_keysAndValues (volatile! nil) l_hashMap (volatile! nil)]
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_storeName)
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'AdvertisementCampaignData :jm_getInstance_0) :NAME) @l_name)
        (vreset! l_hashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_keysAndValues))
        (if (some? @l_hashMap)
            (do
            (AdvertisementCampaign/jnew_1 @l_hashMap))
            (do
            nil))))
(JR/signature 'AdvertisementCampaignInternalEntity :jm_get_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_get_2)

    
(defn jm_update_1 [this p_updatedValues]
  (let [ l_updatedValues (volatile! p_updatedValues)]
        (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/fget (JR/invoke (JR/scall 'EntryData :jm_getInstance_0) :jm_getInstance_0) :ID) (JR/invoke @l_updatedValues :jm_get_1 (JR/fget (JR/invoke (JR/scall 'EntryData :jm_getInstance_0) :jm_getInstance_0) :ID)) @l_updatedValues)))
(JR/signature 'AdvertisementCampaignInternalEntity :jm_update_1 "Ljava/util/HashMap;" 'jm_update_1)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_entryData (volatile! nil) l_advertisementCampaignData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_entryData (JR/invoke (JR/scall 'EntryData :jm_getInstance_0) :jm_getInstance_0))
        (vreset! l_advertisementCampaignData (JR/scall 'AdvertisementCampaignData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getTableName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START))
        (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_entryData :ID)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_advertisementCampaignData :NAME)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_advertisementCampaignData :DESCRIPTION)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL)) :jm_append_1 (JR/fget @l_advertisementCampaignData :CONFIG)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'TimeData :jm_getInstance_0) :START)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/scall 'TimeData :jm_getInstance_0) :END)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget @l_entryData :TIMECREATED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget @l_entryData :LASTMODIFIED)) :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY)) :jm_append_1 (JR/fget @l_entryData :ID)) :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let [ l_returnStr (volatile! nil)]
        (vreset! l_returnStr (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0)))
        @l_returnStr))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))

    
(defn jm_insert_1 [this p_values]
  (let [ l_values (volatile! p_values)]
        (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)))
(JR/signature 'AdvertisementCampaignInternalEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)



