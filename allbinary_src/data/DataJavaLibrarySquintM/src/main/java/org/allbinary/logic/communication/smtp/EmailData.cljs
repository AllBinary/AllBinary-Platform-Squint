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
;; package org.allbinary.logic.communication.smtp

(ns EmailData (:require-macros [JR]))

(JR/register 'EmailData nil '[])

(def jsv_SERVER (atom nil))
(def jsv_NAME (atom nil))
(def jsv_FROM (atom nil))
(def jsv_TO (atom nil))
(def jsv_CC (atom nil))
(def jsv_BCC (atom nil))
(def jsv_SUBJECT (atom nil))
(def jsv_CONTENT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SERVER [] (JR/ensure-init jclinit-state jclinit) @jsv_SERVER)
(defn jstatic_set_SERVER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SERVER v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_FROM [] (JR/ensure-init jclinit-state jclinit) @jsv_FROM)
(defn jstatic_set_FROM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FROM v))
(defn jstatic_TO [] (JR/ensure-init jclinit-state jclinit) @jsv_TO)
(defn jstatic_set_TO [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TO v))
(defn jstatic_CC [] (JR/ensure-init jclinit-state jclinit) @jsv_CC)
(defn jstatic_set_CC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CC v))
(defn jstatic_BCC [] (JR/ensure-init jclinit-state jclinit) @jsv_BCC)
(defn jstatic_set_BCC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BCC v))
(defn jstatic_SUBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_SUBJECT)
(defn jstatic_set_SUBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SUBJECT v))
(defn jstatic_CONTENT [] (JR/ensure-init jclinit-state jclinit) @jsv_CONTENT)
(defn jstatic_set_CONTENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CONTENT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SERVER "EMAIL_SERVER")
    (reset! jsv_NAME "EMAIL_NAME")
    (reset! jsv_FROM "EMAIL_FROM")
    (reset! jsv_TO "EMAIL_TO")
    (reset! jsv_CC "EMAIL_CC")
    (reset! jsv_BCC "EMAIL_BCC")
    (reset! jsv_SUBJECT "EMAIL_SUBJECT")
    (reset! jsv_CONTENT "EMAIL_CONTENT")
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
  (let [o (JR/alloc 'EmailData)] (jinit_0 o) o))



