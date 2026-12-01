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
;; package org.allbinary.input.automation.module

(ns MotionRectangleConstraints (:require-macros [JR]))

(JR/register 'MotionRectangleConstraints nil '[MotionRectangleConstraintsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :minDimension nil)
  (JR/fdefault this :maxDimension nil)
  (JR/fdefault this :maxMotionRectangles 0)
  (JR/fdefault this :minArea 0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MotionRectangleConstraints)] (jinit_0 o) o))

    
(defn jm_getMinDimension_0 [this]
  (let []
        (JR/fget this :minDimension)))

    
(defn jm_getMaxDimension_0 [this]
  (let []
        (JR/fget this :maxDimension)))

    
(defn jm_isTooSmall_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (if (or (< (JR/fget @l_rectangle :width) (JR/fget (JR/invoke this :jm_getMinDimension_0) :width)) (< (JR/fget @l_rectangle :height) (JR/fget (JR/invoke this :jm_getMinDimension_0) :height)))
            (do
            true)
            (do
            false))))
(JR/signature 'MotionRectangleConstraints :jm_isTooSmall_1 "Ljava/awt/Rectangle;" 'jm_isTooSmall_1)

    
(defn jm_isAreaTooSmall_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (if (< (JR/imul (JR/fget @l_rectangle :width) (JR/fget @l_rectangle :height)) (JR/invoke this :jm_getMinArea_0))
            (do
            true)
            (do
            false))))
(JR/signature 'MotionRectangleConstraints :jm_isAreaTooSmall_1 "Ljava/awt/Rectangle;" 'jm_isAreaTooSmall_1)

    
(defn jm_isTooBig_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (if (or (> (JR/fget @l_rectangle :width) (JR/fget (JR/invoke this :jm_getMaxDimension_0) :width)) (> (JR/fget @l_rectangle :height) (JR/fget (JR/invoke this :jm_getMaxDimension_0) :height)))
            (do
            true)
            (do
            false))))
(JR/signature 'MotionRectangleConstraints :jm_isTooBig_1 "Ljava/awt/Rectangle;" 'jm_isTooBig_1)

    
(defn jm_isValid_3 [this p_frame p_bufferedImage p_rectangle]
  (let [ l_frame (volatile! p_frame) l_bufferedImage (volatile! p_bufferedImage) l_rectangle (volatile! p_rectangle)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'MotionRectangleConstraints :jm_isValid_3 "Ljava/lang/Long;Ljava/awt/image/BufferedImage;Ljava/awt/Rectangle;" 'jm_isValid_3)

    
(defn jm_setMinDimension_1 [this p_minDimension]
  (let [ l_minDimension (volatile! p_minDimension)]
        (JR/fset this :minDimension @l_minDimension)))
(JR/signature 'MotionRectangleConstraints :jm_setMinDimension_1 "Ljava/awt/Dimension;" 'jm_setMinDimension_1)

    
(defn jm_setMaxDimension_1 [this p_maxDimension]
  (let [ l_maxDimension (volatile! p_maxDimension)]
        (JR/fset this :maxDimension @l_maxDimension)))
(JR/signature 'MotionRectangleConstraints :jm_setMaxDimension_1 "Ljava/awt/Dimension;" 'jm_setMaxDimension_1)

    
(defn jm_getMaxMotionRectangles_0 [this]
  (let []
        (JR/fget this :maxMotionRectangles)))

    
(defn jm_setMaxMotionRectangles_1 [this p_maxMotionRectangles]
  (let [ l_maxMotionRectangles (volatile! p_maxMotionRectangles)]
        (JR/fset this :maxMotionRectangles @l_maxMotionRectangles)))
(JR/signature 'MotionRectangleConstraints :jm_setMaxMotionRectangles_1 "I" 'jm_setMaxMotionRectangles_1)

    
(defn jm_getMinArea_0 [this]
  (let []
        (JR/fget this :minArea)))

    
(defn jm_setMinArea_1 [this p_minArea]
  (let [ l_minArea (volatile! p_minArea)]
        (JR/fset this :minArea @l_minArea)))
(JR/signature 'MotionRectangleConstraints :jm_setMinArea_1 "I" 'jm_setMinArea_1)



