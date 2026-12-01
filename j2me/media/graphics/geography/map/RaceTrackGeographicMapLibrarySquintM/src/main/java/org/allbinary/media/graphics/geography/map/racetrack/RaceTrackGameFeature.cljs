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

(ns RaceTrackGameFeature (:require-macros [JR]))

(JR/register 'RaceTrackGameFeature 'GameFeature '[])

(def jsv_MINI_MAP (atom nil))
(def jsv_AUTO_FINISH_AI (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MINI_MAP [] (JR/ensure-init jclinit-state jclinit) @jsv_MINI_MAP)
(defn jstatic_set_MINI_MAP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MINI_MAP v))
(defn jstatic_AUTO_FINISH_AI [] (JR/ensure-init jclinit-state jclinit) @jsv_AUTO_FINISH_AI)
(defn jstatic_set_AUTO_FINISH_AI [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_AUTO_FINISH_AI v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MINI_MAP (RaceTrackGameFeature/jnew_1 "Mini Map"))
    (reset! jsv_AUTO_FINISH_AI (RaceTrackGameFeature/jnew_1 "Auto Finish AI"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (GameFeature/jinit_1 this @l_name) (jinitfields this))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'RaceTrackGameFeature)] (jinit_1 o p_name) o))



