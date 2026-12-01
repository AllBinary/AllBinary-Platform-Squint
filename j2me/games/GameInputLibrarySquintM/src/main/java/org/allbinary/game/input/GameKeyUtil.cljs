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
;; package org.allbinary.game.input

(ns GameKeyUtil (:require-macros [JR]))

(JR/register 'GameKeyUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GameKeyUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GameKeyUtil)] (jinit_0 o) o))

    
(defn jm_isDirectionKey_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (if (or (or (or (== @l_key (JR/sget 'Canvas "UP")) (== @l_key (JR/sget 'Canvas "DOWN"))) (== @l_key (JR/sget 'Canvas "LEFT"))) (== @l_key (JR/sget 'Canvas "RIGHT")))
            (do
            true)
            (do
            false))))
(JR/signature 'GameKeyUtil :jm_isDirectionKey_1 "I" 'jm_isDirectionKey_1)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GameKeyUtil/jstatic_instance)))



