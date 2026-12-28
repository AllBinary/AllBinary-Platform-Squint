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

(JR/register 'PCClipWavPlayer 'BasicPlayer '[javax.sound.sampled.LineListener RateControl])

(def jsv_NORMAL_RATE (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NORMAL_RATE [] (JR/ensure-init jclinit-state jclinit) @jsv_NORMAL_RATE)
(defn jstatic_set_NORMAL_RATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NORMAL_RATE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NORMAL_RATE 100000)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :clip nil)
  (JR/fdefault this :sourceFormat nil)
  (JR/fdefault this :samples nil)
  (JR/fdefault this :rate 0)
  (JR/fdefault this :nextStartMicros 0)
  (JR/fdefault this :request 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :clip (NullClip/jnew_0))
    (JR/fset this :sourceFormat (JR/sget 'NullAudioFormat "NULL_AUDIO_FORMAT"))
    (JR/fset this :samples (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_BYTE_ARRAY))
    (JR/fset this :rate (PCClipWavPlayer/jstatic_NORMAL_RATE))
  this)

    
(defn jm_getMediaTime_0 [this]
  (let [ l_position (volatile! nil) l_duration (volatile! nil) l_offset (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_position (JR/invoke (JR/fget this :clip) :jm_getMicrosecondPosition_0))
            (vreset! l_duration (JR/invoke (JR/fget this :clip) :jm_getMicrosecondLength_0))
            (vreset! l_offset (if (and (< (JR/invoke this :jm_getLoopCount_0) 0) (> @l_duration 0)) (rem @l_position @l_duration) @l_position))
            (JR/jreturn (java.lang.Math/round (double (/ (double (* (double (JR/c2i @l_offset)) (double (JR/c2i (JR/fget this :rate))))) (double (JR/c2i (PCClipWavPlayer/jstatic_NORMAL_RATE)))))))))))

    
(defn jm_setMediaTime_1 [this p_micros]
  (let [ l_micros p_micros l_position (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_position (max 0 (min (java.lang.Math/round (double (/ (double (* (double (JR/c2i l_micros)) (double (JR/c2i (PCClipWavPlayer/jstatic_NORMAL_RATE))))) (double (JR/c2i (JR/fget this :rate)))))) (JR/invoke (JR/fget this :clip) :jm_getMicrosecondLength_0))))
            (JR/invoke (JR/fget this :clip) :jm_setMicrosecondPosition_1 @l_position)
            (if (not (JR/invoke (JR/fget this :clip) :jm_isRunning_0))
                (do
                (JR/fset this :nextStartMicros @l_position)))
            (JR/jreturn (JR/invoke this :jm_getMediaTime_0))))))
