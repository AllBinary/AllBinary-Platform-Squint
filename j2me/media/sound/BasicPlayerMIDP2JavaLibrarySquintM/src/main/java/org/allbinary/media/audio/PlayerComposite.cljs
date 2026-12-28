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

;;BasicPlayerMIDP2
(ns PlayerComposite (:require-macros [JR]))

(JR/register 'PlayerComposite nil '[Controllable Player])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :player nil)
  (JR/fdefault this :timeElapsedHelper nil)
  (JR/fdefault this :gameTickTimeDelayHelper nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :timeElapsedHelper (TimeDelayHelper/jnew_1 0))
    (JR/fset this :gameTickTimeDelayHelper (JR/scall 'GameTickTimeDelayHelperFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_player p_repeatTime]
  (let [ l_player p_player l_repeatTime p_repeatTime]
    nil (jinitfields this)
        (JR/fset this :player l_player)
        (JR/fset (JR/fget this :timeElapsedHelper) :delay l_repeatTime))
  this)

(defn jnew_2 [p_player p_repeatTime ]
  (let [o (JR/alloc 'PlayerComposite)] (jinit_2 o p_player p_repeatTime) o))

    
(defn jm_addPlayerListener_1 [this p_playerListener]
  (let [ l_playerListener p_playerListener]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :player) :jm_addPlayerListener_1 l_playerListener))))
(JR/signature 'PlayerComposite :jm_addPlayerListener_1 "Ljavax/microedition/media/PlayerListener;" 'jm_addPlayerListener_1)

    
(defn jm_removePlayerListener_1 [this p_playerListener]
  (let [ l_playerListener p_playerListener]
        (JR/invoke (JR/fget this :player) :jm_removePlayerListener_1 l_playerListener)))
(JR/signature 'PlayerComposite :jm_removePlayerListener_1 "Ljavax/microedition/media/PlayerListener;" 'jm_removePlayerListener_1)

    
(defn jm_close_0 [this]
  (let []
        (JR/invoke (JR/fget this :player) :jm_close_0)))

    
(defn jm_deallocate_0 [this]
  (let []
        (JR/invoke (JR/fget this :player) :jm_deallocate_0)))

    
(defn jm_getContentType_0 [this]
  (let []
        (JR/invoke (JR/fget this :player) :jm_getContentType_0)))

    
(defn jm_getDuration_0 [this]
  (let []
        (JR/invoke (JR/fget this :player) :jm_getDuration_0)))

    
(defn jm_getMediaTime_0 [this]
  (let []
        (JR/invoke (JR/fget this :player) :jm_getMediaTime_0)))

    
(defn jm_getTimeBase_0 [this]
  (let []
        (JR/invoke (JR/fget this :player) :jm_getTimeBase_0)))

    
(defn jm_setTimeBase_1 [this p_timeBase]
  (let [ l_timeBase p_timeBase]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :player) :jm_setTimeBase_1 l_timeBase))))
(JR/signature 'PlayerComposite :jm_setTimeBase_1 "Ljavax/microedition/media/TimeBase;" 'jm_setTimeBase_1)

    
(defn jm_prefetch_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :player) :jm_prefetch_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "prefetch" @l_e)) :else (throw jt)))))))

    
(defn jm_realize_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :player) :jm_realize_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "realize" @l_e)) :else (throw jt)))))))

    
(defn jm_getState_0 [this]
  (let []
        (JR/invoke (JR/fget this :player) :jm_getState_0)))

    
(defn jm_setLoopCount_1 [this p_count]
  (let [ l_count p_count]
        (JR/invoke (JR/fget this :player) :jm_setLoopCount_1 l_count)))
(JR/signature 'PlayerComposite :jm_setLoopCount_1 "I" 'jm_setLoopCount_1)

    
(defn jm_setMediaTime_1 [this p_now]
  (let [ l_now p_now l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke (JR/fget this :player) :jm_setMediaTime_1 l_now)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setMediaTime" @l_e)
            (JR/jreturn (int (JR/unchecked-negate (JR/c2i 1))))) :else (throw jt))))))))
(JR/signature 'PlayerComposite :jm_setMediaTime_1 "J" 'jm_setMediaTime_1)

    
(defn jm_start_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/fget this :timeElapsedHelper) :jm_isTime_1 (JR/fget (JR/fget this :gameTickTimeDelayHelper) :startTime))
                (do
                (JR/invoke (JR/fget this :player) :jm_start_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :START_METHOD_NAME) @l_e)) :else (throw jt)))))))

    
(defn jm_stop_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :player) :jm_stop_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "stop" @l_e)) :else (throw jt)))))))

    
(defn jm_getControl_1 [this p_controlType]
  (let [ l_controlType p_controlType]
        (JR/invoke (JR/fget this :player) :jm_getControl_1 l_controlType)))
(JR/signature 'PlayerComposite :jm_getControl_1 "Ljava/lang/String;" 'jm_getControl_1)

    
(defn jm_getControls_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setVolume_2 [this p_leftVolume p_rightVolume]
  (let [ l_leftVolume p_leftVolume l_rightVolume p_rightVolume l_controllable2 (volatile! nil)]
        (vreset! l_controllable2 (JR/fget this :player))
        (JR/invoke @l_controllable2 :jm_setVolume_2 l_leftVolume l_rightVolume)))
(JR/signature 'PlayerComposite :jm_setVolume_2 "II" 'jm_setVolume_2)

    
(defn jm_getPlayerP_0 [this]
  (let []
        (JR/fget this :player)))



