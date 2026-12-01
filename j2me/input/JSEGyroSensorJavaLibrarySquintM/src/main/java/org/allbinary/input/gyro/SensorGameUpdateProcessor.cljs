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

(ns SensorGameUpdateProcessor (:require-macros [JR]))

(JR/register 'SensorGameUpdateProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputSensor nil)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SensorGameUpdateProcessor)] (jinit_0 o) o))

    
(defn jm_setInputSensor_1 [this p_inputSensor]
  (let [ l_inputSensor (volatile! p_inputSensor)]
        (JR/fset this :inputSensor @l_inputSensor)))
(JR/signature 'SensorGameUpdateProcessor :jm_setInputSensor_1 "Lorg/allbinary/input/AllBinarySensor;" 'jm_setInputSensor_1)

    
(defn jm_getInputSensor_0 [this]
  (let []
        (JR/fget this :inputSensor)))

    
(defn jm_process_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'SensorGameUpdateProcessor :jm_process_1 "Ljava/lang/Object;" 'jm_process_1)

    
(defn jm_sendNotifications_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'SensorGameUpdateProcessor :jm_sendNotifications_1 "Ljava/lang/Object;" 'jm_sendNotifications_1)

    
(defn jm_isAnySensor_0 [this]
  (let []
        (if (JR/eq (JR/fget this :inputSensor) (JR/scall 'NoAllBinarySensor :jm_getInstance_0))
            (do
            false)
            (do
            true))))

    
(defn jm_setNoSensors_0 [this]
  (let []
        (JR/invoke (JR/scall 'GyroSensorFactory :jm_getInstance_0) :jm_setCompleteMotionGestureInputEventListener_1 (JR/scall 'NoCompleteMotionGestureInputEventListener :jm_getInstance_0))
        (JR/invoke (JR/scall 'AccelerometerSensorFactory :jm_getInstance_0) :jm_setCompleteMotionGestureInputEventListener_1 (JR/scall 'NoCompleteMotionGestureInputEventListener :jm_getInstance_0))
        (JR/invoke this :jm_setInputSensor_1 (JR/scall 'NoAllBinarySensor :jm_getInstance_0))))



