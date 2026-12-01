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

(ns MediaPlayerUtil (:require-macros [JR]))

(JR/register 'MediaPlayerUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (MediaPlayerUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'MediaPlayerUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (MediaPlayerUtil/jstatic_instance)))

    
(defn jm_waitForMediaPlayer_1 [this p_mediaPlayer]
  (let [ l_mediaPlayer (volatile! p_mediaPlayer) l_MESSAGE (volatile! nil) l_METHOD_NAME (volatile! nil) l_index (volatile! nil)]
        (vreset! l_MESSAGE "Not Stopped Waiting")
        (vreset! l_METHOD_NAME "wait")
        (vreset! l_index 0)
        (JR/jwhile false false (and (JR/invoke @l_mediaPlayer :jm_isPlaying_0) (< @l_index 50))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_MESSAGE this @l_METHOD_NAME)
            (java.lang.Thread/sleep 100)
            (JR/vinc l_index 1 :int false))))
(JR/signature 'MediaPlayerUtil :jm_waitForMediaPlayer_1 "Landroid/media/MediaPlayer;" 'jm_waitForMediaPlayer_1)



