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

(ns ImageAnalysis (:require-macros [JR]))

(JR/register 'ImageAnalysis nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImageAnalysis/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImageAnalysis/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageAnalysis)] (jinit_0 o) o))

    
(defn jm_process_2 [this p_bufferedImageArray p_colorRangeInterface]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_colorRangeInterface (volatile! p_colorRangeInterface) l_commonStrings (volatile! nil) l_imageAnalysisResultsArray (volatile! nil) l_index (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s (JR/to-string-of @l_colorRangeInterface))) this (JR/fget @l_commonStrings :PROCESS))
        (vreset! l_imageAnalysisResultsArray (JR/anew "Object" 1 (JR/alen @l_bufferedImageArray)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_imageAnalysisResultsArray @l_index (ImageAnalysis/jm_process_2 (JR/aget* @l_bufferedImageArray @l_index) @l_colorRangeInterface))))
        @l_imageAnalysisResultsArray))
(JR/signature 'ImageAnalysis :jm_process_2 "[Ljava/awt/image/BufferedImage;Lorg/allbinary/media/image/analysis/ColorRangeInterface;" 'jm_process_2)

    
(defn jm_process_2 [p_bufferedImage p_colorRangeInterface]
  (let [this nil l_bufferedImage (volatile! p_bufferedImage) l_colorRangeInterface (volatile! p_colorRangeInterface) l_imageAnalysisResults (volatile! nil) l_redTotal (volatile! nil) l_greenTotal (volatile! nil) l_blueTotal (volatile! nil) l_keyInteger (volatile! nil) l_colorCacheable (volatile! nil) l_color (volatile! nil) l_indexX (volatile! nil) l_indexY (volatile! nil) l_totalPixels (volatile! nil) l_colorAverage (volatile! nil)]
        (vreset! l_imageAnalysisResults (ImageAnalysisResults/jnew_0))
        (vreset! l_redTotal 0)
        (vreset! l_greenTotal 0)
        (vreset! l_blueTotal 0)
        (do (vreset! l_indexY 0)
            (JR/jfor false false (< @l_indexY (JR/invoke @l_bufferedImage :jm_getHeight_0)) (do (JR/vinc l_indexY 1 :int false))
            (do (vreset! l_indexX 0)
                (JR/jfor false false (< @l_indexX (JR/invoke @l_bufferedImage :jm_getWidth_0)) (do (JR/vinc l_indexX 1 :int false))
                (vreset! l_keyInteger (JR/s (JR/invoke @l_bufferedImage :jm_getRGB_2 @l_indexX @l_indexY)))
                (vreset! l_colorCacheable (JR/invoke (JR/scall 'ColorCacheFactory :jm_getInstance_0) :jm_get_1 @l_keyInteger))
                (vreset! l_color (JR/invoke @l_colorCacheable :jm_getColor_0))
                (ImageAnalysis/jm_processColorRangeResults_3 @l_imageAnalysisResults @l_colorRangeInterface @l_color)
                (ImageAnalysis/jm_processImageColorResults_3 (JR/invoke @l_imageAnalysisResults :jm_getImageColorResults_0) @l_colorRangeInterface @l_color)
                (vreset! l_redTotal (JR/unchecked-add @l_redTotal (JR/invoke @l_color :jm_getRed_0)))
                (vreset! l_greenTotal (JR/unchecked-add @l_greenTotal (JR/invoke @l_color :jm_getGreen_0)))
                (vreset! l_blueTotal (JR/unchecked-add @l_blueTotal (JR/invoke @l_color :jm_getBlue_0)))))))
        (vreset! l_totalPixels (JR/invoke (JR/invoke @l_imageAnalysisResults :jm_getImageColorRangeResults_0) :jm_getTotalPixelsChecked_0))
        (vreset! l_colorAverage (JR/invoke (JR/invoke @l_imageAnalysisResults :jm_getImageColorResults_0) :jm_getColorAverage_0))
        (JR/invoke @l_colorAverage :jm_setAvgRed_1 (/ (double (JR/f32 @l_redTotal)) (JR/f32 @l_totalPixels)))
        (JR/invoke @l_colorAverage :jm_setAvgGreen_1 (/ (double (JR/f32 @l_greenTotal)) (JR/f32 @l_totalPixels)))
        (JR/invoke @l_colorAverage :jm_setAvgBlue_1 (/ (double (JR/f32 @l_blueTotal)) (JR/f32 @l_totalPixels)))
        @l_imageAnalysisResults))

    
(defn jm_processColorRangeResults_3 [p_imageAnalysisResults p_colorRangeInterface p_color]
  (let [this nil l_imageAnalysisResults (volatile! p_imageAnalysisResults) l_colorRangeInterface (volatile! p_colorRangeInterface) l_color (volatile! p_color)]
        (if (JR/invoke @l_colorRangeInterface :jm_isInRange_1 @l_color)
            (do
            (JR/invoke (JR/invoke @l_imageAnalysisResults :jm_getImageColorRangeResults_0) :jm_addMatchingPixelsChecked_0))
            (do
            nil))
        (JR/invoke (JR/invoke @l_imageAnalysisResults :jm_getImageColorRangeResults_0) :jm_addTotalPixelsChecked_0)))

    
(defn jm_processImageColorResults_3 [p_imageColorResults p_colorRangeInterface p_color]
  (let [this nil l_imageColorResults (volatile! p_imageColorResults) l_colorRangeInterface (volatile! p_colorRangeInterface) l_color (volatile! p_color)]
        (if (< (JR/invoke @l_color :jm_getRed_0) (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMinRed_0))
            (do
            (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_setMinRed_1 (JR/invoke @l_color :jm_getRed_0))))
        (if (< (JR/invoke @l_color :jm_getGreen_0) (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMinGreen_0))
            (do
            (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_setMinGreen_1 (JR/invoke @l_color :jm_getGreen_0))))
        (if (< (JR/invoke @l_color :jm_getBlue_0) (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMinBlue_0))
            (do
            (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_setMinBlue_1 (JR/invoke @l_color :jm_getBlue_0))))
        (if (> (JR/invoke @l_color :jm_getRed_0) (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMaxRed_0))
            (do
            (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_setMaxRed_1 (JR/invoke @l_color :jm_getRed_0))))
        (if (> (JR/invoke @l_color :jm_getGreen_0) (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMaxGreen_0))
            (do
            (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_setMaxGreen_1 (JR/invoke @l_color :jm_getGreen_0))))
        (if (> (JR/invoke @l_color :jm_getBlue_0) (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_getMaxBlue_0))
            (do
            (JR/invoke (JR/invoke @l_imageColorResults :jm_getColorRange_0) :jm_setMaxBlue_1 (JR/invoke @l_color :jm_getBlue_0))))))



