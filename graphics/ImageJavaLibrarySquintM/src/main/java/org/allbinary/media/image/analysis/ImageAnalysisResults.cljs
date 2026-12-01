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

(ns ImageAnalysisResults (:require-macros [JR]))

(JR/register 'ImageAnalysisResults nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageColorRangeResults nil)
  (JR/fdefault this :imageColorResults nil)
  (JR/fdefault this :averageAmbientLevel 0.0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :imageColorRangeResults (ImageColorRangeResults/jnew_0))
        (JR/fset this :imageColorResults (ImageColorResults/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageAnalysisResults)] (jinit_0 o) o))

    
(defn jm_getImageColorRangeResults_0 [this]
  (let []
        (JR/fget this :imageColorRangeResults)))

    
(defn jm_setImageColorRangeResults_1 [this p_imageColorRangeResults]
  (let [ l_imageColorRangeResults (volatile! p_imageColorRangeResults)]
        (JR/fset this :imageColorRangeResults @l_imageColorRangeResults)))
(JR/signature 'ImageAnalysisResults :jm_setImageColorRangeResults_1 "Lorg/allbinary/media/image/analysis/ImageColorRangeResults;" 'jm_setImageColorRangeResults_1)

    
(defn jm_getAverageAmbientLevel_0 [this]
  (let []
        (JR/fget this :averageAmbientLevel)))

    
(defn jm_setAverageAmbientLevel_1 [this p_averageAmbientLevel]
  (let [ l_averageAmbientLevel (volatile! p_averageAmbientLevel)]
        (JR/fset this :averageAmbientLevel @l_averageAmbientLevel)))
(JR/signature 'ImageAnalysisResults :jm_setAverageAmbientLevel_1 "F" 'jm_setAverageAmbientLevel_1)

    
(defn jm_getImageColorResults_0 [this]
  (let []
        (JR/fget this :imageColorResults)))

    
(defn jm_setImageColorResults_1 [this p_imageColorResults]
  (let [ l_imageColorResults (volatile! p_imageColorResults)]
        (JR/fset this :imageColorResults @l_imageColorResults)))
(JR/signature 'ImageAnalysisResults :jm_setImageColorResults_1 "Lorg/allbinary/media/image/analysis/ImageColorResults;" 'jm_setImageColorResults_1)



