;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.rts.technology

(ns UnitTechnologySingletonFactory (:require-macros [JR]))

(JR/register 'UnitTechnologySingletonFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (UnitTechnologySingletonFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :damage 0)
  (JR/fdefault this :health 0)
  (JR/fdefault this :reload 0)
  (JR/fdefault this :repair 0)
  (JR/fdefault this :speed 0)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (UnitTechnologySingletonFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UnitTechnologySingletonFactory)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke this :jm_setDamage_1 0)
        (JR/invoke this :jm_setHealth_1 0)
        (JR/invoke this :jm_setReload_1 0)
        (JR/invoke this :jm_setRepair_1 0)
        (JR/invoke this :jm_setSpeed_1 0)))

    
(defn jm_getDamage_0 [this]
  (let []
        (JR/fget this :damage)))

    
(defn jm_setDamage_1 [this p_damage]
  (let [ l_damage (volatile! p_damage)]
        (JR/fset this :damage @l_damage)))
(JR/signature 'UnitTechnologySingletonFactory :jm_setDamage_1 "I" 'jm_setDamage_1)

    
(defn jm_getHealth_0 [this]
  (let []
        (JR/fget this :health)))

    
(defn jm_setHealth_1 [this p_health]
  (let [ l_health (volatile! p_health)]
        (JR/fset this :health @l_health)))
(JR/signature 'UnitTechnologySingletonFactory :jm_setHealth_1 "I" 'jm_setHealth_1)

    
(defn jm_getReload_0 [this]
  (let []
        (JR/fget this :reload)))

    
(defn jm_setReload_1 [this p_reload]
  (let [ l_reload (volatile! p_reload)]
        (JR/fset this :reload @l_reload)))
(JR/signature 'UnitTechnologySingletonFactory :jm_setReload_1 "I" 'jm_setReload_1)

    
(defn jm_getRepair_0 [this]
  (let []
        (JR/fget this :repair)))

    
(defn jm_setRepair_1 [this p_repair]
  (let [ l_repair (volatile! p_repair)]
        (JR/fset this :repair @l_repair)))
(JR/signature 'UnitTechnologySingletonFactory :jm_setRepair_1 "I" 'jm_setRepair_1)

    
(defn jm_getSpeed_0 [this]
  (let []
        (JR/fget this :speed)))

    
(defn jm_setSpeed_1 [this p_speed]
  (let [ l_speed (volatile! p_speed)]
        (JR/fset this :speed @l_speed)))
(JR/signature 'UnitTechnologySingletonFactory :jm_setSpeed_1 "I" 'jm_setSpeed_1)



