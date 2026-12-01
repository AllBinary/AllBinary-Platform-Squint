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
;; package org.allbinary.input

(ns AllBinarySensorManager (:require-macros [JR]))

(JR/register 'AllBinarySensorManager nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :ORIENTATION_SENSOR_INPUT nil)
  (JR/fdefault this :ORIENTATION_TYPE nil)
  (JR/fdefault this :list nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :ORIENTATION_SENSOR_INPUT "Orientation Sensor Input")
    (JR/fset this :ORIENTATION_TYPE "Orientation Type")
    (JR/fset this :list (BasicArrayListD/jnew_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (AllBinarySensorManager/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (AllBinarySensorManager/jstatic_set_instance (AllBinarySensorManager/jnew_0))))
        (AllBinarySensorManager/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (JR/scall 'GyroSensorFactory :jm_init_0)
            (JR/scall 'AccelerometerSensorFactory :jm_init_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)) :else (throw jt))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AllBinarySensorManager)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        nil))

    
(defn jm_getSensorNamesList_0 [this]
  (let []
        (JR/fget this :list)))

    
(defn jm_shutdown_0 [this]
  (let []
        nil))



