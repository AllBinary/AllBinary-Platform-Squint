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
;; package org.allbinary.input.media.image.capture

(ns CapturedImageInputOutput (:require-macros [JR]))

(JR/register 'CapturedImageInputOutput nil '[ImageIOInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CapturedImageInputOutput)] (jinit_0 o) o))

    
(defn jm_save_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_commonStrings (volatile! nil) l_capturedBufferedImageCacheable (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_capturedBufferedImageCacheable (JR/invoke (JR/scall 'CapturedBufferedImagesCacheSingleton :jm_getInstance_0) :jm_get_1 @l_frame))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Saving: ") (JR/s (JR/to-string-of @l_capturedBufferedImageCacheable))) this (JR/fget @l_commonStrings :SAVE))
        (JR/invoke this :jm_save_2 (JR/invoke @l_capturedBufferedImageCacheable :jm_getBufferedImage_0) @l_frame)))
(JR/signature 'CapturedImageInputOutput :jm_save_1 "Ljava/lang/Long;" 'jm_save_1)

    
(defn jm_save_2 [this p_bufferedImage p_frame]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_frame (volatile! p_frame) l_commonStrings (volatile! nil) l_imageUtil (volatile! nil) l_filePathStringBuffer (volatile! nil) l_filePath (volatile! nil) l_imagePersistanceUtil (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
        (vreset! l_filePathStringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/sget 'ImageOutputData "SAVE_PATH"))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/scall 'LongUtil :jm_fillIn_1 (JR/to-string-of @l_frame)))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/invoke (JR/fget (JR/scall 'MediaDataFactory :jm_getInstance_0) :JPG) :jm_getExtension_0))
        (vreset! l_filePath (JR/to-string-of @l_filePathStringBuffer))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Image File Path: ") (JR/s @l_filePath))) (JR/s (JR/invoke @l_imageUtil :jm_toString_1 @l_bufferedImage))) this (JR/fget @l_commonStrings :SAVE))
        (vreset! l_imagePersistanceUtil (JR/scall 'ImagePersistanceUtil :jm_getInstance_0))
        (JR/invoke @l_imagePersistanceUtil :jm_saveWithImageIO_2 @l_filePath @l_bufferedImage)))
(JR/signature 'CapturedImageInputOutput :jm_save_2 "Ljava/awt/image/BufferedImage;Ljava/lang/Long;" 'jm_save_2)



