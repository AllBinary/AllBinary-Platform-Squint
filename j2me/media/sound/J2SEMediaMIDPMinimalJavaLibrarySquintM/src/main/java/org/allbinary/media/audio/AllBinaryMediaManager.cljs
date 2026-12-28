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

;;J2SEMediaMIDPMinimalJavaLibrary
(ns AllBinaryMediaManager (:require-macros [JR]))

(JR/register 'AllBinaryMediaManager nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_THIS (atom nil))
(def jsv_CREATE_PLAYER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_THIS [] (JR/ensure-init jclinit-state jclinit) @jsv_THIS)
(defn jstatic_set_THIS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_THIS v))
(defn jstatic_CREATE_PLAYER [] (JR/ensure-init jclinit-state jclinit) @jsv_CREATE_PLAYER)
(defn jstatic_set_CREATE_PLAYER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CREATE_PLAYER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    (reset! jsv_THIS "AllBinaryMediaManagerPC")
    (reset! jsv_CREATE_PLAYER "createPlayer")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AllBinaryMediaManager)] (jinit_0 o) o))

    
(defn jm_isMuted_0 []
  (let [this nil]
        false))

    
(defn jm_setMuted_1 [p_aMuted]
  (let [this nil l_aMuted p_aMuted]
        nil))

    
(defn jm_update_0 []
  (let [this nil]
        true))

    
(defn jm_init_1 [p_soundsFactoryInterface]
  (let [this nil l_soundsFactoryInterface p_soundsFactoryInterface l_logUtil (volatile! nil) l_commonString (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonString (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonString :START) (AllBinaryMediaManager/jstatic_THIS) (JR/fget @l_commonString :INIT))
        (JR/invoke (JR/scall 'ProgressCanvasFactory :jm_getInstance_0) :jm_addNormalPortion_2 50 "Media Manager")
        (JR/invoke (Sounds/jnew_1 l_soundsFactoryInterface) :jm_init_0)))

    
(defn jm_shutdown_1 [p_soundsFactoryInterface]
  (let [this nil l_soundsFactoryInterface p_soundsFactoryInterface]
        (JR/invoke (Sounds/jnew_1 l_soundsFactoryInterface) :jm_stopAll_0)
        (JR/invoke (Sounds/jnew_1 l_soundsFactoryInterface) :jm_closeAll_0)
        (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_gc_0)))

    
(defn jm_createPlayer_1 [p_resource]
  (let [this nil l_resource p_resource l_inputStream (volatile! nil) l_bufferedInputStream (volatile! nil) l_logUtil (volatile! nil) l_commonString (volatile! nil) l_e (volatile! nil)](JR/method
        (if (and (and (some? l_resource) (some? (JR/sget 'Manager "TONE_DEVICE_LOCATOR"))) (JR/invoke l_resource :jm_startsWith_1 (JR/sget 'Manager "TONE_DEVICE_LOCATOR")))
            (do
            (AllBinaryMediaManager/jm_createPlayerFromInputStream_2 (JR/jvm-new java.io.ByteArrayInputStream (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_BYTE_ARRAY)) (JR/invoke (JR/fget (JR/scall 'AudioContentTypeDataFactory :jm_getInstance_0) :MIME_AUDIO_TONE) :jm_getName_0)))
            (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'GameFeatureFactory :jm_getInstance_0) :SOUND))
            (do
            (try (do
                (vreset! l_inputStream (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getResourceAsStream_1 l_resource))
                (vreset! l_bufferedInputStream (JR/jvm-new java.io.BufferedInputStream @l_inputStream))
                (JR/jreturn (PCClipWavPlayer/jnew_1 @l_bufferedInputStream)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (vreset! l_commonString (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonString :EXCEPTION) (AllBinaryMediaManager/jstatic_THIS) (AllBinaryMediaManager/jstatic_CREATE_PLAYER) @l_e)
                (JR/jreturn (JR/sget 'NoPlayer "NO_PLAYER"))) :else (throw jt))))))
            (do
            (JR/sget 'NoPlayer "NO_PLAYER")))))))

    
(defn jm_createPlayerFromInputStream_2 [p_stream p_type]
  (let [this nil l_stream p_stream l_type p_type]
        (JR/jthrow (MediaException/jnew_1 "No Impl"))))

    
(defn jm_playTone_3 [p_frequency p_time p_volume]
  (let [this nil l_frequency p_frequency l_time p_time l_volume p_volume]
        (JR/locking (AllBinaryMediaManager/jstatic_CLASS_LOCK_OBJECT)
            (JR/jthrow (MediaException/jnew_1 "No Impl")))))

    
(defn jm_isInitialized_0 []
  (let [this nil]
        true))



