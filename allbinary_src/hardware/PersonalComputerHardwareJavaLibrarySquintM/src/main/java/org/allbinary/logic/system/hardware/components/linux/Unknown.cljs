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
;; package org.allbinary.logic.system.hardware.components.linux

;;import org.allbinary.logic.system.hardware.components.interfaces.MediaInterface;
(ns Unknown (:require-macros [JR]))

(JR/register 'Unknown nil '[HardwareComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :data nil)
  this)

    
(defn jinit_1 [this p_data]
  (let [ l_data (volatile! p_data)]
    nil (jinitfields this)
        (JR/fset this :data @l_data))
  this)

(defn jnew_1 [p_data ]
  (let [o (JR/alloc 'Unknown)] (jinit_1 o p_data) o))

    
(defn jm_compareTo_1 [this p_componentInterface]
  (let [ l_componentInterface (volatile! p_componentInterface)]
        true))
(JR/signature 'Unknown :jm_compareTo_1 "Lorg/allbinary/logic/system/hardware/components/interfaces/HardwareComponentInterface;" 'jm_compareTo_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :data)))



