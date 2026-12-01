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

(ns ConstrainedMotionRectangles (:require-macros [JR]))

(JR/register 'ConstrainedMotionRectangles 'MotionRectangles '[])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "constrainedMotionRectangles_")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :motionRectangleConstraintsInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_motionRectangleConstraintsInterface p_motionRectangles]
  (let [ l_motionRectangleConstraintsInterface (volatile! p_motionRectangleConstraintsInterface) l_motionRectangles (volatile! p_motionRectangles)]
        (MotionRectangles/jinit_2 this (ConstrainedMotionRectangles/jstatic_NAME) (JR/invoke @l_motionRectangles :jm_getImageComparisonResult_0)) (jinitfields this)
        (JR/invoke this :jm_setMotionRectangleConstraintsInterface_1 @l_motionRectangleConstraintsInterface))
  this)

(defn jnew_2 [p_motionRectangleConstraintsInterface p_motionRectangles ]
  (let [o (JR/alloc 'ConstrainedMotionRectangles)] (jinit_2 o p_motionRectangleConstraintsInterface p_motionRectangles) o))

    
(defn jm_applyMotionRectangleConstraints_1 [this p_motionRectangles]
  (let [ l_motionRectangles (volatile! p_motionRectangles) l_bufferedImageArray (volatile! nil) l_bufferedImage (volatile! nil) l_vector (volatile! nil) l_vector2 (volatile! nil) l_size (volatile! nil) l_motionRectangle (volatile! nil) l_rectangle (volatile! nil) l_isTooSmall (volatile! nil) l_isAreaTooSmall (volatile! nil) l_isTooBig (volatile! nil) l_isValid (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Start - Size Before: ") (JR/s (JR/invoke (JR/invoke @l_motionRectangles :jm_getVector_0) :jm_size_0))) this "applyMotionRectangleConstraints")
        (vreset! l_bufferedImageArray (JR/invoke (JR/invoke @l_motionRectangles :jm_getImageComparisonResult_0) :jm_getBufferedImages_0))
        (vreset! l_bufferedImage (JR/aget* @l_bufferedImageArray 1))
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (vreset! l_vector2 (JR/invoke @l_motionRectangles :jm_getVector_0))
        (vreset! l_size (JR/invoke @l_vector2 :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false true (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_motionRectangle (JR/invoke @l_vector2 :jm_get_1 @l_index))
            (vreset! l_rectangle (JR/invoke @l_motionRectangle :jm_getRectangle_0))
            (vreset! l_isTooSmall (JR/invoke (JR/invoke this :jm_getMotionRectangleConstraintsInterface_0) :jm_isTooSmall_1 @l_rectangle))
            (if @l_isTooSmall
                (do
                (JR/jcontinue)))
            (vreset! l_isAreaTooSmall (JR/invoke (JR/invoke this :jm_getMotionRectangleConstraintsInterface_0) :jm_isAreaTooSmall_1 @l_rectangle))
            (if @l_isAreaTooSmall
                (do
                (JR/jcontinue)))
            (vreset! l_isTooBig (JR/invoke (JR/invoke this :jm_getMotionRectangleConstraintsInterface_0) :jm_isTooBig_1 @l_rectangle))
            (if @l_isTooBig
                (do
                (JR/jcontinue)))
            (vreset! l_isValid (JR/invoke (JR/invoke this :jm_getMotionRectangleConstraintsInterface_0) :jm_isValid_3 (JR/invoke (JR/invoke this :jm_getImageComparisonResult_0) :jm_getFrameTwo_0) @l_bufferedImage (JR/invoke @l_motionRectangle :jm_getRectangle_0)))
            (if (not @l_isValid)
                (do
                (JR/jcontinue)))
            (if (and (and (and (not @l_isTooSmall) (not @l_isAreaTooSmall)) (not @l_isTooBig)) @l_isValid)
                (do
                (JR/invoke @l_vector :jm_add_1 @l_motionRectangle)))))
        (JR/invoke this :jm_setVector_1 @l_vector)))
(JR/signature 'ConstrainedMotionRectangles :jm_applyMotionRectangleConstraints_1 "Lorg/allbinary/media/image/comparison/motion/MotionRectangles;" 'jm_applyMotionRectangleConstraints_1)

    
(defn jm_getMotionRectangleConstraintsInterface_0 [this]
  (let []
        (JR/fget this :motionRectangleConstraintsInterface)))

    
(defn jm_setMotionRectangleConstraintsInterface_1 [this p_motionRectangleConstraintsInterface]
  (let [ l_motionRectangleConstraintsInterface (volatile! p_motionRectangleConstraintsInterface)]
        (JR/fset this :motionRectangleConstraintsInterface @l_motionRectangleConstraintsInterface)))
(JR/signature 'ConstrainedMotionRectangles :jm_setMotionRectangleConstraintsInterface_1 "Lorg/allbinary/media/image/comparison/motion/MotionRectangleConstraintsInterface;" 'jm_setMotionRectangleConstraintsInterface_1)



