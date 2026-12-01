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

(ns GeographicMapCellPositionArea (:require-macros [JR]))

(JR/register 'GeographicMapCellPositionArea 'GeographicMapCellPositionAreaBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :cellPositionsUtil nil)
  (JR/fdefault this :layerCoveringCellPositionsUtil nil)
  (JR/fdefault this :reusableOccupyingGeographicMapCellPositionList nil)
  (JR/fdefault this :reusableSurroundingGeographicMapCellPositionList nil)
  (JR/fdefault this :surroundingCircularIndexUtil nil)
  (JR/fdefault this :layerInterface nil)
  (JR/fdefault this :LIST nil)
  (JR/fdefault this :occupyingGeographicMapCellPositionList nil)
  (JR/fdefault this :surroundingGeographicMapCellPositionList nil)
    (JR/fset this :cellPositionsUtil (JR/scall 'CellPositionsUtil :jm_getInstance_0))
    (JR/fset this :layerCoveringCellPositionsUtil (JR/scall 'LayerCoveringCellPositionsUtil :jm_getInstance_0))
    (JR/fset this :reusableOccupyingGeographicMapCellPositionList (BasicArrayListS/jnew_1 4))
    (JR/fset this :reusableSurroundingGeographicMapCellPositionList (BasicArrayListS/jnew_1 12))
    (JR/fset this :surroundingCircularIndexUtil (JR/scall 'CircularIndexUtil :jm_createInstance_1 0))
    (JR/fset this :LIST (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getImmutableInstance_0))
    (JR/fset this :occupyingGeographicMapCellPositionList (JR/fget this :LIST))
    (JR/fset this :surroundingGeographicMapCellPositionList (JR/fget this :LIST))
  this)

    
(defn jinit_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface)]
    (GeographicMapCellPositionAreaBase/jinit_0 this) (jinitfields this)
        (JR/fset this :layerInterface @l_layerInterface))
  this)

(defn jnew_1 [p_layerInterface ]
  (let [o (JR/alloc 'GeographicMapCellPositionArea)] (jinit_1 o p_layerInterface) o))

    
(defn jm_update_1 [this p_geographicMapInterface]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface)]
        (JR/fset this :occupyingGeographicMapCellPositionList (JR/invoke (JR/fget this :layerCoveringCellPositionsUtil) :jm_getAllXY_5 @l_geographicMapInterface (JR/fget this :layerInterface) (JR/invoke (JR/fget this :layerInterface) :jm_getXP_0) (JR/invoke (JR/fget this :layerInterface) :jm_getYP_0) (JR/fget this :reusableOccupyingGeographicMapCellPositionList)))
        (JR/fset this :surroundingGeographicMapCellPositionList (JR/invoke (JR/fget this :cellPositionsUtil) :jm_getAllSurrounding_3 @l_geographicMapInterface (JR/fget this :occupyingGeographicMapCellPositionList) (JR/fget this :reusableSurroundingGeographicMapCellPositionList)))
        (JR/invoke (JR/fget this :surroundingCircularIndexUtil) :jm_setSize_1 (JR/invoke (JR/fget this :surroundingGeographicMapCellPositionList) :jm_size_0))))
(JR/signature 'GeographicMapCellPositionArea :jm_update_1 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;" 'jm_update_1)

    
(defn jm_getOccupyingGeographicMapCellPositionList_0 [this]
  (let []
        (JR/fget this :occupyingGeographicMapCellPositionList)))

    
(defn jm_getSurroundingGeographicMapCellPositionList_0 [this]
  (let []
        (JR/fget this :surroundingGeographicMapCellPositionList)))

    
(defn jm_getNextSurroundingGeographicMapCellPosition_0 [this]
  (let [ l_geographicMapCellPosition (volatile! nil)]
        (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :surroundingGeographicMapCellPositionList) :jm_get_1 (JR/invoke (JR/fget this :surroundingCircularIndexUtil) :jm_getIndex_0)))
        (JR/invoke (JR/fget this :surroundingCircularIndexUtil) :jm_next_0)
        @l_geographicMapCellPosition))



