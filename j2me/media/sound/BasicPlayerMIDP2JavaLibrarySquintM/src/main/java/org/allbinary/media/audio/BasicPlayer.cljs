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
;; package org.allbinary.media.audio

;;BasicPlayerMIDP2JavaLibrary
(ns BasicPlayer (:require-macros [JR]))

(JR/register 'BasicPlayer nil '[Player TimeBaseInterface Controllable2])

(def jsv_CONTROL_TYPE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CONTROL_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_CONTROL_TYPE)
(defn jstatic_set_CONTROL_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CONTROL_TYPE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CONTROL_TYPE "ToneControl")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :listenersList nil)
  (JR/fdefault this :timeBase nil)
  (JR/fdefault this :stateP 0)
  (JR/fdefault this :loopCountP 0)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :listenersList (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_setLoopCount_1 0)
        (JR/invoke this :jm_setState_1 (JR/sget 'Player "UNREALIZED")))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicPlayer)] (jinit_0 o) o))

    
(defn jm_getContentType_0 [this]
  (let []
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))

    
(defn jm_getControl_1 [this p_controlType]
  (let [ l_controlType p_controlType]
        (NullControl/jnew_0)))
(JR/signature 'BasicPlayer :jm_getControl_1 "Ljava/lang/String;" 'jm_getControl_1)

    
(defn jm_getControls_0 [this]
  (let []
        (JR/anew "Object" 1 0)))

    
(defn jm_close_0 [this]
  (let []
        nil))

    
(defn jm_addPlayerListener_1 [this p_playerListener]
  (let [ l_playerListener p_playerListener]
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/invoke (JR/fget this :listenersList) :jm_contains_1 l_playerListener))
                (do
                (JR/invoke (JR/fget this :listenersList) :jm_add_1 l_playerListener))))))
(JR/signature 'BasicPlayer :jm_addPlayerListener_1 "Ljavax/microedition/media/PlayerListener;" 'jm_addPlayerListener_1)

    
(defn jm_removePlayerListener_1 [this p_playerListener]
  (let [ l_playerListener p_playerListener]
        (JR/invoke (JR/fget this :listenersList) :jm_remove_1 l_playerListener)))
(JR/signature 'BasicPlayer :jm_removePlayerListener_1 "Ljavax/microedition/media/PlayerListener;" 'jm_removePlayerListener_1)

    
(defn jm_getState_0 [this]
  (let []
        (JR/fget this :stateP)))

    
(defn jm_setState_1 [this p_state]
  (let [ l_state p_state]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :stateP l_state))))
(JR/signature 'BasicPlayer :jm_setState_1 "I" 'jm_setState_1)

    
(defn jm_getDuration_0 [this]
  (let []
        0))

    
(defn jm_getMediaTime_0 [this]
  (let []
        0))

    
(defn jm_getTimeBase_0 [this]
  (let []
        (JR/fget this :timeBase)))

    
(defn jm_setTimeBase_1 [this p_timeBase]
  (let [ l_timeBase p_timeBase]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :timeBase l_timeBase))))
(JR/signature 'BasicPlayer :jm_setTimeBase_1 "Ljavax/microedition/media/TimeBase;" 'jm_setTimeBase_1)

    
(defn jm_deallocate_0 [this]
  (let []
        nil))

    
(defn jm_prefetch_0 [this]
  (let []
        nil))

    
(defn jm_realize_0 [this]
  (let []
        nil))

    
(defn jm_setLoopCount_1 [this p_count]
  (let [ l_count p_count]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :loopCountP l_count))))
(JR/signature 'BasicPlayer :jm_setLoopCount_1 "I" 'jm_setLoopCount_1)

    
(defn jm_getLoopCount_0 [this]
  (let []
        (JR/fget this :loopCountP)))

    
(defn jm_setMediaTime_1 [this p_now]
  (let [ l_now p_now](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn 0)))))
(JR/signature 'BasicPlayer :jm_setMediaTime_1 "J" 'jm_setMediaTime_1)

    
(defn jm_start_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke this :jm_setState_1 (JR/sget 'Player "STARTED")))))

    
(defn jm_stop_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke this :jm_setState_1 (JR/sget 'Player "PREFETCHED")))))

    
(defn jm_setVolume_2 [this p_leftVolume p_rightVolume]
  (let [ l_leftVolume p_leftVolume l_rightVolume p_rightVolume]
        nil))
(JR/signature 'BasicPlayer :jm_setVolume_2 "II" 'jm_setVolume_2)



