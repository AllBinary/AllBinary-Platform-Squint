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
;; package org.allbinary.graphics.displayable

(ns BaseScalable (:require-macros [JR]))

(JR/register 'BaseScalable nil '[ScalableListener])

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
  (let [o (JR/alloc 'BaseScalable)] (jinit_0 o) o))

    
(defn jm_getRatio_1 [this p_ratio]
  (let [ l_ratio (volatile! p_ratio)]
        1.0))
(JR/signature 'BaseScalable :jm_getRatio_1 "F" 'jm_getRatio_1)

    
(defn jm_getLeft_1 [this p_xOffset]
  (let [ l_xOffset (volatile! p_xOffset)]
        (int (JR/unchecked-negate (JR/c2i 1)))))
(JR/signature 'BaseScalable :jm_getLeft_1 "I" 'jm_getLeft_1)

    
(defn jm_getTop_1 [this p_yOffset]
  (let [ l_yOffset (volatile! p_yOffset)]
        (int (JR/unchecked-negate (JR/c2i 1)))))
(JR/signature 'BaseScalable :jm_getTop_1 "I" 'jm_getTop_1)

    
(defn jm_scale_1 [this p_ratio]
  (let [ l_ratio (volatile! p_ratio)]
        nil))
(JR/signature 'BaseScalable :jm_scale_1 "F" 'jm_scale_1)



