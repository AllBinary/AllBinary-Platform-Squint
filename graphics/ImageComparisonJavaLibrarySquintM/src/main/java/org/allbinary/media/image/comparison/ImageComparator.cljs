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
;; package org.allbinary.media.image.comparison

(ns ImageComparator (:require-macros [JR]))

(JR/register 'ImageComparator nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageComparatorConstraintsInterface nil)
  this)

    
(defn jinit_1 [this p_imageComparatorConstraintsInterface]
  (let [ l_imageComparatorConstraintsInterface (volatile! p_imageComparatorConstraintsInterface)]
    nil (jinitfields this)
        (JR/fset this :imageComparatorConstraintsInterface @l_imageComparatorConstraintsInterface))
  this)

(defn jnew_1 [p_imageComparatorConstraintsInterface ]
  (let [o (JR/alloc 'ImageComparator)] (jinit_1 o p_imageComparatorConstraintsInterface) o))

    
(defn jm_process_2 [this p_imageComparisonInfo p_point]
  (let [ l_imageComparisonInfo (volatile! p_imageComparisonInfo) l_point (volatile! p_point) l_isCollsionWithAvoidRectangles (volatile! nil) l_rgb1 (volatile! nil) l_rgb2 (volatile! nil) l_automaticCacheInterface (volatile! nil) l_colorInteger (volatile! nil) l_colorCacheable (volatile! nil) l_color (volatile! nil) l_colorInteger2 (volatile! nil) l_colorCacheable2 (volatile! nil) l_color2 (volatile! nil)]
        (vreset! l_isCollsionWithAvoidRectangles (JR/invoke (JR/fget this :imageComparatorConstraintsInterface) :jm_isCollisionWithAvoidRectangles_1 @l_point))
        (if (not @l_isCollsionWithAvoidRectangles)
            (do
            (vreset! l_rgb1 (JR/invoke (JR/aget* (JR/invoke @l_imageComparisonInfo :jm_getBufferedImages_0) 0) :jm_getRGB_2 (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_point :jm_getY_0)))
            (vreset! l_rgb2 (JR/invoke (JR/aget* (JR/invoke @l_imageComparisonInfo :jm_getBufferedImages_0) 1) :jm_getRGB_2 (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_point :jm_getY_0)))
            (vreset! l_automaticCacheInterface (JR/scall 'ColorCacheFactory :jm_getInstance_0))
            (vreset! l_colorInteger (JR/s @l_rgb1))
            (vreset! l_colorCacheable (JR/invoke @l_automaticCacheInterface :jm_get_1 @l_colorInteger))
            (vreset! l_color (JR/invoke @l_colorCacheable :jm_getColor_0))
            (vreset! l_colorInteger2 (JR/s @l_rgb2))
            (vreset! l_colorCacheable2 (JR/invoke @l_automaticCacheInterface :jm_get_1 @l_colorInteger))
            (vreset! l_color2 (JR/invoke @l_colorCacheable :jm_getColor_0))
            (if (or (JR/invoke (JR/fget this :imageComparatorConstraintsInterface) :jm_isColorAllowed_3 0 @l_point @l_color) (JR/invoke (JR/fget this :imageComparatorConstraintsInterface) :jm_isColorAllowed_3 1 @l_point @l_color2))
                (do
                (if (<= (abs (int (JR/unchecked-subtract @l_rgb1 @l_rgb2))) (JR/invoke @l_imageComparisonInfo :jm_getTolerance_0))
                    (do
                    (JR/finc @l_imageComparisonInfo :pixelsThatMatch 1 :int false))
                    (do
                    (JR/invoke @l_imageComparisonInfo :jm_add_1 (JR/scall 'PixelDeltaFactory :jm_getInstance_4 (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_point :jm_getY_0) @l_rgb1 @l_rgb2)))))))
            (do
            (JR/finc @l_imageComparisonInfo :pixelsIgnored 1 :int false)))))
(JR/signature 'ImageComparator :jm_process_2 "Lorg/allbinary/media/image/comparison/ImageComparisonResult;Lorg/allbinary/graphics/GPoint;" 'jm_process_2)

    
(defn jm_compare_5 [this p_bufferedImage1 p_bufferedImage2 p_frameOne p_frameTwo p_tolerance]
  (let [ l_bufferedImage1 (volatile! p_bufferedImage1) l_bufferedImage2 (volatile! p_bufferedImage2) l_frameOne (volatile! p_frameOne) l_frameTwo (volatile! p_frameTwo) l_tolerance (volatile! p_tolerance)]
        (JR/invoke this :jm_compare_6 @l_bufferedImage1 @l_bufferedImage2 @l_frameOne @l_frameTwo @l_tolerance (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
(JR/signature 'ImageComparator :jm_compare_5 "Ljava/awt/image/BufferedImage;Ljava/awt/image/BufferedImage;Ljava/lang/Long;Ljava/lang/Long;I" 'jm_compare_5)

    
(defn jm_compare_6 [this p_bufferedImage1 p_bufferedImage2 p_frameOne p_frameTwo p_tolerance p_name]
  (let [ l_bufferedImage1 (volatile! p_bufferedImage1) l_bufferedImage2 (volatile! p_bufferedImage2) l_frameOne (volatile! p_frameOne) l_frameTwo (volatile! p_frameTwo) l_tolerance (volatile! p_tolerance) l_name (volatile! p_name) l_imageComparisonInfo (volatile! nil) l_indexX (volatile! nil) l_indexY (volatile! nil)]
        (if (or (nil? @l_bufferedImage1) (nil? @l_bufferedImage2))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Input images must not be null."))))
        (vreset! l_imageComparisonInfo (ImageComparisonResult/jnew_6 @l_name @l_bufferedImage1 @l_bufferedImage2 @l_frameOne @l_frameTwo @l_tolerance))
        (do (vreset! l_indexY 0)
            (JR/jfor false false (< @l_indexY (JR/fget @l_imageComparisonInfo :imageHeight)) (do (JR/vinc l_indexY 1 :int false))
            (do (vreset! l_indexX 0)
                (JR/jfor true false (< @l_indexX (JR/fget @l_imageComparisonInfo :imageWidth)) (do (JR/vinc l_indexX 1 :int false))
                (JR/invoke this :jm_process_2 @l_imageComparisonInfo (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 @l_indexX @l_indexY))
                (if (> (JR/invoke (JR/invoke @l_imageComparisonInfo :jm_getNonMatchingPixelVector_0) :jm_size_0) (JR/invoke (JR/fget this :imageComparatorConstraintsInterface) :jm_getMaxNonMatchingPixelDeltas_0))
                    (do
                    (JR/jbreak)))))))
        @l_imageComparisonInfo))
(JR/signature 'ImageComparator :jm_compare_6 "Ljava/awt/image/BufferedImage;Ljava/awt/image/BufferedImage;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;" 'jm_compare_6)



