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
;; package org.allbinary.media.image.search

(ns ImageComparisonSearchResultsEvent (:require-macros [JR]))

(JR/register 'ImageComparisonSearchResultsEvent 'AllBinaryEventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageComparisonSearch nil)
  this)

    
(defn jinit_2 [this p_anyType p_imageComparisonSearch]
  (let [ l_anyType (volatile! p_anyType) l_imageComparisonSearch (volatile! p_imageComparisonSearch)]
        (AllBinaryEventObject/jinit_1 this @l_anyType) (jinitfields this)
        (JR/invoke this :jm_setImageComparisonSearch_1 @l_imageComparisonSearch))
  this)

(defn jnew_2 [p_anyType p_imageComparisonSearch ]
  (let [o (JR/alloc 'ImageComparisonSearchResultsEvent)] (jinit_2 o p_anyType p_imageComparisonSearch) o))

    
(defn jm_getImageComparisonSearch_0 [this]
  (let []
        (JR/fget this :imageComparisonSearch)))

    
(defn jm_setImageComparisonSearch_1 [this p_imageComparisonSearch]
  (let [ l_imageComparisonSearch (volatile! p_imageComparisonSearch)]
        (JR/fset this :imageComparisonSearch @l_imageComparisonSearch)))
(JR/signature 'ImageComparisonSearchResultsEvent :jm_setImageComparisonSearch_1 "Lorg/allbinary/media/image/search/ImageComparisonSearch;" 'jm_setImageComparisonSearch_1)



