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

(ns ImageColorRangeResults (:require-macros [JR]))

(JR/register 'ImageColorRangeResults nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :colorRangeInterface nil)
  (JR/fdefault this :matchingPixelsChecked 0)
  (JR/fdefault this :totalPixelsChecked 0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_setColorRangeInterface_1 (ColorRange/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageColorRangeResults)] (jinit_0 o) o))

    
(defn jm_getColorRangeInterface_0 [this]
  (let []
        (JR/fget this :colorRangeInterface)))

    
(defn jm_setColorRangeInterface_1 [this p_colorRangeInterface]
  (let [ l_colorRangeInterface (volatile! p_colorRangeInterface)]
        (JR/fset this :colorRangeInterface @l_colorRangeInterface)))
(JR/signature 'ImageColorRangeResults :jm_setColorRangeInterface_1 "Lorg/allbinary/media/image/analysis/ColorRangeInterface;" 'jm_setColorRangeInterface_1)

    
(defn jm_getMatchingPixelsChecked_0 [this]
  (let []
        (JR/fget this :matchingPixelsChecked)))

    
(defn jm_setMatchingPixelsChecked_1 [this p_matchingPixelsChecked]
  (let [ l_matchingPixelsChecked (volatile! p_matchingPixelsChecked)]
        (JR/fset this :matchingPixelsChecked @l_matchingPixelsChecked)))
(JR/signature 'ImageColorRangeResults :jm_setMatchingPixelsChecked_1 "J" 'jm_setMatchingPixelsChecked_1)

    
(defn jm_addMatchingPixelsChecked_0 [this]
  (let []
        (JR/finc this :matchingPixelsChecked 1 :long false)))

    
(defn jm_getTotalPixelsChecked_0 [this]
  (let []
        (JR/fget this :totalPixelsChecked)))

    
(defn jm_addTotalPixelsChecked_0 [this]
  (let []
        (JR/finc this :totalPixelsChecked 1 :long false)))

    
(defn jm_setTotalPixelsChecked_1 [this p_totalPixelsChecked]
  (let [ l_totalPixelsChecked (volatile! p_totalPixelsChecked)]
        (JR/fset this :totalPixelsChecked @l_totalPixelsChecked)))
(JR/signature 'ImageColorRangeResults :jm_setTotalPixelsChecked_1 "J" 'jm_setTotalPixelsChecked_1)

    
(defn jm_getPercent_0 [this]
  (let []
        (/ (double (JR/f32 (JR/invoke this :jm_getMatchingPixelsChecked_0))) (JR/f32 (JR/invoke this :jm_getTotalPixelsChecked_0)))))



