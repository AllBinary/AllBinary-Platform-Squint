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

(ns ComparisonImageInputOutput (:require-macros [JR]))

(JR/register 'ComparisonImageInputOutput nil '[ImageIOInterface])

(def jsv_ROOT_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ROOT_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_ROOT_NAME)
(defn jstatic_set_ROOT_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ROOT_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ROOT_NAME "_Changed_")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ComparisonImageInputOutput)] (jinit_0 o) o))

    
(defn jm_save_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_commonStrings (volatile! nil) l_imageComparisonResultFrameCacheable (volatile! nil) l_imageComparisonResult (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (if (> @l_frame 0)
            (do
            (vreset! l_imageComparisonResultFrameCacheable (JR/invoke (JR/scall 'ImageComparisonResultCacheSingleton :jm_getInstance_0) :jm_get_1 @l_frame))
            (if (some? @l_imageComparisonResultFrameCacheable)
                (do
                (vreset! l_imageComparisonResult (JR/invoke @l_imageComparisonResultFrameCacheable :jm_getImageComparisonResult_0))
                (JR/invoke this :jm_save_2 @l_imageComparisonResult (JR/invoke @l_imageComparisonResultFrameCacheable :jm_getFrame_0)))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Comparison Results Not Available for Output: ") (JR/s @l_frame)) this (JR/fget @l_commonStrings :SAVE)))))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "No Comparison Results: for first frame: ") (JR/s @l_frame)) this (JR/fget @l_commonStrings :SAVE))))))
(JR/signature 'ComparisonImageInputOutput :jm_save_1 "Ljava/lang/Long;" 'jm_save_1)

    
(defn jm_save_2 [this p_imageComparisonResult p_frame]
  (let [ l_imageComparisonResult (volatile! p_imageComparisonResult) l_frame (volatile! p_frame) l_commonStrings (volatile! nil) l_filePathStringBuffer (volatile! nil) l_filePathStringBuffer1 (volatile! nil) l_filePath1 (volatile! nil) l_filePathStringBuffer2 (volatile! nil) l_filePath2 (volatile! nil) l_bufferedImageCacheables (volatile! nil) l_bufferedImageArray (volatile! nil) l_imagePersistanceUtil (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_filePathStringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/sget 'ImageOutputData "SAVE_PATH"))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/scall 'LongUtil :jm_fillIn_1 (JR/to-string-of @l_frame)))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (ComparisonImageInputOutput/jstatic_ROOT_NAME))
        (vreset! l_filePathStringBuffer1 (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer1 :jm_append_1 (JR/to-string-of @l_filePathStringBuffer))
        (JR/invoke @l_filePathStringBuffer1 :jm_append_1 "_1")
        (JR/invoke @l_filePathStringBuffer1 :jm_append_1 (JR/invoke (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG) :jm_getExtension_0))
        (vreset! l_filePath1 (JR/to-string-of @l_filePathStringBuffer1))
        (vreset! l_filePathStringBuffer2 (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer2 :jm_append_1 (JR/to-string-of @l_filePathStringBuffer))
        (JR/invoke @l_filePathStringBuffer2 :jm_append_1 "_2")
        (JR/invoke @l_filePathStringBuffer2 :jm_append_1 (JR/invoke (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG) :jm_getExtension_0))
        (vreset! l_filePath2 (JR/to-string-of @l_filePathStringBuffer2))
        (vreset! l_bufferedImageCacheables (JR/scall 'ChangedPixelsUtil :jm_generateBufferedImageChacheables_1 @l_imageComparisonResult))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Comparison Image File Path 1: ") (JR/s @l_filePath1)) this (JR/fget @l_commonStrings :SAVE))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Comparison Image File Path 2: ") (JR/s @l_filePath2)) this (JR/fget @l_commonStrings :SAVE))
        (vreset! l_bufferedImageArray (JR/anew "Object" 1 2))
        (JR/aset* @l_bufferedImageArray 0 (JR/invoke (JR/aget* @l_bufferedImageCacheables 0) :jm_getBufferedImage_0))
        (JR/aset* @l_bufferedImageArray 1 (JR/invoke (JR/aget* @l_bufferedImageCacheables 1) :jm_getBufferedImage_0))
        (vreset! l_imagePersistanceUtil (JR/scall 'ImagePersistanceUtil :jm_getInstance_0))
        (JR/invoke @l_imagePersistanceUtil :jm_saveWithImageIO_2 @l_filePath1 (JR/aget* @l_bufferedImageArray 0))
        (JR/invoke @l_imagePersistanceUtil :jm_saveWithImageIO_2 @l_filePath2 (JR/aget* @l_bufferedImageArray 1))))
(JR/signature 'ComparisonImageInputOutput :jm_save_2 "Lorg/allbinary/media/image/comparison/ImageComparisonResult;Ljava/lang/Long;" 'jm_save_2)



