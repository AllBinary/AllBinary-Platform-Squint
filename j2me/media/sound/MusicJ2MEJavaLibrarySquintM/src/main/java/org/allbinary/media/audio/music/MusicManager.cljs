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
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :basicArrayListUtil nil)
  (JR/fdefault this :gameTickTimeDelayHelper nil)
  (JR/fdefault this :playerStateUtil nil)
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :playerListener nil)
  (JR/fdefault this :PLAY nil)
  (JR/fdefault this :SONG nil)
  (JR/fdefault this :NEXT_SONG nil)
  (JR/fdefault this :STOPPING nil)
  (JR/fdefault this :ENDING nil)
  (JR/fdefault this :WAITING_FOR_MEDIA_TO_END nil)
  (JR/fdefault this :ALREADY_PLAYING nil)
  (JR/fdefault this :ALREADY_ENDED nil)
  (JR/fdefault this :songList nil)
  (JR/fdefault this :currentSongSound nil)
  (JR/fdefault this :nextSongSound nil)
  (JR/fdefault this :reset false)
  (JR/fdefault this :noDuration false)
  (JR/fdefault this :stopped false)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :basicArrayListUtil (JR/scall 'BasicArrayListUtil :jm_getInstance_0))
    (JR/fset this :gameTickTimeDelayHelper (JR/scall 'GameTickTimeDelayHelperFactory :jm_getInstance_0))
    (JR/fset this :playerStateUtil (JR/scall 'PlayerStateUtil :jm_getInstance_0))
    (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 0))
    (JR/fset this :playerListener (MusicManager_MusicManagerPlayerListener/jnew_1 this this))
    (JR/fset this :PLAY "Play ")
    (JR/fset this :SONG " for: ")
    (JR/fset this :NEXT_SONG (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :NEXT)) (JR/s " Song: ")))
    (JR/fset this :STOPPING "Stopping Current Song: ")
    (JR/fset this :ENDING "Ending Current Song: ")
    (JR/fset this :WAITING_FOR_MEDIA_TO_END "Waiting for media to end")
    (JR/fset this :ALREADY_PLAYING "Already Playing: ")
    (JR/fset this :ALREADY_ENDED "Last Song already ended: ")
    (JR/fset this :currentSongSound (JR/scall 'NoSound :jm_getInstance_0))
    (JR/fset this :nextSongSound (JR/scall 'NoSound :jm_getInstance_0))
    (JR/fset this :stopped true)
  this)

    
(defn jinit_2 [this p_musicServiceClass p_songList]
  (let [ l_musicServiceClass (volatile! p_musicServiceClass) l_songList (volatile! p_songList)]
    nil (jinitfields this)
        (JR/fset this :songList @l_songList))
  this)

(defn jnew_2 [p_musicServiceClass p_songList ]
  (let [o (JR/alloc 'MusicManager)] (jinit_2 o p_musicServiceClass p_songList) o))

    
(defn jm_startNewSong_0 [this]
  (let [ l_randomSongSound (volatile! nil)]
        (if (JR/eq (JR/fget this :nextSongSound) (JR/scall 'NoSound :jm_getInstance_0))
            (do
            (vreset! l_randomSongSound (JR/invoke (JR/fget this :basicArrayListUtil) :jm_getRandom_1 (JR/fget this :songList)))
            (JR/invoke this :jm_nextSong_3 @l_randomSongSound 0 0)))
        (JR/invoke this :jm_process_0)))

    
(defn jm_nextSong_3 [this p_nextSongSound p_leftVolume p_rightVolume]
  (let [ l_nextSongSound (volatile! p_nextSongSound) l_leftVolume (volatile! p_leftVolume) l_rightVolume (volatile! p_rightVolume)]
        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :NEXT_SONG)) :jm_append_1 (JR/invoke @l_nextSongSound :jm_getResource_0))) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (JR/fset this :nextSongSound @l_nextSongSound)
        (JR/invoke this :jm_reset_0)
        (JR/fset this :stopped false)))
(JR/signature 'MusicManager :jm_nextSong_3 "Lorg/allbinary/media/audio/Sound;II" 'jm_nextSong_3)

    
(defn jm_reset_0 [this]
  (let []
        (JR/fset this :reset true)))

    
(defn jm_process_0 [this]
  (let [ l_endingCurrentSongSound (volatile! nil) l_nextSongSound (volatile! nil) l_startingCurrentSongSound (volatile! nil) l_duration (volatile! nil) l_NO_DURATION_FOR (volatile! nil) l_resource (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/fget this :stopped)
                (do
                (JR/jreturn)))
            (if (== (JR/invoke (JR/fget this :songList) :jm_size_0) 0)
                (do
                (JR/jreturn)))
            (if (or (and (JR/invoke (JR/fget this :timeDelayHelper) :jm_isTime_1 (JR/fget (JR/fget this :gameTickTimeDelayHelper) :startTime)) (not (JR/fget this :noDuration))) (JR/fget this :reset))
                (do
                (JR/fset this :reset false)
                (JR/fset this :noDuration false)
                (vreset! l_endingCurrentSongSound (JR/fget this :currentSongSound))
                (vreset! l_nextSongSound (JR/fget this :nextSongSound))
                (JR/fset this :nextSongSound (JR/scall 'NoSound :jm_getInstance_0))
                (if (JR/eq @l_nextSongSound (JR/scall 'NoSound :jm_getInstance_0))
                    (do
                    (JR/fset this :currentSongSound (JR/invoke (JR/scall 'BasicArrayListUtil :jm_getInstance_0) :jm_getRandom_1 (JR/fget this :songList))))
                    (do
                    (JR/fset this :currentSongSound @l_nextSongSound)))
                (vreset! l_startingCurrentSongSound (JR/fget this :currentSongSound))
                (vreset! l_duration (long (JR/c2i (JR/invoke (JR/fget this :currentSongSound) :jm_getDuration_0))))
                (JR/fset (JR/fget this :timeDelayHelper) :delay (JR/i32 @l_duration))
                (if (<= @l_duration 0)
                    (do
                    (vreset! l_NO_DURATION_FOR "No Duration for: ")
                    (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 @l_NO_DURATION_FOR) :jm_append_1 (JR/invoke (JR/fget this :currentSongSound) :jm_getResource_0))) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                    (JR/invoke (JR/invoke (JR/fget this :currentSongSound) :jm_getPlayerP_0) :jm_addPlayerListener_1 (JR/fget this :playerListener))
                    (JR/fset this :noDuration true)))
                (if (not (JR/eq @l_endingCurrentSongSound (JR/scall 'NoSound :jm_getInstance_0)))
                    (do
                    (if (and (JR/eq @l_endingCurrentSongSound @l_startingCurrentSongSound) (JR/eq (JR/invoke (JR/invoke @l_endingCurrentSongSound :jm_getPlayerP_0) :jm_getState_0) (JR/sget 'Player "STARTED")))
                        (do
                        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :ALREADY_PLAYING)) :jm_append_1 (JR/invoke @l_endingCurrentSongSound :jm_getResource_0))) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :STOPPING)) :jm_append_1 (JR/invoke @l_endingCurrentSongSound :jm_getResource_0)) :jm_append_1 (JR/fget this :SONG)) :jm_appendlong_1 @l_duration)) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                        (JR/invoke (JR/invoke @l_endingCurrentSongSound :jm_getPlayerP_0) :jm_stop_0)
                        (JR/invoke this :jm_waitForStateChange_2 @l_endingCurrentSongSound @l_startingCurrentSongSound))
                        (do
                        (if (JR/eq (JR/invoke (JR/invoke @l_endingCurrentSongSound :jm_getPlayerP_0) :jm_getState_0) (JR/sget 'Player "STARTED"))
                            (do
                            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :STOPPING)) :jm_append_1 (JR/invoke @l_endingCurrentSongSound :jm_getResource_0)) :jm_append_1 (JR/fget this :SONG)) :jm_appendlong_1 @l_duration)) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                            (JR/invoke (JR/invoke @l_endingCurrentSongSound :jm_getPlayerP_0) :jm_stop_0)
                            (JR/invoke this :jm_waitForStateChange_2 @l_endingCurrentSongSound @l_startingCurrentSongSound))
                            (do
                            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :ALREADY_ENDED)) :jm_append_1 (JR/fget this :PLAY)) :jm_append_1 (JR/invoke @l_startingCurrentSongSound :jm_getResource_0))) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                            (if (JR/scall 'AvianUtil :jm_isAvian_0)
                                (do
                                (JR/invoke (JR/invoke @l_endingCurrentSongSound :jm_getPlayerP_0) :jm_stop_0)
                                (JR/invoke (JR/invoke @l_startingCurrentSongSound :jm_getPlayerP_0) :jm_stop_0)))
                            (JR/invoke (JR/invoke @l_startingCurrentSongSound :jm_getPlayerP_0) :jm_start_0))))))
                    (do
                    (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :PLAY)) :jm_append_1 (JR/invoke (JR/fget this :currentSongSound) :jm_getResource_0)) :jm_append_1 (JR/fget this :SONG)) :jm_appendlong_1 @l_duration)) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                    (JR/invoke (JR/invoke (JR/fget this :currentSongSound) :jm_getPlayerP_0) :jm_start_0))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_resource (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (if (not (JR/eq (JR/fget this :currentSongSound) (JR/scall 'NoSound :jm_getInstance_0)))
                (do
                (vreset! l_resource (JR/invoke (JR/fget this :currentSongSound) :jm_getResource_0))))
            (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s (JR/fget (JR/fget this :commonStrings) :EXCEPTION_LABEL)) (JR/s @l_resource)) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt))))))))

    
