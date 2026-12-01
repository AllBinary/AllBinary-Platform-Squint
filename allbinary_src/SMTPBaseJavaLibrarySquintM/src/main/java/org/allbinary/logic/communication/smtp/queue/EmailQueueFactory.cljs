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
;; package org.allbinary.logic.communication.smtp.queue

(ns EmailQueueFactory (:require-macros [JR]))

(JR/register 'EmailQueueFactory nil '[])

(def jsv_emailQueueInterface (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_emailQueueInterface [] (JR/ensure-init jclinit-state jclinit) @jsv_emailQueueInterface)
(defn jstatic_set_emailQueueInterface [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_emailQueueInterface v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_emailQueueInterface (JR/scall 'BasicEmailQueue :jm_getInstance_0))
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
  (let [o (JR/alloc 'EmailQueueFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (EmailQueueFactory/jstatic_emailQueueInterface)))



