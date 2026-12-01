;; Generated Code Do Not Modify
;; package org.allbinary.media.audio

(ns AndroidMediaPlayerWrapperListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :androidMediaPlayerWrapper nil)
  (JR/fdefault this :mOnBufferingUpdateListener nil)
  (JR/fdefault this :mOnPreparedListener nil)
  (JR/fdefault this :mOnErrorListener nil)
  (JR/fdefault this :mOnCompletionListener nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :androidMediaPlayerWrapper (JR/sget 'AndroidMediaPlayerWrapper "NULL_ANDROID_MEDIA_PLAYER_WRAPPER"))
    (JR/fset this :mOnBufferingUpdateListener (AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnBufferingUpdateListener/jnew_1 this this))
    (JR/fset this :mOnPreparedListener (AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnPreparedListener/jnew_1 this this))
    (JR/fset this :mOnErrorListener (AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnErrorListener/jnew_1 this this))
    (JR/fset this :mOnCompletionListener (AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnCompletionListener/jnew_1 this this))
  this)

    
(defn jinit_1 [this p_androidMediaPlayerWrapper]
  (let [ l_androidMediaPlayerWrapper (volatile! p_androidMediaPlayerWrapper) l_mediaPlayer (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/fset this :androidMediaPlayerWrapper @l_androidMediaPlayerWrapper)
            (vreset! l_mediaPlayer (JR/invoke @l_androidMediaPlayerWrapper :jm_getMediaPlayer_0))
            (JR/invoke @l_mediaPlayer :jm_setOnCompletionListener_1 (JR/fget this :mOnCompletionListener))
            (JR/invoke @l_mediaPlayer :jm_setOnBufferingUpdateListener_1 (JR/fget this :mOnBufferingUpdateListener))
            (JR/invoke @l_mediaPlayer :jm_setOnPreparedListener_1 (JR/fget this :mOnPreparedListener))
            (JR/invoke @l_mediaPlayer :jm_setOnErrorListener_1 (JR/fget this :mOnErrorListener)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)) :else (throw jt))))))
  this)

(defn jnew_1 [p_androidMediaPlayerWrapper ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener)] (jinit_1 o p_androidMediaPlayerWrapper) o))


(ns AndroidMediaPlayerWrapperListener_MediaPlayerOnBufferingUpdateListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_MediaPlayerOnBufferingUpdateListener nil '[OnBufferingUpdateListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_MediaPlayerOnBufferingUpdateListener)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_onBufferingUpdate_2 [this p_mediaPlayer p_i]
  (let [ l_mediaPlayer (volatile! p_mediaPlayer) l_i (volatile! p_i)]
            nil))
(JR/signature 'AndroidMediaPlayerWrapperListener_MediaPlayerOnBufferingUpdateListener :jm_onBufferingUpdate_2 "Landroid/media/MediaPlayer;I" 'jm_onBufferingUpdate_2)


(ns AndroidMediaPlayerWrapperListener_MediaPlayerOnPreparedListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_MediaPlayerOnPreparedListener nil '[OnPreparedListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_MediaPlayerOnPreparedListener)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_onPrepared_1 [this p_mp]
  (let [ l_mp (volatile! p_mp)]
            nil))
(JR/signature 'AndroidMediaPlayerWrapperListener_MediaPlayerOnPreparedListener :jm_onPrepared_1 "Landroid/media/MediaPlayer;" 'jm_onPrepared_1)


(ns AndroidMediaPlayerWrapperListener_MediaPlayerOnErrorListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_MediaPlayerOnErrorListener nil '[OnErrorListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_MediaPlayerOnErrorListener)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_onError_3 [this p_mp p_what p_extra]
  (let [ l_mp (volatile! p_mp) l_what (volatile! p_what) l_extra (volatile! p_extra)]
            false))
(JR/signature 'AndroidMediaPlayerWrapperListener_MediaPlayerOnErrorListener :jm_onError_3 "Landroid/media/MediaPlayer;II" 'jm_onError_3)


(ns AndroidMediaPlayerWrapperListener_MediaPlayerOnCompletionListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_MediaPlayerOnCompletionListener nil '[OnCompletionListener])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_MediaPlayerOnCompletionListener)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_onCompletion_1 [this p_mp]
  (let [ l_mp (volatile! p_mp)]
            nil))
(JR/signature 'AndroidMediaPlayerWrapperListener_MediaPlayerOnCompletionListener :jm_onCompletion_1 "Landroid/media/MediaPlayer;" 'jm_onCompletion_1)


(ns AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnBufferingUpdateListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnBufferingUpdateListener 'AndroidMediaPlayerWrapperListener_MediaPlayerOnBufferingUpdateListener '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ON_BUFFERING_UPDATE nil)
  (JR/fdefault this :androidMediaPlayerWrapperListener nil)
        (JR/fset this :ON_BUFFERING_UPDATE "onBufferingUpdate()")
  this)

        
(defn jinit_1 [this p_androidMediaPlayerWrapperListener]
  (let [ l_androidMediaPlayerWrapperListener (volatile! p_androidMediaPlayerWrapperListener)]
    (AndroidMediaPlayerWrapperListener_MediaPlayerOnBufferingUpdateListener/jinit_0 this) (jinitfields this)
            (JR/fset this :androidMediaPlayerWrapperListener @l_androidMediaPlayerWrapperListener))
  this)

