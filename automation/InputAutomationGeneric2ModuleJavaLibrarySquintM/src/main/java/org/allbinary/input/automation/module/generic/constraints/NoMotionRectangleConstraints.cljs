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
;; package org.allbinary.input.automation.module.generic.constraints

(ns NoMotionRectangleConstraints (:require-macros [JR]))

(JR/register 'NoMotionRectangleConstraints 'MotionRectangleConstraints '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    (MotionRectangleConstraints/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setMinDimension_1 (JR/jvm-new java.awt.Dimension 0 0))
        (JR/invoke this :jm_setMinArea_1 0)
        (JR/invoke this :jm_setMaxDimension_1 (JR/jvm-new java.awt.Dimension java.lang.Integer/MAX_VALUE java.lang.Integer/MAX_VALUE))
        (JR/invoke this :jm_setMaxMotionRectangles_1 java.lang.Integer/MAX_VALUE))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NoMotionRectangleConstraints)] (jinit_0 o) o))

    
(defn jm_isValid_3 [this p_frame p_bufferedImage p_rectangle]
  (let [ l_frame (volatile! p_frame) l_bufferedImage (volatile! p_bufferedImage) l_rectangle (volatile! p_rectangle)]
        true))
(JR/signature 'NoMotionRectangleConstraints :jm_isValid_3 "Ljava/lang/Long;Ljava/awt/image/BufferedImage;Ljava/awt/Rectangle;" 'jm_isValid_3)



