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
;; package org.allbinary.graphics

(ns ScreenListenerHandler (:require-macros [JR]))

(JR/register 'ScreenListenerHandler nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ScreenListenerHandler/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :screenListenerInterface nil)
    (JR/fset this :screenListenerInterface (ScreenEmptyListener/jnew_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ScreenListenerHandler)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ScreenListenerHandler/jstatic_instance)))

    
(defn jm_setListener_1 [this p_screenListenerInterface]
  (let [ l_screenListenerInterface (volatile! p_screenListenerInterface)]
        (JR/fset this :screenListenerInterface @l_screenListenerInterface)))
(JR/signature 'ScreenListenerHandler :jm_setListener_1 "Lorg/allbinary/graphics/ScreenListenerInterface;" 'jm_setListener_1)

    
(defn jm_fireWithState_1 [this p_isFullScreen]
  (let [ l_isFullScreen (volatile! p_isFullScreen)]
        (JR/invoke (JR/fget this :screenListenerInterface) :jm_onFullScreen_1 @l_isFullScreen)))
(JR/signature 'ScreenListenerHandler :jm_fireWithState_1 "Z" 'jm_fireWithState_1)

    
(defn jm_fire_0 [this]
  (let []
        (JR/invoke (JR/fget this :screenListenerInterface) :jm_onFullScreenDisplay_0)))



