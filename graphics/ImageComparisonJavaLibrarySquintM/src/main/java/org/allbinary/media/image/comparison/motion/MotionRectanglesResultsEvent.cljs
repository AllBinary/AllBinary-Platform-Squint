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
;; package org.allbinary.media.image.comparison.motion

(ns MotionRectanglesResultsEvent (:require-macros [JR]))

(JR/register 'MotionRectanglesResultsEvent 'AllBinaryEventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :frame nil)
  (JR/fdefault this :motionRectangles nil)
  this)

    
(defn jinit_3 [this p_anyType p_frame p_motionRectangles]
  (let [ l_anyType (volatile! p_anyType) l_frame (volatile! p_frame) l_motionRectangles (volatile! p_motionRectangles)]
        (AllBinaryEventObject/jinit_1 this @l_anyType) (jinitfields this)
        (JR/fset this :frame @l_frame)
        (JR/invoke this :jm_setMotionRectangles_1 @l_motionRectangles))
  this)

(defn jnew_3 [p_anyType p_frame p_motionRectangles ]
  (let [o (JR/alloc 'MotionRectanglesResultsEvent)] (jinit_3 o p_anyType p_frame p_motionRectangles) o))

    
(defn jm_getMotionRectangles_0 [this]
  (let []
        (JR/fget this :motionRectangles)))

    
(defn jm_setMotionRectangles_1 [this p_motionRectangles]
  (let [ l_motionRectangles (volatile! p_motionRectangles)]
        (JR/fset this :motionRectangles @l_motionRectangles)))
(JR/signature 'MotionRectanglesResultsEvent :jm_setMotionRectangles_1 "Lorg/allbinary/media/image/comparison/motion/MotionRectangles;" 'jm_setMotionRectangles_1)

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/fget this :frame)))



