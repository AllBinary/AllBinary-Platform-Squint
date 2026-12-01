;; Generated Code Do Not Modify
;; package org.allbinary.media.audio.music

(ns BaseMusicService (:require-macros [JR]))

(JR/register 'BaseMusicService 'Service '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonStateStrings nil)
  (JR/fdefault this :ALREADY_PLAYING nil)
  (JR/fdefault this :WAITING_FOR_MUSIC_TO_END nil)
  (JR/fdefault this :player nil)
  (JR/fdefault this :songId 0)
  (JR/fdefault this :leftVolume 0)
  (JR/fdefault this :rightVolume 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonStateStrings (JR/scall 'CommonStateStrings :jm_getInstance_0))
    (JR/fset this :ALREADY_PLAYING "This is one song per music service")
    (JR/fset this :WAITING_FOR_MUSIC_TO_END "Waiting for music to end")
    (JR/fset this :player (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER"))
    (JR/fset this :songId (int (JR/unchecked-negate (JR/c2i 1))))
    (JR/fset this :leftVolume (int (JR/unchecked-negate (JR/c2i 1))))
    (JR/fset this :rightVolume (int (JR/unchecked-negate (JR/c2i 1))))
  this)

(defn jinit_0 [this]
  (Service/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BaseMusicService)] (jinit_0 o) o))

    
(defn jm_onBind_1 [this p_intent]
  (let [ l_intent (volatile! p_intent)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :BIND))
        nil))
(JR/signature 'BaseMusicService :jm_onBind_1 "Landroid/content/Intent;" 'jm_onBind_1)

    
(defn jm_onCreate_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :CREATE))))

    
(defn jm_onDestroy_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :DESTROY))
        (if (not (JR/eq (JR/fget this :player) (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER")))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :PAUSE))
            (JR/invoke (JR/fget this :player) :jm_stop_0)
            (JR/invoke (JR/fget this :player) :jm_reset_0)
            (JR/invoke (JR/fget this :player) :jm_release_0)))))

    
