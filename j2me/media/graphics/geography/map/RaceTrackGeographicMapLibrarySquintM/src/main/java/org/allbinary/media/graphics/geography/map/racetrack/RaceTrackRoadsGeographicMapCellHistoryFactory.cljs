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

(ns RaceTrackRoadsGeographicMapCellHistoryFactory (:require-macros [JR]))

(JR/register 'RaceTrackRoadsGeographicMapCellHistoryFactory nil '[])

(def jsv_geographicMapCellHistory (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_geographicMapCellHistory [] (JR/ensure-init jclinit-state jclinit) @jsv_geographicMapCellHistory)
(defn jstatic_set_geographicMapCellHistory [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_geographicMapCellHistory v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_geographicMapCellHistory (GeographicMapCellHistory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTrackRoadsGeographicMapCellHistoryFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RaceTrackRoadsGeographicMapCellHistoryFactory/jstatic_geographicMapCellHistory)))



