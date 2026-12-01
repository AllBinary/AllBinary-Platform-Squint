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
;; package org.allbinary.game.layer

(ns WaypointPathRunnableBase (:require-macros [JR]))

(JR/register 'WaypointPathRunnableBase nil '[RunnableInterface PriorityRunnable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :layerDistanceUtil nil)
  (JR/fdefault this :pathFindingLayer nil)
  (JR/fdefault this :targetPathFindingLayer nil)
  (JR/fdefault this :priorityP 0)
  (JR/fdefault this :runningP false)
    (JR/fset this :layerDistanceUtil (JR/scall 'LayerDistanceUtil :jm_getInstance_0))
    (JR/fset this :pathFindingLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
    (JR/fset this :targetPathFindingLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
    (JR/fset this :priorityP java.lang.Integer/MAX_VALUE)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointPathRunnableBase)] (jinit_0 o) o))

    
(defn jm_isRunning_0 [this]
  (let []
        (JR/fget this :runningP)))

    
(defn jm_setRunning_1 [this p_isRunning]
  (let [ l_isRunning (volatile! p_isRunning)]
        (JR/fset this :runningP @l_isRunning)))
(JR/signature 'WaypointPathRunnableBase :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_setThread_1 [this p_thread]
  (let [ l_thread (volatile! p_thread)]
        nil))
(JR/signature 'WaypointPathRunnableBase :jm_setThread_1 "Ljava/lang/Thread;" 'jm_setThread_1)

    
(defn jm_setTargetLayer_1 [this p_waypointLayer]
  (let [ l_waypointLayer (volatile! p_waypointLayer)]
        (JR/fset this :targetPathFindingLayer @l_waypointLayer)
        (JR/invoke this :jm_setPriority_0)))
(JR/signature 'WaypointPathRunnableBase :jm_setTargetLayer_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setTargetLayer_1)

    
(defn jm_setPriority_0 [this]
  (let [ l_pathFindingLayer (volatile! nil) l_targetLayer (volatile! nil) l_distance (volatile! nil) l_distanceCategory (volatile! nil)]
        (vreset! l_pathFindingLayer (JR/fget this :pathFindingLayer))
        (vreset! l_targetLayer (JR/fget this :targetPathFindingLayer))
        (if (some? @l_targetLayer)
            (do
            (vreset! l_distance (JR/invoke (JR/fget this :layerDistanceUtil) :jm_getDistance_2 @l_targetLayer @l_pathFindingLayer))
            (vreset! l_distanceCategory (JR/idiv @l_distance 70))
            (JR/fset this :priorityP @l_distanceCategory)))))

    
(defn jm_getTargetLayer_0 [this]
  (let []
        (JR/fget this :targetPathFindingLayer)))

    
(defn jm_setUnitLayer_1 [this p_unitLayer]
  (let [ l_unitLayer (volatile! p_unitLayer)]
        (JR/fset this :pathFindingLayer @l_unitLayer)))
(JR/signature 'WaypointPathRunnableBase :jm_setUnitLayer_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setUnitLayer_1)

    
(defn jm_getPriority_0 [this]
  (let []
        (JR/fget this :priorityP)))

    
(defn jm_isDone_0 [this]
  (let []
        true))

    
(defn jm_run_0 [this]
  (let []
        nil))

    
(defn jm_reset_0 [this]
  (let []
        nil))



