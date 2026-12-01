;; Generated Code Do Not Modify
;; package org.allbinary.game.input

(ns ActivityFractureControllerUtilFactory (:require-macros [JR]))

(JR/register 'ActivityFractureControllerUtilFactory nil '[])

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
  (let [o (JR/alloc 'ActivityFractureControllerUtilFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil l_SDK_VERSION (volatile! nil)]
        (vreset! l_SDK_VERSION (JR/invoke (JR/scall 'AndroidInfoFactory :jm_getInstance_0) :jm_getVersion_0))
        (if (<= @l_SDK_VERSION 8)
            (do
            (JR/scall 'AndroidAPI1KeyFactory :jm_getInstance_0))
            (if (<= @l_SDK_VERSION 11)
            (do
            (JR/scall 'AndroidAPI9KeyFactory :jm_getInstance_0))
            (do
            (JR/scall 'AndroidAPI12KeyFactory :jm_getAPI12Instance_0))))))



