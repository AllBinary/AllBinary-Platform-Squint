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

(ns NotificationBuilder (:require-macros [JR]))

(JR/register 'NotificationBuilder nil '[])

(def jsv_NULL_NOTIFICATION_BUILDER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_NOTIFICATION_BUILDER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_NOTIFICATION_BUILDER)
(defn jstatic_set_NULL_NOTIFICATION_BUILDER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_NOTIFICATION_BUILDER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_NOTIFICATION_BUILDER (NotificationBuilder/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NotificationBuilder)] (jinit_0 o) o))

    
(defn jm_build_5 [this p_context p_command p_message p_integer p_pendingIntent]
  (let [ l_context (volatile! p_context) l_command (volatile! p_command) l_message (volatile! p_message) l_integer (volatile! p_integer) l_pendingIntent (volatile! p_pendingIntent)]
        (JR/sget 'NullParcelable "NULL_PARCELABLE")))
(JR/signature 'NotificationBuilder :jm_build_5 "Landroid/content/Context;Ljavax/microedition/lcdui/Command;Ljava/lang/String;Ljava/lang/Integer;Landroid/app/PendingIntent;" 'jm_build_5)



