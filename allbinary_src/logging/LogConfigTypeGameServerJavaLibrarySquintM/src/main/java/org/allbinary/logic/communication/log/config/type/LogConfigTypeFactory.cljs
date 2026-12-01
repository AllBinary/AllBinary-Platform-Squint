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
;; package org.allbinary.logic.communication.log.config.type

(ns LogConfigTypeFactory (:require-macros [JR]))

(JR/register 'LogConfigTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LogConfigTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NO_DESCRIPTION nil)
  (JR/fdefault this :INIT_SERVER nil)
  (JR/fdefault this :LOBBY_SERVER nil)
  (JR/fdefault this :GAME_SERVER nil)
  (JR/fdefault this :GAME_SIMULATOR nil)
  (JR/fdefault this :CUSTOM_TYPES nil)
    (JR/fset this :NO_DESCRIPTION "No Description")
    (JR/fset this :INIT_SERVER (LogConfigType/jnew_2 "Init Server" (JR/fget this :NO_DESCRIPTION)))
    (JR/fset this :LOBBY_SERVER (LogConfigType/jnew_2 "Lobby Server" (JR/fget this :NO_DESCRIPTION)))
    (JR/fset this :GAME_SERVER (LogConfigType/jnew_2 "Game Server" (JR/fget this :NO_DESCRIPTION)))
    (JR/fset this :GAME_SIMULATOR (LogConfigType/jnew_2 "Game Simulator" (JR/fget this :NO_DESCRIPTION)))
    (JR/fset this :CUSTOM_TYPES (LogConfigType/jnew_2 "Custom Types" (JR/fget this :NO_DESCRIPTION)))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LogConfigTypeFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_add_1 (JR/fget this :INIT_SERVER)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LogConfigTypeFactory)] (jinit_0 o) o))



