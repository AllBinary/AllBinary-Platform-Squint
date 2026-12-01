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
;; package org.allbinary.android.input

(ns VirtualKeyboard (:require-macros [JR]))

(JR/register 'VirtualKeyboard nil '[])

(def jsv_NULL_VIRTUAL_KEYBOARD (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_VIRTUAL_KEYBOARD [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_VIRTUAL_KEYBOARD)
(defn jstatic_set_NULL_VIRTUAL_KEYBOARD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_VIRTUAL_KEYBOARD v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_VIRTUAL_KEYBOARD (VirtualKeyboard/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'VirtualKeyboard)] (jinit_0 o) o))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'VirtualKeyboard :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onVirtualKeyboardEvent_1 [this p_virtualKeyboardEvent]
  (let [ l_virtualKeyboardEvent (volatile! p_virtualKeyboardEvent)]
        nil))
(JR/signature 'VirtualKeyboard :jm_onVirtualKeyboardEvent_1 "Lorg/allbinary/input/event/VirtualKeyboardEvent;" 'jm_onVirtualKeyboardEvent_1)

    
(defn jm_forceHide_0 [this]
  (let []
        nil))

    
(defn jm_hide_0 [this]
  (let []
        nil))



