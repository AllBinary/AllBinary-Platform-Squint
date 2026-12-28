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

;;AndroidMediaMIDPLibrary
(ns AllBinaryMediaManager (:require-macros [JR]))

(JR/register 'AllBinaryMediaManager nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_THIS (atom nil))
(def jsv_mostUsedTotal (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_THIS [] (JR/ensure-init jclinit-state jclinit) @jsv_THIS)
(defn jstatic_set_THIS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_THIS v))
(defn jstatic_mostUsedTotal [] (JR/ensure-init jclinit-state jclinit) @jsv_mostUsedTotal)
(defn jstatic_set_mostUsedTotal [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_mostUsedTotal v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    (reset! jsv_THIS "AllBinaryMediaManagerAndroid")
    (reset! jsv_mostUsedTotal 0)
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
        (AllBinaryMediaManager/jm_shutdown_1 l_soundsFactoryInterface)
        (JR/invoke (JR/scall 'ProgressCanvasFactory :jm_getInstance_0) :jm_addNormalPortion_2 50 "Media Manager")
        (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_gc_0)
        (JR/invoke (Sounds/jnew_1 l_soundsFactoryInterface) :jm_init_0)
        (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonString :END) (AllBinaryMediaManager/jstatic_THIS) (JR/fget @l_commonString :INIT))))

    
(defn jm_shutdown_1 [p_soundsFactoryInterface]
  (let [this nil l_soundsFactoryInterface p_soundsFactoryInterface l_logUtil (volatile! nil) l_commonString (volatile! nil) l_soundInterfaceArray (volatile! nil) l_player (volatile! nil) l_player2 (volatile! nil) l_androidMediaPlayerWrapper (volatile! nil) l_i (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonString (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonString :START) (AllBinaryMediaManager/jstatic_THIS) "shutdown")
        (if (JR/invoke l_soundsFactoryInterface :jm_isInitialized_0)
            (do
            (JR/invoke (Sounds/jnew_1 l_soundsFactoryInterface) :jm_stopAll_0)
            (vreset! l_soundInterfaceArray (JR/invoke l_soundsFactoryInterface :jm_getSoundInterfaceArray_0))
            (vreset! l_player nil)
            (vreset! l_player2 nil)
            (vreset! l_androidMediaPlayerWrapper nil)
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i (JR/alen @l_soundInterfaceArray)) (do (JR/vinc l_i 1 :int false))
                (if (some? (JR/aget* @l_soundInterfaceArray @l_i))
                    (do
                    (vreset! l_player (JR/invoke (JR/aget* @l_soundInterfaceArray @l_i) :jm_getPlayerP_0))
                    (if (some? @l_player)
                        (do
                        (vreset! l_player2 (JR/invoke @l_player :jm_getPlayerP_0))
                        (if (JR/instance-of @l_player2 'AndroidMediaPlayerWrapper)
                            (do
                            (vreset! l_androidMediaPlayerWrapper @l_player2)
                            (JR/invoke (JR/scall 'MediaPlayerUtil :jm_getInstance_0) :jm_waitForMediaPlayer_1 (JR/invoke @l_androidMediaPlayerWrapper :jm_getMediaPlayer_0)))
                            (do
                            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Unknown Property Player: ") (JR/s (JR/class-name @l_player)))))))))))))
            (JR/invoke (Sounds/jnew_1 l_soundsFactoryInterface) :jm_closeAll_0)
            (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_gc_0)
            (JR/invoke l_soundsFactoryInterface :jm_setInitialized_1 false)
            (AllBinaryMediaManager/jstatic_set_mostUsedTotal 0)))
        (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonString :START) (AllBinaryMediaManager/jstatic_THIS) "shutdown")))

    
(defn jm_createPlayer_1 [p_resource]
  (let [this nil l_resource p_resource l_logUtil (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/ginc (fn [] (AllBinaryMediaManager/jstatic_mostUsedTotal)) (fn [v] (AllBinaryMediaManager/jstatic_set_mostUsedTotal v)) 1 :int false)
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'GameFeatureFactory :jm_getInstance_0) :SOUND))
            (do
            (try (do
                (JR/jreturn (AndroidMediaPlayerWrapper/jnew_1 l_resource)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke @l_logUtil :jm_put_4 (str (JR/s (str (JR/s "Could not create AndroidMediaPlayerWrapper using NoPlayer at ") (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :TOTAL_LABEL)))) (JR/s (AllBinaryMediaManager/jstatic_mostUsedTotal))) (AllBinaryMediaManager/jstatic_THIS) "createPlayer" @l_e)
                (JR/jreturn (JR/sget 'NoPlayer "NO_PLAYER"))) :else (throw jt))))))
            (do
            (JR/sget 'NoPlayer "NO_PLAYER"))))))

    
(defn jm_createPlayerFromInputStream_2 [p_stream p_type]
  (let [this nil l_stream p_stream l_type p_type]
        (JR/jthrow (MediaException/jnew_1 "No Input Stream Player"))))

    
(defn jm_playTone_3 [p_frequency p_time p_volume]
  (let [this nil l_frequency p_frequency l_time p_time l_volume p_volume]
        (JR/locking (AllBinaryMediaManager/jstatic_CLASS_LOCK_OBJECT)
            (JR/jthrow (MediaException/jnew_1 "No Tone Player")))))

    
(defn jm_isInitialized_0 []
  (let [this nil]
        true))



