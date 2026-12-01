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
;; package org.allbinary.input.gyro

(ns SingleSensorGameUpdateProcessor (:require-macros [JR]))

(JR/register 'SingleSensorGameUpdateProcessor 'SensorGameUpdateProcessor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :accelerometerSensorUpdateProcessor nil)
  (JR/fdefault this :gyroSensorUpdateProcessor nil)
    (JR/fset this :accelerometerSensorUpdateProcessor (AccelerometerSensorUpdateProcessor/jnew_0))
    (JR/fset this :gyroSensorUpdateProcessor (GyroSensorUpdateProcessor/jnew_0))
  this)

(defn jinit_0 [this]
  (SensorGameUpdateProcessor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SingleSensorGameUpdateProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/invoke this :jm_setNoSensors_0)))
(JR/signature 'SingleSensorGameUpdateProcessor :jm_process_1 "Ljava/lang/Object;" 'jm_process_1)

    
(defn jm_sendNotifications_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'SingleSensorGameUpdateProcessor :jm_sendNotifications_1 "Ljava/lang/Object;" 'jm_sendNotifications_1)



