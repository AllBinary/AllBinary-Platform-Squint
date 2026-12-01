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
;; package org.allbinary.logic.java.number

(ns LongData (:require-macros [JR]))

(JR/register 'LongData nil '[])

(def jsv_MAX_LONG_LENGTH (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAX_LONG_LENGTH [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX_LONG_LENGTH)
(defn jstatic_set_MAX_LONG_LENGTH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX_LONG_LENGTH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAX_LONG_LENGTH (JR/slength (JR/to-string-of (long java.lang.Long/MAX_VALUE))))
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
  (let [o (JR/alloc 'LongData)] (jinit_0 o) o))



