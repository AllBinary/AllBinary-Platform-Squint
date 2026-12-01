;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.game.layer.unit

(ns UnitWaypointStrings (:require-macros [JR]))

(JR/register 'UnitWaypointStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (UnitWaypointStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :PATHING nil)
  (JR/fdefault this :WANDERING nil)
  (JR/fdefault this :THINKING nil)
  (JR/fdefault this :THINKING_ABOUT_TARGET nil)
  (JR/fdefault this :TARGET nil)
  (JR/fdefault this :KILL nil)
  (JR/fdefault this :STOP nil)
  (JR/fdefault this :WAYPOINT_DESTROYED_SHORT nil)
  (JR/fdefault this :WAYPOINT_DESTROYED nil)
  (JR/fdefault this :ALL_VISITED_SHORT nil)
  (JR/fdefault this :ALL_VISITED nil)
  (JR/fdefault this :ALREADY_THERE_SHORT nil)
  (JR/fdefault this :ALREADY_THERE nil)
  (JR/fdefault this :NEXT_PATH_NODE nil)
  (JR/fdefault this :_ALL_VISITED_SHORT nil)
  (JR/fdefault this :_ALREADY_THERE_SHORT nil)
  (JR/fdefault this :VISITED_MOST_OF_THE_PATH nil)
  (JR/fdefault this :RETURNING_AS_WAYPOINT_PATH_LIST nil)
    (JR/fset this :PATHING "Pathing")
    (JR/fset this :WANDERING "Order?")
    (JR/fset this :THINKING "Thinking")
    (JR/fset this :THINKING_ABOUT_TARGET "Hmmm")
    (JR/fset this :TARGET "Target")
    (JR/fset this :KILL "Kill!")
    (JR/fset this :STOP "Stop")
    (JR/fset this :WAYPOINT_DESTROYED_SHORT "Uh Oh")
    (JR/fset this :WAYPOINT_DESTROYED "Waypoint Destroyed")
    (JR/fset this :ALL_VISITED_SHORT "Arrived")
    (JR/fset this :ALL_VISITED "All Visited")
    (JR/fset this :ALREADY_THERE_SHORT "Again?")
    (JR/fset this :ALREADY_THERE "Already There")
    (JR/fset this :NEXT_PATH_NODE (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :NEXT)) (JR/s " Path Node")))
    (JR/fset this :_ALL_VISITED_SHORT " Arrived")
    (JR/fset this :_ALREADY_THERE_SHORT " Again?")
    (JR/fset this :VISITED_MOST_OF_THE_PATH " visited most of the path")
    (JR/fset this :RETURNING_AS_WAYPOINT_PATH_LIST " returning as waypointPathsList was runningWaypointPathList")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'UnitWaypointStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (UnitWaypointStrings/jstatic_instance)))



