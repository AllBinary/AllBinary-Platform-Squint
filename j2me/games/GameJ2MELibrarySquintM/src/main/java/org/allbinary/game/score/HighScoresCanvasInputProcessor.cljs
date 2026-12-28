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
;; package org.allbinary.game.score

(ns HighScoresCanvasInputProcessor (:require-macros [JR]))

(JR/register 'HighScoresCanvasInputProcessor 'PlayerGameInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :highScoresCanvas nil)
  this)

    
(defn jinit_1 [this p_highScoresCanvas]
  (let [ l_highScoresCanvas p_highScoresCanvas]
        (PlayerGameInput/jinit_3 this (BasicArrayListD/jnew_0) (BasicArrayListD/jnew_0) (int (JR/unchecked-negate (JR/c2i 1)))) (jinitfields this)
        (JR/fset this :highScoresCanvas l_highScoresCanvas))
  this)

(defn jnew_1 [p_highScoresCanvas ]
  (let [o (JR/alloc 'HighScoresCanvasInputProcessor)] (jinit_1 o p_highScoresCanvas) o))

    
(defn jm_open_0 [this]
  (let []
        nil))

    
(defn jm_close_0 [this]
  (let []
        nil))

    
(defn jm_onPressGameKeyEvent_1 [this p_gameKeyEvent]
  (let [ l_gameKeyEvent p_gameKeyEvent]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke-super 'PlayerGameInput this :jm_onPressGameKeyEvent_1 l_gameKeyEvent)
            (JR/invoke this :jm_update_0))))
(JR/signature 'HighScoresCanvasInputProcessor :jm_onPressGameKeyEvent_1 "Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_onPressGameKeyEvent_1)

    
(defn jm_onDownGameKeyEvent_1 [this p_gameKeyEvent]
  (let [ l_gameKeyEvent p_gameKeyEvent]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke-super 'PlayerGameInput this :jm_onDownGameKeyEvent_1 l_gameKeyEvent)
            (JR/invoke this :jm_update_0))))
(JR/signature 'HighScoresCanvasInputProcessor :jm_onDownGameKeyEvent_1 "Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_onDownGameKeyEvent_1)

    
(defn jm_onUpGameKeyEvent_1 [this p_gameKeyEvent]
  (let [ l_gameKeyEvent p_gameKeyEvent]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke-super 'PlayerGameInput this :jm_onUpGameKeyEvent_1 l_gameKeyEvent)
            (JR/invoke this :jm_update_0))))
(JR/signature 'HighScoresCanvasInputProcessor :jm_onUpGameKeyEvent_1 "Lorg/allbinary/game/input/event/GameKeyEvent;" 'jm_onUpGameKeyEvent_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics p_graphics]
        nil))
(JR/signature 'HighScoresCanvasInputProcessor :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_getHighScoresCanvas_0 [this]
  (let []
        (JR/fget this :highScoresCanvas)))



