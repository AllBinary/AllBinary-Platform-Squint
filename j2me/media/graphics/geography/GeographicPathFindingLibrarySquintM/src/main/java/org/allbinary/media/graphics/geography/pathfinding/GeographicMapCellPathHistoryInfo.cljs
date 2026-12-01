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
;; package org.allbinary.media.graphics.geography.pathfinding

(ns GeographicMapCellPathHistoryInfo (:require-macros [JR]))

(JR/register 'GeographicMapCellPathHistoryInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :previousGeographicMapCellPosition nil)
  (JR/fdefault this :previousOnPathGeographicMapCellPosition nil)
  (JR/fdefault this :nextUnvisitedOnPathGeographicMapCellPosition nil)
  (JR/fdefault this :nextOnPathGeographicMapCellPosition nil)
  (JR/fdefault this :nextChosenOnPathGeographicMapCellPosition nil)
    (JR/fset this :previousGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :previousOnPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :nextUnvisitedOnPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :nextOnPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
    (JR/fset this :nextChosenOnPathGeographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapCellPathHistoryInfo)] (jinit_0 o) o))

    
(defn jm_getPreviousGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :previousGeographicMapCellPosition)))

    
(defn jm_setPreviousGeographicMapCellPosition_1 [this p_previousGeographicMapCellPosition]
  (let [ l_previousGeographicMapCellPosition (volatile! p_previousGeographicMapCellPosition)]
        (JR/fset this :previousGeographicMapCellPosition @l_previousGeographicMapCellPosition)))
(JR/signature 'GeographicMapCellPathHistoryInfo :jm_setPreviousGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setPreviousGeographicMapCellPosition_1)

    
(defn jm_getPreviousOnPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :previousOnPathGeographicMapCellPosition)))

    
(defn jm_setPreviousOnPathGeographicMapCellPosition_1 [this p_previousOnPathGeographicMapCellPosition]
  (let [ l_previousOnPathGeographicMapCellPosition (volatile! p_previousOnPathGeographicMapCellPosition)]
        (JR/fset this :previousOnPathGeographicMapCellPosition @l_previousOnPathGeographicMapCellPosition)))
(JR/signature 'GeographicMapCellPathHistoryInfo :jm_setPreviousOnPathGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setPreviousOnPathGeographicMapCellPosition_1)

    
(defn jm_getNextUnvisitedOnPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :nextUnvisitedOnPathGeographicMapCellPosition)))

    
(defn jm_setNextUnvisitedOnPathGeographicMapCellPosition_1 [this p_nextUnvisitedOnPathGeographicMapCellPosition]
  (let [ l_nextUnvisitedOnPathGeographicMapCellPosition (volatile! p_nextUnvisitedOnPathGeographicMapCellPosition)]
        (JR/fset this :nextUnvisitedOnPathGeographicMapCellPosition @l_nextUnvisitedOnPathGeographicMapCellPosition)))
(JR/signature 'GeographicMapCellPathHistoryInfo :jm_setNextUnvisitedOnPathGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setNextUnvisitedOnPathGeographicMapCellPosition_1)

    
(defn jm_getNextOnPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :nextOnPathGeographicMapCellPosition)))

    
(defn jm_setNextOnPathGeographicMapCellPosition_1 [this p_nextOnPathGeographicMapCellPosition]
  (let [ l_nextOnPathGeographicMapCellPosition (volatile! p_nextOnPathGeographicMapCellPosition)]
        (JR/fset this :nextOnPathGeographicMapCellPosition @l_nextOnPathGeographicMapCellPosition)))
(JR/signature 'GeographicMapCellPathHistoryInfo :jm_setNextOnPathGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setNextOnPathGeographicMapCellPosition_1)

    
(defn jm_getNextChosenOnPathGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :nextChosenOnPathGeographicMapCellPosition)))

    
(defn jm_setNextChosenOnPathGeographicMapCellPosition_1 [this p_nextChosenOnPathGeographicMapCellPosition]
  (let [ l_nextChosenOnPathGeographicMapCellPosition (volatile! p_nextChosenOnPathGeographicMapCellPosition)]
        (JR/fset this :nextChosenOnPathGeographicMapCellPosition @l_nextChosenOnPathGeographicMapCellPosition)))
(JR/signature 'GeographicMapCellPathHistoryInfo :jm_setNextChosenOnPathGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setNextChosenOnPathGeographicMapCellPosition_1)



