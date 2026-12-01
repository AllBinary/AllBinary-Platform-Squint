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
;; package org.allbinary.business.user.commerce.inventory.order

(ns OrderHistory (:require-macros [JR]))

(JR/register 'OrderHistory 'Order '[OrderHistoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :userName nil)
  (JR/fdefault this :shippingAddress nil)
  (JR/fdefault this :billingAddress nil)
  (JR/fdefault this :payment nil)
  (JR/fdefault this :shipDate nil)
  (JR/fdefault this :orderDate nil)
  (JR/fdefault this :transDate nil)
  (JR/fdefault this :cancelDate nil)
  (JR/fdefault this :status nil)
  (JR/fdefault this :subTotal nil)
  (JR/fdefault this :shippingCost nil)
  (JR/fdefault this :taxes nil)
  (JR/fdefault this :total nil)
  this)

    
(defn jinit_1 [this p_basketInterface]
  (let [ l_basketInterface (volatile! p_basketInterface)]
        (Order/jinit_1 this @l_basketInterface) (jinitfields this))
  this)

(defn jnew_1 [p_basketInterface ]
  (let [o (JR/alloc 'OrderHistory)] (jinit_1 o p_basketInterface) o))

    
(defn jinit_2_oLorg_allbinary_business_user_commerce_inventory_basket_BasketInterface_Lorg_allbinary_business_user_commerce_inventory_order_OrderHistory_ [this p_basketInterface p_orderHistory]
  (let [ l_basketInterface (volatile! p_basketInterface) l_orderHistory (volatile! p_orderHistory)]
        (Order/jinit_6 this (JR/invoke @l_orderHistory :jm_getStoreName_0) @l_basketInterface (JR/invoke @l_orderHistory :jm_getId_0) (JR/invoke @l_orderHistory :jm_getShippingMethod_0) (JR/invoke @l_orderHistory :jm_getSpecial_0) (JR/invoke @l_orderHistory :jm_getPaymentMethod_0)) (jinitfields this)
        (JR/fset this :userName (JR/invoke @l_orderHistory :jm_getUserName_0))
        (JR/fset this :shippingAddress (JR/invoke @l_orderHistory :jm_getShippingAddress_0))
        (JR/fset this :billingAddress (JR/invoke @l_orderHistory :jm_getBillingAddress_0))
        (JR/fset this :payment (JR/invoke @l_orderHistory :jm_getPaymentInfo_0))
        (JR/fset this :shipDate (JR/invoke @l_orderHistory :jm_getShipDate_0))
        (JR/fset this :orderDate (JR/invoke @l_orderHistory :jm_getOrderDate_0))
        (JR/fset this :transDate (JR/invoke @l_orderHistory :jm_getTransDate_0))
        (JR/fset this :cancelDate (JR/invoke @l_orderHistory :jm_getCancelDate_0))
        (JR/fset this :status (JR/invoke @l_orderHistory :jm_getStatus_0))
        (JR/fset this :subTotal (JR/invoke @l_orderHistory :jm_getSubTotal_0))
        (JR/fset this :shippingCost (JR/invoke @l_orderHistory :jm_getShippingCost_0))
        (JR/fset this :taxes (JR/invoke @l_orderHistory :jm_getTaxes_0))
        (JR/fset this :total (JR/invoke @l_orderHistory :jm_getTotal_0))
        (JR/invoke-super 'Order this :jm_setUserComments_1 (JR/invoke @l_orderHistory :jm_getUserComments_0))
        (JR/invoke-super 'Order this :jm_setUserCancelComments_1 (JR/invoke @l_orderHistory :jm_getUserCancelComments_0))
        (JR/invoke-super 'Order this :jm_setStoreComments_1 (JR/invoke @l_orderHistory :jm_getStoreComments_0))
        (JR/invoke-super 'Order this :jm_setStoreCancelComments_1 (JR/invoke @l_orderHistory :jm_getStoreCancelComments_0)))
  this)

(declare jinit_2_oLorg_allbinary_business_user_commerce_inventory_basket_BasketInterface_Lorg_allbinary_business_user_commerce_inventory_order_OrderHistory_ jinit_2_oLorg_allbinary_business_user_commerce_inventory_basket_BasketInterface_Ljava_util_HashMap_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/business/user/commerce/inventory/basket/BasketInterface;Lorg/allbinary/business/user/commerce/inventory/order/OrderHistory;" jinit_2_oLorg_allbinary_business_user_commerce_inventory_basket_BasketInterface_Lorg_allbinary_business_user_commerce_inventory_order_OrderHistory_]["Lorg/allbinary/business/user/commerce/inventory/basket/BasketInterface;Ljava/util/HashMap;" jinit_2_oLorg_allbinary_business_user_commerce_inventory_basket_BasketInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_2 [p_basketInterface p_orderHistory ]
  (let [o (JR/alloc 'OrderHistory)] (jinit_2 o p_basketInterface p_orderHistory) o))

    
(defn jinit_2_oLorg_allbinary_business_user_commerce_inventory_basket_BasketInterface_Ljava_util_HashMap_ [this p_basketInterface p_orderHistoryHashMap]
  (let [ l_basketInterface (volatile! p_basketInterface) l_orderHistoryHashMap (volatile! p_orderHistoryHashMap)]
        (Order/jinit_6 this (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) @l_basketInterface (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderData "ID")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'ShippingMethodData "NAME")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :SPECIAL)) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'PaymentData "METHOD"))) (jinitfields this)
        (JR/fset this :shippingAddress (StreetAddress/jnew_6 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'ShippingAddressData "NAME")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'ShippingAddressData "STREET")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'ShippingAddressData "CITY")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'ShippingAddressData "STATE")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'ShippingAddressData "CODE")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'ShippingAddressData "COUNTRY"))))
        (JR/fset this :billingAddress (StreetAddress/jnew_6 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'BillingAddressData "NAME")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'BillingAddressData "STREET")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'BillingAddressData "CITY")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'BillingAddressData "STATE")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'BillingAddressData "CODE")) (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'BillingAddressData "COUNTRY"))))
        (JR/fset this :payment (Payment/jnew_1 @l_orderHistoryHashMap))
        (JR/fset this :userName (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'UserData "USERNAME")))
        (JR/fset this :orderDate (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "ORDERDATE")))
        (JR/fset this :shipDate (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "SHIPPEDDATE")))
        (JR/fset this :transDate (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "TRANSDATE")))
        (JR/fset this :cancelDate (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "CANCELDATE")))
        (JR/fset this :status (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "STATUS")))
        (JR/fset this :subTotal (Money/jnew_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "SUBTOTAL"))))
        (JR/fset this :total (Money/jnew_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "TOTAL"))))
        (JR/fset this :shippingCost (Money/jnew_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "SHIPPINGCOST"))))
        (JR/fset this :taxes (Money/jnew_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderHistoryData "TAX"))))
        (JR/invoke-super 'Order this :jm_setUserComments_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderData "CUSTOMERCOMMENT")))
        (JR/invoke-super 'Order this :jm_setUserCancelComments_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderData "CUSTOMERCANCELCOMMENT")))
        (JR/invoke-super 'Order this :jm_setStoreComments_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderData "STORECOMMENT")))
        (JR/invoke-super 'Order this :jm_setStoreCancelComments_1 (JR/invoke @l_orderHistoryHashMap :jm_get_1 (JR/sget 'OrderData "STORECANCELCOMMENT"))))
  this)

    
