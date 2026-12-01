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
;; package org.allbinary.android.view

(ns AllBinaryRenderer (:require-macros [JR]))

(JR/register 'AllBinaryRenderer nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AllBinaryRenderer/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AllBinaryRenderer)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AllBinaryRenderer/jstatic_instance)))

    
(defn jm_setRunnable_1 [this p_runnable]
  (let [ l_runnable (volatile! p_runnable)]
        nil))
(JR/signature 'AllBinaryRenderer :jm_setRunnable_1 "Ljava/lang/Runnable;" 'jm_setRunnable_1)

    
(defn jm_clearRunnable_0 [this]
  (let []
        nil))



