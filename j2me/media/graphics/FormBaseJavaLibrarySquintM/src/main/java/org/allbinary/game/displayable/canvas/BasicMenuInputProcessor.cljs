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

(ns BasicMenuInputProcessor (:require-macros [JR]))

(JR/register 'BasicMenuInputProcessor 'PlayerGameInput '[BaseMotionGestureEventListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :motionGestureEventList nil)
  (JR/fdefault this :canvas nil)
    (JR/fset this :motionGestureEventList (BasicArrayListD/jnew_0))
    (JR/fset this :canvas (JR/sget 'NullCanvas "NULL_CANVAS"))
  this)

    
(defn jinit_3 [this p_gameKeyEventList p_playerInputId p_gameCanvas]
  (let [ l_gameKeyEventList (volatile! p_gameKeyEventList) l_playerInputId (volatile! p_playerInputId) l_gameCanvas (volatile! p_gameCanvas)]
        (PlayerGameInput/jinit_3 this @l_gameKeyEventList (BasicArrayListD/jnew_0) @l_playerInputId) (jinitfields this)
        (JR/fset this :canvas @l_gameCanvas))
  this)

(defn jnew_3 [p_gameKeyEventList p_playerInputId p_gameCanvas ]
  (let [o (JR/alloc 'BasicMenuInputProcessor)] (jinit_3 o p_gameKeyEventList p_playerInputId p_gameCanvas) o))

    
(defn jm_onMotionGestureEvent_1 [this p_motionGestureEvent]
  (let [ l_motionGestureEvent (volatile! p_motionGestureEvent)]
        (JR/invoke (JR/fget this :motionGestureEventList) :jm_add_1 @l_motionGestureEvent)))
(JR/signature 'BasicMenuInputProcessor :jm_onMotionGestureEvent_1 "Lorg/allbinary/input/motion/gesture/observer/MotionGestureEvent;" 'jm_onMotionGestureEvent_1)

    
(defn jm_onScrolledMotionGestureEvent_1 [this p_motionGestureEvent]
  (let [ l_motionGestureEvent (volatile! p_motionGestureEvent)]
        nil))
(JR/signature 'BasicMenuInputProcessor :jm_onScrolledMotionGestureEvent_1 "Lorg/allbinary/input/motion/gesture/observer/MotionGestureEvent;" 'jm_onScrolledMotionGestureEvent_1)

    
(defn jm_setCanvas_1 [this p_canvas]
  (let [ l_canvas (volatile! p_canvas)]
        (JR/fset this :canvas @l_canvas)))
(JR/signature 'BasicMenuInputProcessor :jm_setCanvas_1 "Lorg/allbinary/graphics/displayable/MyCanvas;" 'jm_setCanvas_1)

    
(defn jm_getCanvas_0 [this]
  (let []
        (JR/fget this :canvas)))

    
(defn jm_processInputList_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))



