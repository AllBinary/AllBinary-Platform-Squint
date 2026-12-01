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
;; package org.allbinary.media.image.cache

(ns BufferedImageFrameCacheable (:require-macros [JR]))

(JR/register 'BufferedImageFrameCacheable nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :frame nil)
  (JR/fdefault this :bufferedImage nil)
  this)

    
(defn jinit_2 [this p_bufferedImage p_frame]
  (let [ l_bufferedImage (volatile! p_bufferedImage) l_frame (volatile! p_frame)]
    nil (jinitfields this)
        (JR/fset this :frame @l_frame)
        (JR/invoke this :jm_setBufferedImage_1 @l_bufferedImage))
  this)

(defn jnew_2 [p_bufferedImage p_frame ]
  (let [o (JR/alloc 'BufferedImageFrameCacheable)] (jinit_2 o p_bufferedImage p_frame) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :frame)))

    
(defn jm_getBufferedImage_0 [this]
  (let []
        (JR/fget this :bufferedImage)))

    
(defn jm_setBufferedImage_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage)]
        (JR/fset this :bufferedImage @l_bufferedImage)))
(JR/signature 'BufferedImageFrameCacheable :jm_setBufferedImage_1 "Ljava/awt/image/BufferedImage;" 'jm_setBufferedImage_1)

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/fget this :frame)))

    
(defn jm_setFrame_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
        (JR/fset this :frame @l_frame)))
(JR/signature 'BufferedImageFrameCacheable :jm_setFrame_1 "Ljava/lang/Long;" 'jm_setFrame_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 " Frame: ")
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke this :jm_getFrame_0))
        (JR/to-string-of @l_stringBuffer)))



