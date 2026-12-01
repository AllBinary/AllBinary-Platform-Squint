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
  (JR/fdefault this :notificationManager nil)
    (JR/fset this :notificationManager (JR/invoke (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0) :jm_getSystemService_1 (JR/sget 'Context "NOTIFICATION_SERVICE")))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NotificationUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (NotificationUtil/jstatic_SINGLETON)))

    
(defn jm_notify_3 [this p_command p_resource p_message]
  (let [ l_command (volatile! p_command) l_resource (volatile! p_resource) l_message (volatile! p_message) l_context (volatile! nil) l_intent (volatile! nil) l_integer (volatile! nil) l_notification (volatile! nil) l_pendingIntent (volatile! nil)]
        (vreset! l_context (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0))
        (vreset! l_intent (JR/invoke (JR/scall 'CommandUriAction :jm_getInstance_0) :jm_getIntent_1 @l_command))
        (vreset! l_integer (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getResourceId_1 @l_resource))
        (vreset! l_notification (Notification/jnew_3 (JR/invoke @l_integer :jm_intValue_0) @l_message (java.lang.System/currentTimeMillis)))
        (vreset! l_pendingIntent (JR/scall 'PendingIntent :jm_getActivity_4 @l_context 0 @l_intent 0))
        (JR/invoke @l_notification :jm_setLatestEventInfo_4 @l_context (JR/invoke @l_command :jm_getLabel_0) @l_message @l_pendingIntent)
        (JR/invoke (JR/fget this :notificationManager) :jm_notify_2 (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_hashCode_1 @l_command) @l_notification)))
(JR/signature 'NotificationUtil :jm_notify_3 "Ljavax/microedition/lcdui/Command;Ljava/lang/String;Ljava/lang/String;" 'jm_notify_3)



