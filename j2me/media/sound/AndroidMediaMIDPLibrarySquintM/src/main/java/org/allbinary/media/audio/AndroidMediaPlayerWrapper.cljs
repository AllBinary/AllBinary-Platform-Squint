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

(ns AndroidMediaPlayerWrapper (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapper 'BasicPlayer '[])

(def jsv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_ANDROID_MEDIA_PLAYER_WRAPPER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER)
(defn jstatic_set_NULL_ANDROID_MEDIA_PLAYER_WRAPPER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER (AndroidMediaPlayerWrapper/jm_createPlayerWrapper_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :mediaPlayer nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :mediaPlayer (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER"))
  this)

    
(defn jm_createPlayerWrapper_0 []
  (let [this nil l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (AndroidMediaPlayerWrapper/jnew_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow (JR/jvm-new java.lang.RuntimeException))) :else (throw jt))))))))

    
(defn jinit_1 [this p_resource]
  (let [ l_resource p_resource l_resourceUtil (volatile! nil) l_mediaPlayer (volatile! nil) l_e (volatile! nil)]
    (BasicPlayer/jinit_0 this) (jinitfields this)
        (try (do
            (if (JR/eq l_resource (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
                (do
                nil)
                (do
                (vreset! l_resourceUtil (JR/scall 'ResourceUtil :jm_getInstance_0))
                (vreset! l_mediaPlayer (JR/scall 'MediaPlayer :jm_create_2 (JR/invoke @l_resourceUtil :jm_getContext_0) (JR/invoke (JR/invoke @l_resourceUtil :jm_getResourceId_1 l_resource) :jm_intValue_0)))
                (if (nil? @l_mediaPlayer)
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Failed to create media player for: ") :jm_append_1 l_resource) :jm_append_1 " with id: ") :jm_append_1 (JR/to-string-of (JR/invoke @l_resourceUtil :jm_getResourceId_1 l_resource))))))))
                (JR/invoke this :jm_setMediaPlayer_1 @l_mediaPlayer)
                (JR/invoke (JR/fget this :mediaPlayer) :jm_setLooping_1 false))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget (JR/fget this :commonStrings) :EXCEPTION_LABEL)) (JR/s l_resource)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_1 [p_resource ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapper)] (jinit_1 o p_resource) o))

    
(defn jm_setLoopCount_1 [this p_count]
  (let [ l_count p_count]
        (JR/invoke-super 'BasicPlayer this :jm_setLoopCount_1 l_count)
        (if (and (not (JR/eq (JR/fget this :mediaPlayer) (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER"))) (some? (JR/fget this :mediaPlayer)))
            (do
            (if (== l_count 0)
                (do
                (JR/invoke (JR/fget this :mediaPlayer) :jm_setLooping_1 false))
                (do
                nil))))))
(JR/signature 'AndroidMediaPlayerWrapper :jm_setLoopCount_1 "I" 'jm_setLoopCount_1)

    
(defn jm_addPlayerListener_1 [this p_playerListener]
  (let [ l_playerListener p_playerListener]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke-super 'BasicPlayer this :jm_addPlayerListener_1 l_playerListener))))
(JR/signature 'AndroidMediaPlayerWrapper :jm_addPlayerListener_1 "Ljavax/microedition/media/PlayerListener;" 'jm_addPlayerListener_1)

    
(defn jm_removePlayerListener_1 [this p_playerListener]
  (let [ l_playerListener p_playerListener]
        (JR/invoke-super 'BasicPlayer this :jm_removePlayerListener_1 l_playerListener)))
(JR/signature 'AndroidMediaPlayerWrapper :jm_removePlayerListener_1 "Ljavax/microedition/media/PlayerListener;" 'jm_removePlayerListener_1)

    
(defn jm_getState_0 [this]
  (let []
        (if (JR/invoke (JR/fget this :mediaPlayer) :jm_isPlaying_0)
            (do
            (JR/sget 'Player "STARTED"))
            (do
            (JR/sget 'Player "PREFETCHED")))))

    
(defn jm_close_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :mediaPlayer) :jm_release_0)
            (JR/fset this :mediaPlayer (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CLOSE) @l_e)) :else (throw jt)))))))

    
(defn jm_start_0 [this]
  (let [ l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (if (JR/invoke (JR/fget this :mediaPlayer) :jm_isPlaying_0)
                    (do
                    (JR/invoke (JR/fget this :mediaPlayer) :jm_pause_0)
                    (JR/invoke (JR/fget this :mediaPlayer) :jm_seekTo_1 0)))
                (JR/invoke (JR/fget this :mediaPlayer) :jm_start_0)
                (JR/invoke-super 'BasicPlayer this :jm_start_0))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :START_METHOD_NAME) @l_e)) :else (throw jt))))))))

    
(defn jm_stop_0 [this]
  (let [ l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/invoke (JR/fget this :mediaPlayer) :jm_stop_0)
                (JR/invoke (JR/fget this :mediaPlayer) :jm_prepare_0)
                (JR/invoke-super 'BasicPlayer this :jm_stop_0))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "stop" @l_e)) :else (throw jt))))))))

    
(defn jm_update_1 [this p_event]
  (let [ l_event p_event l_size (volatile! nil) l_listener (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "LineEvent: ") (JR/s l_event)) this (JR/fget (JR/fget this :commonStrings) :UPDATE))
        (vreset! l_size (JR/invoke (JR/fget this :listenersList) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_listener (JR/aget* (JR/fget (JR/fget this :listenersList) :objectArray) @l_index))
            (JR/invoke @l_listener :jm_playerUpdate_3 this l_event (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))))
(JR/signature 'AndroidMediaPlayerWrapper :jm_update_1 "Ljava/lang/String;" 'jm_update_1)

    
(defn jm_setVolume_2 [this p_leftVolume p_rightVolume]
  (let [ l_leftVolume p_leftVolume l_rightVolume p_rightVolume]
        (JR/invoke (JR/fget this :mediaPlayer) :jm_setVolume_2 (/ (double (JR/f32 l_leftVolume)) 100.0) (/ (double (JR/f32 l_rightVolume)) 100.0))))
(JR/signature 'AndroidMediaPlayerWrapper :jm_setVolume_2 "II" 'jm_setVolume_2)

    
(defn jm_getDuration_0 [this]
  (let []
        (long (JR/c2i (JR/invoke (JR/fget this :mediaPlayer) :jm_getDuration_0)))))

    
(defn jm_setMediaPlayer_1 [this p_mediaPlayer]
  (let [ l_mediaPlayer p_mediaPlayer]
        (JR/fset this :mediaPlayer l_mediaPlayer)))
(JR/signature 'AndroidMediaPlayerWrapper :jm_setMediaPlayer_1 "Landroid/media/MediaPlayer;" 'jm_setMediaPlayer_1)

    
(defn jm_getMediaPlayer_0 [this]
  (let []
        (JR/fget this :mediaPlayer)))



