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
;; package org.allbinary.time

;;ActualPlatform
(ns TimeStampUtil (:require-macros [JR]))

(JR/register 'TimeStampUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TimeStampUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :simpleDataFormat nil)
    (JR/fset this :simpleDataFormat (JR/jvm-new java.text.SimpleDateFormat "yyyy-MM-dd HH:mm:ss.SSS"))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TimeStampUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TimeStampUtil)] (jinit_0 o) o))

    
(defn jm_getAsString_0 [this]
  (let [ l_calendar (volatile! nil) l_date (volatile! nil)]
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_date (JR/invoke @l_calendar :jm_getTime_0))
        (JR/invoke (JR/fget this :simpleDataFormat) :jm_format_1 @l_date)))



