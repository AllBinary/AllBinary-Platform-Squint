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
;; package org.allbinary.media.audio

(ns NullJ2SEControl (:require-macros [JR]))

(JR/register 'NullJ2SEControl 'javax.sound.sampled.Control '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_type]
  (let [ l_type (volatile! p_type)]
        (JR/jsuper-init this 'javax.sound.sampled.Control [@l_type]) (jinitfields this))
  this)

(defn jnew_1 [p_type ]
  (let [o (JR/alloc 'NullJ2SEControl)] (jinit_1 o p_type) o))



