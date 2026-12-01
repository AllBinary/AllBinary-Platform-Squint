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
;; package org.allbinary.input.automation.module.game.skill

(ns GameSkillType (:require-macros [JR]))

(JR/register 'GameSkillType nil '[])

(def jsv_MANA (atom nil))
(def jsv_REPLENISH (atom nil))
(def jsv_TIMED (atom nil))
(def jsv_ATTACK (atom nil))
(def jsv_TRANSPORT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MANA [] (JR/ensure-init jclinit-state jclinit) @jsv_MANA)
(defn jstatic_set_MANA [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MANA v))
(defn jstatic_REPLENISH [] (JR/ensure-init jclinit-state jclinit) @jsv_REPLENISH)
(defn jstatic_set_REPLENISH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REPLENISH v))
(defn jstatic_TIMED [] (JR/ensure-init jclinit-state jclinit) @jsv_TIMED)
(defn jstatic_set_TIMED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TIMED v))
(defn jstatic_ATTACK [] (JR/ensure-init jclinit-state jclinit) @jsv_ATTACK)
(defn jstatic_set_ATTACK [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ATTACK v))
(defn jstatic_TRANSPORT [] (JR/ensure-init jclinit-state jclinit) @jsv_TRANSPORT)
(defn jstatic_set_TRANSPORT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TRANSPORT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MANA (GameSkillType/jnew_1 "Mana"))
    (reset! jsv_REPLENISH (GameSkillType/jnew_1 "Replenish"))
    (reset! jsv_TIMED (GameSkillType/jnew_1 "Timed"))
    (reset! jsv_ATTACK (GameSkillType/jnew_1 "Attack"))
    (reset! jsv_TRANSPORT (GameSkillType/jnew_1 "Transport"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :SPELL_GAME_SKILL_TYPE nil)
  (JR/fdefault this :name nil)
    (JR/fset this :SPELL_GAME_SKILL_TYPE "SpellGameSkillType: ")
  this)

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'GameSkillType)] (jinit_1 o p_name) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'GameSkillType :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s (JR/fget this :SPELL_GAME_SKILL_TYPE)) (JR/s (JR/invoke this :jm_getName_0)))))



