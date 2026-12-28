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

(ns ConsolidateMotionRectangles (:require-macros [JR]))

(JR/register 'ConsolidateMotionRectangles 'MotionRectangles '[])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "consolidatedMotionRectangles_")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_motionRectangles]
  (let [ l_motionRectangles p_motionRectangles l_vector (volatile! nil) l_size (volatile! nil) l_motionRectangle (volatile! nil) l_index (volatile! nil)]
        (MotionRectangles/jinit_2 this (ConsolidateMotionRectangles/jstatic_NAME) (JR/invoke l_motionRectangles :jm_getImageComparisonResult_0)) (jinitfields this)
        (vreset! l_vector (JR/invoke l_motionRectangles :jm_getVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_motionRectangle (JR/invoke @l_vector :jm_get_1 @l_index))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke @l_motionRectangle :jm_clone_0))))
        (ConsolidateMotionRectangles/jm_consolidateMotionRectangles_0 this))
  this)

(defn jnew_1 [p_motionRectangles ]
  (let [o (JR/alloc 'ConsolidateMotionRectangles)] (jinit_1 o p_motionRectangles) o))

    
(defn jm_consolidateMotionRectangles_0 [this]
  (let [ l_vector (volatile! nil) l_removeVector (volatile! nil) l_size (volatile! nil) l_motionRectangle (volatile! nil) l_motionRectangle2 (volatile! nil) l_rectangle (volatile! nil) l_rectangle2 (volatile! nil) l_x2 (volatile! nil) l_y2 (volatile! nil) l_rightX (volatile! nil) l_bottomY (volatile! nil) l_i (volatile! nil) l_index (volatile! nil)]
        (vreset! l_vector (JR/invoke this :jm_getVector_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Start - Size Before: ") (JR/s (JR/invoke @l_vector :jm_size_0))) this "consolidateMotionRectangleConstraints")
        (vreset! l_removeVector (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_motionRectangle (JR/invoke @l_vector :jm_get_1 @l_index))
            (do (vreset! l_i (int (JR/unchecked-add @l_index 1)))
                (JR/jfor false false (< @l_i (JR/invoke @l_vector :jm_size_0)) (do (JR/vinc l_i 1 :int false))
                (vreset! l_motionRectangle2 (JR/invoke @l_vector :jm_get_1 @l_i))
                (vreset! l_rectangle (JR/invoke @l_motionRectangle :jm_getRectangle_0))
                (vreset! l_rectangle2 (JR/invoke @l_motionRectangle2 :jm_getRectangle_0))
                (vreset! l_x2 (int (JR/unchecked-add (JR/fget @l_rectangle :x) (JR/fget @l_rectangle :width))))
                (vreset! l_y2 (int (JR/unchecked-add (JR/fget @l_rectangle :y) (JR/fget @l_rectangle :height))))
                (vreset! l_rightX (int (JR/unchecked-add (JR/fget @l_rectangle2 :x) (JR/fget @l_rectangle2 :width))))
                (vreset! l_bottomY (int (JR/unchecked-add (JR/fget @l_rectangle2 :y) (JR/fget @l_rectangle2 :height))))
                (if (and (and (and (<= (JR/fget @l_rectangle :x) (JR/fget @l_rectangle2 :x)) (<= (JR/fget @l_rectangle :y) (JR/fget @l_rectangle2 :y))) (>= @l_x2 @l_rightX)) (>= @l_y2 @l_bottomY))
                    (do
                    (JR/invoke @l_removeVector :jm_add_1 @l_motionRectangle2)))))))
        (ConsolidateMotionRectangles/jm_remove_1 this @l_removeVector)))

    
(defn jm_remove_1 [this p_removeVector]
  (let [ l_removeVector p_removeVector l_vector (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_vector (JR/invoke this :jm_getVector_0))
        (vreset! l_size (JR/invoke l_removeVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_vector :jm_remove_1 (JR/invoke l_removeVector :jm_get_1 @l_index))))))
(JR/signature 'ConsolidateMotionRectangles :jm_remove_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_remove_1)



