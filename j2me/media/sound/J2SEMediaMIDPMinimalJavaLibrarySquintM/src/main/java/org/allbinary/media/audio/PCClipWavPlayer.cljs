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

(ns PCClipWavPlayer (:require-macros [JR]))

(JR/register 'PCClipWavPlayer 'BasicPlayer '[javax.sound.sampled.LineListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :audioInputStream nil)
  (JR/fdefault this :clip nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_inputStream]
  (let [ l_inputStream (volatile! p_inputStream) l_audioInputStream (volatile! nil) l_clip (volatile! nil) l_e (volatile! nil)]
    (BasicPlayer/jinit_0 this) (jinitfields this)
        (vreset! l_audioInputStream (JR/jvm-new javax.sound.sampled.AudioInputStream (JR/jvm-new java.io.ByteArrayInputStream (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_BYTE_ARRAY)) (JR/sget 'NullAudioFormat "NULL_AUDIO_FORMAT") 0))
        (vreset! l_clip (NullClip/jnew_0))
        (try (do
            (vreset! l_audioInputStream (javax.sound.sampled.AudioSystem/getAudioInputStream @l_inputStream))
            (vreset! l_clip (JR/invoke this :jm_create_1 @l_audioInputStream))
            (if (nil? @l_clip)
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Clip was null" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) (JR/jvm-new java.lang.Exception))
                (JR/jthrow (JR/jvm-new java.lang.RuntimeException)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)) :else (throw jt)))))
        (JR/fset this :audioInputStream @l_audioInputStream)
        (JR/fset this :clip @l_clip))
  this)

(defn jnew_1 [p_inputStream ]
  (let [o (JR/alloc 'PCClipWavPlayer)] (jinit_1 o p_inputStream) o))

    
(defn jm_close_0 [this]
  (let []
        (JR/invoke (JR/scall 'MusicThreadPool :jm_getInstance_0) :jm_runTask_1 (let [] (JR/anon 'ARunnable this {
            :jm_run_0 (fn [jthis] (let [ l_e (volatile! nil)]
                (try (do
                    (JR/invoke jthis :jm_close2_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))} [])))))

    
(defn jm_close2_0 [this]
  (let []
        (JR/invoke (JR/fget this :clip) :jm_drain_0)
        (JR/invoke (JR/fget this :clip) :jm_flush_0)
        (JR/invoke (JR/fget this :clip) :jm_close_0)))

    
(defn jm_getContentType_0 [this]
  (let []
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))

    
(defn jm_start_0 [this]
  (JR/locking this (let []
        (JR/invoke (JR/scall 'MusicThreadPool :jm_getInstance_0) :jm_runTask_1 (let [] (JR/anon 'ARunnable this {
            :jm_run_0 (fn [jthis] (let [ l_e (volatile! nil)]
                (try (do
                    (JR/invoke jthis :jm_start2_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))} []))))))

    
(defn jm_start2_0 [this]
  (let []
        (JR/invoke (JR/fget this :clip) :jm_setFramePosition_1 0)
        (JR/invoke (JR/fget this :clip) :jm_loop_1 (JR/invoke this :jm_getLoopCount_0))
        (JR/invoke (JR/fget this :clip) :jm_start_0)
        (JR/invoke-super 'BasicPlayer this :jm_start_0)))

    
(defn jm_create_1 [this p_audioInputStream]
  (let [ l_audioInputStream (volatile! p_audioInputStream) l_clip (volatile! nil)]
        (vreset! l_clip (javax.sound.sampled.AudioSystem/getClip))
        (JR/invoke @l_clip :jm_addLineListener_1 this)
        (JR/invoke @l_clip :jm_open_1 @l_audioInputStream)
        @l_clip))
(JR/signature 'PCClipWavPlayer :jm_create_1 "Ljavax/sound/sampled/AudioInputStream;" 'jm_create_1)

    
(defn jm_stop_0 [this]
  (JR/locking this (let []
        (JR/invoke (JR/scall 'MusicThreadPool :jm_getInstance_0) :jm_runTask_1 (let [] (JR/anon 'ARunnable this {
            :jm_run_0 (fn [jthis] (let [ l_e (volatile! nil)]
                (try (do
                    (JR/invoke jthis :jm_stop2_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))} []))))))

    
(defn jm_stop2_0 [this]
  (let []
        (JR/invoke (JR/fget this :clip) :jm_stop_0)
        (JR/invoke-super 'BasicPlayer this :jm_stop_0)))

    
(defn jm_getControl_1 [this p_controlType]
  (let [ l_controlType (volatile! p_controlType)]
        (NullControl/jnew_0)))
(JR/signature 'PCClipWavPlayer :jm_getControl_1 "Ljava/lang/String;" 'jm_getControl_1)

    
(defn jm_getControls_0 [this]
  (let []
        (JR/anew "Object" 1 0)))

    
(defn jm_setVolume_2 [this p_leftVolume p_rightVolume]
  (let [ l_leftVolume (volatile! p_leftVolume) l_rightVolume (volatile! p_rightVolume)]
        (JR/invoke this :jm_setVolumeF_1 (/ (double (JR/f32 @l_leftVolume)) 100.0))))
(JR/signature 'PCClipWavPlayer :jm_setVolume_2 "II" 'jm_setVolume_2)

    
(defn jm_getVolume_0 [this]
  (let [ l_masterGainFloatControl (volatile! nil)]
        (vreset! l_masterGainFloatControl (JR/invoke (JR/fget this :clip) :jm_getControl_1 javax.sound.sampled.FloatControl$Type/MASTER_GAIN))
        (JR/f32 (java.lang.Math/pow (double 10.0) (double (/ (double (JR/invoke @l_masterGainFloatControl :jm_getValue_0)) 20.0))))))

    
(defn jm_setVolumeF_1 [this p_volume]
  (let [ l_volume (volatile! p_volume) l_masterGainFloatControl (volatile! nil)]
        (if (or (< @l_volume 0.0) (> @l_volume 1.0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.IllegalArgumentException (str (JR/s "Volume: ") (JR/s @l_volume))))))
        (vreset! l_masterGainFloatControl (JR/invoke (JR/fget this :clip) :jm_getControl_1 javax.sound.sampled.FloatControl$Type/MASTER_GAIN))
        (JR/invoke @l_masterGainFloatControl :jm_setValue_1 (* 20.0 (JR/f32 (java.lang.Math/log10 (double @l_volume)))))))
(JR/signature 'PCClipWavPlayer :jm_setVolumeF_1 "F" 'jm_setVolumeF_1)

    
(defn jm_getDuration_0 [this]
  (let []
        (JR/ldiv (JR/invoke (JR/fget this :clip) :jm_getMicrosecondLength_0) 1000)))

    
(defn jm_update_1 [this p_event]
  (let [ l_event (volatile! p_event) l_size (volatile! nil) l_listener (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/invoke @l_event :jm_getType_0) :jm_equals_1 javax.sound.sampled.LineEvent$Type/STOP)
            (do
            (vreset! l_size (JR/invoke (JR/fget this :listenersList) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_listener (JR/invoke (JR/fget this :listenersList) :jm_get_1 @l_size))
                (JR/invoke @l_listener :jm_playerUpdate_3 this (JR/sget 'PlayerListener "END_OF_MEDIA") nil)))))))
(JR/signature 'PCClipWavPlayer :jm_update_1 "Ljavax/sound/sampled/LineEvent;" 'jm_update_1)



