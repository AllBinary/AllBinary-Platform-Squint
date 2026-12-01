;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.graphics.threed

(ns RatioProcessor (:require-macros [JR]))

(JR/register 'RatioProcessor nil '[])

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
  (let [o (JR/alloc 'RatioProcessor)] (jinit_0 o) o))

    
(defn jm_setCustom_3 [this p_width p_height p_ratio]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height) l_ratio (volatile! p_ratio)]
        nil))
(JR/signature 'RatioProcessor :jm_setCustom_3 "IIF" 'jm_setCustom_3)



