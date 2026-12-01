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
;; package org.allbinary.media.image.analysis

(ns ImageColorResults (:require-macros [JR]))

(JR/register 'ImageColorResults nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :colorRange nil)
  (JR/fdefault this :colorAverage nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_setColorRange_1 (ColorRange/jnew_0))
        (JR/invoke (JR/invoke this :jm_getColorRange_0) :jm_setMaxRed_1 (int (JR/unchecked-negate (JR/c2i 1))))
        (JR/invoke (JR/invoke this :jm_getColorRange_0) :jm_setMaxGreen_1 (int (JR/unchecked-negate (JR/c2i 1))))
        (JR/invoke (JR/invoke this :jm_getColorRange_0) :jm_setMaxBlue_1 (int (JR/unchecked-negate (JR/c2i 1))))
        (JR/invoke (JR/invoke this :jm_getColorRange_0) :jm_setMinRed_1 256)
        (JR/invoke (JR/invoke this :jm_getColorRange_0) :jm_setMinGreen_1 256)
        (JR/invoke (JR/invoke this :jm_getColorRange_0) :jm_setMinBlue_1 256)
        (JR/invoke this :jm_setColorAverage_1 (ColorAverage/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageColorResults)] (jinit_0 o) o))

    
(defn jm_getColorRange_0 [this]
  (let []
        (JR/fget this :colorRange)))

    
(defn jm_setColorRange_1 [this p_colorRange]
  (let [ l_colorRange (volatile! p_colorRange)]
        (JR/fset this :colorRange @l_colorRange)))
(JR/signature 'ImageColorResults :jm_setColorRange_1 "Lorg/allbinary/media/image/analysis/ColorRange;" 'jm_setColorRange_1)

    
(defn jm_getColorAverage_0 [this]
  (let []
        (JR/fget this :colorAverage)))

    
(defn jm_setColorAverage_1 [this p_colorAverage]
  (let [ l_colorAverage (volatile! p_colorAverage)]
        (JR/fset this :colorAverage @l_colorAverage)))
(JR/signature 'ImageColorResults :jm_setColorAverage_1 "Lorg/allbinary/media/image/analysis/ColorAverage;" 'jm_setColorAverage_1)