(defn jm_setUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userName @l_value)))
(JR/signature 'OrderHistory :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setDefaultShippingAddress_1 [this p_shippingAddress]
  (let [ l_shippingAddress (volatile! p_shippingAddress)]
        (JR/fset this :shippingAddress @l_shippingAddress)))
(JR/signature 'OrderHistory :jm_setDefaultShippingAddress_1 "Lorg/allbinary/business/user/address/StreetAddress;" 'jm_setDefaultShippingAddress_1)

    
(defn jm_setBillingAddress_1 [this p_billingAddress]
  (let [ l_billingAddress (volatile! p_billingAddress)]
        (JR/fset this :billingAddress @l_billingAddress)))
(JR/signature 'OrderHistory :jm_setBillingAddress_1 "Lorg/allbinary/business/user/address/StreetAddress;" 'jm_setBillingAddress_1)

    
(defn jm_setPaymentInfo_1 [this p_payment]
  (let [ l_payment (volatile! p_payment)]
        (JR/fset this :payment @l_payment)))
(JR/signature 'OrderHistory :jm_setPaymentInfo_1 "Lorg/allbinary/business/user/commerce/money/payment/Payment;" 'jm_setPaymentInfo_1)

    
(defn jm_setShipDate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :shipDate @l_value)))
(JR/signature 'OrderHistory :jm_setShipDate_1 "Ljava/lang/String;" 'jm_setShipDate_1)

    
(defn jm_setOrderDate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :orderDate @l_value)))
(JR/signature 'OrderHistory :jm_setOrderDate_1 "Ljava/lang/String;" 'jm_setOrderDate_1)

    
(defn jm_setTransDate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :transDate @l_value)))
(JR/signature 'OrderHistory :jm_setTransDate_1 "Ljava/lang/String;" 'jm_setTransDate_1)

    
(defn jm_setCancelDate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :cancelDate @l_value)))
(JR/signature 'OrderHistory :jm_setCancelDate_1 "Ljava/lang/String;" 'jm_setCancelDate_1)

    
(defn jm_setStatus_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :status @l_value)))
(JR/signature 'OrderHistory :jm_setStatus_1 "Ljava/lang/String;" 'jm_setStatus_1)

    
(defn jm_setSubTotal_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :subTotal @l_value)))
(JR/signature 'OrderHistory :jm_setSubTotal_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_setSubTotal_1)

    
(defn jm_setShippingCost_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :shippingCost @l_value)))
(JR/signature 'OrderHistory :jm_setShippingCost_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_setShippingCost_1)

    
(defn jm_setTaxes_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :taxes @l_value)))
(JR/signature 'OrderHistory :jm_setTaxes_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_setTaxes_1)

    
(defn jm_setTotal_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :total @l_value)))
(JR/signature 'OrderHistory :jm_setTotal_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_setTotal_1)

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_getShippingAddress_0 [this]
  (let []
        (JR/fget this :shippingAddress)))

    
