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

(ns PrimaryWaypointHelper (:require-macros [JR]))

(JR/register 'PrimaryWaypointHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PrimaryWaypointHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :waypointLayer nil)
    (JR/fset this :waypointLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PrimaryWaypointHelper/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PrimaryWaypointHelper)] (jinit_0 o) o))

    
(defn jm_getWaypointLayer_0 [this]
  (let []
        (JR/fget this :waypointLayer)))

    
(defn jm_setWaypointLayer_1 [this p_waypointLayer]
  (let [ l_waypointLayer (volatile! p_waypointLayer)]
        (JR/fset this :waypointLayer @l_waypointLayer)))
(JR/signature 'PrimaryWaypointHelper :jm_setWaypointLayer_1 "Lorg/allbinary/game/layer/waypoint/WaypointLayer;" 'jm_setWaypointLayer_1)