(defn jm_pause_0 [this]
  (let []
        (if (not (JR/eq (JR/fget this :player) (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER")))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :PAUSE))
            (JR/invoke (JR/fget this :player) :jm_pause_0)))))

    
(defn jm_resume_0 [this]
  (let []
        (if (and (not (JR/eq (JR/fget this :player) (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER"))) (not (JR/invoke (JR/fget this :player) :jm_isPlaying_0)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :RESUME))
            (JR/invoke (JR/fget this :player) :jm_start_0)))))

    
(defn jm_start_0 [this]
  (let []
        (JR/fset this :player (JR/scall 'MediaPlayer :jm_create_2 this (JR/fget this :songId)))
        (JR/invoke (JR/fget this :player) :jm_setVolume_2 (/ (double (JR/f32 (JR/fget this :leftVolume))) 100.0) (/ (double (JR/f32 (JR/fget this :rightVolume))) 100.0))
        (JR/invoke (JR/fget this :player) :jm_setLooping_1 false)
        (JR/invoke (JR/fget this :player) :jm_start_0)))

    
(defn jm_onStart_2 [this p_intent p_startid]
  (let [ l_intent (volatile! p_intent) l_startid (volatile! p_startid)]
        (JR/invoke this :jm_onStartCommandIntent_1 @l_intent)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :START))))
(JR/signature 'BaseMusicService :jm_onStart_2 "Landroid/content/Intent;I" 'jm_onStart_2)

    
(defn jm_onStartCommand_3 [this p_intent p_flags p_startId]
  (let [ l_intent (volatile! p_intent) l_flags (volatile! p_flags) l_startId (volatile! p_startId)]
        (JR/invoke this :jm_onStartCommandIntent_1 @l_intent)
        (JR/sget 'Service "START_STICKY")))
(JR/signature 'BaseMusicService :jm_onStartCommand_3 "Landroid/content/Intent;II" 'jm_onStartCommand_3)

    
(defn jm_onStartCommandIntent_1 [this p_intent]
  (let [ l_intent (volatile! p_intent) l_musicStrings (volatile! nil) l_command (volatile! nil) l_player (volatile! nil) l_runnable (volatile! nil) l_thread (volatile! nil)](JR/method
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStateStrings) :ON_START_COMMAND))
        (vreset! l_musicStrings (JR/scall 'MusicStrings :jm_getInstance_0))
        (if (some? @l_intent)
            (do
            (vreset! l_command (JR/invoke @l_intent :jm_getIntExtra_2 (JR/fget (JR/fget this :commonStateStrings) :ON_START_COMMAND) (int (JR/unchecked-negate (JR/c2i 1)))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :COMMAND_LABEL)) (JR/s @l_command)) this (JR/fget (JR/fget this :commonStateStrings) :ON_START_COMMAND))
            (if (== @l_command 1)
                (do
                (JR/invoke this :jm_pause_0)
                (JR/jreturn))
                (if (== @l_command 2)
                (do
                (JR/invoke this :jm_resume_0)
                (JR/jreturn))
                (do
                (JR/fset this :songId (JR/invoke @l_intent :jm_getIntExtra_2 (JR/fget @l_musicStrings :SONG_EXTRA) (int (JR/unchecked-negate (JR/c2i 1)))))
                (JR/fset this :leftVolume (JR/invoke @l_intent :jm_getIntExtra_2 (JR/fget @l_musicStrings :LEFT_VOLUME) (int (JR/unchecked-negate (JR/c2i 1)))))
                (JR/fset this :rightVolume (JR/invoke @l_intent :jm_getIntExtra_2 (JR/fget @l_musicStrings :RIGHT_VOLUME) (int (JR/unchecked-negate (JR/c2i 1)))))))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.RuntimeException "Started service without intent"))))
        (if (not (== (JR/fget this :songId) (int (JR/unchecked-negate (JR/c2i 1)))))
            (do
            (java.lang.System/gc)
            (if (and (not (JR/eq (JR/fget this :player) (JR/sget 'NullAndroidCanvas "NULL_MEDIA_PLAYER"))) (JR/invoke (JR/fget this :player) :jm_isPlaying_0))
                (do
                (vreset! l_player (JR/fget this :player))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :ALREADY_PLAYING) this (JR/fget (JR/fget this :commonStateStrings) :ON_START_COMMAND))
                (vreset! l_runnable (BaseMusicService_MusicRunnable/jnew_3 this @l_player @l_intent))
                (vreset! l_thread (JR/jvm-new java.lang.Thread @l_runnable))
                (JR/invoke @l_thread :jm_start_0)
                (JR/jreturn)))
            (JR/invoke this :jm_start_0))))))
(JR/signature 'BaseMusicService :jm_onStartCommandIntent_1 "Landroid/content/Intent;" 'jm_onStartCommandIntent_1)


;;A member class instead of a local class using the method's player and intent since most of the converted languages do not have local classes.
(ns BaseMusicService_MusicRunnable (:require-macros [JR]))

(JR/register 'BaseMusicService_MusicRunnable 'ARunnable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :baseMusicService nil)
  (JR/fdefault this :player nil)
  (JR/fdefault this :intent nil)
  this)

        
(defn jinit_3 [this p_baseMusicService p_player p_intent]
  (let [ l_baseMusicService (volatile! p_baseMusicService) l_player (volatile! p_player) l_intent (volatile! p_intent)]
    (ARunnable/jinit_0 this) (jinitfields this)
            (JR/fset this :baseMusicService @l_baseMusicService)
            (JR/fset this :player @l_player)
            (JR/fset this :intent @l_intent))
  this)

(defn jnew_3 [p_baseMusicService p_player p_intent ]
  (let [o (JR/alloc 'BaseMusicService_MusicRunnable)] (jinit_3 o p_baseMusicService p_player p_intent) o))

        
(defn jm_run_0 [this]
  (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_commonStateStrings (volatile! nil) l_e (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (vreset! l_commonStateStrings (JR/scall 'CommonStateStrings :jm_getInstance_0))
            (try (do
                (JR/jwhile false false (JR/invoke (JR/fget this :player) :jm_isPlaying_0)
                    (JR/invoke @l_logUtil :jm_putF_3 (JR/fget (JR/fget this :baseMusicService) :WAITING_FOR_MUSIC_TO_END) this (JR/fget @l_commonStateStrings :ON_START_COMMAND))
                    (java.lang.Thread/sleep 1200))
                (JR/invoke (JR/fget this :baseMusicService) :jm_onStartCommandIntent_1 (JR/fget this :intent)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStateStrings :ON_START_COMMAND) @l_e)) :else (throw jt)))))))



