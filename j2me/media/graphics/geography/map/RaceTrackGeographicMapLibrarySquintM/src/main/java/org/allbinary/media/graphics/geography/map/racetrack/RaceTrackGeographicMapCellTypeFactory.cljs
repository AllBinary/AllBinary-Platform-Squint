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

(ns RaceTrackGeographicMapCellTypeFactory (:require-macros [JR]))

(JR/register 'RaceTrackGeographicMapCellTypeFactory 'GeographicMapCellTypeFactory '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (RaceTrackGeographicMapCellTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :EMPTY_CELL_TYPE nil)
  (JR/fdefault this :EASY_CELL_TYPE nil)
  (JR/fdefault this :BOTTOM_LEFT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :TOP_LEFT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :TOP_RIGHT_TURN_ROAD_CELL_TYPE nil)
  (JR/fdefault this :HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE nil)
  (JR/fdefault this :VERTICAL_STRAIGHT_ROAD_CELL_TYPE nil)
  (JR/fdefault this :START_LINE_ROAD_CELL_TYPE nil)
  (JR/fdefault this :DEFAULT_FINISH_LINE_ROAD_CELL_TYPE nil)
  (JR/fdefault this :FINISH_LINE_ROAD_CELL_TYPE nil)
    (JR/fset this :EMPTY_CELL_TYPE (GeographicMapCellType/jnew_2 0 (int (JR/unchecked-negate (JR/c2i 1)))))
    (JR/fset this :EASY_CELL_TYPE (JR/fget this :EMPTY_CELL_TYPE))
    (JR/fset this :FINISH_LINE_ROAD_CELL_TYPE (JR/sget 'GeographicMapCellType "NULL_GEOGRAPHIC_MAP_CELL_TYPE"))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RaceTrackGeographicMapCellTypeFactory/jstatic_instanceC)))

    
(defn jinit_0 [this]
  (let [ l_raceTrackGeographicMapCellTypes (volatile! nil)]
    (GeographicMapCellTypeFactory/jinit_0 this) (jinitfields this)
        (vreset! l_raceTrackGeographicMapCellTypes (JR/scall 'RaceTrackGeographicMapCellTypes :jm_getInstance_0))
        (JR/fset this :BOTTOM_LEFT_TURN_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :BOTTOM_LEFT_TURN_ROAD_CELL_TYPE))
        (JR/fset this :BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE))
        (JR/fset this :TOP_LEFT_TURN_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :TOP_LEFT_TURN_ROAD_CELL_TYPE))
        (JR/fset this :TOP_RIGHT_TURN_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :TOP_RIGHT_TURN_ROAD_CELL_TYPE))
        (JR/fset this :HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE))
        (JR/fset this :VERTICAL_STRAIGHT_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :VERTICAL_STRAIGHT_ROAD_CELL_TYPE))
        (JR/fset this :START_LINE_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :START_LINE_ROAD_CELL_TYPE))
        (JR/fset this :DEFAULT_FINISH_LINE_ROAD_CELL_TYPE (JR/fget @l_raceTrackGeographicMapCellTypes :DEFAULT_FINISH_LINE_ROAD_CELL_TYPE)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackGeographicMapCellTypeFactory)] (jinit_0 o) o))

    
(defn jm_getStartType_0 [this]
  (let []
        (JR/invoke (JR/fget this :START_LINE_ROAD_CELL_TYPE) :jm_getType_0)))

    
(defn jm_getEndType_0 [this]
  (let []
        (JR/invoke (JR/fget this :FINISH_LINE_ROAD_CELL_TYPE) :jm_getType_0)))

    
(defn jm_getEmptyType_0 [this]
  (let []
        (JR/invoke (JR/fget this :EMPTY_CELL_TYPE) :jm_getType_0)))

    
(defn jm_isPath_1 [this p_cellType]
  (let [ l_cellType (volatile! p_cellType)](JR/method
        (if (and (not (JR/eq @l_cellType (JR/fget this :EMPTY_CELL_TYPE))) (not (JR/eq @l_cellType (JR/fget this :EASY_CELL_TYPE))))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'RaceTrackGeographicMapCellTypeFactory :jm_isPath_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellType;" 'jm_isPath_1)



