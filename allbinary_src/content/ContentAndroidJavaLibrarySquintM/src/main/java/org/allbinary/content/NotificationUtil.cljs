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
;; package org.allbinary.content

(ns NotificationUtil (:require-macros [JR]))

(JR/register 'NotificationUtil nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (NotificationUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :notificationManager nil)
  (JR/fdefault this :notificationBuilder nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :notificationManager (JR/invoke (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0) :jm_getSystemService_1 (JR/sget 'Context "NOTIFICATION_SERVICE")))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (NotificationUtil/jstatic_SINGLETON)))

    
(defn jinit_0 [this]
  (let [ l_SDK_VERSION (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_SDK_VERSION (JR/invoke (JR/scall 'AndroidInfoFactory :jm_getInstance_0) :jm_getVersion_0))
        (if (> @l_SDK_VERSION 22)
            (do
            (JR/fset this :notificationBuilder (NotificationBuilderAPI23/jnew_0)))
            (do
            (JR/fset this :notificationBuilder (JR/sget 'NotificationBuilder "NULL_NOTIFICATION_BUILDER")))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NotificationUtil)] (jinit_0 o) o))

    
(defn jm_notify_3 [this p_command p_resource p_message]
  (let [ l_command (volatile! p_command) l_resource (volatile! p_resource) l_message (volatile! p_message) l_context (volatile! nil) l_intent (volatile! nil) l_integer (volatile! nil) l_FLAG_IMMUTABLE (volatile! nil) l_SDK_VERSION (volatile! nil) l_pendingIntent (volatile! nil) l_commonStrings (volatile! nil)](JR/method
        (vreset! l_context (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0))
        (vreset! l_intent (JR/invoke (JR/scall 'CommandUriAction :jm_getInstance_0) :jm_getIntent_1 @l_command))
        (vreset! l_integer (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getResourceId_1 @l_resource))
        (vreset! l_FLAG_IMMUTABLE (JR/ishl 1 26))
        (vreset! l_SDK_VERSION (JR/invoke (JR/scall 'AndroidInfoFactory :jm_getInstance_0) :jm_getVersion_0))
        (vreset! l_pendingIntent (JR/scall 'PendingIntent :jm_getActivity_4 @l_context 0 @l_intent (if (> @l_SDK_VERSION 22) @l_FLAG_IMMUTABLE 0)))
        (if (nil? (JR/fget this :notificationBuilder))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :NOT_IMPLEMENTED))
            (JR/jreturn)))
        (JR/invoke (JR/fget this :notificationBuilder) :jm_build_5 @l_context @l_command @l_message @l_integer @l_pendingIntent))))
(JR/signature 'NotificationUtil :jm_notify_3 "Ljavax/microedition/lcdui/Command;Ljava/lang/String;Ljava/lang/String;" 'jm_notify_3)



