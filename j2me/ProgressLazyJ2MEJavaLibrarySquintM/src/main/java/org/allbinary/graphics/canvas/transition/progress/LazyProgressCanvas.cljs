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
;; package org.allbinary.graphics.canvas.transition.progress

(ns LazyProgressCanvas (:require-macros [JR]))

(JR/register 'LazyProgressCanvas 'ProgressCanvas '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_3 [this p_title p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_title (volatile! p_title) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
        (ProgressCanvas/jinit_3 this @l_title @l_backgroundBasicColor @l_foregroundBasicColor) (jinitfields this))
  this)

(defn jnew_3 [p_title p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'LazyProgressCanvas)] (jinit_3 o p_title p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_start_0 [this]
  (let []
        (JR/invoke-super 'ProgressCanvas this :jm_start_0)
        (JR/fset this :hasPainted false)))

    
(defn jm_end_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :END_METHOD_NAME))
            (JR/invoke this :jm_endActual_0)
            (JR/fset this :paintable (JR/fget this :GAUGE_PAINTABLE))
            (JR/invoke (JR/scall 'ImageCacheFactory :jm_getInstance_0) :jm_runTask_0)
            (JR/invoke (JR/scall 'ImageCacheFactory :jm_getInstance_0) :jm_progressEnded_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :END_METHOD_NAME))) :else (throw jt)))))))

    
(defn jm_inGame_0 [this]
  (let []
        (JR/fset this :inGameProcessor (JR/scall 'Processor :jm_getInstance_0))))

    
(defn jm_endFromInitialLazyLoadingComplete_0 [this]
  (let []
        (JR/invoke-super 'ProgressCanvas this :jm_endFromInitialLazyLoadingComplete_0)
        (JR/fset this :paintable (JR/scall 'NullPaintable :jm_getInstance_0))))

    
(defn jm_endIfPaintedSinceStart_0 [this]
  (let []
        (if (and (JR/eq (JR/fget this :paintable) (JR/fget this :GAUGE_PAINTABLE)) (JR/fget this :hasPainted))
            (do
            (JR/invoke this :jm_endFromInitialLazyLoadingComplete_0)))))



