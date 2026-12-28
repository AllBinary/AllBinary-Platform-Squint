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

(ns ThreadPool (:require-macros [JR]))

(JR/register 'ThreadPool nil '[])

(def jsv_NORMAL_PRIORITY (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NORMAL_PRIORITY [] (JR/ensure-init jclinit-state jclinit) @jsv_NORMAL_PRIORITY)
(defn jstatic_set_NORMAL_PRIORITY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NORMAL_PRIORITY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NORMAL_PRIORITY 5)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :NULL_RUNNABLE nil)
  (JR/fdefault this :threadPoolStrings nil)
  (JR/fdefault this :threadObjectUtil nil)
  (JR/fdefault this :isAlive false)
  (JR/fdefault this :taskQueue nil)
  (JR/fdefault this :numThreads 0)
  (JR/fdefault this :runningTask false)
  (JR/fdefault this :currentPriorityRunnable nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :NULL_RUNNABLE (JR/scall 'NullRunnable :jm_getInstance_0))
    (JR/fset this :threadPoolStrings (JR/scall 'ThreadPoolStrings :jm_getInstance_0))
    (JR/fset this :threadObjectUtil (JR/scall 'ThreadObjectUtil :jm_getInstance_0))
    (JR/fset this :taskQueue (BasicArrayListD/jnew_0))
    (JR/fset this :currentPriorityRunnable (JR/fget (JR/fget this :threadObjectUtil) :NULL_PRIORITY_RUNNABLE))
  this)

    
(defn jinit_3 [this p_poolName p_numThreads p_priority]
  (let [ l_poolName p_poolName l_numThreads p_numThreads l_priority p_priority]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_3 [p_poolName p_numThreads p_priority ]
  (let [o (JR/alloc 'ThreadPool)] (jinit_3 o p_poolName p_numThreads p_priority) o))

    
(defn jm_runAPriorityTask_0 [this]
  (let [ l_runnable (volatile! nil)](JR/method
        (if (not (JR/invoke (JR/fget this :currentPriorityRunnable) :jm_isDone_0))
            (do
            (JR/invoke (JR/fget this :currentPriorityRunnable) :jm_run_0))
            (do
            (vreset! l_runnable (JR/invoke this :jm_getTask_0))
            (if (JR/eq @l_runnable (JR/fget this :NULL_RUNNABLE))
                (do
                (JR/jreturn)))
            (JR/fset this :currentPriorityRunnable @l_runnable)
            (if (not (JR/eq (JR/fget this :currentPriorityRunnable) (JR/fget (JR/fget this :threadObjectUtil) :NULL_PRIORITY_RUNNABLE)))
                (do
                (JR/invoke (JR/fget this :currentPriorityRunnable) :jm_reset_0)
                (JR/invoke (JR/fget this :currentPriorityRunnable) :jm_run_0))))))))

    
(defn jm_runATask_0 [this]
  (let [ l_runnable (volatile! nil)]
        (vreset! l_runnable (JR/invoke this :jm_getTask_0))
        (if (some? @l_runnable)
            (do
            (JR/invoke @l_runnable :jm_run_0)))))

    
(defn jm_init_0 [this]
  (let []
        (if (not (JR/fget this :isAlive))
            (do
            (JR/fset this :isAlive true)
            (JR/fset this :taskQueue (BasicArrayListD/jnew_0))))))

    
(defn jm_runTaskWithPriority_1 [this p_task]
  (let [ l_task p_task l_size (volatile! nil) l_runnable (volatile! nil) l_lowerPriorityRunnable (volatile! nil) l_index (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/fget this :isAlive))
                (do
                (JR/invoke this :jm_init_0)))
            (if (some? l_task)
                (do
                (vreset! l_size (JR/invoke (JR/fget this :taskQueue) :jm_size_0))
                (vreset! l_runnable nil)
                (vreset! l_lowerPriorityRunnable (JR/fget (JR/fget this :threadObjectUtil) :NULL_PRIORITY_RUNNABLE))
                (do (vreset! l_index 0)
                    (JR/jfor true false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_runnable (JR/invoke (JR/fget this :taskQueue) :jm_get_1 @l_index))
                    (if (> (JR/invoke @l_runnable :jm_getPriority_0) (JR/invoke l_task :jm_getPriority_0))
                        (do
                        (vreset! l_lowerPriorityRunnable @l_runnable)
                        (JR/jbreak)))))
                (if (JR/eq @l_lowerPriorityRunnable (JR/fget (JR/fget this :threadObjectUtil) :NULL_PRIORITY_RUNNABLE))
                    (do
                    (JR/invoke (JR/fget this :taskQueue) :jm_add_1 l_task))
                    (do
                    (vreset! l_index (JR/invoke (JR/fget this :taskQueue) :jm_indexOf_1 @l_lowerPriorityRunnable))
                    (JR/invoke (JR/fget this :taskQueue) :jm_addAt_2 @l_index l_task))))))))
(JR/signature 'ThreadPool :jm_runTaskWithPriority_1 "Lorg/allbinary/thread/PriorityRunnable;" 'jm_runTaskWithPriority_1)

    
(defn jm_runTask_1 [this p_task]
  (let [ l_task p_task]
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/fget this :isAlive))
                (do
                (JR/invoke this :jm_init_0)))
            (if (some? l_task)
                (do
                (JR/invoke (JR/fget this :taskQueue) :jm_add_1 l_task))))))
(JR/signature 'ThreadPool :jm_runTask_1 "Ljava/lang/Runnable;" 'jm_runTask_1)

    
(defn jm_getTask_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (JR/invoke (JR/fget this :taskQueue) :jm_isEmpty_0)
                (do
                (JR/jreturn (JR/fget this :NULL_RUNNABLE))))
            (JR/jreturn (JR/invoke (JR/fget this :taskQueue) :jm_removeAt_1 0))))))

    
