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

(ns OrientationToGameKeyEvent (:require-macros [JR]))

(JR/register 'OrientationToGameKeyEvent nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :allBinaryGyroSensor nil)
  (JR/fdefault this :MIN 0)
    (JR/fset this :MIN 15)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'SensorFeatureFactory :jm_getInstance_0) :NO_ORIENTATION))
            (do
            (JR/fset this :allBinaryGyroSensor (NoGyroSensor/jnew_0)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Not Such Feature")))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OrientationToGameKeyEvent)] (jinit_0 o) o))

    
(defn jm_setAllBinaryGyroSensor_1 [this p_allBinaryGyroSensor]
  (let [ l_allBinaryGyroSensor (volatile! p_allBinaryGyroSensor)]
        (JR/fset this :allBinaryGyroSensor @l_allBinaryGyroSensor)))
(JR/signature 'OrientationToGameKeyEvent :jm_setAllBinaryGyroSensor_1 "Lorg/allbinary/input/gyro/AllBinaryOrientationSensor;" 'jm_setAllBinaryGyroSensor_1)

    
(defn jm_getAllBinaryGyroSensor_0 [this]
  (let []
        (JR/fget this :allBinaryGyroSensor)))

    
(defn jm_process_0 [this]
  (let []
        nil))

    
(defn jm_updateGameKeyEvents_4 [this p_orientation p_yaw p_pitch p_roll]
  (let [ l_orientation (volatile! p_orientation) l_yaw (volatile! p_yaw) l_pitch (volatile! p_pitch) l_roll (volatile! p_roll)]
        nil))
(JR/signature 'OrientationToGameKeyEvent :jm_updateGameKeyEvents_4 "Lorg/allbinary/logic/math/Orientation;III" 'jm_updateGameKeyEvents_4)



