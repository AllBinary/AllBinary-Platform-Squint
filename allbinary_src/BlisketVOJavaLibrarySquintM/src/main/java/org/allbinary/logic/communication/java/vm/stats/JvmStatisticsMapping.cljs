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
;; package org.allbinary.logic.communication.java.vm.stats

(ns JvmStatisticsMapping (:require-macros [JR]))

(JR/register 'JvmStatisticsMapping 'JvmStatistics '[TableMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        (JvmStatistics/jinit_0 this) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'JvmStatisticsMapping)] (jinit_0 o) o))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "FREE_MEMORY_BYTES") (JR/invoke this :jm_getFreeMemoryBytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "FREE_MEMORY_KILOBYTES") (JR/invoke this :jm_getFreeMemoryKilobytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "FREE_MEMORY_MEGABYTES") (JR/invoke this :jm_getFreeMemoryMegabytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "MAX_MEMORY_BYTES") (JR/invoke this :jm_getMaxMemoryBytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "MAX_MEMORY_KILOBYTES") (JR/invoke this :jm_getMaxMemoryKilobytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "MAX_MEMORY_MEGABYTES") (JR/invoke this :jm_getMaxMemoryMegabytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "NUMBER_OF_THREADS") (JR/invoke this :jm_getNumberOfThreadsString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "TOTAL_MEMORY_BYTES") (JR/invoke this :jm_getTotalMemoryBytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "TOTAL_MEMORY_KILOBYTES") (JR/invoke this :jm_getTotalMemoryKilobytesString_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'JvmStatisticsData "TOTAL_MEMORY_MEGABYTES") (JR/invoke this :jm_getTotalMemoryMegabytesString_0))
        @l_hashMap))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/sget 'JvmStatisticsData "NAME")))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getFreeMemoryBytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getFreeMemoryKilobytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getFreeMemoryMegabytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getMaxMemoryBytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getMaxMemoryKilobytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getMaxMemoryMegabytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getNumberOfThreadsString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getTotalMemoryBytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getTotalMemoryKilobytesString_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getTotalMemoryMegabytesString_0))
        @l_vector))



