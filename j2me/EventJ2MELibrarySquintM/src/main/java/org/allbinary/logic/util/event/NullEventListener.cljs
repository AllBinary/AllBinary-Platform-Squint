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
;; package org.allbinary.logic.util.event

(ns NullEventListener (:require-macros [JR]))

(JR/register 'NullEventListener nil '[EventListenerInterface])

(def jsv_NULL_EVENT_LISTENER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_EVENT_LISTENER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_EVENT_LISTENER)
(defn jstatic_set_NULL_EVENT_LISTENER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_EVENT_LISTENER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_EVENT_LISTENER (NullEventListener/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullEventListener)] (jinit_0 o) o))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        nil))
(JR/signature 'NullEventListener :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)



