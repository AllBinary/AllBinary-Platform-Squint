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
;; package org.allbinary.media.graphics.geography.map.event

(ns GeographicMapCellPositionEventUtil (:require-macros [JR]))

(JR/register 'GeographicMapCellPositionEventUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :geographicMapCellPositionEvent nil)
  (JR/fdefault this :geographicMapCellPositionEventHandler nil)
    (JR/fset this :geographicMapCellPositionEventHandler (JR/scall 'GeographicMapCellPositionEventHandler :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
    nil (jinitfields this)
        (JR/fset this :geographicMapCellPositionEvent (GeographicMapCellPositionEvent/jnew_2 @l_anyType (JR/fget (JR/scall 'CellPositionFactory :jm_getInstance_0) :NONE))))
  this)

(defn jnew_1 [p_anyType ]
  (let [o (JR/alloc 'GeographicMapCellPositionEventUtil)] (jinit_1 o p_anyType) o))

    
(defn jm_update_1 [this p_geographicMapCellPositionTracking]
  (let [ l_geographicMapCellPositionTracking (volatile! p_geographicMapCellPositionTracking)]
        (JR/invoke (JR/fget this :geographicMapCellPositionEvent) :jm_setGeographicMapCellPosition_1 (JR/invoke @l_geographicMapCellPositionTracking :jm_getCurrentGeographicMapCellPosition_0))
        (JR/invoke (JR/fget this :geographicMapCellPositionEventHandler) :jm_fireEvent_1 (JR/fget this :geographicMapCellPositionEvent))))
(JR/signature 'GeographicMapCellPositionEventUtil :jm_update_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPositionTracking;" 'jm_update_1)

    
(defn jm_remove_1 [this p_geographicMapCellPositionTracking]
  (let [ l_geographicMapCellPositionTracking (volatile! p_geographicMapCellPositionTracking)]
        (JR/invoke (JR/fget this :geographicMapCellPositionEvent) :jm_setGeographicMapCellPosition_1 (JR/invoke @l_geographicMapCellPositionTracking :jm_getCurrentGeographicMapCellPosition_0))
        (JR/invoke (JR/fget this :geographicMapCellPositionEventHandler) :jm_fireRemoveEvent_1 (JR/fget this :geographicMapCellPositionEvent))))
(JR/signature 'GeographicMapCellPositionEventUtil :jm_remove_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPositionTracking;" 'jm_remove_1)



