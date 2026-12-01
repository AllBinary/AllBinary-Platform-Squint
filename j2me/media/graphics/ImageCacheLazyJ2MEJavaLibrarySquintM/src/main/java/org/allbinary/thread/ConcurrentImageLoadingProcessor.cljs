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

(ns ConcurrentImageLoadingProcessor (:require-macros [JR]))

(JR/register 'ConcurrentImageLoadingProcessor 'BaseImageLoadingProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :runnable nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_imageCache]
  (let [ l_imageCache (volatile! p_imageCache)]
    (BaseImageLoadingProcessor/jinit_0 this) (jinitfields this)
        (JR/fset this :runnable (ConcurrentImageLoadingProcessor_ImageCacheRunnable/jnew_1 this @l_imageCache)))
  this)

(defn jnew_1 [p_imageCache ]
  (let [o (JR/alloc 'ConcurrentImageLoadingProcessor)] (jinit_1 o p_imageCache) o))

    
(defn jm_runTask_0 [this]
  (let []
        (if (not (JR/invoke (JR/fget this :runnable) :jm_isRunning_0))
            (do
            (JR/invoke (JR/scall 'ImageThreadPool :jm_getInstance_0) :jm_runTask_1 (JR/fget this :runnable))))))


(ns ConcurrentImageLoadingProcessor_ImageCacheRunnable (:require-macros [JR]))

(JR/register 'ConcurrentImageLoadingProcessor_ImageCacheRunnable 'ABRunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageCache nil)
  this)

        
(defn jinit_1 [this p_imageCache]
  (let [ l_imageCache (volatile! p_imageCache)]
    (ABRunnable/jinit_0 this) (jinitfields this)
            (JR/fset this :imageCache @l_imageCache))
  this)

(defn jnew_1 [jouter p_imageCache ]
  (let [o (JR/alloc 'ConcurrentImageLoadingProcessor_ImageCacheRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_imageCache) o))

        
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_progressCanvas (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (try (do
                (JR/invoke this :jm_setRunning_1 true)
                (JR/invoke (JR/fget this :imageCache) :jm_waitForLoadNow_0)
                (JR/invoke (JR/fget this :imageCache) :jm_loadImages_0)
                (JR/invoke (JR/fget this :imageCache) :jm_loadRemainingAnimations_0)
                (JR/invoke this :jm_setRunning_1 false)
                (vreset! l_progressCanvas (JR/scall 'ProgressCanvasFactory :jm_getInstance_0))
                (if (not (JR/fget @l_progressCanvas :inProgress))
                    (do
                    (JR/invoke @l_progressCanvas :jm_endFromInitialLazyLoadingComplete_0))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke this :jm_setRunning_1 false)
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)) :else (throw jt)))))))



