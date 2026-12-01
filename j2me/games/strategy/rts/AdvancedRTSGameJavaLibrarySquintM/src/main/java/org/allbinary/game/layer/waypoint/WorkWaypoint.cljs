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
;; package org.allbinary.game.layer.waypoint

(ns WorkWaypoint (:require-macros [JR]))

(JR/register 'WorkWaypoint 'Waypoint '[])

(def jsv_ID (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_ID)
(defn jstatic_set_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ID v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ID (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 25))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_ownerLayer]
  (let [ l_ownerLayer (volatile! p_ownerLayer)]
        (Waypoint/jinit_2 this @l_ownerLayer (JR/scall 'WorkSound :jm_getInstance_0)) (jinitfields this))
  this)

(defn jnew_1 [p_ownerLayer ]
  (let [o (JR/alloc 'WorkWaypoint)] (jinit_1 o p_ownerLayer) o))

    
(defn jm_visit_1 [this p_unitLayer]
  (let [ l_unitLayer (volatile! p_unitLayer) l_size (volatile! nil) l_occupyList (volatile! nil) l_outOfResources (volatile! nil) l_geologicalGeographicMapCellPosition (volatile! nil) l_geologicalResource (volatile! nil) l_maxResourceLoad (volatile! nil) l_index (volatile! nil) l_waypointInfoHudPaintable (volatile! nil) l_unitWaypointBehavior (volatile! nil) l_rtsLayer (volatile! nil)](JR/method
        (if (not (JR/eq (JR/aget* (JR/invoke @l_unitLayer :jm_getGroupInterface_0) 0) (JR/aget* (JR/invoke (JR/fget this :ownerLayer) :jm_getGroupInterface_0) 0)))
            (do
            (JR/jreturn)))
        (vreset! l_size (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_size_0))
        (if (> @l_size 0)
            (do
            (vreset! l_occupyList (JR/invoke (JR/invoke (JR/fget this :ownerLayer) :jm_getGeographicMapCellPositionArea_0) :jm_getOccupyingGeographicMapCellPositionList_0))
            (vreset! l_outOfResources true)
            (vreset! l_geologicalGeographicMapCellPosition nil)
            (vreset! l_geologicalResource nil)
            (do (vreset! l_index (JR/invoke @l_occupyList :jm_size_0))
                (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
                (vreset! l_geologicalGeographicMapCellPosition (JR/invoke @l_occupyList :jm_get_1 @l_index))
                (vreset! l_geologicalResource (JR/invoke @l_geologicalGeographicMapCellPosition :jm_getGeologicalResource_0))
                (if (>= (JR/invoke @l_geologicalResource :jm_getTotal_0) 1)
                    (do
                    (vreset! l_outOfResources false)
                    (vreset! l_maxResourceLoad (JR/invoke @l_unitLayer :jm_getMaxResourceLoad_0))
                    (JR/invoke @l_geologicalResource :jm_remove_1 @l_maxResourceLoad)
                    (JR/invoke @l_unitLayer :jm_setLoad_1 @l_maxResourceLoad)))))
            (vreset! l_waypointInfoHudPaintable (JR/invoke (JR/fget this :ownerLayer) :jm_getHudPaintable_0))
            (if (JR/eq (JR/fget this :ownerLayer) (JR/invoke @l_waypointInfoHudPaintable :jm_getRtsLayer_0))
                (do
                (JR/invoke @l_waypointInfoHudPaintable :jm_updateSelectionInfo_0)))
            (if (not @l_outOfResources)
                (do
                (vreset! l_unitWaypointBehavior (JR/invoke @l_unitLayer :jm_getWaypointBehavior_0))
                (vreset! l_rtsLayer nil)
                (JR/jwhile true false (> (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_size_0) 0)
                    (vreset! l_rtsLayer (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_get_1 0))
                    (if (JR/invoke @l_rtsLayer :jm_isDestroyed_0)
                        (do
                        (JR/invoke (JR/invoke this :jm_getConnectedWaypointList_0) :jm_remove_1 @l_rtsLayer))
                        (do
                        (JR/invoke @l_unitWaypointBehavior :jm_insertWaypoint_2 0 @l_rtsLayer)
                        (JR/jbreak)))))))))))
(JR/signature 'WorkWaypoint :jm_visit_1 "Lorg/allbinary/game/layer/unit/UnitLayer;" 'jm_visit_1)

    
(defn jm_getType_0 [this]
  (let []
        2))



