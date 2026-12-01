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
;; package org.allbinary.media.image.io

(ns IIOImageCacheable (:require-macros [JR]))

(JR/register 'IIOImageCacheable nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :key nil)
  (JR/fdefault this :iioImage nil)
  this)

    
(defn jinit_1 [this p_key]
  (let [ l_key (volatile! p_key)]
    nil (jinitfields this)
        (JR/fset this :key @l_key))
  this)

(defn jnew_1 [p_key ]
  (let [o (JR/alloc 'IIOImageCacheable)] (jinit_1 o p_key) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :key)))

    
(defn jm_setBufferedImage_1 [this p_bufferedImage]
  (let [ l_bufferedImage (volatile! p_bufferedImage)]
        (JR/invoke this :jm_setIioImage_1 (JR/jvm-new javax.imageio.IIOImage @l_bufferedImage nil nil))))
(JR/signature 'IIOImageCacheable :jm_setBufferedImage_1 "Ljava/awt/image/BufferedImage;" 'jm_setBufferedImage_1)

    
(defn jm_getIioImage_0 [this]
  (let []
        (JR/fget this :iioImage)))

    
(defn jm_setIioImage_1 [this p_iioImage]
  (let [ l_iioImage (volatile! p_iioImage)]
        (JR/fset this :iioImage @l_iioImage)))
(JR/signature 'IIOImageCacheable :jm_setIioImage_1 "Ljavax/imageio/IIOImage;" 'jm_setIioImage_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 " Reusable IIOImage")
        (JR/to-string-of @l_stringBuffer)))



