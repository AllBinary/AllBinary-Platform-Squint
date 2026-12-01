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
;; package org.allbinary.graphics.displayable.screen

(ns DisplayPointScalar (:require-macros [JR]))

(JR/register 'DisplayPointScalar nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (DisplayPointScalar/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (DisplayPointScalar/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DisplayPointScalar)] (jinit_0 o) o))

    
(defn jm_processX_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        @l_value))
(JR/signature 'DisplayPointScalar :jm_processX_1 "I" 'jm_processX_1)

    
(defn jm_processY_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        @l_value))
(JR/signature 'DisplayPointScalar :jm_processY_1 "I" 'jm_processY_1)

    
(defn jm_process_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        @l_point))
(JR/signature 'DisplayPointScalar :jm_process_1 "Lorg/allbinary/graphics/GPoint;" 'jm_process_1)



