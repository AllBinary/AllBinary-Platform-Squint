;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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

(ns CustomMapGeneratorFactory (:require-macros [JR]))

(JR/register 'CustomMapGeneratorFactory 'CustomMapGeneratorBaseFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (CustomMapGeneratorBaseFactory/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CustomMapGeneratorFactory)] (jinit_0 o) o))

    
(defn jm_create_1 [this p_raceTrackGeographicMap]
  (let [ l_raceTrackGeographicMap (volatile! p_raceTrackGeographicMap)]
        (CustomMapGenerator/jnew_1 @l_raceTrackGeographicMap)))
(JR/signature 'CustomMapGeneratorFactory :jm_create_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackGeographicMap;" 'jm_create_1)



