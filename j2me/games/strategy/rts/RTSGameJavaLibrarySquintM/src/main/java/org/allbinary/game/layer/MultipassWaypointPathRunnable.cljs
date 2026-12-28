;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.layer

(ns MultipassWaypointPathRunnable (:require-macros [JR]))

(JR/register 'MultipassWaypointPathRunnable 'WaypointPathRunnableBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicArrayListUtil nil)
  (JR/fdefault this :multipassState nil)
  (JR/fdefault this :done false)
  (JR/fdefault this :list nil)
  (JR/fdefault this :pathFindingInfo nil)
  (JR/fdefault this :FIRST_RUNNABLE nil)
  (JR/fdefault this :SECOND_RUNNABLE nil)
  (JR/fdefault this :END_RUNNABLE nil)
  (JR/fdefault this :ALREADY_ENDED_RUNNABLE nil)
  (JR/fdefault this :currentPassRunnable nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
    (JR/fset this :multipassState (MultipassState/jnew_0))
    (JR/fset this :done false)
    (JR/fset this :list (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0))
    (JR/fset this :pathFindingInfo (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    (JR/fset this :FIRST_RUNNABLE (MultipassWaypointPathRunnable_FirstRunnable/jnew_1 this this))
    (JR/fset this :SECOND_RUNNABLE (MultipassWaypointPathRunnable_SecondRunnable/jnew_1 this this))
    (JR/fset this :END_RUNNABLE (MultipassWaypointPathRunnable_EndRunnable/jnew_1 this this))
    (JR/fset this :ALREADY_ENDED_RUNNABLE (let [ jthis (JR/anon 'ARunnable this {
        :jm_run_0 (fn [jthis] (let []
            (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))} [])] jthis))
    (JR/fset this :currentPassRunnable (JR/fget this :FIRST_RUNNABLE))
  this)

    
(defn jinit_0 [this]
  (let []
    (WaypointPathRunnableBase/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MultipassWaypointPathRunnable)] (jinit_0 o) o))

    
(defn jm_setRunning_1 [this p_isRunning]
  (let [ l_isRunning p_isRunning]
        (JR/fset this :runningP l_isRunning)
        (if (JR/fget this :runningP)
            (do
            (JR/invoke this :jm_reset_0)
            (JR/fset this :done false)))))
(JR/signature 'MultipassWaypointPathRunnable :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (JR/invoke (JR/fget this :currentPassRunnable) :jm_run_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)
            (JR/invoke this :jm_setRunning_1 false)) :else (throw jt)))))))

    
(defn jm_reset2_0 [this]
  (let []
        (JR/fset (JR/fget this :multipassState) :step 0)
        (JR/fset (JR/fget this :multipassState) :iteration 0)
        (JR/fset (JR/fget this :multipassState) :iteration2 0)
        (JR/fset this :pathFindingInfo (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))

    
(defn jm_finish_0 [this]
  (let []
        (MultipassWaypointPathRunnable/jm_reset2_0 this)
        (JR/fset this :currentPassRunnable (JR/fget this :ALREADY_ENDED_RUNNABLE))
        (JR/fset this :done true)))

    
(defn jm_isDone_0 [this]
  (let []
        (JR/fget this :done)))

    
(defn jm_reset_0 [this]
  (let []
        (MultipassWaypointPathRunnable/jm_reset2_0 this)
        (JR/fset this :currentPassRunnable (JR/fget this :FIRST_RUNNABLE))
        (JR/fset this :done false)))

    
(defn jm_processFirstRunnable_0 [this]
  (let [ l_geographicMapCellPosition (volatile! nil) l_localPathFindingInfo (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/invoke (JR/fget this :pathFindingLayer) :jm_getWaypointRunnableLogHelper_0) :jm_start_1 (JR/fget this :pathFindingLayer))
            (MultipassWaypointPathRunnable/jm_reset2_0 this)
            (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :pathFindingLayer) :jm_getCurrentGeographicMapCellPosition_0))
            (if (nil? @l_geographicMapCellPosition)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Should never be running here"))))
            (JR/fset this :pathFindingInfo (JR/invoke (JR/invoke (JR/invoke (JR/fget this :targetPathFindingLayer) :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_getPathFindingInfo_1 @l_geographicMapCellPosition))
            (vreset! l_localPathFindingInfo (JR/fget this :pathFindingInfo))
            (JR/fset this :list (JR/invoke (JR/invoke (JR/invoke (JR/fget this :targetPathFindingLayer) :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_getPathsList_3 @l_geographicMapCellPosition @l_localPathFindingInfo (JR/fget this :multipassState)))
            (if (not (JR/eq (JR/fget this :list) (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0)))
                (do
                (JR/invoke (JR/fget this :END_RUNNABLE) :jm_run_0))
                (do
                (JR/fset this :currentPassRunnable (JR/fget this :SECOND_RUNNABLE)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)
            (JR/invoke this :jm_setRunning_1 false)
            (MultipassWaypointPathRunnable/jm_finish_0 this)) :else (throw jt)))))))

    
(defn jm_processSecondRunnable_0 [this]
  (let [ l_geographicMapCellPosition (volatile! nil) l_localPathFindingInfo (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :pathFindingLayer) :jm_getCurrentGeographicMapCellPosition_0))
            (vreset! l_localPathFindingInfo (JR/fget this :pathFindingInfo))
            (JR/fset this :list (JR/invoke (JR/invoke (JR/invoke (JR/fget this :targetPathFindingLayer) :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_getPathsList_3 @l_geographicMapCellPosition @l_localPathFindingInfo (JR/fget this :multipassState)))
            (if (not (JR/eq (JR/fget this :list) (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getImmutableInstance_0)))
                (do
                (JR/invoke (JR/fget this :END_RUNNABLE) :jm_run_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)
            (JR/invoke this :jm_setRunning_1 false)
            (MultipassWaypointPathRunnable/jm_finish_0 this)) :else (throw jt)))))))

    
