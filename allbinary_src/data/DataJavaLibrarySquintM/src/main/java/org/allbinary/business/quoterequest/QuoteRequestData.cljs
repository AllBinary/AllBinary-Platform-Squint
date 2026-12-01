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
;; package org.allbinary.business.quoterequest

(ns QuoteRequestData (:require-macros [JR]))

(JR/register 'QuoteRequestData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (QuoteRequestData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ID nil)
  (JR/fdefault this :PROJECT_INFO nil)
  (JR/fdefault this :CUSTOMER_COMMENTS nil)
  (JR/fdefault this :BUDGET nil)
  (JR/fdefault this :TIMEFRAME nil)
  (JR/fdefault this :COMMENTS nil)
    (JR/fset this :ID "QUOTEREQUEST_ID")
    (JR/fset this :PROJECT_INFO "QUOTEREQUEST_PROJECT_INFO")
    (JR/fset this :CUSTOMER_COMMENTS "QUOTEREQUEST_CUSTOMER_COMMENTS")
    (JR/fset this :BUDGET "QUOTEREQUEST_BUDGET")
    (JR/fset this :TIMEFRAME "QUOTEREQUEST_TIMEFRAME")
    (JR/fset this :COMMENTS "QUOTEREQUEST_COMMENTS")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (QuoteRequestData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'QuoteRequestData)] (jinit_0 o) o))



