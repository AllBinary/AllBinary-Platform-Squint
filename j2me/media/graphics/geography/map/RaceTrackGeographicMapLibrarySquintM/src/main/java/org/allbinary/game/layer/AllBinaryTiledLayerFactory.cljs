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
;; package org.allbinary.game.layer

(ns AllBinaryTiledLayerFactory (:require-macros [JR]))

(JR/register 'AllBinaryTiledLayerFactory nil '[AllBinaryTiledLayerFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AllBinaryTiledLayerFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_raceTrackInfo p_raceTrackData]
  (let [ l_raceTrackInfo (volatile! p_raceTrackInfo) l_raceTrackData (volatile! p_raceTrackData) l_allbinaryTiledLayer (volatile! nil) l_tiledLayer (volatile! nil)]
        (vreset! l_allbinaryTiledLayer nil)
        (vreset! l_tiledLayer (JR/invoke (TiledLayerFactory/jnew_0) :jm_getInstance_1 @l_raceTrackData))
        (vreset! l_allbinaryTiledLayer (AllBinaryJ2METiledLayer/jnew_4 (JR/invoke @l_raceTrackData :jm_getId_0) @l_tiledLayer (JR/invoke @l_raceTrackData :jm_getMapArray_0) (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :RED) :jm_intValue_0)))
        (JR/invoke @l_allbinaryTiledLayer :jm_setCells_1 (JR/invoke @l_raceTrackData :jm_getMapArray_0))
        @l_allbinaryTiledLayer))
(JR/signature 'AllBinaryTiledLayerFactory :jm_getInstance_2 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackInfo;Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;" 'jm_getInstance_2)

    
(defn jm_getMiniInstance_1 [this p_raceTrackData]
  (let [ l_raceTrackData (volatile! p_raceTrackData) l_smallIntegerSingletonFactory (volatile! nil) l_tiledLayer (volatile! nil) l_allbinaryTiledLayer (volatile! nil)]
        (vreset! l_smallIntegerSingletonFactory (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0))
        (vreset! l_tiledLayer (JR/invoke (TiledLayerFactory/jnew_0) :jm_getMiniInstance_1 @l_raceTrackData))
        (vreset! l_allbinaryTiledLayer (AllBinaryJ2METiledLayer/jnew_4 (JR/invoke @l_smallIntegerSingletonFactory :jm_getAt_1 (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke (JR/invoke @l_raceTrackData :jm_getId_0) :jm_intValue_0) 100)) 1))) @l_tiledLayer (JR/invoke @l_raceTrackData :jm_getMapArray_0) (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :RED) :jm_intValue_0)))
        (JR/invoke @l_allbinaryTiledLayer :jm_setCells_1 (JR/invoke @l_raceTrackData :jm_getMapArray_0))
        @l_allbinaryTiledLayer))
(JR/signature 'AllBinaryTiledLayerFactory :jm_getMiniInstance_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackData;" 'jm_getMiniInstance_1)