(defn jm_clear_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :taskQueue) :jm_clear_0))))

    
(defn jm_close_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (if (JR/fget this :isAlive)
                (do
                (JR/fset this :isAlive false)
                (JR/invoke (JR/fget this :taskQueue) :jm_clear_0)
                (JR/fset this :currentPriorityRunnable (JR/fget (JR/fget this :threadObjectUtil) :NULL_PRIORITY_RUNNABLE)))))))

    
(defn jm_join_0 [this]
  (let []
        (JR/fset this :isAlive false)
        (JR/invoke (JR/fget this :taskQueue) :jm_clear_0)
        (JR/fset this :currentPriorityRunnable (JR/fget (JR/fget this :threadObjectUtil) :NULL_PRIORITY_RUNNABLE))))

    
(defn jm_isBusy_0 [this]
  (let [](JR/method
        (if (not (JR/fget this :isAlive))
            (do
            (JR/jreturn false)))
        (if (> (JR/invoke (JR/fget this :taskQueue) :jm_size_0) 0)
            (do
            (JR/jreturn true)))
        (if (JR/fget this :runningTask)
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_threadStarted_0 [this]
  (let []
        nil))

    
(defn jm_threadStopped_0 [this]
  (let []
        (if (== (JR/fget this :numThreads) 1)
            (do
            (JR/fset this :isAlive false)
            (JR/invoke (JR/fget this :taskQueue) :jm_clear_0)
            (JR/fset this :currentPriorityRunnable (JR/fget (JR/fget this :threadObjectUtil) :NULL_PRIORITY_RUNNABLE))))))

    
(defn jm_startTask_1 [this p_task]
  (let [ l_task p_task]
        nil))
(JR/signature 'ThreadPool :jm_startTask_1 "Ljava/lang/Runnable;" 'jm_startTask_1)

    
(defn jm_completedTask_1 [this p_task]
  (let [ l_task p_task]
        nil))
(JR/signature 'ThreadPool :jm_completedTask_1 "Ljava/lang/Runnable;" 'jm_completedTask_1)



