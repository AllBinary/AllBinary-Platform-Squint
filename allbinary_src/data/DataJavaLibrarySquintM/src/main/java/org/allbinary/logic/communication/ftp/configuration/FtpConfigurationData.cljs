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
;; package org.allbinary.logic.communication.ftp.configuration

(ns FtpConfigurationData (:require-macros [JR]))

(JR/register 'FtpConfigurationData nil '[])

(def jsv_NAME (atom nil))
(def jsv_SERVER (atom nil))
(def jsv_PATH (atom nil))
(def jsv_USERNAME (atom nil))
(def jsv_PASSWORD (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_SERVER [] (JR/ensure-init jclinit-state jclinit) @jsv_SERVER)
(defn jstatic_set_SERVER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SERVER v))
(defn jstatic_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_PATH)
(defn jstatic_set_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PATH v))
(defn jstatic_USERNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_USERNAME)
(defn jstatic_set_USERNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_USERNAME v))
(defn jstatic_PASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_PASSWORD)
(defn jstatic_set_PASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PASSWORD v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "FTP_NAME")
    (reset! jsv_SERVER "FTP_SERVER")
    (reset! jsv_PATH "FTP_PATH")
    (reset! jsv_USERNAME "FTP_USERNAME")
    (reset! jsv_PASSWORD "FTP_PASSWORD")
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
  (let [o (JR/alloc 'FtpConfigurationData)] (jinit_0 o) o))



