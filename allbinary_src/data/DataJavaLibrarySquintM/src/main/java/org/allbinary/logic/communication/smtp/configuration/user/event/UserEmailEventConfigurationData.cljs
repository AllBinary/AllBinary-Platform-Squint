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
;; package org.allbinary.logic.communication.smtp.configuration.user.event

(ns UserEmailEventConfigurationData (:require-macros [JR]))

(JR/register 'UserEmailEventConfigurationData nil '[])

(def jsv_NAME (atom nil))
(def jsv_LISTENER_CLASSPATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_LISTENER_CLASSPATH [] (JR/ensure-init jclinit-state jclinit) @jsv_LISTENER_CLASSPATH)
(defn jstatic_set_LISTENER_CLASSPATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LISTENER_CLASSPATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "EMAIL_EVENT_CONFIGURATION_NAME")
    (reset! jsv_LISTENER_CLASSPATH "EMAIL_EVENT_CONFIGURATION_LISTENER_CLASSPATH")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserEmailEventConfigurationData)] (jinit_0 o) o))



