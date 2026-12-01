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

(ns Driver (:require-macros [JR]))

(JR/register 'Driver nil '[])

(def jsv_NULL_DRIVER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_DRIVER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_DRIVER)
(defn jstatic_set_NULL_DRIVER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_DRIVER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_DRIVER (Driver/jnew_3 (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0) (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0) (Aggression/jnew_3 (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0) (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0) (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :turnSpeed nil)
  (JR/fdefault this :trackPathSelectionSkill nil)
  (JR/fdefault this :aggression nil)
    (JR/fset this :turnSpeed (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0))
    (JR/fset this :trackPathSelectionSkill (JR/invoke (JR/scall 'SmallIntegerSingletonFactory :jm_getInstance_0) :jm_getAt_1 0))
  this)

    
(defn jinit_3 [this p_turnSpeed p_trackPathSelectionSkill p_aggression]
  (let [ l_turnSpeed (volatile! p_turnSpeed) l_trackPathSelectionSkill (volatile! p_trackPathSelectionSkill) l_aggression (volatile! p_aggression)]
    nil (jinitfields this)
        (JR/invoke this :jm_setTurnSpeed_1 @l_turnSpeed)
        (JR/invoke this :jm_setTrackPathSelectionSkill_1 @l_trackPathSelectionSkill)
        (JR/fset this :aggression @l_aggression))
  this)

(defn jnew_3 [p_turnSpeed p_trackPathSelectionSkill p_aggression ]
  (let [o (JR/alloc 'Driver)] (jinit_3 o p_turnSpeed p_trackPathSelectionSkill p_aggression) o))

    
(defn jm_getTurnSpeed_0 [this]
  (let []
        (JR/fget this :turnSpeed)))

    
(defn jm_setTurnSpeed_1 [this p_turnSpeed]
  (let [ l_turnSpeed (volatile! p_turnSpeed)]
        (JR/fset this :turnSpeed @l_turnSpeed)))
(JR/signature 'Driver :jm_setTurnSpeed_1 "Ljava/lang/Integer;" 'jm_setTurnSpeed_1)

    
(defn jm_getTrackPathSelectionSkill_0 [this]
  (let []
        (JR/fget this :trackPathSelectionSkill)))

    
(defn jm_setTrackPathSelectionSkill_1 [this p_trackPathSelectionSkill]
  (let [ l_trackPathSelectionSkill (volatile! p_trackPathSelectionSkill)]
        (JR/fset this :trackPathSelectionSkill @l_trackPathSelectionSkill)))
(JR/signature 'Driver :jm_setTrackPathSelectionSkill_1 "Ljava/lang/Integer;" 'jm_setTrackPathSelectionSkill_1)

    
(defn jm_getAggression_0 [this]
  (let []
        (JR/fget this :aggression)))

    
(defn jm_setAggression_1 [this p_aggression]
  (let [ l_aggression (volatile! p_aggression)]
        (JR/fset this :aggression @l_aggression)))
(JR/signature 'Driver :jm_setAggression_1 "Lorg/allbinary/game/layer/Aggression;" 'jm_setAggression_1)



