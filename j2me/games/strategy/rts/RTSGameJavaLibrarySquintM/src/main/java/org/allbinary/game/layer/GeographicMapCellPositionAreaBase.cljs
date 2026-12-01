;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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

(ns GeographicMapCellPositionAreaBase (:require-macros [JR]))

(JR/register 'GeographicMapCellPositionAreaBase nil '[GeographicMapCellPositionAreaInterface])

(def jsv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE)
(defn jstatic_set_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE (GeographicMapCellPositionAreaBase/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapCellPositionAreaBase)] (jinit_0 o) o))

    
(defn jm_getNextSurroundingGeographicMapCellPosition_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getOccupyingGeographicMapCellPositionList_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getSurroundingGeographicMapCellPositionList_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_update_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'GeographicMapCellPositionAreaBase :jm_update_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_update_1)



