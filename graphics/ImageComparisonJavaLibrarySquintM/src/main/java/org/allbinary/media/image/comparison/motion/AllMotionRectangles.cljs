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

(ns AllMotionRectangles (:require-macros [JR]))

(JR/register 'AllMotionRectangles 'MotionRectangles '[])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "allMotionRectangles_")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_imageComparisonResult]
  (let [ l_imageComparisonResult (volatile! p_imageComparisonResult)]
        (MotionRectangles/jinit_2 this (AllMotionRectangles/jstatic_NAME) @l_imageComparisonResult) (jinitfields this)
        (JR/invoke this :jm_createMotionRectangles_1 @l_imageComparisonResult))
  this)

(defn jnew_1 [p_imageComparisonResult ]
  (let [o (JR/alloc 'AllMotionRectangles)] (jinit_1 o p_imageComparisonResult) o))

    
(defn jm_createMotionRectangles_1 [this p_imageComparisonInfo]
  (let [ l_imageComparisonInfo (volatile! p_imageComparisonInfo) l_vector (volatile! nil) l_size (volatile! nil) l_pixelDelta (volatile! nil) l_index (volatile! nil)]
        (vreset! l_vector (JR/invoke @l_imageComparisonInfo :jm_getNonMatchingPixelVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_pixelDelta (JR/invoke @l_vector :jm_get_1 @l_index))
            (JR/invoke this :jm_addPixelDeltaToAMotionRectangle_1 @l_pixelDelta)))))
(JR/signature 'AllMotionRectangles :jm_createMotionRectangles_1 "Lorg/allbinary/media/image/comparison/ImageComparisonResult;" 'jm_createMotionRectangles_1)

    
(defn jm_addPixelDeltaToExistingMotionRectangle_1 [this p_pixelDelta]
  (let [ l_pixelDelta (volatile! p_pixelDelta) l_vector (volatile! nil) l_size (volatile! nil) l_motionRectangle (volatile! nil) l_newWidth (volatile! nil) l_newHeight (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_vector (JR/invoke this :jm_getVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_motionRectangle (JR/invoke @l_vector :jm_get_1 @l_index))
            (if (JR/invoke this :jm_shouldPixelDeltaPartOfMotionRectangle_2 @l_motionRectangle @l_pixelDelta)
                (do
                (vreset! l_newWidth (int (JR/unchecked-subtract (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getX_0) (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :x))))
                (vreset! l_newHeight (int (JR/unchecked-subtract (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getY_0) (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :y))))
                (if (< @l_newWidth (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :width))
                    (do
                    (vreset! l_newWidth (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :width))))
                (if (< @l_newHeight (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :height))
                    (do
                    (vreset! l_newHeight (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :height))))
                (JR/invoke (JR/invoke @l_motionRectangle :jm_getRectangle_0) :jm_setSize_2 @l_newWidth @l_newHeight)
                (JR/jreturn true)))))
        false)))
(JR/signature 'AllMotionRectangles :jm_addPixelDeltaToExistingMotionRectangle_1 "Lorg/allbinary/media/image/comparison/pixel/PixelDelta;" 'jm_addPixelDeltaToExistingMotionRectangle_1)

    
(defn jm_addPixelDeltaToAMotionRectangle_1 [this p_pixelDelta]
  (let [ l_pixelDelta (volatile! p_pixelDelta) l_newRectangle (volatile! nil) l_motionRectangle (volatile! nil)]
        (if (not (JR/invoke this :jm_addPixelDeltaToExistingMotionRectangle_1 @l_pixelDelta))
            (do
            (vreset! l_newRectangle (JR/jvm-new java.awt.Rectangle (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getX_0) (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getY_0) 1 1))
            (vreset! l_motionRectangle (MotionRectangle/jnew_1 @l_newRectangle))
            (JR/invoke (JR/invoke @l_motionRectangle :jm_getPixelDeltaVector_0) :jm_add_1 @l_pixelDelta)
            (JR/invoke (JR/invoke this :jm_getVector_0) :jm_add_1 @l_motionRectangle)))))
(JR/signature 'AllMotionRectangles :jm_addPixelDeltaToAMotionRectangle_1 "Lorg/allbinary/media/image/comparison/pixel/PixelDelta;" 'jm_addPixelDeltaToAMotionRectangle_1)

    
(defn jm_shouldPixelDeltaPartOfMotionRectangle_2 [this p_motionRectangle p_pixelDelta]
  (let [ l_motionRectangle (volatile! p_motionRectangle) l_pixelDelta (volatile! p_pixelDelta) l_isPixelLeftOfTheRectangle (volatile! nil)](JR/method
        (vreset! l_isPixelLeftOfTheRectangle false)
        (if (> (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :y) (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getY_0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "PixelAboveTheRectangle"))))
        (if (> (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :x) (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getX_0))
            (do
            (vreset! l_isPixelLeftOfTheRectangle true)))
        (if (not @l_isPixelLeftOfTheRectangle)
            (do
            (JR/jreturn (JR/invoke this :jm_isPixelDeltaLikelyPartOfMotionRectangle_2 @l_motionRectangle @l_pixelDelta))))
        false)))
(JR/signature 'AllMotionRectangles :jm_shouldPixelDeltaPartOfMotionRectangle_2 "Lorg/allbinary/media/image/comparison/motion/MotionRectangle;Lorg/allbinary/media/image/comparison/pixel/PixelDelta;" 'jm_shouldPixelDeltaPartOfMotionRectangle_2)

    
(defn jm_isPixelDeltaLikelyPartOfMotionRectangle_2 [this p_motionRectangle p_pixelDelta]
  (let [ l_motionRectangle (volatile! p_motionRectangle) l_pixelDelta (volatile! p_pixelDelta) l_maxX (volatile! nil) l_maxY (volatile! nil) l_horizontalDistance (volatile! nil) l_verticalDistance (volatile! nil)](JR/method
        (vreset! l_maxX (int (JR/unchecked-add (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :x) (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :width))))
        (vreset! l_maxY (int (JR/unchecked-add (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :y) (JR/fget (JR/invoke @l_motionRectangle :jm_getRectangle_0) :height))))
        (vreset! l_horizontalDistance (int (JR/unchecked-subtract (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getX_0) @l_maxX)))
        (vreset! l_verticalDistance (int (JR/unchecked-subtract (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getY_0) @l_maxY)))
        (if (and (< @l_horizontalDistance (JR/fget this :MAX_PIXEL_DISTANCE_THRESHOLD)) (< @l_verticalDistance (JR/fget this :MAX_PIXEL_DISTANCE_THRESHOLD)))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'AllMotionRectangles :jm_isPixelDeltaLikelyPartOfMotionRectangle_2 "Lorg/allbinary/media/image/comparison/motion/MotionRectangle;Lorg/allbinary/media/image/comparison/pixel/PixelDelta;" 'jm_isPixelDeltaLikelyPartOfMotionRectangle_2)



