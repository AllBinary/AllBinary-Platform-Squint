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

(ns OrderHistoryEntity (:require-macros [JR]))

(JR/register 'OrderHistoryEntity 'AbSqlBean '[OrderHistoryEntityInterface])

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
    (JR/fset this :tableName "orderhistory")
  this)

    
(defn jinit_0 [this]
  (let []
        (AbSqlBean/jinit_1 this (HistoryDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OrderHistoryEntity)] (jinit_0 o) o))

    
(defn jm_insert_2 [this p_userName p_order]
  (let [ l_userName (volatile! p_userName) l_order (volatile! p_order) l_vector (volatile! nil) l_paymentInterface (volatile! nil) l_billingAddress (volatile! nil) l_shippingAddress (volatile! nil) l_abeClientInformation (volatile! nil) l_storeFrontInterface (volatile! nil) l_shippingInterface (volatile! nil) l_shippingCost (volatile! nil) l_basketInterface (volatile! nil) l_subTotal (volatile! nil) l_taxRate (volatile! nil) l_tax (volatile! nil) l_total (volatile! nil) l_empty (volatile! nil) l_ZERO (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil) l_random (volatile! nil) l_e (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (try (do
            (vreset! l_paymentInterface (JR/invoke (PaymentEntity/jnew_0) :jm_getDefault_1 @l_userName))
            (vreset! l_billingAddress (JR/invoke (BillingAddressesEntity/jnew_1 @l_userName) :jm_getDefault_0))
            (vreset! l_shippingAddress (JR/invoke (ShippingAddressesEntity/jnew_1 @l_userName) :jm_getDefault_0))
            (vreset! l_abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke @l_order :jm_getStoreName_0)))
            (vreset! l_shippingInterface (JR/invoke (ShippingMethods/jnew_2 @l_abeClientInformation @l_storeFrontInterface) :jm_getShippingInterface_1 (JR/invoke @l_order :jm_getShippingMethod_0)))
            (vreset! l_shippingCost (JR/invoke @l_shippingInterface :jm_getCost_1 @l_order))
            (vreset! l_basketInterface (JR/invoke @l_order :jm_getBasket_0))
            (vreset! l_subTotal (JR/invoke @l_basketInterface :jm_getSubTotal_0))
            (vreset! l_taxRate (JR/invoke (JR/invoke (JR/scall 'TaxFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_storeFrontInterface) :jm_getTaxRate_2 @l_shippingAddress @l_storeFrontInterface))
            (vreset! l_tax (Money/jnew_0))
            (vreset! l_total (Money/jnew_0))
            (JR/invoke @l_total :jm_add_1 (JR/to-string-of @l_shippingCost))
            (JR/invoke @l_total :jm_add_1 (JR/to-string-of @l_subTotal))
            (JR/invoke @l_tax :jm_add_1 (JR/to-string-of @l_total))
            (JR/invoke @l_tax :jm_multiply_1 @l_taxRate)
            (JR/invoke @l_total :jm_add_1 (JR/to-string-of @l_tax))
            (vreset! l_empty (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke (OrderHistoryIdGenerator/jnew_0) :jm_getNext_0))
            (vreset! l_ZERO (JR/fget (JR/scall 'TableDataFactory :jm_getInstance_0) :ZERO_STRING))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getId_0))
            (JR/invoke @l_vector :jm_add_1 @l_userName)
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getStoreName_0))
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (JR/invoke @l_vector :jm_add_1 @l_ZERO)
            (JR/invoke @l_vector :jm_add_1 @l_time)
            (JR/invoke @l_vector :jm_add_1 @l_ZERO)
            (JR/invoke @l_vector :jm_add_1 @l_ZERO)
            (JR/invoke @l_vector :jm_add_1 (JR/sget 'OrderHistoryData "PREPROCESSING"))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getPaymentMethod_0))
            (if (some? @l_paymentInterface)
                (do
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_paymentInterface :jm_getName_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_paymentInterface :jm_getType_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_paymentInterface :jm_getExpiration_0))
                (vreset! l_random (JR/invoke (JR/jvm-new java.util.Random) :jm_nextInt_1 (JR/sget 'SuperCrypt "KEYMAX")))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke (SuperCrypt/jnew_1 @l_random) :jm_encrypt_1 (JR/invoke @l_paymentInterface :jm_getNumber_0)))
                (JR/invoke @l_vector :jm_add_1 (JR/to-string-of (long @l_random))))
                (do
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_ZERO)))
            (if (some? @l_billingAddress)
                (do
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_billingAddress :jm_getName_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_billingAddress :jm_getStreet_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_billingAddress :jm_getCity_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_billingAddress :jm_getState_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_billingAddress :jm_getCode_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_billingAddress :jm_getCountry_0)))
                (do
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)))
            (if (some? @l_shippingAddress)
                (do
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_shippingAddress :jm_getName_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_shippingAddress :jm_getStreet_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_shippingAddress :jm_getCity_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_shippingAddress :jm_getState_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_shippingAddress :jm_getCode_0))
                (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_shippingAddress :jm_getCountry_0)))
                (do
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)
                (JR/invoke @l_vector :jm_add_1 @l_empty)))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getShippingMethod_0))
            (JR/invoke @l_vector :jm_add_1 (JR/to-string-of @l_subTotal))
            (JR/invoke @l_vector :jm_add_1 (JR/to-string-of @l_shippingCost))
            (JR/invoke @l_vector :jm_add_1 (JR/to-string-of @l_tax))
            (JR/invoke @l_vector :jm_add_1 (JR/to-string-of @l_total))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getSpecial_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getUserComments_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getUserCancelComments_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getStoreComments_0))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_order :jm_getStoreCancelComments_0))
            (JR/invoke this :jm_insert_1 @l_vector)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :SUCCESS) this (JR/fget this :INSERT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Command Failed: ") (JR/s @l_vector)) this (JR/fget this :INSERT) @l_e)))) :else (throw jt)))))))
(JR/signature 'OrderHistoryEntity :jm_insert_2 "Ljava/lang/String;Lorg/allbinary/business/user/commerce/inventory/order/Order;" 'jm_insert_2)

    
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
(JR/signature 'OrderHistoryEntity :jm_insert_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_insert_1)

    
(defn jm_setStatus_2 [this p_orderId p_status]
  (let [ l_orderId (volatile! p_orderId) l_status (volatile! p_status) l_calendar (volatile! nil) l_time (volatile! nil) l_updateHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (vreset! l_updateHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_updateHashMap :jm_put_2 (JR/sget 'OrderHistoryData "STATUS") @l_status)
            (if (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "CANCELLED")) 0)
                (do
                (JR/invoke @l_updateHashMap :jm_put_2 (JR/sget 'OrderHistoryData "CANCELDATE") @l_time))
                (if (== (JR/invoke @l_status :jm_compareTo_1 (JR/sget 'OrderHistoryData "SHIPPED")) 0)
                (do
                (JR/invoke @l_updateHashMap :jm_put_2 (JR/sget 'OrderHistoryData "SHIPPEDDATE") @l_time))))
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/sget 'OrderData "ID") @l_orderId @l_updateHashMap))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "setStatus" @l_e)))) :else (throw jt)))))))
(JR/signature 'OrderHistoryEntity :jm_setStatus_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_setStatus_2)

    
(defn jm_setPaymentMethod_2 [this p_orderId p_paymentMethod]
  (let [ l_orderId (volatile! p_orderId) l_paymentMethod (volatile! p_paymentMethod) l_calendar (volatile! nil) l_time (volatile! nil) l_updateHashMap (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (vreset! l_updateHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_updateHashMap :jm_put_2 (JR/sget 'PaymentData "METHOD") @l_paymentMethod)
            (JR/invoke @l_updateHashMap :jm_put_2 (JR/sget 'OrderHistoryData "TRANSDATE") @l_time)
            (JR/invoke-super 'AbSqlBean this :jm_updateWhere_3 (JR/sget 'OrderData "ID") @l_orderId @l_updateHashMap))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "setPaymentMethod" @l_e)))) :else (throw jt)))))))
(JR/signature 'OrderHistoryEntity :jm_setPaymentMethod_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_setPaymentMethod_2)

    
(defn jm_getStoreOrders_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_orderReviewVector (volatile! nil) l_whereHashMap (volatile! nil) l_orderHashMapVector (volatile! nil) l_size (volatile! nil) l_orderReviewHashMap (volatile! nil) l_orderReview (volatile! nil) l_i (volatile! nil)]
        (vreset! l_orderReviewVector (BasicArrayListD/jnew_0))
        (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_whereHashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/invoke @l_storeFrontInterface :jm_getName_0))
        (vreset! l_orderHashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_whereHashMap))
        (vreset! l_size (JR/invoke @l_orderHashMapVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_orderReviewHashMap (JR/invoke @l_orderHashMapVector :jm_get_1 @l_i))
            (vreset! l_orderReview (OrderHistory/jnew_2 (Basket/jnew_0) @l_orderReviewHashMap))
            (JR/invoke @l_orderReviewVector :jm_add_1 @l_orderReview)))
        @l_orderReviewVector))
(JR/signature 'OrderHistoryEntity :jm_getStoreOrders_1 "Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_getStoreOrders_1)

    
(defn jm_getOrders_1 [this p_userName]
  (let [ l_userName (volatile! p_userName) l_orderReviewVector (volatile! nil) l_whereHashMap (volatile! nil) l_orderHashMapVector (volatile! nil) l_size (volatile! nil) l_orderReviewHashMap (volatile! nil) l_orderReview (volatile! nil) l_index (volatile! nil)]
        (vreset! l_orderReviewVector (BasicArrayListD/jnew_0))
        (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'UserData "USERNAME") @l_userName)
        (vreset! l_orderHashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRows_1 @l_whereHashMap))
        (vreset! l_size (JR/invoke @l_orderHashMapVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_orderReviewHashMap (JR/invoke @l_orderHashMapVector :jm_get_1 @l_index))
            (vreset! l_orderReview (OrderHistory/jnew_2 (Basket/jnew_0) @l_orderReviewHashMap))
            (JR/invoke @l_orderReviewVector :jm_add_1 @l_orderReview)))
        @l_orderReviewVector))
(JR/signature 'OrderHistoryEntity :jm_getOrders_1 "Ljava/lang/String;" 'jm_getOrders_1)

    
(defn jm_getOrders_3 [this p_status p_fromDate p_toDate]
  (let [ l_status (volatile! p_status) l_fromDate (volatile! p_fromDate) l_toDate (volatile! p_toDate) l_orderReviewVector (volatile! nil) l_whereHashMap (volatile! nil) l_orderHashMapVector (volatile! nil) l_size (volatile! nil) l_orderReviewHashMap (volatile! nil) l_orderReview (volatile! nil) l_index (volatile! nil)]
        (vreset! l_orderReviewVector (BasicArrayListD/jnew_0))
        (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'OrderHistoryData "STATUS") @l_status)
        (vreset! l_orderHashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRowsWhereBetween_4 @l_whereHashMap (JR/sget 'OrderHistoryData "ORDERDATE") @l_fromDate @l_toDate))
        (vreset! l_size (JR/invoke @l_orderHashMapVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_orderReviewHashMap (JR/invoke @l_orderHashMapVector :jm_get_1 @l_index))
            (vreset! l_orderReview (OrderHistory/jnew_2 (Basket/jnew_0) @l_orderReviewHashMap))
            (JR/invoke @l_orderReviewVector :jm_add_1 @l_orderReview)))
        @l_orderReviewVector))
(JR/signature 'OrderHistoryEntity :jm_getOrders_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_getOrders_3)

    
(defn jm_getOrders_2 [this p_fromDate p_toDate]
  (let [ l_fromDate (volatile! p_fromDate) l_toDate (volatile! p_toDate) l_orderReviewVector (volatile! nil) l_orderHashMapVector (volatile! nil) l_size (volatile! nil) l_orderReviewHashMap (volatile! nil) l_orderReview (volatile! nil) l_index (volatile! nil)]
        (vreset! l_orderReviewVector (BasicArrayListD/jnew_0))
        (vreset! l_orderHashMapVector (JR/invoke-super 'AbSqlBean this :jm_getRowsWhereBetween_3 (JR/sget 'OrderHistoryData "ORDERDATE") @l_fromDate @l_toDate))
        (vreset! l_size (JR/invoke @l_orderHashMapVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_orderReviewHashMap (JR/invoke @l_orderHashMapVector :jm_get_1 @l_index))
            (vreset! l_orderReview (OrderHistory/jnew_2 (Basket/jnew_0) @l_orderReviewHashMap))
            (JR/invoke @l_orderReviewVector :jm_add_1 @l_orderReview)))
        @l_orderReviewVector))
(JR/signature 'OrderHistoryEntity :jm_getOrders_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getOrders_2)

    
(defn jm_getOrder_1 [this p_id]
  (let [ l_id (volatile! p_id) l_whereHashMap (volatile! nil) l_orderReviewHashMap (volatile! nil) l_orderHistory (volatile! nil)]
        (vreset! l_whereHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_whereHashMap :jm_put_2 (JR/sget 'OrderData "ID") @l_id)
        (vreset! l_orderReviewHashMap (JR/invoke-super 'AbSqlBean this :jm_getRow_1 @l_whereHashMap))
        (if (some? @l_orderReviewHashMap)
            (do
            (vreset! l_orderHistory (OrderHistory/jnew_2 (Basket/jnew_0) @l_orderReviewHashMap))
            @l_orderHistory)
            (do
            nil))))
(JR/signature 'OrderHistoryEntity :jm_getOrder_1 "Ljava/lang/String;" 'jm_getOrder_1)

    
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
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'UserData "USERNAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "SHIPPEDDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 " BIGINT(19) UNSIGNED ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "ORDERDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_BIG_INT_UNSIGNED_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "TRANSDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 " BIGINT(19) UNSIGNED ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "CANCELDATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 " BIGINT(19) UNSIGNED ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "STATUS"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'PaymentData "METHOD"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'PaymentData "NAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 " VARCHAR(255) ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'PaymentData "TYPE"))
        (JR/invoke @l_stringBuffer :jm_append_1 " VARCHAR(255) ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'PaymentData "EXPIRATION"))
        (JR/invoke @l_stringBuffer :jm_append_1 " VARCHAR(255) ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'PaymentData "NUMBER"))
        (JR/invoke @l_stringBuffer :jm_append_1 " VARCHAR(255) ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_entryData :ENCRYPTION))
        (JR/invoke @l_stringBuffer :jm_append_1 " BIGINT(19) UNSIGNED ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'BillingAddressData "NAME"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'BillingAddressData "STREET"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'BillingAddressData "CITY"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'BillingAddressData "STATE"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'BillingAddressData "CODE"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'BillingAddressData "COUNTRY"))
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
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "SUBTOTAL"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "SHIPPINGCOST"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "TAX"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderHistoryData "TOTAL"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_entryData :SPECIAL))
        (JR/invoke @l_stringBuffer :jm_append_1 " VARCHAR(255) ,")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderData "CUSTOMERCOMMENT"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderData "CUSTOMERCANCELCOMMENT"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderData "STORECOMMENT"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'OrderData "STORECANCELCOMMENT"))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :BLOB_NOT_NULL))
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

    
(defn jm_update_2 [this p_whereHashMap p_orderHashMap]
  (let [ l_whereHashMap (volatile! p_whereHashMap) l_orderHashMap (volatile! p_orderHashMap) l_e (volatile! nil)]
        (try (do
            (JR/invoke this :jm_updateWhere_2 @l_whereHashMap @l_orderHashMap))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'OrderHistoryEntity :jm_update_2 "Ljava/util/HashMap;Ljava/util/HashMap;" 'jm_update_2)



