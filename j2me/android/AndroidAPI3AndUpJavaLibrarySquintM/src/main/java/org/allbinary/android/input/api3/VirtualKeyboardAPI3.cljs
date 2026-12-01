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
;; package org.allbinary.android.input.api3

(ns VirtualKeyboardAPI3 (:require-macros [JR]))

(JR/register 'VirtualKeyboardAPI3 'VirtualKeyboard '[VirtualKeyboardEventListenerInterface])

(def jsv_MAX_API (atom 0))
(def jsv_MIN_API (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAX_API [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_API)
(defn jstatic_set_MAX_API [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_API v))
(defn jstatic_MIN_API [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN_API)
(defn jstatic_set_MIN_API [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN_API v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAX_API java.lang.Integer/MAX_VALUE)
    (reset! jsv_MIN_API 3)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :virtualKeyboard false)
  (JR/fdefault this :activity nil)
  (JR/fdefault this :showVirtualKeyboardRunnable nil)
  (JR/fdefault this :hideVirtualKeyboardRunnable nil)
  this)

    
(defn jinit_1 [this p_activity]
  (let [ l_activity (volatile! p_activity) l_virtualKeyboardEventHandler (volatile! nil)]
        (VirtualKeyboard/jinit_0 this) (jinitfields this)
        (JR/fset this :activity @l_activity)
        (JR/fset this :showVirtualKeyboardRunnable (ShowVirtualKeyboardRunnable/jnew_1 (JR/fget this :activity)))
        (JR/fset this :hideVirtualKeyboardRunnable (HideVirtualKeyboardRunnable/jnew_1 (JR/fget this :activity)))
        (vreset! l_virtualKeyboardEventHandler (JR/scall 'VirtualKeyboardEventHandler :jm_getInstance_0))
        (JR/invoke @l_virtualKeyboardEventHandler :jm_removeAllListeners_0)
        (JR/invoke @l_virtualKeyboardEventHandler :jm_addListenerInterface_1 this))
  this)

(defn jnew_1 [p_activity ]
  (let [o (JR/alloc 'VirtualKeyboardAPI3)] (jinit_1 o p_activity) o))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'VirtualKeyboardAPI3 :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onVirtualKeyboardEvent_1 [this p_virtualKeyboardEvent]
  (let [ l_virtualKeyboardEvent (volatile! p_virtualKeyboardEvent) l_isShow (volatile! nil)]
        (vreset! l_isShow (JR/invoke @l_virtualKeyboardEvent :jm_getSource_0))
        (if (JR/invoke @l_isShow :jm_booleanValue_0)
            (do
            (JR/invoke this :jm_showVirtualKeyboard_0))
            (do
            (JR/invoke this :jm_hideVirtualKeyboard_0)))))
(JR/signature 'VirtualKeyboardAPI3 :jm_onVirtualKeyboardEvent_1 "Lorg/allbinary/input/event/VirtualKeyboardEvent;" 'jm_onVirtualKeyboardEvent_1)

    
(defn jm_forceHide_0 [this]
  (let []
        (JR/invoke this :jm_hideVirtualKeyboard_0)))

    
(defn jm_hide_0 [this]
  (let []
        (if (JR/fget this :virtualKeyboard)
            (do
            (JR/invoke this :jm_forceHide_0)))))

    
(defn jm_showVirtualKeyboard_0 [this]
  (let []
        (JR/invoke (JR/fget this :activity) :jm_runOnUiThread_1 (JR/fget this :showVirtualKeyboardRunnable))
        (JR/fset this :virtualKeyboard true)))

    
(defn jm_hideVirtualKeyboard_0 [this]
  (let []
        (JR/invoke (JR/fget this :activity) :jm_runOnUiThread_1 (JR/fget this :hideVirtualKeyboardRunnable))
        (JR/fset this :virtualKeyboard false)))