(JR/signature 'PCClipWavPlayer :jm_setMediaTime_1 "J" 'jm_setMediaTime_1)

    
(defn jinit_1 [this p_inputStream]
  (let [ l_inputStream p_inputStream l_bytes (volatile! nil) l_buffer (volatile! nil) l_count (volatile! nil) l_failure (volatile! nil) l_audio (volatile! nil)]
    (BasicPlayer/jinit_0 this) (jinitfields this)
        (try (do
            (let [jrv_N85076 (do (vreset! l_audio (javax.sound.sampled.AudioSystem/getAudioInputStream l_inputStream)) @l_audio) jrp_N85076 (volatile! nil)] (try (do
            (JR/fset this :sourceFormat (JR/invoke @l_audio :jm_getFormat_0))
            (vreset! l_bytes (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_buffer (JR/anew "BYTE" 1 8192))
            (vreset! l_count 0)
            (JR/jwhile false false (not (JR/eq (vreset! l_count (JR/invoke @l_audio :jm_read_1 @l_buffer)) (int (JR/unchecked-negate (JR/c2i 1)))))
                (JR/invoke @l_bytes :jm_write_3 @l_buffer 0 @l_count))
            (JR/fset this :samples (JR/invoke @l_bytes :jm_toByteArray_0))
            (JR/fset this :clip (PCClipWavPlayer/jm_open_1 this (PCClipWavPlayer/jstatic_NORMAL_RATE)))) (catch :default jt (vreset! jrp_N85076 jt) (throw jt)) (finally (when (some? jrv_N85076) (if (or (nil? @jrp_N85076) (JR/signal? @jrp_N85076)) (JR/invoke jrv_N85076 :jm_close_0) (try (JR/invoke jrv_N85076 :jm_close_0) (catch :default jt (JR/invoke (JR/caught @jrp_N85076) :jm_addSuppressed_1 (JR/caught jt))))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_failure je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_failure)) :else (throw jt))))))
  this)

(defn jnew_1 [p_inputStream ]
  (let [o (JR/alloc 'PCClipWavPlayer)] (jinit_1 o p_inputStream) o))

    
(defn jm_open_1 [this p_newRate]
  (let [ l_newRate p_newRate l_frequency (volatile! nil) l_playback (volatile! nil) l_raw (volatile! nil) l_output (volatile! nil) l_opened (volatile! nil) l_failure (volatile! nil) l_stream (volatile! nil)](JR/method
        (vreset! l_frequency (JR/div (* (JR/invoke (JR/fget this :sourceFormat) :jm_getSampleRate_0) l_newRate) (PCClipWavPlayer/jstatic_NORMAL_RATE)))
        (vreset! l_playback (JR/jvm-new javax.sound.sampled.AudioFormat (JR/invoke (JR/fget this :sourceFormat) :jm_getEncoding_0) @l_frequency (JR/invoke (JR/fget this :sourceFormat) :jm_getSampleSizeInBits_0) (JR/invoke (JR/fget this :sourceFormat) :jm_getChannels_0) (JR/invoke (JR/fget this :sourceFormat) :jm_getFrameSize_0) @l_frequency (JR/invoke (JR/fget this :sourceFormat) :jm_isBigEndian_0)))
        (vreset! l_raw (JR/jvm-new javax.sound.sampled.AudioInputStream (JR/jvm-new java.io.ByteArrayInputStream (JR/fget this :samples)) @l_playback (JR/div (JR/alen (JR/fget this :samples)) (JR/invoke @l_playback :jm_getFrameSize_0))))
        (vreset! l_output (if (and (JR/eq (JR/invoke (JR/fget this :sourceFormat) :jm_getChannels_0) 1) (JR/eq (JR/invoke (JR/fget this :sourceFormat) :jm_getSampleSizeInBits_0) 16)) (JR/jvm-new javax.sound.sampled.AudioFormat (JR/invoke (JR/fget this :sourceFormat) :jm_getEncoding_0) (JR/invoke (JR/fget this :sourceFormat) :jm_getSampleRate_0) 16 2 4 (JR/invoke (JR/fget this :sourceFormat) :jm_getFrameRate_0) (JR/invoke (JR/fget this :sourceFormat) :jm_isBigEndian_0)) (JR/fget this :sourceFormat)))
        (vreset! l_opened (javax.sound.sampled.AudioSystem/getClip))
        (try (do
            (let [jrv_N86166 (do (vreset! l_stream (if (and (== l_newRate (PCClipWavPlayer/jstatic_NORMAL_RATE)) (JR/eq @l_output (JR/fget this :sourceFormat))) @l_raw (javax.sound.sampled.AudioSystem/getAudioInputStream @l_output @l_raw))) @l_stream) jrp_N86166 (volatile! nil)] (try (do
            (JR/invoke @l_opened :jm_open_1 @l_stream)
            (if (java.lang.Boolean/getBoolean "allbinary.test.mute")
                (do
                (if (not (JR/invoke @l_opened :jm_isControlSupported_1 javax.sound.sampled.BooleanControl$Type/MUTE))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.IllegalStateException "The test requires a mute-capable mixer"))))
                (JR/invoke (JR/invoke @l_opened :jm_getControl_1 javax.sound.sampled.BooleanControl$Type/MUTE) :jm_setValue_1 true)))
            (JR/invoke @l_opened :jm_addLineListener_1 this)
            (JR/jreturn @l_opened)) (catch :default jt (vreset! jrp_N86166 jt) (throw jt)) (finally (when (some? jrv_N86166) (if (or (nil? @jrp_N86166) (JR/signal? @jrp_N86166)) (JR/invoke jrv_N86166 :jm_close_0) (try (JR/invoke jrv_N86166 :jm_close_0) (catch :default jt (JR/invoke (JR/caught @jrp_N86166) :jm_addSuppressed_1 (JR/caught jt))))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_failure je)
            (JR/invoke @l_opened :jm_close_0)
            (JR/jthrow @l_failure)) :else (throw jt))))))))
(JR/signature 'PCClipWavPlayer :jm_open_1 "I" 'jm_open_1)

    
(defn jm_getRate_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn (JR/fget this :rate))))))

    
(defn jm_getMinRate_0 [this]
  (let []
        (JR/idiv (PCClipWavPlayer/jstatic_NORMAL_RATE) 2)))

    
(defn jm_getMaxRate_0 [this]
  (let []
        (JR/imul (PCClipWavPlayer/jstatic_NORMAL_RATE) 4)))

    
