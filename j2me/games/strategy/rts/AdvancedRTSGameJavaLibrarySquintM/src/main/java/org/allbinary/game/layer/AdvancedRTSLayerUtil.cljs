;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot  
;; Generated Code Do Not Modify
;; package org.allbinary.game.layer

(ns AdvancedRTSLayerUtil (:require-macros [JR]))

(JR/register 'AdvancedRTSLayerUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AdvancedRTSLayerUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AdvancedRTSLayerUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AdvancedRTSLayerUtil/jstatic_instance)))

    
(defn jm_createFakeRTSLayerHashtable_1 [this p_baseRaceTrackGeographicMap]
  (let [ l_baseRaceTrackGeographicMap (volatile! p_baseRaceTrackGeographicMap) l_hashtable (volatile! nil)]
        (vreset! l_hashtable (JR/invoke (JR/scall 'RTSLayerUtil :jm_getInstance_0) :jm_createFakeRTSLayerHashtable_1 @l_baseRaceTrackGeographicMap))
        (JR/invoke @l_hashtable :jm_put_2 (JR/sget 'WorkWaypoint "ID") (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 50))
        @l_hashtable))
(JR/signature 'AdvancedRTSLayerUtil :jm_createFakeRTSLayerHashtable_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/BaseRaceTrackGeographicMap;" 'jm_createFakeRTSLayerHashtable_1)



