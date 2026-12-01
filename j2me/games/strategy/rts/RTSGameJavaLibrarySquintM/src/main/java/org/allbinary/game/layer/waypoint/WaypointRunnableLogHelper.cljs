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
;; package org.allbinary.game.layer.waypoint

(ns WaypointRunnableLogHelper (:require-macros [JR]))

(JR/register 'WaypointRunnableLogHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (WaypointRunnableLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointRunnableLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WaypointRunnableLogHelper/jstatic_instance)))

    
(defn jm_start_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        nil))
(JR/signature 'WaypointRunnableLogHelper :jm_start_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_start_1)

    
(defn jm_end_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        nil))
(JR/signature 'WaypointRunnableLogHelper :jm_end_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_end_1)



