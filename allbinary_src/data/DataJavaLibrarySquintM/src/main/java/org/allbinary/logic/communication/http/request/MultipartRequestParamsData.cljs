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

(ns MultipartRequestParamsData (:require-macros [JR]))

(JR/register 'MultipartRequestParamsData nil '[])

(def jsv_HASHMAP (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_HASHMAP [] (JR/ensure-init jclinit-state jclinit) @jsv_HASHMAP)
(defn jstatic_set_HASHMAP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_HASHMAP v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_HASHMAP "MULTIPART_REQUEST_HASHMAP")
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
  (let [o (JR/alloc 'MultipartRequestParamsData)] (jinit_0 o) o))



