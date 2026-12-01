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

(ns RaceTrackGeographicMapCellType (:require-macros [JR]))

(JR/register 'RaceTrackGeographicMapCellType 'GeographicMapCellType '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :travelCost 0)
  this)

    
(defn jinit_4 [this p_name p_type p_travelCost p_reset]
  (let [ l_name (volatile! p_name) l_type (volatile! p_type) l_travelCost (volatile! p_travelCost) l_reset (volatile! p_reset)]
        (GeographicMapCellType/jinit_2 this @l_type @l_reset) (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :travelCost @l_travelCost))
  this)

(defn jnew_4 [p_name p_type p_travelCost p_reset ]
  (let [o (JR/alloc 'RaceTrackGeographicMapCellType)] (jinit_4 o p_name p_type p_travelCost p_reset) o))

    
(defn jm_getTravelCost_0 [this]
  (let []
        (JR/fget this :travelCost)))



