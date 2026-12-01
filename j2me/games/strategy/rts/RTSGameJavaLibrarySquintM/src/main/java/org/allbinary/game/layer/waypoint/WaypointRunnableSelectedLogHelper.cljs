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

(ns WaypointRunnableSelectedLogHelper (:require-macros [JR]))

(JR/register 'WaypointRunnableSelectedLogHelper 'WaypointRunnableLogHelper '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (WaypointRunnableSelectedLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (WaypointRunnableLogHelper/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointRunnableSelectedLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WaypointRunnableSelectedLogHelper/jstatic_instanceC)))

    
(defn jm_start_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 (JR/fget (JR/fget this :commonStrings) :START_RUNNABLE))) this (JR/fget (JR/fget this :commonStrings) :RUN))))
(JR/signature 'WaypointRunnableSelectedLogHelper :jm_start_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_start_1)

    
(defn jm_end_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 (JR/fget (JR/fget this :commonStrings) :END_RUNNABLE))) this (JR/fget (JR/fget this :commonStrings) :RUN))))
(JR/signature 'WaypointRunnableSelectedLogHelper :jm_end_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_end_1)



