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

(ns NoImageComparatorConstraints (:require-macros [JR]))

(JR/register 'NoImageComparatorConstraints 'ImageComparatorConstraints '[])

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
        (ImageComparatorConstraints/jinit_1 this 1) (jinitfields this)
        (JR/invoke this :jm_setMaxNonMatchingPixelDeltas_1 java.lang.Integer/MAX_VALUE))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NoImageComparatorConstraints)] (jinit_0 o) o))

    
(defn jm_isColorAllowed_3 [this p_frame p_point p_color]
  (let [ l_frame (volatile! p_frame) l_point (volatile! p_point) l_color (volatile! p_color)]
        true))
(JR/signature 'NoImageComparatorConstraints :jm_isColorAllowed_3 "ILorg/allbinary/graphics/GPoint;Ljava/awt/Color;" 'jm_isColorAllowed_3)

    
(defn jm_isImageValid_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage)]
        true))
(JR/signature 'NoImageComparatorConstraints :jm_isImageValid_1 "Ljava/awt/image/BufferedImage;" 'jm_isImageValid_1)



