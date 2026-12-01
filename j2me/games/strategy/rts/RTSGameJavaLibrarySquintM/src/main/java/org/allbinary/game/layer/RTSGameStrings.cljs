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

(ns RTSGameStrings (:require-macros [JR]))

(JR/register 'RTSGameStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (RTSGameStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :DRAG_TO_SPOT nil)
  (JR/fdefault this :NOT_YOURS nil)
  (JR/fdefault this :NEW_UNIT nil)
  (JR/fdefault this :NEW_WAYPOINT nil)
  (JR/fdefault this :BUILDING nil)
  (JR/fdefault this :UPGRADE nil)
  (JR/fdefault this :DOWNGRADE nil)
  (JR/fdefault this :NO_MONEY nil)
  (JR/fdefault this :SPOT_TAKEN nil)
  (JR/fdefault this :BUILDING_COLLISION nil)
  (JR/fdefault this :STRUCTURE_TO_CLOSE nil)
  (JR/fdefault this :MAP_EDGE nil)
  (JR/fdefault this :ROAD_COLLISION nil)
  (JR/fdefault this :SELECT_BUILD_SPOT nil)
  (JR/fdefault this :BUILD_ON_PATH nil)
  (JR/fdefault this :DRAGGABLE nil)
    (JR/fset this :DRAG_TO_SPOT "Please Drag")
    (JR/fset this :NOT_YOURS "Not Yours")
    (JR/fset this :NEW_UNIT "New Unit")
    (JR/fset this :NEW_WAYPOINT "New Waypoint")
    (JR/fset this :BUILDING "Building")
    (JR/fset this :UPGRADE "Upgrading")
    (JR/fset this :DOWNGRADE "Downgrading")
    (JR/fset this :NO_MONEY "Not Enough Money")
    (JR/fset this :SPOT_TAKEN "Spot Taken")
    (JR/fset this :BUILDING_COLLISION "Building Collision")
    (JR/fset this :STRUCTURE_TO_CLOSE "Building To Close")
    (JR/fset this :MAP_EDGE "Map Edge")
    (JR/fset this :ROAD_COLLISION "Road Collision")
    (JR/fset this :SELECT_BUILD_SPOT "Select Build Spot")
    (JR/fset this :BUILD_ON_PATH "Not On Path")
    (JR/fset this :DRAGGABLE "Draggable")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RTSGameStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RTSGameStrings/jstatic_instance)))



