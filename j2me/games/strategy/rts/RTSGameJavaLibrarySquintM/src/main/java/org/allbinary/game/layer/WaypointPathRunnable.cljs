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

(ns WaypointPathRunnable (:require-macros [JR]))

(JR/register 'WaypointPathRunnable 'WaypointPathRunnableBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (WaypointPathRunnableBase/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointPathRunnable)] (jinit_0 o) o))

    
(defn jm_run_0 [this]
  (let [ l_waypointBehavior (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/invoke (JR/fget this :pathFindingLayer) :jm_getWaypointRunnableLogHelper_0) :jm_start_1 (JR/fget this :pathFindingLayer))
            (vreset! l_waypointBehavior (JR/invoke (JR/fget this :pathFindingLayer) :jm_getWaypointBehavior_0))
            (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :pathFindingLayer) :jm_getCurrentGeographicMapCellPosition_0))
            (if (nil? @l_geographicMapCellPosition)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Should never be running here"))))
            (JR/invoke @l_waypointBehavior :jm_setWaypointPathsList_1 (JR/invoke (JR/invoke (JR/invoke (JR/fget this :targetPathFindingLayer) :jm_getWaypointBehavior_0) :jm_getWaypoint_0) :jm_getPathsListRunnable_1 @l_geographicMapCellPosition))
            (JR/invoke (JR/invoke (JR/fget this :pathFindingLayer) :jm_getWaypointRunnableLogHelper_0) :jm_end_1 (JR/fget this :pathFindingLayer))
            (java.lang.Thread/sleep (JR/unchecked-add 15 (* (JR/fget this :priorityP) 2))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :RUN) @l_e)
            (JR/invoke this :jm_setRunning_1 false)) :else (throw jt)))))))

    
(defn jm_isDone_0 [this]
  (let []
        true))



