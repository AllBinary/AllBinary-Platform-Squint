;;
;; AllBinary Open License Version 1
;; Copyright (c) 2009 AllBinary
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
;; package org.allbinary.android.input.motion

(ns MotionEventProcessor (:require-macros [JR]))

(JR/register 'MotionEventProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'MotionEventProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_motionEvent]
  (let [ l_motionEvent (volatile! p_motionEvent)]
        nil))
(JR/signature 'MotionEventProcessor :jm_process_1 "Landroid/view/MotionEvent;" 'jm_process_1)



