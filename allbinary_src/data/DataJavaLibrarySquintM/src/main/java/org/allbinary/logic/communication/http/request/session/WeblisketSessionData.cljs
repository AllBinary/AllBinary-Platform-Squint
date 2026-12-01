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
;; package org.allbinary.logic.communication.http.request.session

(ns WeblisketSessionData (:require-macros [JR]))

(JR/register 'WeblisketSessionData nil '[])

(def jsv_INVALIDATESESSION (atom nil))
(def jsv_ATTEMPTS (atom nil))
(def jsv_TIMEOUT (atom nil))
(def jsv_REMOVABLEUSERNAME (atom nil))
(def jsv_REMOVABLEPASSWORD (atom nil))
(def jsv_REMOVABLENEWPASSWORD (atom nil))
(def jsv_REMOVABLEREENTERNEWPASSWORD (atom nil))
(def jsv_AUTHENTICATED (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_INVALIDATESESSION [] (JR/ensure-init jclinit-state jclinit) @jsv_INVALIDATESESSION)
(defn jstatic_set_INVALIDATESESSION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INVALIDATESESSION v))
(defn jstatic_ATTEMPTS [] (JR/ensure-init jclinit-state jclinit) @jsv_ATTEMPTS)
(defn jstatic_set_ATTEMPTS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ATTEMPTS v))
(defn jstatic_TIMEOUT [] (JR/ensure-init jclinit-state jclinit) @jsv_TIMEOUT)
(defn jstatic_set_TIMEOUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TIMEOUT v))
(defn jstatic_REMOVABLEUSERNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_REMOVABLEUSERNAME)
(defn jstatic_set_REMOVABLEUSERNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REMOVABLEUSERNAME v))
(defn jstatic_REMOVABLEPASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_REMOVABLEPASSWORD)
(defn jstatic_set_REMOVABLEPASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REMOVABLEPASSWORD v))
(defn jstatic_REMOVABLENEWPASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_REMOVABLENEWPASSWORD)
(defn jstatic_set_REMOVABLENEWPASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REMOVABLENEWPASSWORD v))
(defn jstatic_REMOVABLEREENTERNEWPASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_REMOVABLEREENTERNEWPASSWORD)
(defn jstatic_set_REMOVABLEREENTERNEWPASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REMOVABLEREENTERNEWPASSWORD v))
(defn jstatic_AUTHENTICATED [] (JR/ensure-init jclinit-state jclinit) @jsv_AUTHENTICATED)
(defn jstatic_set_AUTHENTICATED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_AUTHENTICATED v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_INVALIDATESESSION "SESSION_INVALIDATE_SESSION")
    (reset! jsv_ATTEMPTS "SESSION_ATTEMPTS")
    (reset! jsv_TIMEOUT "SESSION_TIMEOUT")
    (reset! jsv_REMOVABLEUSERNAME "SESSION_REMOVABLE_USER_NAME")
    (reset! jsv_REMOVABLEPASSWORD "SESSION_REMOVABLE_PASSWORD")
    (reset! jsv_REMOVABLENEWPASSWORD "SESSION_REMOVABLE_NEW_PASSWORD")
    (reset! jsv_REMOVABLEREENTERNEWPASSWORD "SESSION_REMOVABLE_REENTER_NEW_PASSWORD")
    (reset! jsv_AUTHENTICATED "SESSION_AUTHENTICATED")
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
  (let [o (JR/alloc 'WeblisketSessionData)] (jinit_0 o) o))



