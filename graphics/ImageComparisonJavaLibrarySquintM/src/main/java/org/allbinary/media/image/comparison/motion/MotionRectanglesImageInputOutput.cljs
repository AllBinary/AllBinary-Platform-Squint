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
;; package org.allbinary.media.image.comparison.motion

(ns MotionRectanglesImageInputOutput (:require-macros [JR]))

(JR/register 'MotionRectanglesImageInputOutput nil '[ImageIOInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :NUMBER_OF_IMAGES 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :NUMBER_OF_IMAGES 1)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MotionRectanglesImageInputOutput)] (jinit_0 o) o))

    
(defn jm_save_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_commonStrings (volatile! nil) l_motionRectanglesResultsFrameCacheable (volatile! nil) l_motionRectangles (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_motionRectanglesResultsFrameCacheable (JR/invoke (JR/scall 'AllMotionRectanglesResultsCacheSingleton :jm_getInstance_0) :jm_get_1 @l_frame))
        (if (some? @l_motionRectanglesResultsFrameCacheable)
            (do
            (vreset! l_motionRectangles (JR/invoke @l_motionRectanglesResultsFrameCacheable :jm_getMotionRectangles_0))
            (JR/invoke this :jm_save_2 @l_motionRectangles @l_frame)
            (vreset! l_motionRectanglesResultsFrameCacheable (JR/invoke (JR/scall 'ConsolidatedMotionRectanglesResultsCacheSingleton :jm_getInstance_0) :jm_get_1 @l_frame))
            (vreset! l_motionRectangles (JR/invoke @l_motionRectanglesResultsFrameCacheable :jm_getMotionRectangles_0))
            (JR/invoke this :jm_save_2 @l_motionRectangles @l_frame)
            (vreset! l_motionRectanglesResultsFrameCacheable (JR/invoke (JR/scall 'ConstrainedMotionRectanglesResultsCacheSingleton :jm_getInstance_0) :jm_get_1 @l_frame))
            (vreset! l_motionRectangles (JR/invoke @l_motionRectanglesResultsFrameCacheable :jm_getMotionRectangles_0))
            (JR/invoke this :jm_save_2 @l_motionRectangles @l_frame))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "No Motion Rectangle Results for Frame: ") (JR/s @l_frame)) this (JR/fget @l_commonStrings :SAVE))))))
(JR/signature 'MotionRectanglesImageInputOutput :jm_save_1 "Ljava/lang/Long;" 'jm_save_1)

    
(defn jm_save_2 [this p_motionRectangles p_frame]
  (let [ l_motionRectangles (volatile! p_motionRectangles) l_frame (volatile! p_frame) l_commonStrings (volatile! nil) l_filePathStringBuffer (volatile! nil) l_filePathStringBuffer1 (volatile! nil) l_filePathStringBuffer2 (volatile! nil) l_filePathStringBuffer3 (volatile! nil) l_bufferedImageCacheables (volatile! nil) l_imageComparisonInfo (volatile! nil) l_originalBufferedImage (volatile! nil) l_bufferedImageInfo (volatile! nil) l_poolInterface (volatile! nil) l_index (volatile! nil) l_bufferedImageGraphicsArray (volatile! nil) l_rectangelList (volatile! nil) l_size (volatile! nil) l_motionRectangle (volatile! nil) l_rectangle (volatile! nil) l_index2 (volatile! nil) l_imagePersistanceUtil (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_filePathStringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/sget 'ImageOutputData "SAVE_PATH"))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/scall 'LongUtil :jm_fillIn_1 (JR/to-string-of @l_frame)))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 "_")
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/invoke @l_motionRectangles :jm_getName_0))
        (vreset! l_filePathStringBuffer1 (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer1 :jm_append_1 (JR/to-string-of @l_filePathStringBuffer))
        (JR/invoke @l_filePathStringBuffer1 :jm_append_1 "_1")
        (JR/invoke @l_filePathStringBuffer1 :jm_append_1 (JR/invoke (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG) :jm_getExtension_0))
        (vreset! l_filePathStringBuffer2 (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer2 :jm_append_1 (JR/to-string-of @l_filePathStringBuffer))
        (JR/invoke @l_filePathStringBuffer2 :jm_append_1 "_2")
        (JR/invoke @l_filePathStringBuffer2 :jm_append_1 (JR/invoke (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG) :jm_getExtension_0))
        (vreset! l_filePathStringBuffer3 (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer3 :jm_append_1 (JR/to-string-of @l_filePathStringBuffer))
        (JR/invoke @l_filePathStringBuffer3 :jm_append_1 (JR/invoke (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG) :jm_getExtension_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Motion Image File Path 1: ") (JR/s (JR/to-string-of @l_filePathStringBuffer1))) this (JR/fget @l_commonStrings :SAVE))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Motion Image File Path 2: ") (JR/s (JR/to-string-of @l_filePathStringBuffer2))) this (JR/fget @l_commonStrings :SAVE))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Motion Image File Path 2: ") (JR/s (JR/to-string-of @l_filePathStringBuffer3))) this (JR/fget @l_commonStrings :SAVE))
        (vreset! l_bufferedImageCacheables (JR/anew "Object" 1 (JR/fget this :NUMBER_OF_IMAGES)))
        (vreset! l_imageComparisonInfo (JR/invoke @l_motionRectangles :jm_getImageComparisonResult_0))
        (vreset! l_originalBufferedImage (JR/aget* (JR/invoke @l_imageComparisonInfo :jm_getBufferedImages_0) 0))
        (vreset! l_bufferedImageInfo (JR/scall 'BufferedImageInfoFactory :jm_getInstance_3 (JR/fget @l_imageComparisonInfo :imageWidth) (JR/fget @l_imageComparisonInfo :imageHeight) (JR/invoke @l_originalBufferedImage :jm_getType_0)))
        (vreset! l_poolInterface (JR/scall 'BufferedImagePoolSingleton :jm_getInstance_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :NUMBER_OF_IMAGES)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_bufferedImageCacheables @l_index (JR/invoke @l_poolInterface :jm_remove_1 @l_bufferedImageInfo))))
        (JR/invoke (JR/invoke (JR/aget* @l_bufferedImageCacheables 0) :jm_getBufferedImage_0) :jm_setData_1 (JR/invoke (JR/aget* (JR/invoke @l_imageComparisonInfo :jm_getBufferedImages_0) 1) :jm_getData_0))
        (if (> (JR/fget this :NUMBER_OF_IMAGES) 1)
            (do
            (JR/invoke (JR/invoke (JR/aget* @l_bufferedImageCacheables 1) :jm_getBufferedImage_0) :jm_setData_1 (JR/invoke (JR/aget* (JR/invoke @l_imageComparisonInfo :jm_getBufferedImages_0) 1) :jm_getData_0))))
        (vreset! l_bufferedImageGraphicsArray nil)
        (vreset! l_bufferedImageGraphicsArray (JR/anew "Object" 1 (JR/fget this :NUMBER_OF_IMAGES)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :NUMBER_OF_IMAGES)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_bufferedImageGraphicsArray @l_index (JR/invoke (JR/invoke (JR/aget* @l_bufferedImageCacheables @l_index) :jm_getBufferedImage_0) :jm_getGraphics_0))))
        (vreset! l_rectangelList (JR/invoke @l_motionRectangles :jm_getVector_0))
        (vreset! l_size (JR/invoke @l_rectangelList :jm_size_0))
        (do (vreset! l_index2 0)
            (JR/jfor false false (< @l_index2 @l_size) (do (JR/vinc l_index2 1 :int false))
            (vreset! l_motionRectangle (JR/invoke @l_rectangelList :jm_get_1 @l_index2))
            (vreset! l_rectangle (JR/invoke @l_motionRectangle :jm_getRectangle_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/fget this :NUMBER_OF_IMAGES)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke (JR/aget* @l_bufferedImageGraphicsArray @l_index) :jm_setColor_1 java.awt.Color/ORANGE)
                (JR/invoke (JR/aget* @l_bufferedImageGraphicsArray @l_index) :jm_drawRect_4 (JR/fget @l_rectangle :x) (JR/fget @l_rectangle :y) (JR/fget @l_rectangle :width) (JR/fget @l_rectangle :height))))))
        (vreset! l_imagePersistanceUtil (JR/scall 'ImagePersistanceUtil :jm_getInstance_0))
        (if (> (JR/fget this :NUMBER_OF_IMAGES) 1)
            (do
            (JR/invoke @l_imagePersistanceUtil :jm_saveWithImageIO_2 (JR/to-string-of @l_filePathStringBuffer1) (JR/invoke (JR/aget* @l_bufferedImageCacheables 1) :jm_getBufferedImage_0))))
        (JR/invoke @l_imagePersistanceUtil :jm_saveWithImageIO_2 (JR/to-string-of @l_filePathStringBuffer2) (JR/invoke (JR/aget* @l_bufferedImageCacheables 0) :jm_getBufferedImage_0))
        (if (> (JR/fget this :NUMBER_OF_IMAGES) 2)
            (do
            (JR/invoke @l_imagePersistanceUtil :jm_saveWithImageIO_2 (JR/to-string-of @l_filePathStringBuffer3) (JR/invoke (JR/aget* @l_bufferedImageCacheables 2) :jm_getBufferedImage_0))))))
(JR/signature 'MotionRectanglesImageInputOutput :jm_save_2 "Lorg/allbinary/media/image/comparison/motion/MotionRectangles;Ljava/lang/Long;" 'jm_save_2)



