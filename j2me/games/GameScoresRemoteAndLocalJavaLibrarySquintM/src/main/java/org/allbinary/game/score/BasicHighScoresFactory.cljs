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
;; package org.allbinary.game.score

(ns BasicHighScoresFactory (:require-macros [JR]))

(JR/register 'BasicHighScoresFactory 'HighScoresBase '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :softwareInformation nil)
  (JR/fdefault this :highScoresArray nil)
  (JR/fdefault this :TOP nil)
  (JR/fdefault this :SCORES nil)
  (JR/fdefault this :PERSONAL_HIGH_SCORES nil)
  (JR/fdefault this :WORLD_TOP_SCORES nil)
  (JR/fdefault this :FETCH nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :highScoresArray (JR/anew "Object" 1 2))
    (JR/fset this :TOP "Top")
    (JR/fset this :SCORES "Scores")
    (JR/fset this :PERSONAL_HIGH_SCORES "Personal Top Scores")
    (JR/fset this :WORLD_TOP_SCORES "World Top Scores")
    (JR/fset this :FETCH "fetchHighScores")
  this)

    
(defn jinit_2 [this p_abeClientInformation p_softwareInformation]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_softwareInformation (volatile! p_softwareInformation)]
    (HighScoresBase/jinit_0 this) (jinitfields this)
        (JR/fset this :abeClientInformation @l_abeClientInformation)
        (JR/fset this :softwareInformation @l_softwareInformation))
  this)

(defn jnew_2 [p_abeClientInformation p_softwareInformation ]
  (let [o (JR/alloc 'BasicHighScoresFactory)] (jinit_2 o p_abeClientInformation p_softwareInformation) o))

    
(defn jm_fetchHighScores_2 [this p_gameInfo p_highScoresResultsListener]
  (let [ l_gameInfo (volatile! p_gameInfo) l_highScoresResultsListener (volatile! p_highScoresResultsListener)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Getting Remote/Local HighScores" this (JR/fget this :FETCH))
        (JR/invoke this :jm_fetchHighScoresPreload_3 @l_gameInfo @l_highScoresResultsListener true)))
(JR/signature 'BasicHighScoresFactory :jm_fetchHighScores_2 "Lorg/allbinary/game/GameInfo;Lorg/allbinary/game/score/HighScoresResultsListener;" 'jm_fetchHighScores_2)

    
(defn jm_fetchHighScoresPreload_3 [this p_gameInfo p_highScoresResultsListener p_preload]
  (let [ l_gameInfo (volatile! p_gameInfo) l_highScoresResultsListener (volatile! p_highScoresResultsListener) l_preload (volatile! p_preload)]
        (JR/invoke (JR/scall 'SecondaryThreadPool :jm_getInstance_0) :jm_runTask_1 (let [] (JR/anon 'ARunnable this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_gameType (volatile! nil) l_gameTypeFactory (volatile! nil) l_gameInfo2 (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (JR/invoke @l_logUtil :jm_putF_3 (JR/fget (JR/fget (JR/enclosing jthis 'BasicHighScoresFactory) :commonStrings) :START) jthis (JR/fget jthis :FETCH))
                    (JR/aset* (JR/fget jthis :highScoresArray) 0 (JR/scall 'RecordStoreHighScores :jm_getInstance_6 (JR/fget jthis :abeClientInformation) @l_gameInfo (JR/fget jthis :TOP) (JR/fget jthis :PERSONAL_HIGH_SCORES) (JR/fget jthis :SCORES) (ScoreComparator/jnew_1 true)))
                    (vreset! l_gameType (JR/invoke @l_gameInfo :jm_getGameType_0))
                    (vreset! l_gameTypeFactory (JR/scall 'GameTypeFactory :jm_getInstance_0))
                    (vreset! l_gameInfo2 @l_gameInfo)
                    (if (or (JR/eq @l_gameType (JR/fget @l_gameTypeFactory :SINGLE_PLAYER)) (JR/eq @l_gameType (JR/fget @l_gameTypeFactory :BOT)))
                        (do
                        (vreset! l_gameInfo2 (JR/fget (JR/scall 'BasicHighScoresGameInfoFactory :jm_getInstance_0) :SINGLE_PLAYER_SERVER)))
                        (if (JR/eq @l_gameType (JR/fget @l_gameTypeFactory :MULTI_PLAYER))
                        (do
                        (vreset! l_gameInfo2 (JR/fget (JR/scall 'BasicHighScoresGameInfoFactory :jm_getInstance_0) :MULTI_PLAYER_SERVER)))))
                    (JR/aset* (JR/fget jthis :highScoresArray) 1 (JR/scall 'RemoteHighScores :jm_getInstancePreload_7 (JR/fget jthis :abeClientInformation) (JR/fget jthis :softwareInformation) @l_gameInfo2 (JR/fget jthis :WORLD_TOP_SCORES) (JR/fget jthis :SCORES) (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE) @l_preload))
                    (JR/invoke @l_logUtil :jm_putF_3 (JR/fget (JR/fget (JR/enclosing jthis 'BasicHighScoresFactory) :commonStrings) :END) jthis (JR/fget jthis :FETCH))
                    (JR/fset (JR/scall 'LastFetchHighScoresFactory :jm_getInstance_0) :highScoresArray (JR/fget jthis :highScoresArray))
                    (JR/invoke @l_highScoresResultsListener :jm_setHighScoresArray_1 (JR/fget jthis :highScoresArray)))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget jthis :FETCH) @l_e)) :else (throw jt)))))))} [])))))
(JR/signature 'BasicHighScoresFactory :jm_fetchHighScoresPreload_3 "Lorg/allbinary/game/GameInfo;Lorg/allbinary/game/score/HighScoresResultsListener;Z" 'jm_fetchHighScoresPreload_3)

    
(defn jm_createHighScoresHelper_0 [this]
  (let []
        (HighScoresHelper2/jnew_0)))

    
(defn jm_loaded_1 [p_index2]
  (let [this nil l_index2 (volatile! p_index2)](JR/method
        (if (>= @l_index2 0)
            (do
            (JR/jreturn true)))
        false)))



