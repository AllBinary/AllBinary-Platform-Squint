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

(ns RaceTrackGeographicMapCellTypes (:require-macros [JR]))

(JR/register 'RaceTrackGeographicMapCellTypes nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (RaceTrackGeographicMapCellTypes/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :BOTTOM_LEFT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :TOP_LEFT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :TOP_RIGHT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE nil)
  (JR/fdefault this :VERTICAL_STRAIGHT_ROAD_CELL_TYPE nil)
  (JR/fdefault this :START_LINE_ROAD_CELL_TYPE nil)
  (JR/fdefault this :DEFAULT_FINISH_LINE_ROAD_CELL_TYPE nil)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RaceTrackGeographicMapCellTypes/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :BOTTOM_LEFT_TURN_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Bottom Left Turn" 1 1 0))
        (JR/fset this :BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Bottom Right Turn" 2 1 0))
        (JR/fset this :TOP_LEFT_TURN_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Top Left Turn" 3 1 0))
        (JR/fset this :TOP_RIGHT_TURN_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Top Right Turne" 4 1 0))
        (JR/fset this :HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Horizontal Straight" 5 1 0))
        (JR/fset this :VERTICAL_STRAIGHT_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Vertical Straight" 6 1 0))
        (JR/fset this :START_LINE_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Start Line" 7 1 0))
        (JR/fset this :DEFAULT_FINISH_LINE_ROAD_CELL_TYPE (RaceTrackGeographicMapCellType/jnew_4 "Finish Line" 8 1 0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackGeographicMapCellTypes)] (jinit_0 o) o))



