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
;; package org.allbinary.game.layer

(ns Aggression (:require-macros [JR]))

(JR/register 'Aggression nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ram nil)
  (JR/fdefault this :projectile nil)
  (JR/fdefault this :drops nil)
    (JR/fset this :ram (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0))
    (JR/fset this :projectile (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0))
    (JR/fset this :drops (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0))
  this)

    
(defn jinit_3 [this p_ram p_projectile p_drops]
  (let [ l_ram (volatile! p_ram) l_projectile (volatile! p_projectile) l_drops (volatile! p_drops)]
    nil (jinitfields this)
        (JR/invoke this :jm_setRam_1 @l_ram)
        (JR/invoke this :jm_setProjectile_1 @l_projectile)
        (JR/invoke this :jm_setDrops_1 @l_drops))
  this)

(defn jnew_3 [p_ram p_projectile p_drops ]
  (let [o (JR/alloc 'Aggression)] (jinit_3 o p_ram p_projectile p_drops) o))

    
(defn jm_getRam_0 [this]
  (let []
        (JR/fget this :ram)))

    
(defn jm_setRam_1 [this p_ram]
  (let [ l_ram (volatile! p_ram)]
        (JR/fset this :ram @l_ram)))
(JR/signature 'Aggression :jm_setRam_1 "Ljava/lang/Integer;" 'jm_setRam_1)

    
(defn jm_getProjectile_0 [this]
  (let []
        (JR/fget this :projectile)))

    
(defn jm_setProjectile_1 [this p_projectile]
  (let [ l_projectile (volatile! p_projectile)]
        (JR/fset this :projectile @l_projectile)))
(JR/signature 'Aggression :jm_setProjectile_1 "Ljava/lang/Integer;" 'jm_setProjectile_1)

    
(defn jm_getDrops_0 [this]
  (let []
        (JR/fget this :drops)))

    
(defn jm_setDrops_1 [this p_drops]
  (let [ l_drops (volatile! p_drops)]
        (JR/fset this :drops @l_drops)))
(JR/signature 'Aggression :jm_setDrops_1 "Ljava/lang/Integer;" 'jm_setDrops_1)



