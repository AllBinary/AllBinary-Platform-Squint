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
;; package org.allbinary.game

(ns Intermission (:require-macros [JR]))

(JR/register 'Intermission nil '[IntermissionInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :enabled false)
  (JR/fdefault this :timeElapsedHelper nil)
  (JR/fdefault this :intermissionEnableListener nil)
    (JR/fset this :timeElapsedHelper (TimeDelayHelper/jnew_1 0))
    (JR/fset this :intermissionEnableListener (JR/scall 'NullIntermissionEnableListener :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Intermission)] (jinit_0 o) o))

    
(defn jm_setListener_1 [this p_enableListener]
  (let [ l_enableListener (volatile! p_enableListener)]
        (JR/fset this :intermissionEnableListener @l_enableListener)))
(JR/signature 'Intermission :jm_setListener_1 "Lorg/allbinary/game/IntermissionEnableListenerInterface;" 'jm_setListener_1)

    
(defn jm_getTimeDelayHelper_0 [this]
  (let []
        (JR/fget this :timeElapsedHelper)))

    
(defn jm_setEnabled_1 [this p_enabled]
  (let [ l_enabled (volatile! p_enabled)]
        (JR/fset this :enabled @l_enabled)
        (if (JR/invoke this :jm_isEnabled_0)
            (do
            (JR/invoke (JR/invoke this :jm_getTimeDelayHelper_0) :jm_setStartTimeTNT_0)))
        (JR/invoke (JR/fget this :intermissionEnableListener) :jm_notifyIntermission_1 @l_enabled)))
(JR/signature 'Intermission :jm_setEnabled_1 "Z" 'jm_setEnabled_1)

    
(defn jm_isEnabled_0 [this]
  (let []
        (JR/fget this :enabled)))



