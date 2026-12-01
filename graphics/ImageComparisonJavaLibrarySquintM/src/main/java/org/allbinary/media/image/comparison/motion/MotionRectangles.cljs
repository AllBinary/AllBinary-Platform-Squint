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

(ns MotionRectangles (:require-macros [JR]))

(JR/register 'MotionRectangles nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :rectangleVector nil)
  (JR/fdefault this :imageComparisonResult nil)
  (JR/fdefault this :MAX_PIXEL_DISTANCE_THRESHOLD 0)
    (JR/fset this :MAX_PIXEL_DISTANCE_THRESHOLD 2)
  this)

    
(defn jinit_2 [this p_name p_imageComparisonResult]
  (let [ l_name (volatile! p_name) l_imageComparisonResult (volatile! p_imageComparisonResult)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/invoke this :jm_setImageComparisonResult_1 @l_imageComparisonResult)
        (JR/invoke this :jm_setVector_1 (BasicArrayListD/jnew_0)))
  this)

(defn jnew_2 [p_name p_imageComparisonResult ]
  (let [o (JR/alloc 'MotionRectangles)] (jinit_2 o p_name p_imageComparisonResult) o))

    
(defn jm_getVector_0 [this]
  (let []
        (JR/fget this :rectangleVector)))

    
(defn jm_setVector_1 [this p_rectangleVector]
  (let [ l_rectangleVector (volatile! p_rectangleVector)]
        (JR/fset this :rectangleVector @l_rectangleVector)))
(JR/signature 'MotionRectangles :jm_setVector_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setVector_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getImageComparisonResult_0 [this]
  (let []
        (JR/fget this :imageComparisonResult)))

    
(defn jm_setImageComparisonResult_1 [this p_imageComparisonResult]
  (let [ l_imageComparisonResult (volatile! p_imageComparisonResult)]
        (JR/fset this :imageComparisonResult @l_imageComparisonResult)))
(JR/signature 'MotionRectangles :jm_setImageComparisonResult_1 "Lorg/allbinary/media/image/comparison/ImageComparisonResult;" 'jm_setImageComparisonResult_1)



