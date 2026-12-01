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
;; package org.allbinary.logic.communication.http

(ns AcceptableResponseFactory (:require-macros [JR]))

(JR/register 'AcceptableResponseFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AcceptableResponseFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :HTML nil)
  (JR/fdefault this :WML nil)
  (JR/fdefault this :VXML nil)
    (JR/fset this :HTML (AcceptableResponse/jnew_3 "text/html" "html" 0))
    (JR/fset this :WML (AcceptableResponse/jnew_3 "text/wml" "wml" 1))
    (JR/fset this :VXML (AcceptableResponse/jnew_3 "text/vxml" "vxml" 2))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AcceptableResponseFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AcceptableResponseFactory/jstatic_instance)))



