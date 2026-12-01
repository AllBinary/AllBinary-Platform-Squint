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

(ns JvmStatisticsData (:require-macros [JR]))

(JR/register 'JvmStatisticsData nil '[])

(def jsv_JVM_STATISTICS (atom nil))
(def jsv_NAME (atom nil))
(def jsv_TOTAL_MEMORY_BYTES (atom nil))
(def jsv_TOTAL_MEMORY_KILOBYTES (atom nil))
(def jsv_TOTAL_MEMORY_MEGABYTES (atom nil))
(def jsv_FREE_MEMORY_BYTES (atom nil))
(def jsv_FREE_MEMORY_KILOBYTES (atom nil))
(def jsv_FREE_MEMORY_MEGABYTES (atom nil))
(def jsv_MAX_MEMORY_BYTES (atom nil))
(def jsv_MAX_MEMORY_KILOBYTES (atom nil))
(def jsv_MAX_MEMORY_MEGABYTES (atom nil))
(def jsv_NUMBER_OF_THREADS (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_JVM_STATISTICS [] (JR/ensure-init jclinit-state jclinit) @jsv_JVM_STATISTICS)
(defn jstatic_set_JVM_STATISTICS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_JVM_STATISTICS v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_TOTAL_MEMORY_BYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTAL_MEMORY_BYTES)
(defn jstatic_set_TOTAL_MEMORY_BYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTAL_MEMORY_BYTES v))
(defn jstatic_TOTAL_MEMORY_KILOBYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTAL_MEMORY_KILOBYTES)
(defn jstatic_set_TOTAL_MEMORY_KILOBYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTAL_MEMORY_KILOBYTES v))
(defn jstatic_TOTAL_MEMORY_MEGABYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTAL_MEMORY_MEGABYTES)
(defn jstatic_set_TOTAL_MEMORY_MEGABYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTAL_MEMORY_MEGABYTES v))
(defn jstatic_FREE_MEMORY_BYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_FREE_MEMORY_BYTES)
(defn jstatic_set_FREE_MEMORY_BYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FREE_MEMORY_BYTES v))
(defn jstatic_FREE_MEMORY_KILOBYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_FREE_MEMORY_KILOBYTES)
(defn jstatic_set_FREE_MEMORY_KILOBYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FREE_MEMORY_KILOBYTES v))
(defn jstatic_FREE_MEMORY_MEGABYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_FREE_MEMORY_MEGABYTES)
(defn jstatic_set_FREE_MEMORY_MEGABYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FREE_MEMORY_MEGABYTES v))
(defn jstatic_MAX_MEMORY_BYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_MEMORY_BYTES)
(defn jstatic_set_MAX_MEMORY_BYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_MEMORY_BYTES v))
(defn jstatic_MAX_MEMORY_KILOBYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_MEMORY_KILOBYTES)
(defn jstatic_set_MAX_MEMORY_KILOBYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_MEMORY_KILOBYTES v))
(defn jstatic_MAX_MEMORY_MEGABYTES [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_MEMORY_MEGABYTES)
(defn jstatic_set_MAX_MEMORY_MEGABYTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_MEMORY_MEGABYTES v))
(defn jstatic_NUMBER_OF_THREADS [] (JR/ensure-init jclinit-state jclinit) @jsv_NUMBER_OF_THREADS)
(defn jstatic_set_NUMBER_OF_THREADS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NUMBER_OF_THREADS v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_JVM_STATISTICS "JVM_STATISTICS_")
    (reset! jsv_NAME (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "NAME")))
    (reset! jsv_TOTAL_MEMORY_BYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "TOTAL_MEMORY_BYTES")))
    (reset! jsv_TOTAL_MEMORY_KILOBYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "TOTAL_MEMORY_KILOBYTES")))
    (reset! jsv_TOTAL_MEMORY_MEGABYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "TOTAL_MEMORY_MEGABYTES")))
    (reset! jsv_FREE_MEMORY_BYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "FREE_MEMORY_BYTES")))
    (reset! jsv_FREE_MEMORY_KILOBYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "FREE_MEMORY_KILOBYTES")))
    (reset! jsv_FREE_MEMORY_MEGABYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "FREE_MEMORY_MEGABYTES")))
    (reset! jsv_MAX_MEMORY_BYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "MAX_MEMORY_BYTES")))
    (reset! jsv_MAX_MEMORY_KILOBYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "MAX_MEMORY_KILOBYTES")))
    (reset! jsv_MAX_MEMORY_MEGABYTES (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "MAX_MEMORY_MEGABYTES")))
    (reset! jsv_NUMBER_OF_THREADS (str (JR/s (JvmStatisticsData/jstatic_JVM_STATISTICS)) (JR/s "NUMBER_OF_THREADS")))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        nil (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'JvmStatisticsData)] (jinit_0 o) o))