(defn jm_setRate_1 [this p_requested]
  (let [ l_requested p_requested l_next (volatile! nil) l_replacement (volatile! nil) l_previous (volatile! nil) l_volume (volatile! nil) l_active (volatile! nil) l_position (volatile! nil) l_failure (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_next (min (JR/invoke this :jm_getMaxRate_0) (max (JR/invoke this :jm_getMinRate_0) l_requested)))
            (if (or (== @l_next (JR/fget this :rate)) (not (JR/invoke (JR/fget this :clip) :jm_isOpen_0)))
                (do
                (JR/jreturn (JR/fget this :rate))))
            (try (do
                (vreset! l_replacement (PCClipWavPlayer/jm_open_1 this @l_next))
                (vreset! l_previous (JR/fget this :clip))
                (vreset! l_volume (PCClipWavPlayer/jm_getVolume_0 this))
                (vreset! l_active (JR/invoke @l_previous :jm_isRunning_0))
                (vreset! l_position (JR/invoke this :jm_getMediaTime_0))
                (JR/invoke @l_previous :jm_removeLineListener_1 this)
                (JR/invoke @l_previous :jm_stop_0)
                (JR/fset this :clip @l_replacement)
                (JR/fset this :rate @l_next)
                (JR/invoke @l_previous :jm_close_0)
                (PCClipWavPlayer/jm_setVolumeF_1 this (min 1.0 @l_volume))
                (JR/invoke this :jm_setMediaTime_1 @l_position)
                (if @l_active
                    (do
                    (JR/fset this :nextStartMicros 0)
                    (JR/invoke @l_replacement :jm_loop_1 (PCClipWavPlayer/jm_clipRepeatCount_0 this))
                    (JR/invoke @l_replacement :jm_start_0))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_failure je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_failure)) :else (throw jt)))))
            (JR/jreturn (JR/fget this :rate))))))
