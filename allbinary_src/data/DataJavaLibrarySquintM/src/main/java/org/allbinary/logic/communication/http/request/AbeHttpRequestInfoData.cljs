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

(ns AbeHttpRequestInfoData (:require-macros [JR]))

(JR/register 'AbeHttpRequestInfoData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbeHttpRequestInfoData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :HTTP_USER_AGENT nil)
  (JR/fdefault this :REMOTE_ADDRESS nil)
  (JR/fdefault this :REMOTE_HOST nil)
  (JR/fdefault this :REMOTE_HOST_BY_ADDRESS nil)
  (JR/fdefault this :REMOTE_PORT nil)
  (JR/fdefault this :REQUEST_FILE_PATH nil)
    (JR/fset this :HTTP_USER_AGENT "HTTP_USER_AGENT")
    (JR/fset this :REMOTE_ADDRESS "REMOTE_ADDRESS")
    (JR/fset this :REMOTE_HOST "REMOTE_HOST")
    (JR/fset this :REMOTE_HOST_BY_ADDRESS "REMOTE_HOST_BY_ADDRESS")
    (JR/fset this :REMOTE_PORT "REMOTE_PORT")
    (JR/fset this :REQUEST_FILE_PATH "REQUEST_FILE_PATH")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbeHttpRequestInfoData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbeHttpRequestInfoData)] (jinit_0 o) o))



