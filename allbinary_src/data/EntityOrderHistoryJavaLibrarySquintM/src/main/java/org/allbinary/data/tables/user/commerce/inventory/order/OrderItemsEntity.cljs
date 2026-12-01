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
;; package org.allbinary.data.tables.user.commerce.inventory.order

(ns OrderItemsEntity (:require-macros [JR]))

(JR/register 'OrderItemsEntity 'AbSqlBean '[OrderItemsEntityInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :tableName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
    (JR/fset this :tableName "orderitems")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (HistoryDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OrderItemsEntity)] (jinit_0 o) o))

    
(defn jm_insert_2 [this p_userName p_order]
  (let [ l_userName (volatile! p_userName) l_order (volatile! p_order) l_vector (volatile! nil) l_basket (volatile! nil) l_items (volatile! nil) l_ZERO_STRING (volatile! nil) l_EMPTY_STRING (volatile! nil) l_inventoryEntity (volatile! nil) l_itemsArray (volatile! nil) l_itemsSize (volatile! nil) l_item (volatile! nil) l_itemInterface (volatile! nil) l_i (volatile! nil) l_e (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (try (do
            (vreset! l_basket (JR/invoke @l_order :jm_getBasket_0))
            (vreset! l_items (JR/invoke @l_basket :jm_getIds_0))
            (vreset! l_ZERO_STRING (JR/fget (JR/scall 'TableDataFactory :jm_getInstance_0) :ZERO_STRING))
            (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (vreset! l_inventoryEntity (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
            (vreset! l_itemsArray (JR/invoke @l_items :jm_toArray_0))
            (vreset! l_itemsSize (JR/alen @l_itemsArray))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i @l_itemsSize) (do (JR/vinc l_i 1 :int false))
                (vreset! l_item (JR/aget* @l_itemsArray @l_i))
                (vreset! l_itemInterface (JR/invoke @l_inventoryEntity :jm_getItem_1 @l_item))
                (vreset! l_vector (BasicArrayListD/jnew_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke (OrderItemIdGenerator/jnew_0) :jm_getNext_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getId_0))
                (JR/invoke @l_vector :jm_add_1 (JR/fget (JR/scall 'TableDataFactory :jm_getInstance_0) :INTEGER_MAX_VALUE_STRING))
                (JR/invoke @l_vector :jm_add_1 @l_userName)
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getStoreName_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getId_0))
                (JR/invoke @l_vector :jm_add_1 (JR/to-string-of (JR/invoke @l_basket :jm_getNumberOf_1 @l_item)))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getNewOrUsed_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getSummary_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getDistributor_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getIdUsedByDistributor_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getProducedBy_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getProductionDate_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getStartProductionDate_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getDescription_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getKeywords_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getCategory_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getType_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getSmallImage_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getMediumImage_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getLargeImage_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getWeight_0))
                (JR/invoke @l_vector :jm_add_1 (JR/to-string-of (JR/invoke @l_itemInterface :jm_getPrice_0)))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getComment_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getCustoms_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_itemInterface :jm_getDownloads_0))
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_EMPTY_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_ZERO_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_ZERO_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_ZERO_STRING)
                (JR/invoke @l_vector :jm_add_1 @l_ZERO_STRING)
                (JR/invoke this :jm_insert_1 @l_vector)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Command Success Added: ") (JR/s (JR/invoke @l_items :jm_size_0))) this (JR/fget this :INSERT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Command Failed: ") (JR/s (JR/to-string-of @l_vector))) this (JR/fget this :INSERT) @l_e)))) :else (throw jt)))))))
