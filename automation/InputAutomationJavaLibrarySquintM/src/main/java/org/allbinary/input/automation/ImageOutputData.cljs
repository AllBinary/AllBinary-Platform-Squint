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
;; package org.allbinary.input.automation

(ns ImageOutputData (:require-macros [JR]))

(JR/register 'ImageOutputData nil '[])

(def jsv_SAVE_PATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SAVE_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_SAVE_PATH)
(defn jstatic_set_SAVE_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SAVE_PATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SAVE_PATH (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (java.lang.System/getProperty "user.dir")) :jm_appendchar_1 (JR/fget (JR/scall 'FilePathData :jm_getInstance_0) :SEPARATORCHAR)) :jm_append_1 "saves") :jm_appendchar_1 (JR/fget (JR/scall 'FilePathData :jm_getInstance_0) :SEPARATORCHAR))))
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
  (let [o (JR/alloc 'ImageOutputData)] (jinit_0 o) o))



