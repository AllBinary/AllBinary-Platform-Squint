;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot  
;; Generated Code Do Not Modify
;; package org.allbinary.game.layer.building.event

(ns LocalPlayerBuildingEventHandler (:require-macros [JR]))

(JR/register 'LocalPlayerBuildingEventHandler 'BasicEventHandler '[])

(def jsv_eventHandler (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_eventHandler [] (JR/ensure-init jclinit-state jclinit) @jsv_eventHandler)
(defn jstatic_set_eventHandler [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_eventHandler v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_eventHandler (LocalPlayerBuildingEventHandler/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    (BasicEventHandler/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LocalPlayerBuildingEventHandler)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LocalPlayerBuildingEventHandler/jstatic_eventHandler)))

    
(defn jm_process_2 [this p_eventObject p_eventListenerInterface]
  (let [ l_eventObject (volatile! p_eventObject) l_eventListenerInterface (volatile! p_eventListenerInterface) l_buildingEventListenerInterface (volatile! nil)]
        (vreset! l_buildingEventListenerInterface @l_eventListenerInterface)
        (JR/invoke @l_buildingEventListenerInterface :jm_onBuildingEvent_1 @l_eventObject)))
(JR/signature 'LocalPlayerBuildingEventHandler :jm_process_2 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;Lorg/allbinary/logic/util/event/EventListenerInterface;" 'jm_process_2)



