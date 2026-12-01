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

(ns DynamicRaceTracksPathPrinter (:require-macros [JR]))

(JR/register 'DynamicRaceTracksPathPrinter 'RaceTracksPathPrinter '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (RaceTracksPathPrinter/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DynamicRaceTracksPathPrinter)] (jinit_0 o) o))

    
(defn jm_printAllPaths_3 [this p_raceTrackGeographicMapInterfaceFactoryInterface p_pathFindingInfo p_size]
  (let [ l_raceTrackGeographicMapInterfaceFactoryInterface (volatile! p_raceTrackGeographicMapInterfaceFactoryInterface) l_pathFindingInfo (volatile! p_pathFindingInfo) l_size (volatile! p_size) l_geographicMapInterface (volatile! nil) l_list (volatile! nil) l_index (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_geographicMapInterface (JR/invoke @l_raceTrackGeographicMapInterfaceFactoryInterface :jm_getTrackInstance_1 (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 @l_index)))
                (vreset! l_list (JR/invoke (JR/scall 'PathGenerator :jm_getInstance_0) :jm_createList_4 @l_geographicMapInterface (JR/scall 'RaceTrackRoadsGeographicMapCellHistoryFactory :jm_getInstance_0) @l_pathFindingInfo 10))
                (JR/println* (str (JR/s "Track ") (JR/s @l_index)))
                (JR/invoke this :jm_printPaths_1 @l_list))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :PROCESS) @l_e)) :else (throw jt)))))))
(JR/signature 'DynamicRaceTracksPathPrinter :jm_printAllPaths_3 "Lorg/allbinary/media/graphics/geography/map/racetrack/RaceTrackGeographicMapInterfaceFactoryInterface;Lorg/allbinary/media/graphics/geography/pathfinding/PathFindingInfo;I" 'jm_printAllPaths_3)



