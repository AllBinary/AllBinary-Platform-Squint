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
;; package org.allbinary.business.user.modules.configuration

(ns UserConfigurationData (:require-macros [JR]))

(JR/register 'UserConfigurationData nil '[])

(def jsv_NAME (atom nil))
(def jsv_UNCRYPTED_EXTENSION (atom nil))
(def jsv_ENCRYPTED_EXTENSION (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_UNCRYPTED_EXTENSION [] (JR/ensure-init jclinit-state jclinit) @jsv_UNCRYPTED_EXTENSION)
(defn jstatic_set_UNCRYPTED_EXTENSION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_UNCRYPTED_EXTENSION v))
(defn jstatic_ENCRYPTED_EXTENSION [] (JR/ensure-init jclinit-state jclinit) @jsv_ENCRYPTED_EXTENSION)
(defn jstatic_set_ENCRYPTED_EXTENSION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ENCRYPTED_EXTENSION v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "USER_CONFIGURATION_NAME")
    (reset! jsv_UNCRYPTED_EXTENSION (JR/fget (JR/scall 'CommonDataFileStrings :jm_getInstance_0) :UNCRYPTED_EXTENSION))
    (reset! jsv_ENCRYPTED_EXTENSION (JR/fget (JR/scall 'CommonDataFileStrings :jm_getInstance_0) :ENCRYPTED_EXTENSION))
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
  (let [o (JR/alloc 'UserConfigurationData)] (jinit_0 o) o))