(defn jnew_1 [jouter p_androidMediaPlayerWrapperListener ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnBufferingUpdateListener)] (JR/fset o :jouter jouter) (jinit_1 o p_androidMediaPlayerWrapperListener) o))

        
(defn jm_onBufferingUpdate_2 [this p_mediaPlayer p_i]
  (let [ l_mediaPlayer (volatile! p_mediaPlayer) l_i (volatile! p_i) l_logUtil (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (JR/invoke @l_logUtil :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Update buffer: ") :jm_appendint_1 @l_i) :jm_append_1 "%")) this (JR/fget this :ON_BUFFERING_UPDATE))
            (JR/invoke (JR/fget (JR/fget this :androidMediaPlayerWrapperListener) :androidMediaPlayerWrapper) :jm_update_1 (JR/sget 'PlayerListener "DEVICE_UNAVAILABLE"))))
(JR/signature 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnBufferingUpdateListener :jm_onBufferingUpdate_2 "Landroid/media/MediaPlayer;I" 'jm_onBufferingUpdate_2)


(ns AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnPreparedListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnPreparedListener 'AndroidMediaPlayerWrapperListener_MediaPlayerOnPreparedListener '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ON_PREPARE nil)
  (JR/fdefault this :androidMediaPlayerWrapperListener nil)
        (JR/fset this :ON_PREPARE "onPrepare()")
  this)

        
(defn jinit_1 [this p_androidMediaPlayerWrapperListener]
  (let [ l_androidMediaPlayerWrapperListener (volatile! p_androidMediaPlayerWrapperListener)]
    (AndroidMediaPlayerWrapperListener_MediaPlayerOnPreparedListener/jinit_0 this) (jinitfields this)
            (JR/fset this :androidMediaPlayerWrapperListener @l_androidMediaPlayerWrapperListener))
  this)

(defn jnew_1 [jouter p_androidMediaPlayerWrapperListener ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnPreparedListener)] (JR/fset o :jouter jouter) (jinit_1 o p_androidMediaPlayerWrapperListener) o))

        
(defn jm_onPrepared_1 [this p_mp]
  (let [ l_mp (volatile! p_mp) l_logUtil (volatile! nil) l_commonStrings (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget this :ON_PREPARE))
            (JR/invoke (JR/fget (JR/fget this :androidMediaPlayerWrapperListener) :androidMediaPlayerWrapper) :jm_update_1 (JR/sget 'PlayerListener "DEVICE_AVAILABLE"))))
(JR/signature 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnPreparedListener :jm_onPrepared_1 "Landroid/media/MediaPlayer;" 'jm_onPrepared_1)


(ns AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnErrorListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnErrorListener 'AndroidMediaPlayerWrapperListener_MediaPlayerOnErrorListener '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ON_ERROR nil)
  (JR/fdefault this :androidMediaPlayerWrapperListener nil)
        (JR/fset this :ON_ERROR "onError()")
  this)

        
(defn jinit_1 [this p_androidMediaPlayerWrapperListener]
  (let [ l_androidMediaPlayerWrapperListener (volatile! p_androidMediaPlayerWrapperListener)]
    (AndroidMediaPlayerWrapperListener_MediaPlayerOnErrorListener/jinit_0 this) (jinitfields this)
            (JR/fset this :androidMediaPlayerWrapperListener @l_androidMediaPlayerWrapperListener))
  this)

(defn jnew_1 [jouter p_androidMediaPlayerWrapperListener ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnErrorListener)] (JR/fset o :jouter jouter) (jinit_1 o p_androidMediaPlayerWrapperListener) o))

        
(defn jm_onError_3 [this p_mp p_what p_extra]
  (let [ l_mp (volatile! p_mp) l_what (volatile! p_what) l_extra (volatile! p_extra) l_logUtil (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (JR/invoke @l_logUtil :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START_LABEL)) :jm_append_1 "What: ") :jm_appendint_1 @l_what) :jm_append_1 " Extra: ") :jm_appendint_1 @l_extra)) this (JR/fget this :ON_ERROR))
            (JR/invoke (JR/fget (JR/fget this :androidMediaPlayerWrapperListener) :androidMediaPlayerWrapper) :jm_update_1 (JR/sget 'PlayerListener "ERROR"))
            true))
(JR/signature 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnErrorListener :jm_onError_3 "Landroid/media/MediaPlayer;II" 'jm_onError_3)


(ns AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnCompletionListener (:require-macros [JR]))

(JR/register 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnCompletionListener 'AndroidMediaPlayerWrapperListener_MediaPlayerOnCompletionListener '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ON_COMPLETE nil)
  (JR/fdefault this :androidMediaPlayerWrapperListener nil)
        (JR/fset this :ON_COMPLETE "onComplete()")
  this)

        
(defn jinit_1 [this p_androidMediaPlayerWrapperListener]
  (let [ l_androidMediaPlayerWrapperListener (volatile! p_androidMediaPlayerWrapperListener)]
    (AndroidMediaPlayerWrapperListener_MediaPlayerOnCompletionListener/jinit_0 this) (jinitfields this)
            (JR/fset this :androidMediaPlayerWrapperListener @l_androidMediaPlayerWrapperListener))
  this)

(defn jnew_1 [jouter p_androidMediaPlayerWrapperListener ]
  (let [o (JR/alloc 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnCompletionListener)] (JR/fset o :jouter jouter) (jinit_1 o p_androidMediaPlayerWrapperListener) o))

        
(defn jm_onCompletion_1 [this p_mp]
  (let [ l_mp (volatile! p_mp) l_logUtil (volatile! nil) l_commonStrings (volatile! nil)]
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget this :ON_COMPLETE))
            (JR/invoke (JR/fget (JR/fget this :androidMediaPlayerWrapperListener) :androidMediaPlayerWrapper) :jm_update_1 (JR/sget 'PlayerListener "END_OF_MEDIA"))))
(JR/signature 'AndroidMediaPlayerWrapperListener_AndroidMediaPlayerOnCompletionListener :jm_onCompletion_1 "Landroid/media/MediaPlayer;" 'jm_onCompletion_1)



