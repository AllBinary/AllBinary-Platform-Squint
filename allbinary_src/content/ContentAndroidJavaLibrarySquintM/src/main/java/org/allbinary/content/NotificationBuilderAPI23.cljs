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

(ns NotificationBuilderAPI23 (:require-macros [JR]))

(JR/register 'NotificationBuilderAPI23 'NotificationBuilder '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (NotificationBuilder/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NotificationBuilderAPI23)] (jinit_0 o) o))

    
(defn jm_build_5 [this p_context p_command p_message p_integer p_pendingIntent]
  (let [ l_context (volatile! p_context) l_command (volatile! p_command) l_message (volatile! p_message) l_integer (volatile! p_integer) l_pendingIntent (volatile! p_pendingIntent) l_notification (volatile! nil)]
        (vreset! l_notification (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (Notification_Builder/jnew_1 @l_context) :jm_setSmallIcon_1 (JR/invoke @l_integer :jm_intValue_0)) :jm_setTicker_1 @l_message) :jm_setWhen_1 (java.lang.System/currentTimeMillis)) :jm_setContentTitle_1 (JR/invoke @l_command :jm_getLabel_0)) :jm_setContentText_1 @l_message) :jm_setContentIntent_1 @l_pendingIntent) :jm_build_0))
        @l_notification))
(JR/signature 'NotificationBuilderAPI23 :jm_build_5 "Landroid/content/Context;Ljavax/microedition/lcdui/Command;Ljava/lang/String;Ljava/lang/Integer;Landroid/app/PendingIntent;" 'jm_build_5)



