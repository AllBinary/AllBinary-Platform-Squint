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

(ns StoreFrontOrdersHistoryStatisticsData (:require-macros [JR]))

(JR/register 'StoreFrontOrdersHistoryStatisticsData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (StoreFrontOrdersHistoryStatisticsData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :NUMBEROFORDERS nil)
  (JR/fdefault this :SUBTOTAL nil)
  (JR/fdefault this :SHIPPINGCOST nil)
  (JR/fdefault this :TAXES nil)
  (JR/fdefault this :TOTAL nil)
    (JR/fset this :NAME "STOREFRONT_ORDERS_HISTORY_STATISTICS_NAME")
    (JR/fset this :NUMBEROFORDERS "STOREFRONT_ORDERS_HISTORY_STATISTICS_NUMBER_OF_ORDERS")
    (JR/fset this :SUBTOTAL "STOREFRONT_ORDERS_HISTORY_STATISTICS_SUBTOTAL")
    (JR/fset this :SHIPPINGCOST "STOREFRONT_ORDERS_HISTORY_STATISTICS_SHIPPINGCOST")
    (JR/fset this :TAXES "STOREFRONT_ORDERS_HISTORY_STATISTICS_TAXES")
    (JR/fset this :TOTAL "STOREFRONT_ORDERS_HISTORY_STATISTICS_TOTAL")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (StoreFrontOrdersHistoryStatisticsData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StoreFrontOrdersHistoryStatisticsData)] (jinit_0 o) o))



