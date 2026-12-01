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
;; package org.allbinary.android.input.api1

(ns VirtualKeyboardAPI1 (:require-macros [JR]))

(JR/register 'VirtualKeyboardAPI1 'VirtualKeyboard '[VirtualKeyboardEventListenerInterface])

(def jsv_MIN_API (atom 0))
(def jsv_MAX_API (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MIN_API [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN_API)
(defn jstatic_set_MIN_API [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN_API v))
(defn jstatic_MAX_API [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_API)
(defn jstatic_set_MAX_API [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_API v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MIN_API 1)
    (reset! jsv_MAX_API 2)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_activity]
  (let [ l_activity (volatile! p_activity)]
    (VirtualKeyboard/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_activity ]
  (let [o (JR/alloc 'VirtualKeyboardAPI1)] (jinit_1 o p_activity) o))

    
(defn jm_onVirtualKeyboardEvent_1 [this p_virtualKeyboardEvent]
  (let [ l_virtualKeyboardEvent (volatile! p_virtualKeyboardEvent)]
        (JR/invoke-super 'VirtualKeyboard this :jm_onVirtualKeyboardEvent_1 @l_virtualKeyboardEvent)))
(JR/signature 'VirtualKeyboardAPI1 :jm_onVirtualKeyboardEvent_1 "Lorg/allbinary/input/event/VirtualKeyboardEvent;" 'jm_onVirtualKeyboardEvent_1)

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/invoke-super 'VirtualKeyboard this :jm_onEvent_1 @l_eventObject)))
(JR/signature 'VirtualKeyboardAPI1 :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)



