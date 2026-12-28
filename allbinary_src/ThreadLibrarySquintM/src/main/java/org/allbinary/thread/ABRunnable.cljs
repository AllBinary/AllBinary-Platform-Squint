;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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

(ns ABRunnable (:require-macros [JR]))

(JR/register 'ABRunnable nil '[RunnableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :running false)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :running false)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ABRunnable)] (jinit_0 o) o))

    
(defn jm_setThread_1 [this p_thread]
  (let [ l_thread p_thread]
        nil))
(JR/signature 'ABRunnable :jm_setThread_1 "Ljava/lang/Thread;" 'jm_setThread_1)

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :running))))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :running l_running))))
(JR/signature 'ABRunnable :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_run_0 [this]
  (let []
        nil))

    
(defn jm_getType_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))