(JR/signature 'PCClipWavPlayer :jm_setRate_1 "I" 'jm_setRate_1)

    
(defn jm_close_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/finc this :request 1 :long false)
            (JR/invoke (JR/fget this :clip) :jm_removeLineListener_1 this)
            (JR/invoke (JR/fget this :clip) :jm_stop_0)
            (JR/invoke (JR/fget this :clip) :jm_close_0)
            (JR/fset this :samples (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_BYTE_ARRAY))
            (JR/invoke this :jm_setState_1 (JR/sget 'Player "CLOSED")))))

    
(defn jm_getContentType_0 [this]
  (let []
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))

    
(defn jm_start_0 [this]
  (let [ l_token (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke this :jm_setState_1 (JR/sget 'Player "STARTED"))
            (vreset! l_token (JR/finc this :request 1 :long false))
            (JR/invoke (JR/scall 'MusicThreadPool :jm_getInstance_0) :jm_runTask_1 (let [ jthis (JR/anon 'ARunnable this {
                :jm_run_0 (fn [jthis] (let [ l_e (volatile! nil)]
                    (try (do
                        (JR/invoke (JR/enclosing jthis 'PCClipWavPlayer) :jm_start2_1 @l_token))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))} [])] jthis)))))

    
(defn jm_clipRepeatCount_0 [this]
  (let [ l_count (volatile! nil)]
        (vreset! l_count (JR/invoke this :jm_getLoopCount_0))
        (if (< @l_count 0) javax.sound.sampled.Clip/LOOP_CONTINUOUSLY (max 0 (int (JR/unchecked-subtract @l_count 1))))))

    
(defn jm_start2_1 [this p_token]
  (let [ l_token p_token](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (or (not (== l_token (JR/fget this :request))) (JR/eq (JR/invoke this :jm_getState_0) (JR/sget 'Player "CLOSED")))
                (do
                (JR/jreturn)))
            (JR/invoke (JR/fget this :clip) :jm_setMicrosecondPosition_1 (JR/fget this :nextStartMicros))
            (JR/fset this :nextStartMicros 0)
            (JR/invoke (JR/fget this :clip) :jm_loop_1 (PCClipWavPlayer/jm_clipRepeatCount_0 this))
            (JR/invoke (JR/fget this :clip) :jm_start_0)
            (JR/invoke-super 'BasicPlayer this :jm_start_0)))))
(JR/signature 'PCClipWavPlayer :jm_start2_1 "J" 'jm_start2_1)

    
(defn jm_stop_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/finc this :request 1 :long false)
            (JR/invoke (JR/fget this :clip) :jm_stop_0)
            (JR/invoke-super 'BasicPlayer this :jm_stop_0))))

    
(defn jm_getControl_1 [this p_controlType]
  (let [ l_controlType p_controlType](JR/method
        (if (or (JR/sequals "RateControl" l_controlType) (JR/sequals "javax.microedition.media.control.RateControl" l_controlType))
            (do
            (JR/jreturn this)))
        (NullControl/jnew_0))))
(JR/signature 'PCClipWavPlayer :jm_getControl_1 "Ljava/lang/String;" 'jm_getControl_1)

    
(defn jm_getControls_0 [this]
  (let []
        (JR/afrom "Object" 1 [this])))

    
(defn jm_setVolume_2 [this p_leftVolume p_rightVolume]
  (let [ l_leftVolume p_leftVolume l_rightVolume p_rightVolume l_louder (volatile! nil) l_balance (volatile! nil)]
        (vreset! l_louder (max l_leftVolume l_rightVolume))
        (PCClipWavPlayer/jm_setVolumeF_1 this (/ (double (JR/f32 @l_louder)) 100.0))
        (if (JR/invoke (JR/fget this :clip) :jm_isControlSupported_1 javax.sound.sampled.FloatControl$Type/BALANCE)
            (do
            (vreset! l_balance (JR/invoke (JR/fget this :clip) :jm_getControl_1 javax.sound.sampled.FloatControl$Type/BALANCE))
            (JR/invoke @l_balance :jm_setValue_1 (if (== @l_louder 0) 0 (/ (double (JR/f32 (int (JR/unchecked-subtract l_rightVolume l_leftVolume)))) (JR/f32 @l_louder))))))))
(JR/signature 'PCClipWavPlayer :jm_setVolume_2 "II" 'jm_setVolume_2)

    
(defn jm_getVolume_0 [this]
  (let [ l_masterGainFloatControl (volatile! nil)]
        (vreset! l_masterGainFloatControl (JR/invoke (JR/fget this :clip) :jm_getControl_1 javax.sound.sampled.FloatControl$Type/MASTER_GAIN))
        (JR/f32 (java.lang.Math/pow (double 10.0) (double (/ (double (JR/invoke @l_masterGainFloatControl :jm_getValue_0)) 20.0))))))

    
(defn jm_setVolumeF_1 [this p_volume]
  (let [ l_volume p_volume l_masterGainFloatControl (volatile! nil) l_gain (volatile! nil)]
        (if (or (< l_volume 0.0) (> l_volume 1.0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.IllegalArgumentException (str (JR/s "Volume: ") (JR/s l_volume))))))
        (vreset! l_masterGainFloatControl (JR/invoke (JR/fget this :clip) :jm_getControl_1 javax.sound.sampled.FloatControl$Type/MASTER_GAIN))
        (vreset! l_gain (if (== l_volume 0.0) (JR/invoke @l_masterGainFloatControl :jm_getMinimum_0) (* 20.0 (JR/f32 (java.lang.Math/log10 (double l_volume))))))
        (JR/invoke @l_masterGainFloatControl :jm_setValue_1 (max (JR/invoke @l_masterGainFloatControl :jm_getMinimum_0) (min @l_gain (JR/invoke @l_masterGainFloatControl :jm_getMaximum_0))))))
(JR/signature 'PCClipWavPlayer :jm_setVolumeF_1 "F" 'jm_setVolumeF_1)

    
(defn jm_getDuration_0 [this]
  (let []
        (JR/ldiv (JR/invoke (JR/fget this :clip) :jm_getMicrosecondLength_0) 1000)))

    
(defn jm_update_1 [this p_event]
  (let [ l_event p_event l_size (volatile! nil) l_listener (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (or (not (JR/eq (JR/invoke l_event :jm_getLine_0) (JR/fget this :clip))) (JR/eq (JR/invoke this :jm_getState_0) (JR/sget 'Player "CLOSED")))
                (do
                (JR/jreturn)))
            (if (JR/invoke (JR/invoke l_event :jm_getType_0) :jm_equals_1 javax.sound.sampled.LineEvent$Type/STOP)
                (do
                (if (or (JR/invoke (JR/fget this :clip) :jm_isRunning_0) (< (JR/invoke (JR/fget this :clip) :jm_getFramePosition_0) (JR/invoke (JR/fget this :clip) :jm_getFrameLength_0)))
                    (do
                    (JR/jreturn)))
                (JR/invoke this :jm_setState_1 (JR/sget 'Player "PREFETCHED"))
                (vreset! l_size (JR/invoke (JR/fget this :listenersList) :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_listener (JR/invoke (JR/fget this :listenersList) :jm_get_1 @l_index))
                    (JR/invoke @l_listener :jm_playerUpdate_3 this (JR/sget 'PlayerListener "END_OF_MEDIA") nil)))))))))
(JR/signature 'PCClipWavPlayer :jm_update_1 "Ljavax/sound/sampled/LineEvent;" 'jm_update_1)



