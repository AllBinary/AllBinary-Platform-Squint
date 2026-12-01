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
;; package org.allbinary.business.context.modules.storefront.statistics.advertisements

(ns StoreFrontAdvertisementsStatistics (:require-macros [JR]))

(JR/register 'StoreFrontAdvertisementsStatistics nil '[StoreFrontAdvertisementsStatisticsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_storeFrontInterface ]
  (let [o (JR/alloc 'StoreFrontAdvertisementsStatistics)] (jinit_1 o p_storeFrontInterface) o))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        @l_hashMap))

    
(defn jm_toVector_0 [this]
  (let []
        nil))

    
(defn jm_getKey_0 [this]
  (let []
        nil))