(defn jm_waitForStateChange_2 [this p_endingCurrentSongSound p_startingCurrentSongSound]
  (let [ l_endingCurrentSongSound (volatile! p_endingCurrentSongSound) l_startingCurrentSongSound (volatile! p_startingCurrentSongSound)]
        (JR/jwhile false false (JR/eq (JR/invoke (JR/invoke @l_endingCurrentSongSound :jm_getPlayerP_0) :jm_getState_0) (JR/sget 'Player "STARTED"))
            (JR/scall 'PreLogUtil :jm_put_3 (JR/fget this :WAITING_FOR_MEDIA_TO_END) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
            (java.lang.Thread/sleep 100))
        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke (JR/fget this :playerStateUtil) :jm_convert_1 (JR/invoke (JR/invoke @l_endingCurrentSongSound :jm_getPlayerP_0) :jm_getState_0))) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :SPACE)) :jm_append_1 (JR/fget this :PLAY)) :jm_append_1 (JR/invoke @l_startingCurrentSongSound :jm_getResource_0))) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (JR/invoke (JR/invoke @l_startingCurrentSongSound :jm_getPlayerP_0) :jm_start_0)))
(JR/signature 'MusicManager :jm_waitForStateChange_2 "Lorg/allbinary/media/audio/Sound;Lorg/allbinary/media/audio/Sound;" 'jm_waitForStateChange_2)

    
(defn jm_stop_0 [this]
  (let [ l_currentSongSound (volatile! nil) l_resource (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_currentSongSound (JR/fget this :currentSongSound))
            (if (not (JR/eq @l_currentSongSound (JR/scall 'NoSound :jm_getInstance_0)))
                (do
                (JR/fset this :stopped true)
                (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :ENDING)) :jm_append_1 (JR/invoke @l_currentSongSound :jm_getResource_0))) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                (JR/invoke (JR/invoke @l_currentSongSound :jm_getPlayerP_0) :jm_stop_0)))
            (JR/invoke (JR/fget this :timeDelayHelper) :jm_setStartTime_1 0)
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/fget this :commonStrings) :END)) :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_currentSongSound))) this (JR/fget (JR/fget this :commonStrings) :END)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_resource (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (if (not (JR/eq (JR/fget this :currentSongSound) (JR/scall 'NoSound :jm_getInstance_0)))
                (do
                (vreset! l_resource (JR/invoke (JR/fget this :currentSongSound) :jm_getResource_0))))
            (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s (JR/fget (JR/fget this :commonStrings) :EXCEPTION_LABEL)) (JR/s @l_resource)) this (JR/fget (JR/fget this :commonStrings) :END) @l_e)) :else (throw jt)))))))


