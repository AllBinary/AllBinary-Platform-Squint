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
;; package org.allbinary.canvas

(ns ProfilingRefreshHelper (:require-macros [JR]))

(JR/register 'ProfilingRefreshHelper 'AndroidGameStatistics '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ProfilingRefreshHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :firstTime false)
  (JR/fdefault this :bestFrameProcessingTime 0)
  (JR/fdefault this :worstFrameProcessingTime 0)
  (JR/fdefault this :frameProcessingTimeElapsed 0)
    (JR/fset this :firstTime true)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ProfilingRefreshHelper/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (AndroidGameStatistics/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ProfilingRefreshHelper)] (jinit_0 o) o))

    
(defn jm_initView_1 [this p_view]
  (let [ l_view (volatile! p_view)]
        (JR/invoke-super 'AndroidGameStatistics this :jm_initView_1 @l_view)
        (JR/fset this :frameProcessingTimeElapsed (JR/invoke (JR/invoke this :jm_getTimeDelayHelper_0) :jm_getStartTime_0))
        (JR/fset this :bestFrameProcessingTime java.lang.Integer/MAX_VALUE)
        (JR/fset this :worstFrameProcessingTime 0)))
(JR/signature 'ProfilingRefreshHelper :jm_initView_1 "Landroid/view/View;" 'jm_initView_1)

    
(defn jm_nextFrame_0 [this]
  (let []
        (JR/fset this :frameProcessingTimeElapsed (JR/unchecked-subtract (java.lang.System/currentTimeMillis) (JR/fget this :frameProcessingTimeElapsed)))
        (if (not= (JR/fget this :firstTime) true)
            (do
            (if (> (JR/fget this :frameProcessingTimeElapsed) (JR/fget this :worstFrameProcessingTime))
                (do
                (JR/fset this :worstFrameProcessingTime (JR/i32 (JR/fget this :frameProcessingTimeElapsed)))))
            (if (< (JR/fget this :frameProcessingTimeElapsed) (JR/fget this :bestFrameProcessingTime))
                (do
                (JR/fset this :bestFrameProcessingTime (JR/i32 (JR/fget this :frameProcessingTimeElapsed))))))
            (do
            (JR/fset this :firstTime false)))
        (JR/invoke-super 'AndroidGameStatistics this :jm_nextFrame_0)))

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke-super 'AndroidGameStatistics this :jm_toString_0)) :jm_append_1 " Worst: ") :jm_appendint_1 (JR/fget this :worstFrameProcessingTime)) :jm_append_1 " Best: ") :jm_appendint_1 (JR/fget this :bestFrameProcessingTime)))))