(defn jm_getBillingAddress_0 [this]
  (let []
        (JR/fget this :billingAddress)))

    
(defn jm_getPaymentInfo_0 [this]
  (let []
        (JR/fget this :payment)))

    
(defn jm_getShipDate_0 [this]
  (let []
        (JR/fget this :shipDate)))

    
(defn jm_getOrderDate_0 [this]
  (let []
        (JR/fget this :orderDate)))

    
(defn jm_getTransDate_0 [this]
  (let []
        (JR/fget this :transDate)))

    
(defn jm_getCancelDate_0 [this]
  (let []
        (JR/fget this :cancelDate)))

    
(defn jm_getStatus_0 [this]
  (let []
        (JR/fget this :status)))

    
(defn jm_getSubTotal_0 [this]
  (let []
        (JR/fget this :subTotal)))

    
(defn jm_getShippingCost_0 [this]
  (let []
        (JR/fget this :shippingCost)))

    
(defn jm_getTaxes_0 [this]
  (let []
        (JR/fget this :taxes)))

    
(defn jm_getTotal_0 [this]
  (let []
        (JR/fget this :total)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "ORDERDATE") (JR/fget this :orderDate))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "SHIPPEDDATE") (JR/fget this :shipDate))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "TRANSDATE") (JR/fget this :transDate))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "CANCELDATE") (JR/fget this :cancelDate))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "ORDERDATEFORMATTED") (JR/to-string-of (JR/jvm-new java.util.Date (JR/invoke (long (JR/fget this :orderDate)) :jm_longValue_0))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "SHIPPEDDATEFORMATTED") (JR/to-string-of (JR/jvm-new java.util.Date (JR/invoke (long (JR/fget this :shipDate)) :jm_longValue_0))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "TRANSDATEFORMATTED") (JR/to-string-of (JR/jvm-new java.util.Date (JR/invoke (long (JR/fget this :transDate)) :jm_longValue_0))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "CANCELDATEFORMATTED") (JR/to-string-of (JR/jvm-new java.util.Date (JR/invoke (long (JR/fget this :cancelDate)) :jm_longValue_0))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "STATUS") (JR/fget this :status))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "SUBTOTAL") (JR/to-string-of (JR/fget this :subTotal)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "TOTAL") (JR/to-string-of (JR/fget this :total)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "SHIPPINGCOST") (JR/to-string-of (JR/fget this :shippingCost)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "TAX") (JR/to-string-of (JR/fget this :taxes)))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_keySet (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_node (volatile! nil) l_billingAddressNode (volatile! nil) l_shippingAddressNode (volatile! nil) l_name (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keyArray))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'OrderHistoryData "ORDERHISTORY")))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke-super 'Order this :jm_toXmlNode_1 @l_document))
        (vreset! l_billingAddressNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'BillingAddressData "BILLINGADDRESS")))
        (JR/invoke @l_billingAddressNode :jm_appendChild_1 (JR/invoke (JR/fget this :billingAddress) :jm_toXmlNode_1 @l_document))
        (vreset! l_shippingAddressNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'ShippingAddressData "SHIPPINGADDRESS")))
        (JR/invoke @l_shippingAddressNode :jm_appendChild_1 (JR/invoke (JR/fget this :shippingAddress) :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_node :jm_appendChild_1 @l_billingAddressNode)
        (JR/invoke @l_node :jm_appendChild_1 @l_shippingAddressNode)
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke (JR/fget this :payment) :jm_toXmlNode_1 @l_document))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_name (JR/aget* @l_keyArray @l_i))
            (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 @l_name))
            (vreset! l_value (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 @l_value))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_name @l_value))))
        @l_node))
(JR/signature 'OrderHistory :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getPaymentMethod_0 [this]
  (let []
        (JR/invoke-super 'Order this :jm_getPaymentMethod_0)))



