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
;; package org.allbinary.game.input.motion.action

(ns GameKeyCompleteMotionGestureInputEvent (:require-macros [JR]))

(JR/register 'GameKeyCompleteMotionGestureInputEvent 'CompleteMotionGestureInputEvent '[GameKeyEventSourceInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :gameKey nil)
  (JR/fdefault this :gameKeyEvent nil)
    (JR/fset this :gameKey (JR/sget 'GameKey "NULL_GAME_KEY"))
    (JR/fset this :gameKeyEvent (JR/sget 'GameKeyEvent "NONE"))
  this)

    
(defn jinit_3 [this p_name p_motionGestureInput p_inputToGameKeyMapping]
  (let [ l_name (volatile! p_name) l_motionGestureInput (volatile! p_motionGestureInput) l_inputToGameKeyMapping (volatile! p_inputToGameKeyMapping)]
        (CompleteMotionGestureInputEvent/jinit_2 this @l_name @l_motionGestureInput) (jinitfields this))
  this)

(defn jnew_3 [p_name p_motionGestureInput p_inputToGameKeyMapping ]
  (let [o (JR/alloc 'GameKeyCompleteMotionGestureInputEvent)] (jinit_3 o p_name p_motionGestureInput p_inputToGameKeyMapping) o))

    
(defn jm_getSourceId_0 [this]
  (let []
        0))

    
(defn jm_update_0 [this]
  (let []
        nil))

    
(defn jm_setGameKeyEvent_1 [this p_gameKeyEvent]
  (let [ l_gameKeyEvent (volatile! p_gameKeyEvent)]
        (JR/fset this :gameKeyEvent @l_gameKeyEvent)))
(JR/signature 'GameKeyCompleteMotionGestureInputEvent :jm_setGameKeyEvent_1 "Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_setGameKeyEvent_1)

    
(defn jm_getGameKeyEvent_0 [this]
  (let []
        (JR/fget this :gameKeyEvent)))

    
(defn jm_setGameKey_1 [this p_gameKey]
  (let [ l_gameKey (volatile! p_gameKey)]
        (JR/fset this :gameKey @l_gameKey)))
(JR/signature 'GameKeyCompleteMotionGestureInputEvent :jm_setGameKey_1 "Lorg/allbinary/game/input/GameKey;" 'jm_setGameKey_1)

    
(defn jm_getGameKey_0 [this]
  (let []
        (JR/fget this :gameKey)))



