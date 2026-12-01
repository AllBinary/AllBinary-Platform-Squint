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

(ns ActivityFractureInputUtilFactory (:require-macros [JR]))

(JR/register 'ActivityFractureInputUtilFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ActivityFractureInputUtilFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil l_SDK_VERSION (volatile! nil)]
        (vreset! l_SDK_VERSION (JR/invoke (JR/scall 'AndroidInfoFactory :jm_getInstance_0) :jm_getVersion_0))
        (if (<= @l_SDK_VERSION 4)
            (do
            (JR/scall 'ActivityFractureUtilAPI1 :jm_getInstance_0))
            (if (<= @l_SDK_VERSION 15)
            (do
            (JR/scall 'ActivityFractureUtilAPI5 :jm_getInstance_0))
            (if (<= @l_SDK_VERSION 16)
            (do
            (JR/scall 'ActivityFractureUtilAPI16 :jm_getInstance_0))
            (do
            (JR/scall 'ActivityFractureUtilAPI19 :jm_getInstance_0)))))))



