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
;; package org.allbinary.game.input.form

(ns AssignWaypointsUtil (:require-macros [JR]))

(JR/register 'AssignWaypointsUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AssignWaypointsUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :WAYPOINT_EVENT nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :WAYPOINT_EVENT (RTSLayerEvent/jnew_1 (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER")))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AssignWaypointsUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AssignWaypointsUtil/jstatic_instance)))

    
(defn jm_set_2 [this p_unitLayer p_ownerAdvancedRTSGameLayer]
  (let [ l_unitLayer (volatile! p_unitLayer) l_ownerAdvancedRTSGameLayer (volatile! p_ownerAdvancedRTSGameLayer) l_list (volatile! nil) l_unitWaypointBehavior (volatile! nil) l_ownedWaypointLayer (volatile! nil) l_index (volatile! nil) l_waypointLayer (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_list (JR/invoke (JR/invoke @l_ownerAdvancedRTSGameLayer :jm_getWaypointBehavior_0) :jm_getOwnedWaypointList_0))
            (vreset! l_unitWaypointBehavior (JR/invoke @l_unitLayer :jm_getWaypointBehavior_0))
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_ownedWaypointLayer (JR/invoke @l_list :jm_get_1 @l_index))
                (JR/invoke (JR/fget this :WAYPOINT_EVENT) :jm_setRtsLayer_1 @l_ownedWaypointLayer)
                (JR/invoke @l_unitWaypointBehavior :jm_onWaypointEvent_1 (JR/fget this :WAYPOINT_EVENT))))
            (vreset! l_waypointLayer (JR/invoke (JR/scall 'PrimaryWaypointHelper :jm_getInstance_0) :jm_getWaypointLayer_0))
            (if (not (JR/eq @l_waypointLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER")))
                (do
                (JR/invoke (JR/fget this :WAYPOINT_EVENT) :jm_setRtsLayer_1 @l_waypointLayer)
                (JR/invoke @l_unitWaypointBehavior :jm_onWaypointEvent_1 (JR/fget this :WAYPOINT_EVENT)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "set" @l_e)) :else (throw jt)))))))
(JR/signature 'AssignWaypointsUtil :jm_set_2 "Lorg/allbinary/game/layer/unit/UnitLayer;Lorg/allbinary/game/layer/AdvancedRTSGameLayer;" 'jm_set_2)