(JR/signature 'OrderItemsEntity :jm_insert_2 "Ljava/lang/String;Lorg/allbinary/business/user/commerce/inventory/order/OrderInterface;" 'jm_insert_2)

    
(defn jm_setStatus_3 [this p_orderId p_groupId p_status]
  (let [ l_orderId (volatile! p_orderId) l_groupId (volatile! p_groupId) l_status (volatile! p_status) l_whereHashMap (volatile! nil) l_updateHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_updateHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'OrderData "ID") @l_orderId)
            (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'ShippingMethodData "GROUP") @l_groupId)
            (JR/invoke @l_updateHashMap :jm_put_2 (JR/sget 'OrderHistoryData "STATUS") @l_status)
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_2 @l_whereHashMap @l_updateHashMap))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "setStatus" @l_e)))) :else (throw jt)))))))
(JR/signature 'OrderItemsEntity :jm_setStatus_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_setStatus_3)

    
(defn jm_isEverythingShipped_1 [this p_orderId]
  (let [ l_orderId (volatile! p_orderId) l_itemStatusVector (volatile! nil) l_size (volatile! nil) l_status (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_itemStatusVector (JR/invoke-super 'AbSqlBean this :jm_getColumnWhere_3 (JR/sget 'OrderHistoryData "STATUS") (JR/sget 'OrderData "ID") @l_orderId))
            (vreset! l_size (JR/invoke @l_itemStatusVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_status (JR/invoke @l_itemStatusVector :jm_get_1 @l_index))
                (if (not (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "SHIPPED")) 0))
                    (do
                    (JR/jreturn false)))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "isEverythingShipped" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'OrderItemsEntity :jm_isEverythingShipped_1 "Ljava/lang/String;" 'jm_isEverythingShipped_1)

    
(defn jm_getBasketReview_1 [this p_orderId]
  (let [ l_orderId (volatile! p_orderId) l_basketReview (volatile! nil) l_keyValues (volatile! nil) l_items (volatile! nil) l_entryData (volatile! nil) l_EMPTY_STRING (volatile! nil) l_itemsArray (volatile! nil) l_itemsSize (volatile! nil) l_itemHashMap (volatile! nil) l_item (volatile! nil) l_i (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_basketReview (BasketReview/jnew_0))
            (vreset! l_keyValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keyValues :jm_put_2 (JR/sget 'OrderData "ID") @l_orderId)
            (vreset! l_items (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_keyValues))
            (vreset! l_entryData (JR/scall 'EntryData :jm_getInstance_0))
            (if (and (some? @l_items) (> (JR/invoke @l_items :jm_size_0) 0))
                (do
                (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
                (vreset! l_itemsArray (JR/invoke @l_items :jm_toArray_0))
                (vreset! l_itemsSize (JR/alen @l_itemsArray))
                (do (vreset! l_i 0)
                    (JR/jfor false false (< @l_i @l_itemsSize) (do (JR/vinc l_i 1 :int false))
                    (vreset! l_itemHashMap (JR/aget* @l_itemsArray @l_i))
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :INBASKETS) @l_EMPTY_STRING)
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget @l_entryData :ENABLE) @l_EMPTY_STRING)
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget @l_entryData :TIMECREATED) @l_EMPTY_STRING)
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget @l_entryData :LASTMODIFIED) @l_EMPTY_STRING)
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :GROUPS) @l_EMPTY_STRING)
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :OPTIONS) @l_EMPTY_STRING)
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :PERMISSIONS) @l_EMPTY_STRING)
                    (JR/invoke @l_itemHashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :SPECIALS) @l_EMPTY_STRING)
                    (vreset! l_item (Item/jnew_1 @l_itemHashMap))
                    (JR/invoke @l_basketReview :jm_addItem_1 @l_item)))
                (JR/jreturn @l_basketReview))
                (do
                (JR/jreturn nil))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "getBasketReview" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'OrderItemsEntity :jm_getBasketReview_1 "Ljava/lang/String;" 'jm_getBasketReview_1)

    
(defn jm_createTableStatement_0 [this]
  (let [ l_entryData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_entryData (JR/scall 'EntryData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "CREATE TABLE ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 " (")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_entryData :ID))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderData "ID"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingMethodData "GROUP"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'UserData "USERNAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :ID))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :NUMBER))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :NEWORUSED))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :SUMMARY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :DISTRIBUTOR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :IDUSEDBYDISTRIBUTOR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :PRODUCEDBY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :PRODUCTIONDATE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :STARTPRODUCTIONDATE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :DESCRIPTION))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :CATEGORY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :TYPE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :SMALLIMAGE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :MEDIUMIMAGE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :LARGEIMAGE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :WEIGHT))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :PRICE))
        (JR/invoke @l_stringBuffer :jm_append_1 " VARCHAR(20) NOT NULL,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :COMMENT))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :CUSTOMS))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :basicItemData) :DOWNLOADS))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingMethodData "COST"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "TAX"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingAddressData "NAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingAddressData "STREET"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingAddressData "CITY"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingAddressData "STATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingAddressData "CODE"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingAddressData "COUNTRY"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'ShippingMethodData "NAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_entryData :SPECIAL))
        (JR/invoke @l_stringBuffer :jm_append_1 " VARCHAR(255) ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "STATUS"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "CANCELINFO"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "CANCELTYPE"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "SHIPPEDDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 " BIGINT(19) UNSIGNED ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "ORDERDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "TRANSDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 " BIGINT(19) UNSIGNED ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "CANCELDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 " BIGINT(19) UNSIGNED ,")
        (JR/invoke @l_stringBuffer :jm_append_1 "PRIMARY KEY(")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_entryData :ID))
        (JR/invoke @l_stringBuffer :jm_append_1 ") )")
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_createTable_1 (JR/invoke this :jm_createTableStatement_0))))

    
(defn jm_dropTable_0 [this]
  (let []
        (JR/invoke-super 'AbSqlBean this :jm_dropTable_0)))

    
(defn jm_insert_1 [this p_values]
  (let [ l_values (volatile! p_values)]
        (JR/invoke-super 'AbSqlBean this :jm_insert_1 @l_values)))
(JR/signature 'OrderItemsEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)



