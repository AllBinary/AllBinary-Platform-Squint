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
;; package org.allbinary.media.graphics.geography.map.racetrack.threed

(ns AllBinaryThreedTiledLayerFactory (:require-macros [JR]))

(JR/register 'AllBinaryThreedTiledLayerFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AllBinaryThreedTiledLayerFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AllBinaryThreedTiledLayerFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AllBinaryThreedTiledLayerFactory/jstatic_instance)))

    
(defn jm_getInstance_2 [this p_raceTrackInfo p_raceTrackData]
  (let [ l_raceTrackInfo (volatile! p_raceTrackInfo) l_raceTrackData (volatile! p_raceTrackData)]
        (JR/jthrow (JR/jvm-new java.lang.Exception "No Threed"))))
(JR/signature 'AllBinaryThreedTiledLayerFactory :jm_getInstance_2 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackInfo;Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;" 'jm_getInstance_2)



