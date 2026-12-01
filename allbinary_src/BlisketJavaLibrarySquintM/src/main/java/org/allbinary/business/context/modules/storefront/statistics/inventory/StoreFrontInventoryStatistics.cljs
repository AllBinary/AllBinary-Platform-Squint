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
;; package org.allbinary.business.context.modules.storefront.statistics.inventory

(ns StoreFrontInventoryStatistics (:require-macros [JR]))

(JR/register 'StoreFrontInventoryStatistics nil '[StoreFrontInventoryStatisticsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :totalNumberOfItems 0)
  (JR/fdefault this :totalInventorySaleValueMoney nil)
  this)

    
(defn jinit_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_inventoryEntityInterface (volatile! nil) l_itemVector (volatile! nil) l_size (volatile! nil) l_itemInterface (volatile! nil) l_numberInStock (volatile! nil) l_itemPriceMoney (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :totalInventorySaleValueMoney (Money/jnew_0))
        (vreset! l_inventoryEntityInterface (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
        (vreset! l_itemVector (JR/invoke @l_inventoryEntityInterface :jm_getItems_1 @l_storeFrontInterface))
        (vreset! l_size (JR/invoke @l_itemVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_itemInterface (JR/invoke @l_itemVector :jm_get_1 @l_index))
            (vreset! l_numberInStock (JR/invoke (JR/s (JR/invoke @l_itemInterface :jm_getNumber_0)) :jm_intValue_0))
            (JR/fset this :totalNumberOfItems (JR/unchecked-add (JR/fget this :totalNumberOfItems) @l_numberInStock))
            (vreset! l_itemPriceMoney (JR/invoke @l_itemInterface :jm_getPrice_0))
            (JR/invoke @l_itemPriceMoney :jm_multiply_1 @l_numberInStock)
            (JR/invoke (JR/fget this :totalInventorySaleValueMoney) :jm_add_1 (JR/to-string-of @l_itemPriceMoney)))))
  this)

(defn jnew_1 [p_storeFrontInterface ]
  (let [o (JR/alloc 'StoreFrontInventoryStatistics)] (jinit_1 o p_storeFrontInterface) o))

    
(defn jm_getNumber_0 [this]
  (let []
        (long (JR/fget this :totalNumberOfItems))))

    
(defn jm_getTotal_0 [this]
  (let []
        (JR/fget this :totalInventorySaleValueMoney)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontInventoryStatisticsData :jm_getInstance_0) :NUMBEROFITEMS) (JR/to-string-of (JR/invoke this :jm_getNumber_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontInventoryStatisticsData :jm_getInstance_0) :TOTALVALUE) (JR/to-string-of (JR/invoke this :jm_getTotal_0)))
        @l_hashMap))

    
(defn jm_toVector_0 [this]
  (let []
        nil))

    
(defn jm_getKey_0 [this]
  (let []
        nil))



