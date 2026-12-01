;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer.waypoint.event

(ns WaypointEventHandlerFactory (:require-macros [JR]))

(JR/register 'WaypointEventHandlerFactory nil '[])

(def jsv_eventHandlerArray (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_eventHandlerArray [] (JR/ensure-init jclinit-state jclinit) @jsv_eventHandlerArray)
(defn jstatic_set_eventHandlerArray [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_eventHandlerArray v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_eventHandlerArray (JR/afrom "Object" 1 [(WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0) (WaypointEventHandler/jnew_0)]))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointEventHandlerFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_groupInterface]
  (let [this nil l_groupInterface (volatile! p_groupInterface) l_groupId (volatile! nil)]
        (vreset! l_groupId (JR/invoke @l_groupInterface :jm_getGroupId_0))
        (JR/aget* (WaypointEventHandlerFactory/jstatic_eventHandlerArray) @l_groupId)))

    
(defn jm_removeAll_0 []
  (let [this nil l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen (WaypointEventHandlerFactory/jstatic_eventHandlerArray)) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke (JR/aget* (WaypointEventHandlerFactory/jstatic_eventHandlerArray) @l_index) :jm_removeAllListeners_0)))))