;;Handle Media ending for Avian
(ns MusicManager_MusicManagerPlayerListener (:require-macros [JR]))

(JR/register 'MusicManager_MusicManagerPlayerListener nil '[PlayerListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :musicManager nil)
  this)

        
(defn jinit_1 [this p_musicManager]
  (let [ l_musicManager (volatile! p_musicManager)]
    nil (jinitfields this)
            (JR/fset this :musicManager @l_musicManager))
  this)

(defn jnew_1 [jouter p_musicManager ]
  (let [o (JR/alloc 'MusicManager_MusicManagerPlayerListener)] (JR/fset o :jouter jouter) (jinit_1 o p_musicManager) o))

        
(defn jm_playerUpdate_3 [this p_player p_event p_eventData]
  (let [ l_player (volatile! p_player) l_event (volatile! p_event) l_eventData (volatile! p_eventData)]
            (JR/scall 'PreLogUtil :jm_put_3 @l_event this (JR/fget (JR/fget (JR/fget this :musicManager) :commonStrings) :PROCESS))
            (if (or (or (JR/eq @l_event (JR/sget 'PlayerListener "END_OF_MEDIA")) (JR/eq @l_event (JR/sget 'PlayerListener "STOPPED"))) (JR/eq @l_event (JR/sget 'PlayerListener "CLOSED")))
                (do
                (JR/invoke (JR/fget this :musicManager) :jm_reset_0)))))
(JR/signature 'MusicManager_MusicManagerPlayerListener :jm_playerUpdate_3 "Ljavax/microedition/media/Player;Ljava/lang/String;Ljava/lang/Object;" 'jm_playerUpdate_3)



