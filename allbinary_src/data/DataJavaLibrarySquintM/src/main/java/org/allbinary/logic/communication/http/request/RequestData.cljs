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
;; package org.allbinary.logic.communication.http.request

(ns RequestData (:require-macros [JR]))

(JR/register 'RequestData nil '[])

(def jsv_REQUEST (atom nil))
(def jsv_PARAMETER (atom nil))
(def jsv_VIEWS (atom nil))
(def jsv_VISITORS (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_REQUEST [] (JR/ensure-init jclinit-state jclinit) @jsv_REQUEST)
(defn jstatic_set_REQUEST [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REQUEST v))
(defn jstatic_PARAMETER [] (JR/ensure-init jclinit-state jclinit) @jsv_PARAMETER)
(defn jstatic_set_PARAMETER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PARAMETER v))
(defn jstatic_VIEWS [] (JR/ensure-init jclinit-state jclinit) @jsv_VIEWS)
(defn jstatic_set_VIEWS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VIEWS v))
(defn jstatic_VISITORS [] (JR/ensure-init jclinit-state jclinit) @jsv_VISITORS)
(defn jstatic_set_VISITORS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VISITORS v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_REQUEST "REQUESTDATA_REQUEST")
    (reset! jsv_PARAMETER "REQUESTDATA_PARAMETER")
    (reset! jsv_VIEWS "REQUESTDATA_VIEWS")
    (reset! jsv_VISITORS "REQUESTDATA_VISITORS")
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
  (let [o (JR/alloc 'RequestData)] (jinit_0 o) o))



