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

(ns BufferedImageCacheable (:require-macros [JR]))

(JR/register 'BufferedImageCacheable nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :key nil)
  (JR/fdefault this :bufferedImage nil)
  this)

    
(defn jinit_1 [this p_key]
  (let [ l_key (volatile! p_key)]
    nil (jinitfields this)
        (JR/fset this :key @l_key)
        (JR/invoke this :jm_setBufferedImage_1 (JR/jvm-new java.awt.image.BufferedImage (JR/invoke @l_key :jm_getWidth_0) (JR/invoke @l_key :jm_getHeight_0) (JR/invoke @l_key :jm_getType_0))))
  this)

(defn jnew_1 [p_key ]
  (let [o (JR/alloc 'BufferedImageCacheable)] (jinit_1 o p_key) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :key)))

    
(defn jm_getBufferedImage_0 [this]
  (let []
        (JR/fget this :bufferedImage)))

    
(defn jm_setBufferedImage_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage)]
        (JR/fset this :bufferedImage @l_bufferedImage)))
(JR/signature 'BufferedImageCacheable :jm_setBufferedImage_1 "Ljava/awt/image/BufferedImage;" 'jm_setBufferedImage_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 " ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getKey_0)))
        (JR/to-string-of @l_stringBuffer)))



