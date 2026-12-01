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

(ns ChangedPixelsUtil (:require-macros [JR]))

(JR/register 'ChangedPixelsUtil nil '[])

(def jsv_START_X (atom 0))
(def jsv_START_Y (atom 0))
(def jsv_OFFSET (atom 0))
(def jsv_SCAN_SIZE (atom 0))
(def jsv_CLEAR_INT_ARRAY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_START_X [] (JR/ensure-init jclinit-state jclinit) @jsv_START_X)
(defn jstatic_set_START_X [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_START_X v))
(defn jstatic_START_Y [] (JR/ensure-init jclinit-state jclinit) @jsv_START_Y)
(defn jstatic_set_START_Y [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_START_Y v))
(defn jstatic_OFFSET [] (JR/ensure-init jclinit-state jclinit) @jsv_OFFSET)
(defn jstatic_set_OFFSET [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_OFFSET v))
(defn jstatic_SCAN_SIZE [] (JR/ensure-init jclinit-state jclinit) @jsv_SCAN_SIZE)
(defn jstatic_set_SCAN_SIZE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SCAN_SIZE v))
(defn jstatic_CLEAR_INT_ARRAY [] (JR/ensure-init jclinit-state jclinit) @jsv_CLEAR_INT_ARRAY)
(defn jstatic_set_CLEAR_INT_ARRAY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLEAR_INT_ARRAY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_START_X 0)
    (reset! jsv_START_Y 0)
    (reset! jsv_OFFSET 0)
    (reset! jsv_SCAN_SIZE 0)
    (reset! jsv_CLEAR_INT_ARRAY (JR/anew "INT" 1 (JR/imul 1800 1600)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ChangedPixelsUtil)] (jinit_0 o) o))

    
(defn jm_generateBufferedImageChacheables_1 [p_imageComparisonInfo]
  (let [this nil l_imageComparisonInfo (volatile! p_imageComparisonInfo) l_bufferedImageCacheables (volatile! nil) l_originalBufferedImage (volatile! nil) l_bufferedImageInfo (volatile! nil) l_poolInterface (volatile! nil) l_bufferedImageCacheable (volatile! nil) l_index (volatile! nil) l_vector (volatile! nil) l_size (volatile! nil) l_pixelDelta (volatile! nil)]
        (vreset! l_bufferedImageCacheables nil)
        (vreset! l_originalBufferedImage (JR/aget* (JR/invoke @l_imageComparisonInfo :jm_getBufferedImages_0) 0))
        (vreset! l_bufferedImageCacheables (JR/anew "Object" 1 2))
        (vreset! l_bufferedImageInfo (JR/scall 'BufferedImageInfoFactory :jm_getInstance_3 (JR/fget @l_imageComparisonInfo :imageWidth) (JR/fget @l_imageComparisonInfo :imageHeight) (JR/invoke @l_originalBufferedImage :jm_getType_0)))
        (vreset! l_poolInterface (JR/scall 'BufferedImagePoolSingleton :jm_getInstance_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageCacheables)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_bufferedImageCacheable (JR/invoke @l_poolInterface :jm_remove_1 @l_bufferedImageInfo))
            (JR/aset* @l_bufferedImageCacheables @l_index @l_bufferedImageCacheable)
            (JR/invoke (JR/invoke (JR/aget* @l_bufferedImageCacheables @l_index) :jm_getBufferedImage_0) :jm_setRGB_7 (ChangedPixelsUtil/jstatic_START_X) (ChangedPixelsUtil/jstatic_START_Y) (JR/invoke @l_bufferedImageInfo :jm_getWidth_0) (JR/invoke @l_bufferedImageInfo :jm_getHeight_0) (ChangedPixelsUtil/jstatic_CLEAR_INT_ARRAY) (ChangedPixelsUtil/jstatic_OFFSET) (ChangedPixelsUtil/jstatic_SCAN_SIZE))))
        (vreset! l_vector (JR/invoke @l_imageComparisonInfo :jm_getNonMatchingPixelVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_pixelDelta (JR/invoke @l_vector :jm_get_1 @l_index))
            (if (nil? (JR/invoke @l_pixelDelta :jm_getColorDelta_0))
                (do
                (JR/print* "ColorDelta")
                (java.lang.System/exit 0)))
            (JR/invoke (JR/invoke (JR/aget* @l_bufferedImageCacheables 0) :jm_getBufferedImage_0) :jm_setRGB_3 (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getX_0) (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getY_0) (JR/invoke (JR/invoke @l_pixelDelta :jm_getColorDelta_0) :jm_getRgb1_0))
            (JR/invoke (JR/invoke (JR/aget* @l_bufferedImageCacheables 1) :jm_getBufferedImage_0) :jm_setRGB_3 (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getX_0) (JR/invoke (JR/invoke @l_pixelDelta :jm_getPoint_0) :jm_getY_0) (JR/invoke (JR/invoke @l_pixelDelta :jm_getColorDelta_0) :jm_getRgb2_0))))
        @l_bufferedImageCacheables))



