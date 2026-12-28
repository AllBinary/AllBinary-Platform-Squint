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

(ns RemoteHighScores (:require-macros [JR]))

(JR/register 'RemoteHighScores 'HighScores '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_hashTable (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_hashTable [] (JR/ensure-init jclinit-state jclinit) @jsv_hashTable)
(defn jstatic_set_hashTable [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hashTable v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    (reset! jsv_hashTable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :enumerationUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :softwareInformation nil)
  (JR/fdefault this :ascending nil)
  (JR/fdefault this :ASCENDING nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :enumerationUtil (JR/scall 'EnumerationUtil :jm_getInstance_0))
    (JR/fset this :ASCENDING "ASCENDING")
  this)

    
(defn jinit_7 [this p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_ascending p_preload]
  (let [ l_abeClientInformation p_abeClientInformation l_softwareInformation p_softwareInformation l_gameInfo p_gameInfo l_heading p_heading l_columnTwoHeading p_columnTwoHeading l_ascending p_ascending l_preload p_preload]
        (HighScores/jinit_3 this (JR/to-string-of l_gameInfo) l_heading l_columnTwoHeading) (jinitfields this)
        (JR/fset this :abeClientInformation l_abeClientInformation)
        (JR/fset this :softwareInformation l_softwareInformation)
        (RemoteHighScores/jm_setAscending_1 this l_ascending)
        (if l_preload
            (do
            (JR/invoke (JR/scall 'RemoteHighScoresProcessorFactory :jm_getInstance_0) :jm_process_3 this (JR/fget this :abeClientInformation) l_gameInfo))))
  this)

(defn jnew_7 [p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_ascending p_preload ]
  (let [o (JR/alloc 'RemoteHighScores)] (jinit_7 o p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_ascending p_preload) o))

    
(defn jm_getInstance_6 [p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_isAscending]
  (let [this nil l_abeClientInformation p_abeClientInformation l_softwareInformation p_softwareInformation l_gameInfo p_gameInfo l_heading p_heading l_columnTwoHeading p_columnTwoHeading l_isAscending p_isAscending](JR/method
        (JR/locking (RemoteHighScores/jstatic_CLASS_LOCK_OBJECT)
            (JR/jreturn (RemoteHighScores/jm_getInstancePreload_7 l_abeClientInformation l_softwareInformation l_gameInfo l_heading l_columnTwoHeading l_isAscending true))))))

    
(defn jm_getInstancePreload_7 [p_abeClientInformation p_softwareInformation p_gameInfo p_heading p_columnTwoHeading p_isAscending p_preload]
  (let [this nil l_abeClientInformation p_abeClientInformation l_softwareInformation p_softwareInformation l_gameInfo p_gameInfo l_heading p_heading l_columnTwoHeading p_columnTwoHeading l_isAscending p_isAscending l_preload p_preload l_logUtil (volatile! nil) l_highScores (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (RemoteHighScores/jstatic_CLASS_LOCK_OBJECT)
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (try (do
                (vreset! l_highScores (JR/invoke (RemoteHighScores/jstatic_hashTable) :jm_get_1 l_gameInfo))
                (if (nil? @l_highScores)
                    (do
                    (vreset! l_highScores (RemoteHighScores/jnew_7 l_abeClientInformation l_softwareInformation l_gameInfo l_heading l_columnTwoHeading l_isAscending l_preload))
                    (JR/invoke (RemoteHighScores/jstatic_hashTable) :jm_put_2 l_gameInfo @l_highScores)))
                (JR/jreturn @l_highScores))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) (JR/scall 'RemoteErrorHighScoresSingletonFactory :jm_getInstance_0) (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)
                (JR/jreturn (JR/scall 'RemoteErrorHighScoresSingletonFactory :jm_getInstance_0))) :else (throw jt)))))))))

    
(defn jm_addHighScore_1 [this p_newHighScore]
  (let [ l_newHighScore p_newHighScore]
        (JR/invoke (JR/scall 'RemoteHighScoresSubmissionProcessorFactory :jm_getInstance_0) :jm_process_3 this (JR/fget this :abeClientInformation) l_newHighScore)))
(JR/signature 'RemoteHighScores :jm_addHighScore_1 "Lorg/allbinary/game/score/HighScore;" 'jm_addHighScore_1)

    
(defn jm_update_1 [this p_hashtable]
  (let [ l_hashtable p_hashtable l_vector (volatile! nil) l_NEXT_ELEMENT (volatile! nil) l_commonStrings (volatile! nil) l_enumeration (volatile! nil) l_nextElement (volatile! nil) l_size (volatile! nil) l_highScoreVector (volatile! nil) l_displayName (volatile! nil) l_score (volatile! nil) l_longScore (volatile! nil) l_highScore (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/invoke this :jm_getList_0) :jm_clear_0)
        (vreset! l_vector (JR/invoke l_hashtable :jm_get_1 (JR/fget (JR/scall 'RemoteHighScoresData :jm_getInstance_0) :HIGH_SCORES)))
        (if (some? @l_vector)
            (do
            (vreset! l_size (JR/invoke @l_vector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_highScoreVector (JR/invoke @l_vector :jm_get_1 @l_index))
                (vreset! l_displayName (JR/invoke @l_highScoreVector :jm_get_1 0))
                (vreset! l_score (JR/invoke @l_highScoreVector :jm_get_1 1))
                (vreset! l_longScore (java.lang.Long/parseLong @l_score))
                (vreset! l_highScore (HighScore/jnew_4 (int (JR/unchecked-negate (JR/c2i 1))) @l_displayName nil @l_longScore))
                (JR/invoke (JR/invoke this :jm_getList_0) :jm_add_1 @l_highScore))))
            (do
            (vreset! l_NEXT_ELEMENT (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :NEXT)) :jm_append_1 "Element: ")))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (vreset! l_enumeration (JR/invoke l_hashtable :jm_elements_0))
            (vreset! l_nextElement nil)
            (JR/jwhile false false (JR/invoke (JR/fget this :enumerationUtil) :jm_hasMoreElements_1 @l_enumeration)
                (vreset! l_nextElement (JR/invoke (JR/fget this :enumerationUtil) :jm_nextElement_1 @l_enumeration))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s @l_NEXT_ELEMENT) (JR/s @l_nextElement)) this (JR/fget @l_commonStrings :PROCESS)))))))
(JR/signature 'RemoteHighScores :jm_update_1 "Lorg/allbinary/util/ABHashtable;" 'jm_update_1)

    
(defn jm_setAscending_1 [this p_ascending]
  (let [ l_ascending p_ascending]
        (JR/fset this :ascending l_ascending)))
(JR/signature 'RemoteHighScores :jm_setAscending_1 "Ljava/lang/Boolean;" 'jm_setAscending_1)

    
(defn jm_getAscending_0 [this]
  (let []
        (JR/fget this :ascending)))

    
(defn jm_getSoftwareInformation_0 [this]
  (let []
        (JR/fget this :softwareInformation)))



