;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.media.graphics.geography.map.racetrack

(ns CustomMapGeneratorBase (:require-macros [JR]))

(JR/register 'CustomMapGeneratorBase nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CustomMapGeneratorBase)] (jinit_0 o) o))

    
(defn jm_copyMapIntoCustomMap_0 [this]
  (let []
        nil))

    
(defn jm_getCustomMapArray_0 [this]
  (let []
        (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_INT_ARRAY_ARRAY)))

    
(defn jm_getCustomType_3 [this p_column p_row p_currentType]
  (let [ l_column (volatile! p_column) l_row (volatile! p_row) l_currentType (volatile! p_currentType)]
        (int (JR/unchecked-negate (JR/c2i 1)))))
(JR/signature 'CustomMapGeneratorBase :jm_getCustomType_3 "III" 'jm_getCustomType_3)



