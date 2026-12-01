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
;; package org.allbinary.media.image

(ns ImagesRatioUtil (:require-macros [JR]))

(JR/register 'ImagesRatioUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ImagesRatioUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :imageUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ImagesRatioUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImagesRatioUtil)] (jinit_0 o) o))

    
(defn jm_isEqual_2 [this p_bufferedImageArray p_totalImages]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_totalImages (volatile! p_totalImages) l_end (volatile! nil) l_ratio (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_end @l_totalImages)
        (if (< (JR/alen @l_bufferedImageArray) @l_totalImages)
            (do
            (vreset! l_end (JR/alen @l_bufferedImageArray))))
        (vreset! l_ratio (/ (double (double (JR/c2i (JR/invoke (JR/aget* @l_bufferedImageArray 0) :jm_getWidth_0)))) (double (JR/c2i (JR/invoke (JR/aget* @l_bufferedImageArray 0) :jm_getHeight_0)))))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index @l_end) (do (JR/vinc l_index 1 :int false))
            (if (not (== @l_ratio (/ (double (double (JR/c2i (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getWidth_0)))) (double (JR/c2i (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getHeight_0))))))
                (do
                (JR/jreturn false)))))
        true)))
(JR/signature 'ImagesRatioUtil :jm_isEqual_2 "[Ljava/awt/image/BufferedImage;I" 'jm_isEqual_2)

    
(defn jm_getAverage_2 [this p_bufferedImageArray p_totalImages]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_totalImages (volatile! p_totalImages) l_ratio (volatile! nil) l_end (volatile! nil) l_index (volatile! nil)]
        (vreset! l_ratio 0.0)
        (vreset! l_end @l_totalImages)
        (if (< (JR/alen @l_bufferedImageArray) @l_totalImages)
            (do
            (vreset! l_end (JR/alen @l_bufferedImageArray))))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_end) (do (JR/vinc l_index 1 :int false))
            (vreset! l_ratio (JR/add @l_ratio (/ (double (double (JR/c2i (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getWidth_0)))) (double (JR/c2i (JR/invoke (JR/aget* @l_bufferedImageArray @l_index) :jm_getHeight_0))))))))
        (/ (double @l_ratio) (double (JR/c2i @l_end)))))