(defn jm_processEndRunnable_0 [this]
  (let [ l_waypointBehavior (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_waypointBehavior (JR/invoke (JR/fget this :pathFindingLayer) :jm_getWaypointBehavior_0))
            (JR/invoke @l_waypointBehavior :jm_setWaypointPathsList_1 (JR/fget this :list))
            (JR/invoke (JR/invoke (JR/fget this :pathFindingLayer) :jm_getWaypointRunnableLogHelper_0) :jm_end_1 (JR/fget this :pathFindingLayer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)
            (JR/invoke this :jm_setRunning_1 false)) :else (throw jt)))))
        (MultipassWaypointPathRunnable/jm_finish_0 this)))


(ns MultipassWaypointPathRunnable_FirstRunnable (:require-macros [JR]))

(JR/register 'MultipassWaypointPathRunnable_FirstRunnable 'ARunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :multipassWaypointPathRunnable nil)
  this)

        
(defn jinit_1 [this p_multipassWaypointPathRunnable]
  (let [ l_multipassWaypointPathRunnable p_multipassWaypointPathRunnable]
    (ARunnable/jinit_0 this) (jinitfields this)
            (JR/fset this :multipassWaypointPathRunnable l_multipassWaypointPathRunnable))
  this)

(defn jnew_1 [jouter p_multipassWaypointPathRunnable ]
  (let [o (JR/alloc 'MultipassWaypointPathRunnable_FirstRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_multipassWaypointPathRunnable) o))

        
(defn jm_run_0 [this]
  (let []
            (JR/invoke (JR/fget this :multipassWaypointPathRunnable) :jm_processFirstRunnable_0)))


;;    private boolean first = true;
(ns MultipassWaypointPathRunnable_SecondRunnable (:require-macros [JR]))

(JR/register 'MultipassWaypointPathRunnable_SecondRunnable 'ARunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :multipassWaypointPathRunnable nil)
  this)

        
(defn jinit_1 [this p_multipassWaypointPathRunnable]
  (let [ l_multipassWaypointPathRunnable p_multipassWaypointPathRunnable]
    (ARunnable/jinit_0 this) (jinitfields this)
            (JR/fset this :multipassWaypointPathRunnable l_multipassWaypointPathRunnable))
  this)

(defn jnew_1 [jouter p_multipassWaypointPathRunnable ]
  (let [o (JR/alloc 'MultipassWaypointPathRunnable_SecondRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_multipassWaypointPathRunnable) o))

        
(defn jm_run_0 [this]
  (let []
            (JR/invoke (JR/fget this :multipassWaypointPathRunnable) :jm_processSecondRunnable_0)))


(ns MultipassWaypointPathRunnable_EndRunnable (:require-macros [JR]))

(JR/register 'MultipassWaypointPathRunnable_EndRunnable 'ARunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :multipassWaypointPathRunnable nil)
  this)

        
(defn jinit_1 [this p_multipassWaypointPathRunnable]
  (let [ l_multipassWaypointPathRunnable p_multipassWaypointPathRunnable]
    (ARunnable/jinit_0 this) (jinitfields this)
            (JR/fset this :multipassWaypointPathRunnable l_multipassWaypointPathRunnable))
  this)

(defn jnew_1 [jouter p_multipassWaypointPathRunnable ]
  (let [o (JR/alloc 'MultipassWaypointPathRunnable_EndRunnable)] (JR/fset o :jouter jouter) (jinit_1 o p_multipassWaypointPathRunnable) o))

        
(defn jm_run_0 [this]
  (let []
            (JR/invoke (JR/fget this :multipassWaypointPathRunnable) :jm_processEndRunnable_0)))



