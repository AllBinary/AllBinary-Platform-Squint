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
;; package org.allbinary.game.input

(ns GameKeyMappingFactory (:require-macros [JR]))

(JR/register 'GameKeyMappingFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :intKeyToGameKey nil)
    (JR/fset this :intKeyToGameKey (JR/anew "Object" 1 (JR/fget (JR/scall 'InputFactory :jm_getInstance_0) :MAX)))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (GameKeyMappingFactory/jstatic_instance) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (GameKeyMappingFactory/jstatic_set_instance (GameKeyMappingFactory/jnew_0))))
        (GameKeyMappingFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_gameKeyFactory (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_gameKeyFactory (JR/scall 'GameKeyFactory :jm_getInstance_0))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :NONE))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :UP))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :DOWN))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :LEFT))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :RIGHT))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_POUND))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_STAR))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM0))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM1))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM2))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM3))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM4))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM5))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM6))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM7))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM8))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :KEY_NUM9))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :GAME_A))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :GAME_B))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :GAME_C))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :GAME_D))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :FIRE))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :LEVEL_DOWN))
        (GameKeyMappingFactory/jm_setGameKey_1 this (JR/fget @l_gameKeyFactory :LEVEL_UP)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GameKeyMappingFactory)] (jinit_0 o) o))

    
(defn jm_getGameKey_1 [this p_key]
  (let [ l_key p_key]
        (JR/aget* (JR/fget this :intKeyToGameKey) l_key)))
(JR/signature 'GameKeyMappingFactory :jm_getGameKey_1 "I" 'jm_getGameKey_1)

    
(defn jm_setGameKey_1 [this p_gameKey]
  (let [ l_gameKey p_gameKey]
        (JR/aset* (JR/fget this :intKeyToGameKey) (JR/invoke l_gameKey :jm_getId_0) l_gameKey)))
(JR/signature 'GameKeyMappingFactory :jm_setGameKey_1 "Lorg/allbinary/game/input/GameKey;" 'jm_setGameKey_1)



