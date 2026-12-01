;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.input

(ns RTSLayerFormFactory (:require-macros [JR]))

(JR/register 'RTSLayerFormFactory nil '[RTSLayerFormFactoryInterface])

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
  (let [o (JR/alloc 'RTSLayerFormFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'RTSLayerFormFactory :jm_getInstance_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_getInstance_1)



