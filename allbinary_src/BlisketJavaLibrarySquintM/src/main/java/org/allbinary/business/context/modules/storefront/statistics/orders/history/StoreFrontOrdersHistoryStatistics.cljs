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
;; package org.allbinary.business.context.modules.storefront.statistics.orders.history

(ns StoreFrontOrdersHistoryStatistics (:require-macros [JR]))

(JR/register 'StoreFrontOrdersHistoryStatistics nil '[StoreFrontOrdersHistoryStatisticsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :numberOfOrdersLong nil)
  (JR/fdefault this :subTotalMoney nil)
  (JR/fdefault this :shippingCostMoney nil)
  (JR/fdefault this :taxesMoney nil)
  (JR/fdefault this :totalMoney nil)
  this)

    
(defn jinit_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_orderHistoryEntityInterface (volatile! nil) l_orderHistoryInterfaceVector (volatile! nil) l_numberOfOrders (volatile! nil) l_orderHistoryInterface (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :subTotalMoney (Money/jnew_0))
        (JR/fset this :shippingCostMoney (Money/jnew_0))
        (JR/fset this :taxesMoney (Money/jnew_0))
        (JR/fset this :totalMoney (Money/jnew_0))
        (vreset! l_orderHistoryEntityInterface (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0))
        (vreset! l_orderHistoryInterfaceVector (JR/invoke @l_orderHistoryEntityInterface :jm_getStoreOrders_1 @l_storeFrontInterface))
        (vreset! l_numberOfOrders 0)
        (vreset! l_orderHistoryInterface nil)
        (vreset! l_size (JR/invoke @l_orderHistoryInterfaceVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_orderHistoryInterface (JR/invoke @l_orderHistoryInterfaceVector :jm_get_1 @l_index))
            (vreset! l_numberOfOrders (JR/unchecked-add @l_numberOfOrders 1))
            (JR/invoke (JR/fget this :subTotalMoney) :jm_add_1 (JR/invoke @l_orderHistoryInterface :jm_getSubTotal_0))
            (JR/invoke (JR/fget this :shippingCostMoney) :jm_add_1 (JR/invoke @l_orderHistoryInterface :jm_getShippingCost_0))
            (JR/invoke (JR/fget this :taxesMoney) :jm_add_1 (JR/invoke @l_orderHistoryInterface :jm_getTaxes_0))
            (JR/invoke (JR/fget this :totalMoney) :jm_add_1 (JR/invoke @l_orderHistoryInterface :jm_getTotal_0))))
        (JR/fset this :numberOfOrdersLong (long @l_numberOfOrders)))
  this)

(defn jnew_1 [p_storeFrontInterface ]
  (let [o (JR/alloc 'StoreFrontOrdersHistoryStatistics)] (jinit_1 o p_storeFrontInterface) o))

    
(defn jm_getNumberOfOrders_0 [this]
  (let []
        (JR/fget this :numberOfOrdersLong)))

    
(defn jm_getSubTotal_0 [this]
  (let []
        (JR/fget this :subTotalMoney)))

    
(defn jm_getShippingCost_0 [this]
  (let []
        (JR/fget this :shippingCostMoney)))

    
(defn jm_getTaxes_0 [this]
  (let []
        (JR/fget this :taxesMoney)))

    
(defn jm_getTotal_0 [this]
  (let []
        (JR/fget this :totalMoney)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_storeFrontOrdersHistoryStatisticsData (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_storeFrontOrdersHistoryStatisticsData (JR/scall 'StoreFrontOrdersHistoryStatisticsData :jm_getInstance_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontOrdersHistoryStatisticsData :NUMBEROFORDERS) (JR/to-string-of (JR/invoke this :jm_getNumberOfOrders_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontOrdersHistoryStatisticsData :SUBTOTAL) (JR/to-string-of (JR/invoke this :jm_getSubTotal_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontOrdersHistoryStatisticsData :SHIPPINGCOST) (JR/to-string-of (JR/invoke this :jm_getShippingCost_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontOrdersHistoryStatisticsData :TAXES) (JR/to-string-of (JR/invoke this :jm_getTaxes_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_storeFrontOrdersHistoryStatisticsData :TOTAL) (JR/to-string-of (JR/invoke this :jm_getTotal_0)))
        @l_hashMap))

    
(defn jm_toVector_0 [this]
  (let []
        nil))

    
(defn jm_getKey_0 [this]
  (let []
        nil))



