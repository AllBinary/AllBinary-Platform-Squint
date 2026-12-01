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
;; package org.allbinary.debug

(ns AndroidDebug (:require-macros [JR]))

(JR/register 'AndroidDebug nil '[DebugInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :startTime 0)
  (JR/fdefault this :running false)
  (JR/fdefault this :bufferSize 0)
    (JR/fset this :startTime java.lang.Long/MAX_VALUE)
    (JR/fset this :running false)
    (JR/fset this :bufferSize (JR/imul (JR/imul 32 1024) 1024))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidDebug)] (jinit_0 o) o))

    
(defn jm_start_0 [this]
  (let []
        (JR/invoke this :jm_setStartTime_1 (java.lang.System/currentTimeMillis))
        (JR/scall 'Debug :jm_startMethodTracing_2 "trace" (JR/fget this :bufferSize))
        (JR/invoke this :jm_setRunning_1 true)))

    
(defn jm_stop_0 [this]
  (let []
        (JR/fset this :startTime java.lang.Long/MAX_VALUE)
        (JR/scall 'Debug :jm_stopMethodTracing_0)
        (JR/invoke this :jm_setRunning_1 false)))

    
(defn jm_getMaxTime_0 [this]
  (let []
        120000))

    
(defn jm_setStartTime_1 [this p_startTime]
  (let [ l_startTime (volatile! p_startTime)]
        (JR/fset this :startTime @l_startTime)))
(JR/signature 'AndroidDebug :jm_setStartTime_1 "J" 'jm_setStartTime_1)

    
(defn jm_getStartTime_0 [this]
  (let []
        (JR/fget this :startTime)))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running (volatile! p_running)]
        (JR/fset this :running @l_running)))
(JR/signature 'AndroidDebug :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_isRunning_0 [this]
  (let []
        (JR/fget this :running)))



