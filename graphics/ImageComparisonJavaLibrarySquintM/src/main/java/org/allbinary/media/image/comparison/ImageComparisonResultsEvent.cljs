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

(ns ImageComparisonResultsEvent (:require-macros [JR]))

(JR/register 'ImageComparisonResultsEvent 'AllBinaryEventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageComparisonResult nil)
  this)

    
(defn jinit_2 [this p_anyType p_imageComparisonInfo]
  (let [ l_anyType (volatile! p_anyType) l_imageComparisonInfo (volatile! p_imageComparisonInfo)]
        (AllBinaryEventObject/jinit_1 this @l_anyType) (jinitfields this)
        (JR/invoke this :jm_setImageComparisonResult_1 @l_imageComparisonInfo))
  this)

(defn jnew_2 [p_anyType p_imageComparisonInfo ]
  (let [o (JR/alloc 'ImageComparisonResultsEvent)] (jinit_2 o p_anyType p_imageComparisonInfo) o))

    
(defn jm_getImageComparisonResult_0 [this]
  (let []
        (JR/fget this :imageComparisonResult)))

    
(defn jm_setImageComparisonResult_1 [this p_imageComparisonResult]
  (let [ l_imageComparisonResult (volatile! p_imageComparisonResult)]
        (JR/fset this :imageComparisonResult @l_imageComparisonResult)))
(JR/signature 'ImageComparisonResultsEvent :jm_setImageComparisonResult_1 "Lorg/allbinary/media/image/comparison/ImageComparisonResult;" 'jm_setImageComparisonResult_1)



