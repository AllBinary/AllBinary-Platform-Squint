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
;; package org.allbinary.thread

;;This is mainly for network communications.
(ns ImageThreadPool (:require-macros [JR]))

(JR/register 'ImageThreadPool 'ThreadPool '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageThreadPool/jnew_3 "ImageLoader" 1 (JR/sget 'ThreadPool "NORMAL_PRIORITY")))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageThreadPool/jstatic_instance)))

    
(defn jinit_3 [this p_poolName p_numThreads p_priority]
  (let [ l_poolName (volatile! p_poolName) l_numThreads (volatile! p_numThreads) l_priority (volatile! p_priority)]
        (ThreadPool/jinit_3 this @l_poolName @l_numThreads @l_priority) (jinitfields this))
  this)

(defn jnew_3 [p_poolName p_numThreads p_priority ]
  (let [o (JR/alloc 'ImageThreadPool)] (jinit_3 o p_poolName p_numThreads p_priority) o))

    
(defn jm_runTask_1 [this p_task]
  (JR/locking this (let [ l_task (volatile! p_task)]
        (JR/invoke-super 'ThreadPool this :jm_runTask_1 @l_task))))
(JR/signature 'ImageThreadPool :jm_runTask_1 "Ljava/lang/Runnable;" 'jm_runTask_1)

    
(defn jm_startTask_1 [this p_task]
  (let [ l_task (volatile! p_task)]
        nil))
(JR/signature 'ImageThreadPool :jm_startTask_1 "Ljava/lang/Runnable;" 'jm_startTask_1)

    
(defn jm_completedTask_1 [this p_task]
  (let [ l_task (volatile! p_task)]
        nil))
(JR/signature 'ImageThreadPool :jm_completedTask_1 "Ljava/lang/Runnable;" 'jm_completedTask_1)



