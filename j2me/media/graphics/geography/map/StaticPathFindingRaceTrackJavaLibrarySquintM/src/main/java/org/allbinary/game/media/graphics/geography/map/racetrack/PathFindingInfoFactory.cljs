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
;; package org.allbinary.game.media.graphics.geography.map.racetrack

(ns PathFindingInfoFactory (:require-macros [JR]))

(JR/register 'PathFindingInfoFactory 'BasePathFindingInfoFactory '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PathFindingInfoFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PathFindingInfoFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (BasePathFindingInfoFactory/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PathFindingInfoFactory)] (jinit_0 o) o))

    
(defn jm_getInstancePathFindingInfo_2 [this p_geographicMapInterface p_graphArray]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_graphArray (volatile! p_graphArray) l_commonStrings (volatile! nil) l_pathFindingInfo (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/scall 'PreLogUtil :jm_put_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :GET_INSTANCE))
        (vreset! l_pathFindingInfo (PathFindingInfo/jnew_3 (PathFindingNodeCostInfoFactoryBase/jnew_0) (BasicArrayListS/jnew_1 1) (BasicArrayListS/jnew_1 1)))
        (JR/invoke (JR/scall 'RaceTrackRoadsGeographicMapCellHistoryFactory :jm_getInstance_0) :jm_init_0)
        (JR/invoke this :jm_init_3 @l_geographicMapInterface @l_pathFindingInfo @l_graphArray)
        @l_pathFindingInfo))
(JR/signature 'PathFindingInfoFactory :jm_getInstancePathFindingInfo_2 "Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;[[I" 'jm_getInstancePathFindingInfo_2)



