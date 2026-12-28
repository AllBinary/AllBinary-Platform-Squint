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
;; package org.allbinary.input.motion.gesture.observer

(ns MotionEventCircularPool (:require-macros [JR]))

(JR/register 'MotionEventCircularPool nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :MIN 0)
  (JR/fdefault this :eventPool nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :MIN (JR/invoke (JR/fget (JR/scall 'TouchMotionGestureFactory :jm_getInstance_0) :LAST_MOTION) :jm_getId_0))
    (JR/fset this :eventPool (AllBinaryEventCircularPool/jnew_1 (int (JR/unchecked-subtract (int (JR/unchecked-subtract (JR/fget (JR/scall 'InputFactory :jm_getInstance_0) :MAX) 1)) (JR/fget this :MIN)))))
  this)

    
(defn jm_createPool_1 [p_id]
  (let [this nil l_id p_id]
        (MotionEventCircularPool/jnew_1 l_id)))

    
(defn jinit_1 [this p_id]
  (let [ l_id p_id]
    nil (jinitfields this)
        (JR/invoke (JR/fget this :eventPool) :jm_initAllBinaryEventCircularPool_1 (MotionEventFactory/jnew_2 (JR/fget this :eventPool) l_id)))
  this)

(defn jnew_1 [p_id ]
  (let [o (JR/alloc 'MotionEventCircularPool)] (jinit_1 o p_id) o))

    
(defn jm_getInstance_1 [this p_motionGestureInput]
  (let [ l_motionGestureInput p_motionGestureInput](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/invoke (JR/fget this :eventPool) :jm_getInstance_1 (int (JR/unchecked-subtract (JR/invoke l_motionGestureInput :jm_getId_0) (JR/fget this :MIN)))))))))
(JR/signature 'MotionEventCircularPool :jm_getInstance_1 "Lorg/allbinary/input/motion/gesture/MotionGestureInput;" 'jm_getInstance_1)



