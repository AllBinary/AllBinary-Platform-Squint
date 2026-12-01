;;
;; AllBinary Open License Version 1
;; Copyright (c) 2009 AllBinary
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
;; package org.allbinary.android.input.motion.api5

(ns GameInputMotionInfoAPI5 (:require-macros [JR]))

(JR/register 'GameInputMotionInfoAPI5 'GameInputMotionInfo '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GameInputMotionInfoAPI5/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GameInputMotionInfoAPI5/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
        (GameInputMotionInfo/jinit_2 this java.lang.Integer/MAX_VALUE 10) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GameInputMotionInfoAPI5)] (jinit_0 o) o))



