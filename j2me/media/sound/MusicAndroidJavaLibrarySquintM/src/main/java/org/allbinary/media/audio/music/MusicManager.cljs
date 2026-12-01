;; Generated Code Do Not Modify
;; package org.allbinary.media.audio.music

(ns MusicManager (:require-macros [JR]))

(JR/register 'MusicManager nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :PLAY nil)
  (JR/fdefault this :FOR nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :musicStrings nil)
  (JR/fdefault this :commonStateStrings nil)
  (JR/fdefault this :basicArrayListUtil nil)
  (JR/fdefault this :resourceUtil nil)
  (JR/fdefault this :androidServicesUtil nil)
  (JR/fdefault this :gameTickTimeDelayHelper nil)
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :timeDelayHelper2 nil)
  (JR/fdefault this :songList nil)
  (JR/fdefault this :currentSongSound nil)
  (JR/fdefault this :nextSongSound nil)
  (JR/fdefault this :leftVolume 0)
  (JR/fdefault this :rightVolume 0)
  (JR/fdefault this :musicServiceClass nil)
  (JR/fdefault this :currentIntent nil)
    (JR/fset this :PLAY "Play ")
    (JR/fset this :FOR " for: ")
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :musicStrings (JR/scall 'MusicStrings :jm_getInstance_0))
    (JR/fset this :commonStateStrings (JR/scall 'CommonStateStrings :jm_getInstance_0))
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
    (JR/fset this :resourceUtil (JR/scall 'ResourceUtil :jm_getInstance_0))
    (JR/fset this :androidServicesUtil (JR/scall 'AndroidServicesUtil :jm_getInstance_0))
    (JR/fset this :gameTickTimeDelayHelper (JR/scall 'GameTickTimeDelayHelperFactory :jm_getInstance_0))
    (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 0))
    (JR/fset this :timeDelayHelper2 (TimeDelayHelper/jnew_1 1200))
    (JR/fset this :currentSongSound (JR/scall 'NoSound :jm_getInstance_0))
    (JR/fset this :nextSongSound (JR/scall 'NoSound :jm_getInstance_0))
    (JR/fset this :leftVolume 100)
    (JR/fset this :rightVolume 100)
  this)

    
(defn jinit_2 [this p_musicServiceClass p_songList]
  (let [ l_musicServiceClass (volatile! p_musicServiceClass) l_songList (volatile! p_songList)]
    nil (jinitfields this)
        (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget (JR/fget this :commonStateStrings) :CONTEXT)) (JR/s (JR/invoke (JR/fget this :resourceUtil) :jm_getContext_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/fset this :musicServiceClass @l_musicServiceClass)
        (JR/fset this :currentIntent (Intent/jnew_2 (JR/invoke (JR/fget this :resourceUtil) :jm_getContext_0) @l_musicServiceClass))
        (JR/fset this :songList @l_songList))
  this)

(defn jnew_2 [p_musicServiceClass p_songList ]
  (let [o (JR/alloc 'MusicManager)] (jinit_2 o p_musicServiceClass p_songList) o))

    
(defn jm_nextSong_3 [this p_nextSongSound p_leftVolume p_rightVolume]
  (let [ l_nextSongSound (volatile! p_nextSongSound) l_leftVolume (volatile! p_leftVolume) l_rightVolume (volatile! p_rightVolume)]
        (if (nil? @l_nextSongSound)
            (do
            (vreset! l_nextSongSound (JR/scall 'NoSound :jm_getInstance_0))))
        (JR/fset this :nextSongSound @l_nextSongSound)
        (JR/fset this :leftVolume @l_leftVolume)
        (JR/fset this :rightVolume @l_rightVolume)
        (JR/invoke this :jm_reset_0)))
(JR/signature 'MusicManager :jm_nextSong_3 "Lorg/allbinary/media/audio/Sound;II" 'jm_nextSong_3)

    
(defn jm_reset_0 [this]
  (let []
        (JR/fset (JR/fget this :timeDelayHelper) :delay 0)))

    
(defn jm_process_0 [this]
  (let [](JR/method
        (if (== (JR/invoke (JR/fget this :songList) :jm_size_0) 0)
            (do
            (JR/jreturn)))
        (if (JR/invoke (JR/fget this :timeDelayHelper) :jm_isTime_1 (JR/fget (JR/fget this :gameTickTimeDelayHelper) :startTime))
            (do
            (JR/invoke this :jm_startNewSong_0)
            (JR/jreturn)))
        (if (JR/invoke (JR/fget this :timeDelayHelper2) :jm_isTime_1 (JR/fget (JR/fget this :gameTickTimeDelayHelper) :startTime))
            (do
            (if (JR/invoke (JR/fget this :androidServicesUtil) :jm_isServiceRunning_1 (JR/invoke (JR/fget this :musicServiceClass) :jm_getName_0))
                (do
                nil)
                (do
                (JR/invoke this :jm_startNewSong_0))))))))

    
(defn jm_show_0 [this]
  (let [ l_sound (volatile! nil) l_duration (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (JR/invoke (JR/fget this :songList) :jm_size_0))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_sound (JR/invoke (JR/fget this :songList) :jm_get_1 @l_index))
            (vreset! l_duration (JR/invoke @l_sound :jm_getDuration_0))
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :PLAY)) :jm_append_1 (JR/invoke @l_sound :jm_getResource_0)) :jm_append_1 (JR/fget this :FOR)) :jm_appendlong_1 @l_duration)) this (JR/fget (JR/fget this :commonStrings) :PROCESS))))))

    
(defn jm_startNewSong_0 [this]
  (let [ l_duration (volatile! nil) l_resource (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/invoke (JR/fget this :resourceUtil) :jm_getContext_0) :jm_stopService_1 (JR/fget this :currentIntent))
            (if (JR/eq (JR/fget this :nextSongSound) (JR/scall 'NoSound :jm_getInstance_0))
                (do
                (JR/fset this :currentSongSound (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getRandom_1 (JR/fget this :songList))))
                (do
                (JR/fset this :currentSongSound (JR/fget this :nextSongSound))
                (JR/fset this :nextSongSound (JR/scall 'NoSound :jm_getInstance_0))))
            (vreset! l_duration (long (JR/c2i (JR/invoke (JR/fget this :currentSongSound) :jm_getDuration_0))))
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :PLAY)) :jm_append_1 (JR/invoke (JR/fget this :currentSongSound) :jm_getResource_0)) :jm_append_1 (JR/fget this :FOR)) :jm_appendlong_1 @l_duration)) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
            (JR/fset (JR/fget this :timeDelayHelper) :delay (JR/i32 @l_duration))
            (JR/invoke (JR/fget this :currentIntent) :jm_putExtra_2 (JR/fget (JR/fget this :musicStrings) :SONG_EXTRA) (JR/invoke (JR/invoke (JR/fget this :resourceUtil) :jm_getResourceId_1 (JR/invoke (JR/fget this :currentSongSound) :jm_getResource_0)) :jm_intValue_0))
            (JR/invoke (JR/fget this :currentIntent) :jm_putExtra_2 (JR/fget (JR/fget this :musicStrings) :LEFT_VOLUME) (JR/fget this :leftVolume))
            (JR/invoke (JR/fget this :currentIntent) :jm_putExtra_2 (JR/fget (JR/fget this :musicStrings) :RIGHT_VOLUME) (JR/fget this :rightVolume))
            (JR/invoke (JR/invoke (JR/fget this :resourceUtil) :jm_getContext_0) :jm_startService_1 (JR/fget this :currentIntent)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_resource (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (if (some? (JR/fget this :currentSongSound))
                (do
                (vreset! l_resource (JR/invoke (JR/fget this :currentSongSound) :jm_getResource_0))))
            (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s (JR/fget (JR/fget this :commonStrings) :EXCEPTION_LABEL)) (JR/s @l_resource)) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt)))))))

    
(defn jm_stop_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :resourceUtil) :jm_getContext_0) :jm_stopService_1 (JR/fget this :currentIntent))))

    
(defn jm_pause_2 [p_activity p_musicServiceClass]
  (let [this nil l_activity (volatile! p_activity) l_musicServiceClass (volatile! p_musicServiceClass) l_commonStateStrings (volatile! nil) l_musicPauseIntent (volatile! nil)]
        (vreset! l_commonStateStrings (JR/scall 'CommonStateStrings :jm_getInstance_0))
        (vreset! l_musicPauseIntent (Intent/jnew_2 @l_activity @l_musicServiceClass))
        (JR/invoke @l_musicPauseIntent :jm_putExtra_2 (JR/fget @l_commonStateStrings :ON_START_COMMAND) 1)
        (JR/invoke @l_activity :jm_startService_1 @l_musicPauseIntent)))

    
(defn jm_resume_2 [p_activity p_musicServiceClass]
  (let [this nil l_activity (volatile! p_activity) l_musicServiceClass (volatile! p_musicServiceClass) l_commonStateStrings (volatile! nil) l_musicResumeIntent (volatile! nil)]
        (if (JR/invoke (JR/scall 'AndroidServicesUtil :jm_getInstance_0) :jm_isServiceRunning_1 (JR/invoke @l_musicServiceClass :jm_getName_0))
            (do
            (vreset! l_commonStateStrings (JR/scall 'CommonStateStrings :jm_getInstance_0))
            (vreset! l_musicResumeIntent (Intent/jnew_2 @l_activity @l_musicServiceClass))
            (JR/invoke @l_musicResumeIntent :jm_putExtra_2 (JR/fget @l_commonStateStrings :ON_START_COMMAND) 2)
            (JR/invoke @l_activity :jm_startService_1 @l_musicResumeIntent)))))



