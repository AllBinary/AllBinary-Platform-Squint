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

(ns JvmStatistics (:require-macros [JR]))

(JR/register 'JvmStatistics nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :runtime nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :runtime (java.lang.Runtime/getRuntime)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'JvmStatistics)] (jinit_0 o) o))

    
(defn jm_getFreeMemoryBytes_0 [this]
  (let []
        (JR/invoke (JR/fget this :runtime) :jm_freeMemory_0)))

    
(defn jm_getFreeMemoryKilobytes_0 [this]
  (let []
        (JR/ldiv (JR/invoke this :jm_getFreeMemoryBytes_0) 1024)))

    
(defn jm_getFreeMemoryMegabytes_0 [this]
  (let []
        (JR/ldiv (JR/invoke this :jm_getFreeMemoryKilobytes_0) 1024)))

    
(defn jm_getMaxMemoryBytes_0 [this]
  (let []
        (JR/invoke (JR/fget this :runtime) :jm_maxMemory_0)))

    
(defn jm_getMaxMemoryKilobytes_0 [this]
  (let []
        (JR/ldiv (JR/invoke this :jm_getMaxMemoryBytes_0) 1024)))

    
(defn jm_getMaxMemoryMegabytes_0 [this]
  (let []
        (JR/ldiv (JR/invoke this :jm_getMaxMemoryKilobytes_0) 1024)))

    
(defn jm_getTotalMemoryBytes_0 [this]
  (let []
        (JR/invoke (JR/fget this :runtime) :jm_totalMemory_0)))

    
(defn jm_getTotalMemoryKilobytes_0 [this]
  (let []
        (JR/ldiv (JR/invoke this :jm_getTotalMemoryBytes_0) 1024)))

    
(defn jm_getTotalMemoryMegabytes_0 [this]
  (let []
        (JR/ldiv (JR/invoke this :jm_getTotalMemoryKilobytes_0) 1024)))

    
(defn jm_getFreeMemoryBytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getFreeMemoryBytes_0))))

    
(defn jm_getFreeMemoryKilobytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getFreeMemoryKilobytes_0))))

    
(defn jm_getFreeMemoryMegabytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getFreeMemoryMegabytes_0))))

    
(defn jm_getMaxMemoryBytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getMaxMemoryBytes_0))))

    
(defn jm_getMaxMemoryKilobytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getMaxMemoryKilobytes_0))))

    
(defn jm_getMaxMemoryMegabytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getMaxMemoryMegabytes_0))))

    
(defn jm_getTotalMemoryBytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getTotalMemoryBytes_0))))

    
(defn jm_getTotalMemoryKilobytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getTotalMemoryKilobytes_0))))

    
(defn jm_getTotalMemoryMegabytesLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getTotalMemoryMegabytes_0))))

    
(defn jm_getFreeMemoryBytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getFreeMemoryBytesLong_0))))

    
(defn jm_getFreeMemoryKilobytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getFreeMemoryKilobytesLong_0))))

    
(defn jm_getFreeMemoryMegabytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getFreeMemoryMegabytesLong_0))))

    
(defn jm_getMaxMemoryBytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getMaxMemoryBytesLong_0))))

    
(defn jm_getMaxMemoryKilobytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getMaxMemoryKilobytesLong_0))))

    
(defn jm_getMaxMemoryMegabytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getMaxMemoryMegabytesLong_0))))

    
(defn jm_getTotalMemoryBytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getTotalMemoryBytesLong_0))))

    
(defn jm_getTotalMemoryKilobytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getTotalMemoryKilobytesLong_0))))

    
(defn jm_getTotalMemoryMegabytesString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getTotalMemoryMegabytesLong_0))))

    
(defn jm_getNumberOfThreads_0 [this]
  (let []
        (java.lang.Thread/activeCount)))

    
(defn jm_getNumberOfThreadsLong_0 [this]
  (let []
        (long (JR/invoke this :jm_getNumberOfThreads_0))))

    
(defn jm_getNumberOfThreadsString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke this :jm_getNumberOfThreadsLong_0))))

    
(defn jm_collectGarbage_0 [this]
  (let []
        (JR/invoke (JR/fget this :runtime) :jm_gc_0)))



