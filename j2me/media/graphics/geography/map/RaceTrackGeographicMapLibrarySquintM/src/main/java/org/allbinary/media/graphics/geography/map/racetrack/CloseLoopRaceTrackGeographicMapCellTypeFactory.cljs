;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.media.graphics.geography.map.racetrack

(ns CloseLoopRaceTrackGeographicMapCellTypeFactory (:require-macros [JR]))

(JR/register 'CloseLoopRaceTrackGeographicMapCellTypeFactory 'RaceTrackGeographicMapCellTypeFactory '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (CloseLoopRaceTrackGeographicMapCellTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CloseLoopRaceTrackGeographicMapCellTypeFactory/jstatic_instanceC)))

    
(defn jinit_0 [this]
  (let []
    (RaceTrackGeographicMapCellTypeFactory/jinit_0 this) (jinitfields this)
        (JR/fset this :EMPTY_CELL_TYPE (JR/fget (JR/scall 'EmptyRaceRaceTrackGeographicMapCellTypeFactory :jm_getInstance_0) :EMPTY_CELL_TYPE))
        (JR/fset this :EASY_CELL_TYPE (JR/fget this :EMPTY_CELL_TYPE))
        (JR/fset this :FINISH_LINE_ROAD_CELL_TYPE (JR/fget this :START_LINE_ROAD_CELL_TYPE)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CloseLoopRaceTrackGeographicMapCellTypeFactory)] (jinit_0 o) o))



