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

(ns ImageComparisonResultFrameCacheable (:require-macros [JR]))

(JR/register 'ImageComparisonResultFrameCacheable nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :frame nil)
  (JR/fdefault this :imageComparisonResult nil)
  this)

    
(defn jinit_2 [this p_imageComparisonResult p_frame]
  (let [ l_imageComparisonResult (volatile! p_imageComparisonResult) l_frame (volatile! p_frame)]
    nil (jinitfields this)
        (JR/invoke this :jm_setImageComparisonResult_1 @l_imageComparisonResult)
        (JR/fset this :frame @l_frame))
  this)

(defn jnew_2 [p_imageComparisonResult p_frame ]
  (let [o (JR/alloc 'ImageComparisonResultFrameCacheable)] (jinit_2 o p_imageComparisonResult p_frame) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :frame)))

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/fget this :frame)))

    
(defn jm_setFrame_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
        (JR/fset this :frame @l_frame)))
(JR/signature 'ImageComparisonResultFrameCacheable :jm_setFrame_1 "Ljava/lang/Long;" 'jm_setFrame_1)

    
(defn jm_getImageComparisonResult_0 [this]
  (let []
        (JR/fget this :imageComparisonResult)))

    
(defn jm_setImageComparisonResult_1 [this p_imageComparisonResult]
  (let [ l_imageComparisonResult (volatile! p_imageComparisonResult)]
        (JR/fset this :imageComparisonResult @l_imageComparisonResult)))
(JR/signature 'ImageComparisonResultFrameCacheable :jm_setImageComparisonResult_1 "Lorg/allbinary/media/image/comparison/ImageComparisonResult;" 'jm_setImageComparisonResult_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 " Frame: ")
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke this :jm_getFrame_0))
        (JR/to-string-of @l_stringBuffer)))



