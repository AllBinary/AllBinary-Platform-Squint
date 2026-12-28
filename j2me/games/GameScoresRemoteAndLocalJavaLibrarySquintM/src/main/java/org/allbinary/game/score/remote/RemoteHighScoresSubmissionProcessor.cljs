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
;; package org.allbinary.game.score.remote

(ns RemoteHighScoresSubmissionProcessor (:require-macros [JR]))

(JR/register 'RemoteHighScoresSubmissionProcessor nil '[RemoteHighScoresSubmissionProcessorInterface])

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
  (JR/fdefault this :noCrypt nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :noCrypt (NoCrypt/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RemoteHighScoresSubmissionProcessor)] (jinit_0 o) o))

    
(defn jm_process_3 [this p_remoteHighScores p_abeClientInformation p_highScore]
  (let [ l_remoteHighScores p_remoteHighScores l_abeClientInformation p_abeClientInformation l_highScore p_highScore l_gameInfoData (volatile! nil) l_hashtable (volatile! nil) l_displayInfoSingleton (volatile! nil) l_resultHashtable (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Begin Remote HighScores Submission" this (JR/fget (JR/fget this :commonStrings) :PROCESS))
                (vreset! l_gameInfoData (JR/scall 'GameInfoData :jm_getInstance_0))
                (vreset! l_hashtable (JR/invoke l_abeClientInformation :jm_toHashtable_0))
                (JR/invoke (JR/scall 'HashtableUtil :jm_getInstance_0) :jm_putAll_2 (JR/invoke (JR/invoke l_highScore :jm_getGameInfo_0) :jm_toHashtable_0) @l_hashtable)
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/scall 'RemoteHighScoresData :jm_getInstance_0) :CUSTOMER_USER_NAME) "None")
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/scall 'RemoteHighScoresData :jm_getInstance_0) :DISPLAY_NAME) (JR/invoke l_highScore :jm_getName_0))
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget @l_gameInfoData :SOFTWARE_INFORMATION) (JR/to-string-of (JR/invoke l_remoteHighScores :jm_getSoftwareInformation_0)))
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget l_remoteHighScores :ASCENDING) (JR/to-string-of (JR/invoke l_remoteHighScores :jm_getAscending_0)))
                (vreset! l_displayInfoSingleton (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget @l_displayInfoSingleton :ORIENTATION) (JR/invoke (JR/scall 'BooleanFactory :jm_getInstance_0) :jm_toStringb_1 (JR/invoke @l_displayInfoSingleton :jm_isPortrait_0)))
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/scall 'RemoteHighScoresData :jm_getInstance_0) :GAME_CONFIGURATION) (JR/to-string-of (JR/scall 'GameConfigurationCentral :jm_getInstance_0)))
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/scall 'RemoteHighScoresData :jm_getInstance_0) :SCORE) (JR/s (JR/invoke l_highScore :jm_getScore_0)))
                (if (JR/sget 'XmlRpcAbeClient "isOnline")
                    (do
                    (vreset! l_resultHashtable (JR/invoke (XmlRpcRemoteHighScoresClient/jnew_3 l_abeClientInformation "highscoresubmissionservicessl.php" "HighScoreSubmissionService.process") :jm_get_2 @l_hashtable (JR/fget this :noCrypt)))
                    (JR/invoke l_remoteHighScores :jm_update_1 @l_resultHashtable))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)) :else (throw jt))))))))
(JR/signature 'RemoteHighScoresSubmissionProcessor :jm_process_3 "Lorg/allbinary/game/score/remote/RemoteHighScores;Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/game/score/HighScore;" 'jm_process_3)



