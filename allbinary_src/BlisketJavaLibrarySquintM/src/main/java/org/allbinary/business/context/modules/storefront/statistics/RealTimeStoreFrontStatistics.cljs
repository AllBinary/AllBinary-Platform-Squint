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
;; package org.allbinary.business.context.modules.storefront.statistics

(ns RealTimeStoreFrontStatistics (:require-macros [JR]))

(JR/register 'RealTimeStoreFrontStatistics nil '[StoreFrontStatisticsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :storeFrontAdvertisementsStatisticsInterface nil)
  (JR/fdefault this :storeFrontUsersStatisticsInterface nil)
  (JR/fdefault this :storeFrontInventoryStatisticsInterface nil)
  (JR/fdefault this :storeFrontOrderHistoryStatisticsInterface nil)
  this)

    
(defn jinit_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface)]
    nil (jinitfields this)
        (JR/fset this :storeFrontAdvertisementsStatisticsInterface (StoreFrontAdvertisementsStatistics/jnew_1 @l_storeFrontInterface))
        (JR/fset this :storeFrontUsersStatisticsInterface (StoreFrontUsersStatistics/jnew_1 @l_storeFrontInterface))
        (JR/fset this :storeFrontInventoryStatisticsInterface (StoreFrontInventoryStatistics/jnew_1 @l_storeFrontInterface))
        (JR/fset this :storeFrontOrderHistoryStatisticsInterface (StoreFrontOrdersHistoryStatistics/jnew_1 @l_storeFrontInterface)))
  this)

(defn jnew_1 [p_storeFrontInterface ]
  (let [o (JR/alloc 'RealTimeStoreFrontStatistics)] (jinit_1 o p_storeFrontInterface) o))

    
(defn jm_getAdvertisements_0 [this]
  (let []
        (JR/fget this :storeFrontAdvertisementsStatisticsInterface)))

    
(defn jm_getUsers_0 [this]
  (let []
        (JR/fget this :storeFrontUsersStatisticsInterface)))

    
(defn jm_getInventory_0 [this]
  (let []
        (JR/fget this :storeFrontInventoryStatisticsInterface)))

    
(defn jm_getOrders_0 [this]
  (let []
        (JR/fget this :storeFrontOrderHistoryStatisticsInterface)))



