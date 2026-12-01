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
;; package org.allbinary.game.displayable.canvas

(ns EndGameInfo (:require-macros [JR]))

(JR/register 'EndGameInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NORMAL_GAME_OVER nil)
  (JR/fdefault this :NORMAL_GAME_OVER_WIN nil)
  (JR/fdefault this :gameOverStr nil)
  (JR/fdefault this :winStr nil)
    (JR/fset this :NORMAL_GAME_OVER "Game Over")
    (JR/fset this :NORMAL_GAME_OVER_WIN "You Won")
    (JR/fset this :gameOverStr (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :winStr (JR/fget this :gameOverStr))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'EndGameInfo)] (jinit_0 o) o))

    
(defn jm_update_2 [this p_gameInfo p_myCanvas]
  (let [ l_gameInfo (volatile! p_gameInfo) l_myCanvas (volatile! p_myCanvas)]
        (JR/invoke this :jm_setGameOverStr_1 (JR/fget this :NORMAL_GAME_OVER))
        (JR/invoke this :jm_setWinStr_1 (JR/fget this :NORMAL_GAME_OVER_WIN))))
(JR/signature 'EndGameInfo :jm_update_2 "Lorg/allbinary/game/GameInfo;Lorg/allbinary/graphics/displayable/MyCanvas;" 'jm_update_2)

    
(defn jm_getGameOverStr_0 [this]
  (let []
        (JR/fget this :gameOverStr)))

    
(defn jm_setGameOverStr_1 [this p_gameOverStr]
  (let [ l_gameOverStr (volatile! p_gameOverStr)]
        (JR/fset this :gameOverStr @l_gameOverStr)))
(JR/signature 'EndGameInfo :jm_setGameOverStr_1 "Ljava/lang/String;" 'jm_setGameOverStr_1)

    
(defn jm_getWinStr_0 [this]
  (let []
        (JR/fget this :winStr)))

    
(defn jm_setWinStr_1 [this p_winStr]
  (let [ l_winStr (volatile! p_winStr)]
        (JR/fset this :winStr @l_winStr)))
(JR/signature 'EndGameInfo :jm_setWinStr_1 "Ljava/lang/String;" 'jm_setWinStr_1)



