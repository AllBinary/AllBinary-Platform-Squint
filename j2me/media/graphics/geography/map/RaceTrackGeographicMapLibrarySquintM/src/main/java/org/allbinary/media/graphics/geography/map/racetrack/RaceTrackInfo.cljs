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

(ns RaceTrackInfo (:require-macros [JR]))

(JR/register 'RaceTrackInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :id nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :raceTrackFrictionProperties nil)
  (JR/fdefault this :foregroundBasicColor nil)
  (JR/fdefault this :backgroundBasicColor nil)
  (JR/fdefault this :qualifyTime 0)
  (JR/fdefault this :worstContinuePosition 0)
  (JR/fdefault this :totalLaps 0)
  this)

    
(defn jinit_8 [this p_id p_name p_raceTrackFrictionProperties p_foregroundBasicColor p_backgroundBasicColor p_qualifyTime p_worstContinuePosition p_totalLaps]
  (let [ l_id (volatile! p_id) l_name (volatile! p_name) l_raceTrackFrictionProperties (volatile! p_raceTrackFrictionProperties) l_foregroundBasicColor (volatile! p_foregroundBasicColor) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_qualifyTime (volatile! p_qualifyTime) l_worstContinuePosition (volatile! p_worstContinuePosition) l_totalLaps (volatile! p_totalLaps)]
    nil (jinitfields this)
        (JR/fset this :id @l_id)
        (JR/fset this :name @l_name)
        (JR/fset this :raceTrackFrictionProperties @l_raceTrackFrictionProperties)
        (JR/fset this :backgroundBasicColor @l_backgroundBasicColor)
        (JR/fset this :foregroundBasicColor @l_foregroundBasicColor)
        (JR/fset this :qualifyTime @l_qualifyTime)
        (JR/fset this :worstContinuePosition @l_worstContinuePosition)
        (JR/fset this :totalLaps @l_totalLaps))
  this)

(defn jnew_8 [p_id p_name p_raceTrackFrictionProperties p_foregroundBasicColor p_backgroundBasicColor p_qualifyTime p_worstContinuePosition p_totalLaps ]
  (let [o (JR/alloc 'RaceTrackInfo)] (jinit_8 o p_id p_name p_raceTrackFrictionProperties p_foregroundBasicColor p_backgroundBasicColor p_qualifyTime p_worstContinuePosition p_totalLaps) o))

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_setId_1 [this p_id]
  (let [ l_id (volatile! p_id)]
        (JR/fset this :id @l_id)))
(JR/signature 'RaceTrackInfo :jm_setId_1 "Ljava/lang/Integer;" 'jm_setId_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'RaceTrackInfo :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_getQualifyTime_0 [this]
  (let []
        (JR/fget this :qualifyTime)))

    
(defn jm_setQualifyTime_1 [this p_qualifyTime]
  (let [ l_qualifyTime (volatile! p_qualifyTime)]
        (JR/fset this :qualifyTime @l_qualifyTime)))
(JR/signature 'RaceTrackInfo :jm_setQualifyTime_1 "I" 'jm_setQualifyTime_1)

    
(defn jm_getWorstContinuePosition_0 [this]
  (let []
        (JR/fget this :worstContinuePosition)))

    
(defn jm_setWorstContinuePosition_1 [this p_worstContinuePosition]
  (let [ l_worstContinuePosition (volatile! p_worstContinuePosition)]
        (JR/fset this :worstContinuePosition @l_worstContinuePosition)))
(JR/signature 'RaceTrackInfo :jm_setWorstContinuePosition_1 "I" 'jm_setWorstContinuePosition_1)

    
(defn jm_getTotalLaps_0 [this]
  (let []
        (JR/fget this :totalLaps)))

    
(defn jm_setTotalLaps_1 [this p_totalLaps]
  (let [ l_totalLaps (volatile! p_totalLaps)]
        (JR/fset this :totalLaps @l_totalLaps)))
(JR/signature 'RaceTrackInfo :jm_setTotalLaps_1 "I" 'jm_setTotalLaps_1)

    
(defn jm_getForegroundBasicColor_0 [this]
  (let []
        (JR/fget this :foregroundBasicColor)))

    
(defn jm_setForegroundBasicColor_1 [this p_foregroundBasicColor]
  (let [ l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
        (JR/fset this :foregroundBasicColor @l_foregroundBasicColor)))
(JR/signature 'RaceTrackInfo :jm_setForegroundBasicColor_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setForegroundBasicColor_1)

    
(defn jm_getBackgroundBasicColor_0 [this]
  (let []
        (JR/fget this :backgroundBasicColor)))

    
(defn jm_setBackgroundBasicColor_1 [this p_backgroundBasicColor]
  (let [ l_backgroundBasicColor (volatile! p_backgroundBasicColor)]
        (JR/fset this :backgroundBasicColor @l_backgroundBasicColor)))
(JR/signature 'RaceTrackInfo :jm_setBackgroundBasicColor_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBackgroundBasicColor_1)

    
(defn jm_getRaceTrackFrictionProperties_0 [this]
  (let []
        (JR/fget this :raceTrackFrictionProperties)))

    
(defn jm_setRaceTrackFrictionProperties_1 [this p_raceTrackFrictionProperties]
  (let [ l_raceTrackFrictionProperties (volatile! p_raceTrackFrictionProperties)]
        (JR/fset this :raceTrackFrictionProperties @l_raceTrackFrictionProperties)))
(JR/signature 'RaceTrackInfo :jm_setRaceTrackFrictionProperties_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackFrictionProperties;" 'jm_setRaceTrackFrictionProperties_1)