(JR/signature 'ImagesRatioUtil :jm_getAverage_2 "[Ljava/awt/image/BufferedImage;I" 'jm_getAverage_2)

    
(defn jm_fudge_2 [this p_bufferedImage p_ratio]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_ratio (volatile! p_ratio) l_imageRatio (volatile! nil) l_point (volatile! nil) l_newHeight (volatile! nil) l_newWidth (volatile! nil) l_commonLabels (volatile! nil) l_newBufferedImage (volatile! nil) l_g (volatile! nil) l_firstColumnBufferedImage (volatile! nil) l_lastColumnBufferedImage (volatile! nil) l_index (volatile! nil) l_firstRowBufferedImage (volatile! nil) l_lastRowBufferedImage (volatile! nil)]
        (vreset! l_imageRatio (/ (double (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getWidth_0)))) (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getHeight_0)))))
        (vreset! l_point (JR/jvm-new java.awt.Point))
        (vreset! l_newHeight (JR/invoke @l_bufferedImage :jm_getHeight_0))
        (vreset! l_newWidth (JR/invoke @l_bufferedImage :jm_getWidth_0))
        (if (> @l_ratio @l_imageRatio)
            (do
            (vreset! l_newWidth (JR/d2i (* (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getHeight_0))) @l_ratio)))
            (JR/fset @l_point :x (JR/idiv (int (JR/unchecked-subtract @l_newWidth (JR/invoke @l_bufferedImage :jm_getWidth_0))) 2)))
            (do
            (vreset! l_newHeight (JR/d2i (/ (double (double (JR/c2i (JR/invoke @l_bufferedImage :jm_getWidth_0)))) @l_ratio)))
            (JR/fset @l_point :y (JR/idiv (int (JR/unchecked-subtract @l_newHeight (JR/invoke @l_bufferedImage :jm_getHeight_0))) 2))))
        (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (JR/fget @l_commonLabels :WIDTH_LABEL)) (JR/s (JR/invoke @l_bufferedImage :jm_getWidth_0)))) (JR/s " newWidth: "))) (JR/s @l_newWidth))) (JR/s (JR/fget @l_commonLabels :HEIGHT_LABEL)))) (JR/s (JR/invoke @l_bufferedImage :jm_getHeight_0)))) (JR/s " newHeight: "))) (JR/s @l_newHeight))) (JR/s " needed ratio: "))) (JR/s (/ (double (double (JR/c2i @l_newWidth))) (double (JR/c2i @l_newHeight))))) this "fudge")
        (vreset! l_newBufferedImage (JR/invoke (JR/fget this :imageUtil) :jm_create_2 @l_newWidth @l_newHeight))
        (vreset! l_g (JR/invoke @l_newBufferedImage :jm_createGraphics_0))
        (if (> (JR/fget @l_point :x) 0)
            (do
            (vreset! l_firstColumnBufferedImage (JR/invoke @l_bufferedImage :jm_getSubimage_4 0 0 1 (JR/invoke @l_bufferedImage :jm_getHeight_0)))
            (vreset! l_lastColumnBufferedImage (JR/invoke @l_bufferedImage :jm_getSubimage_4 (int (JR/unchecked-subtract (JR/invoke @l_bufferedImage :jm_getWidth_0) 1)) 0 1 (JR/invoke @l_bufferedImage :jm_getHeight_0)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Draw some columns to fill in gap" this "fudge")
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/fget @l_point :x)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_g :jm_drawImage_4 @l_firstColumnBufferedImage @l_index 0 nil)
                (JR/invoke @l_g :jm_drawImage_4 @l_lastColumnBufferedImage (int (JR/unchecked-subtract @l_newWidth @l_index)) 0 nil)))))
        (if (> (JR/fget @l_point :y) 0)
            (do
            (vreset! l_firstRowBufferedImage (JR/invoke @l_bufferedImage :jm_getSubimage_4 0 0 (JR/invoke @l_bufferedImage :jm_getWidth_0) 1))
            (vreset! l_lastRowBufferedImage (JR/invoke @l_bufferedImage :jm_getSubimage_4 0 (int (JR/unchecked-subtract (JR/invoke @l_bufferedImage :jm_getHeight_0) 1)) (JR/invoke @l_bufferedImage :jm_getWidth_0) 1))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Draw some rows to fill in gap" this "fudge")
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/fget @l_point :y)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_g :jm_drawImage_4 @l_firstRowBufferedImage 0 @l_index nil)
                (JR/invoke @l_g :jm_drawImage_4 @l_lastRowBufferedImage 0 (int (JR/unchecked-subtract @l_newHeight @l_index)) nil)))))
        (JR/invoke @l_g :jm_drawImage_6 @l_bufferedImage (JR/fget @l_point :x) (JR/fget @l_point :y) (JR/invoke @l_bufferedImage :jm_getWidth_0) (JR/invoke @l_bufferedImage :jm_getHeight_0) nil)
        @l_newBufferedImage))
(JR/signature 'ImagesRatioUtil :jm_fudge_2 "Ljava/awt/image/BufferedImage;D" 'jm_fudge_2)

    
(defn jm_fudge_3 [this p_bufferedImageArray p_totalImages p_ratio]
  (let [ l_bufferedImageArray (volatile! p_bufferedImageArray) l_totalImages (volatile! p_totalImages) l_ratio (volatile! p_ratio) l_end (volatile! nil) l_fudgedBufferedImageArray (volatile! nil) l_index (volatile! nil)]
        (vreset! l_end @l_totalImages)
        (if (< (JR/alen @l_bufferedImageArray) @l_totalImages)
            (do
            (vreset! l_end (JR/alen @l_bufferedImageArray))))
        (vreset! l_fudgedBufferedImageArray (JR/anew "Object" 1 @l_end))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_end) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_fudgedBufferedImageArray @l_index (JR/invoke this :jm_fudge_2 (JR/aget* @l_bufferedImageArray @l_index) @l_ratio))))
        @l_fudgedBufferedImageArray))
(JR/signature 'ImagesRatioUtil :jm_fudge_3 "[Ljava/awt/image/BufferedImage;ID" 'jm_fudge_3)



