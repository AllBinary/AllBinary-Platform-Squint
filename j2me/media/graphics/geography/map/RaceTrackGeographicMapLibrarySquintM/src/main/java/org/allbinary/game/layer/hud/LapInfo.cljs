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
;; package org.allbinary.game.layer.hud

(ns LapInfo (:require-macros [JR]))

(JR/register 'LapInfo nil '[])

(def jsv_NULL_LAP_INFO (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_LAP_INFO [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_LAP_INFO)
(defn jstatic_set_NULL_LAP_INFO [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_LAP_INFO v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_LAP_INFO (LapInfo/jnew_1 (int (JR/unchecked-negate (JR/c2i 1)))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :numberOfLaps 0)
  (JR/fdefault this :totalLaps 0)
  this)

    
(defn jinit_1 [this p_totalLaps]
  (let [ l_totalLaps (volatile! p_totalLaps)]
    nil (jinitfields this)
        (JR/fset this :totalLaps @l_totalLaps)
        (JR/fset this :numberOfLaps 1))
  this)

(defn jnew_1 [p_totalLaps ]
  (let [o (JR/alloc 'LapInfo)] (jinit_1 o p_totalLaps) o))

    
(defn jm_add_0 [this]
  (let []
        (JR/finc this :numberOfLaps 1 :int false)))

    
(defn jm_getCurrentLap_0 [this]
  (let []
        (JR/fget this :numberOfLaps)))

    
(defn jm_getTotalLaps_0 [this]
  (let []
        (JR/fget this :totalLaps)))

    
(defn jm_isDone_0 [this]
  (let [](JR/method
        (if (>= (JR/fget this :numberOfLaps) (JR/fget this :totalLaps))
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "isDone: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isDone_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " CurrentLap: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getCurrentLap_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Total Laps: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getTotalLaps_0))
        (JR/to-string-of @l_stringBuffer)))



