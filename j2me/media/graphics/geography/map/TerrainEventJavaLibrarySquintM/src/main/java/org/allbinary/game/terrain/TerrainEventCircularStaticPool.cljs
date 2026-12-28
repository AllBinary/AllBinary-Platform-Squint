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
;; package org.allbinary.game.terrain

(ns TerrainEventCircularStaticPool (:require-macros [JR]))

(JR/register 'TerrainEventCircularStaticPool nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TerrainEventCircularStaticPool/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :EVENT_POOL nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :EVENT_POOL (AllBinaryEventCircularPool/jnew_1 20))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TerrainEventCircularStaticPool)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TerrainEventCircularStaticPool/jstatic_instance)))

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke (JR/fget this :EVENT_POOL) :jm_initAllBinaryEventCircularPool_1 (TerrainEventFactory/jnew_0))))

    
(defn jm_getNext_1 [this p_basicTerrainInfo]
  (let [ l_basicTerrainInfo p_basicTerrainInfo l_trackingEvent (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_trackingEvent (JR/invoke (JR/fget this :EVENT_POOL) :jm_getNextInstance_0))
            (JR/invoke @l_trackingEvent :jm_setBasicTerrainInfoForCircularStaticPool_1 l_basicTerrainInfo)
            (JR/jreturn @l_trackingEvent)))))
(JR/signature 'TerrainEventCircularStaticPool :jm_getNext_1 "Lorg/allbinary/game/terrain/BasicTerrainInfo;" 'jm_getNext_1)



