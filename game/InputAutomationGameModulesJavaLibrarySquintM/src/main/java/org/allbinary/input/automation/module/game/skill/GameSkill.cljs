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

(ns GameSkill (:require-macros [JR]))

(JR/register 'GameSkill nil '[])

(def jsv_hashMap (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_hashMap [] (JR/ensure-init jclinit-state jclinit) @jsv_hashMap)
(defn jstatic_set_hashMap [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hashMap v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :gameSkillType nil)
  (JR/fdefault this :extra nil)
  (JR/fdefault this :time 0)
  (JR/fdefault this :vector nil)
  (JR/fdefault this :GAME_SKILL_LABEL nil)
  (JR/fdefault this :EXTRA_LABEL nil)
  (JR/fdefault this :TIME_LABEL nil)
    (JR/fset this :GAME_SKILL_LABEL "GameSkill: ")
    (JR/fset this :EXTRA_LABEL "Extra: ")
    (JR/fset this :TIME_LABEL "Time: ")
  this)

    
(defn jinit_3 [this p_gameSkillType p_extra p_time]
  (let [ l_gameSkillType (volatile! p_gameSkillType) l_extra (volatile! p_extra) l_time (volatile! p_time)]
    nil (jinitfields this)
        (JR/invoke this :jm_setGameSkillType_1 @l_gameSkillType)
        (JR/invoke this :jm_setExtra_1 @l_extra)
        (JR/invoke this :jm_setTime_1 @l_time)
        (JR/fset this :vector (BasicArrayListD/jnew_0))
        (JR/invoke (GameSkill/jstatic_hashMap) :jm_put_2 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke (JR/invoke this :jm_getGameSkillType_0) :jm_getName_0)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 @l_extra)) this))
  this)

(defn jnew_3 [p_gameSkillType p_extra p_time ]
  (let [o (JR/alloc 'GameSkill)] (jinit_3 o p_gameSkillType p_extra p_time) o))

    
(defn jm_getGameSkillType_0 [this]
  (let []
        (JR/fget this :gameSkillType)))

    
(defn jm_setGameSkillType_1 [this p_gameSkillType]
  (let [ l_gameSkillType (volatile! p_gameSkillType)]
        (JR/fset this :gameSkillType @l_gameSkillType)))
(JR/signature 'GameSkill :jm_setGameSkillType_1 "Lorg/allbinary/input/automation/module/game/skill/GameSkillType;" 'jm_setGameSkillType_1)

    
(defn jm_getExtra_0 [this]
  (let []
        (JR/fget this :extra)))

    
(defn jm_setExtra_1 [this p_extra]
  (let [ l_extra (volatile! p_extra)]
        (JR/fset this :extra @l_extra)))
(JR/signature 'GameSkill :jm_setExtra_1 "Ljava/lang/String;" 'jm_setExtra_1)

    
(defn jm_getTime_0 [this]
  (let []
        (JR/fget this :time)))

    
(defn jm_setTime_1 [this p_time]
  (let [ l_time (volatile! p_time)]
        (JR/fset this :time @l_time)))
(JR/signature 'GameSkill :jm_setTime_1 "I" 'jm_setTime_1)

    
(defn jm_addProperty_1 [this p_gameSkillPropertyInterface]
  (let [ l_gameSkillPropertyInterface (volatile! p_gameSkillPropertyInterface)]
        (JR/invoke (JR/fget this :vector) :jm_add_1 @l_gameSkillPropertyInterface)))
(JR/signature 'GameSkill :jm_addProperty_1 "Lorg/allbinary/input/automation/module/game/skill/GameSkillPropertyInterface;" 'jm_addProperty_1)

    
(defn jm_getProperties_0 [this]
  (let []
        (JR/fget this :vector)))

    
(defn jm_getInstance_2 [p_gameSkillType p_extra]
  (let [this nil l_gameSkillType (volatile! p_gameSkillType) l_extra (volatile! p_extra)]
        (JR/invoke (GameSkill/jstatic_hashMap) :jm_get_1 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_gameSkillType :jm_getName_0)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 @l_extra)))))

    
(defn jm_toString_0 [this]
  (let [ l_commonSeps (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :GAME_SKILL_LABEL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getGameSkillType_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :EXTRA_LABEL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getExtra_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TIME_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke this :jm_getTime_0))
        (JR/to-string-of @l_stringBuffer)))



