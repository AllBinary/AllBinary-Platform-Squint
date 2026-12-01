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
;; package org.allbinary.graphics

(ns ScreenEmptyListener (:require-macros [JR]))

(JR/register 'ScreenEmptyListener nil '[ScreenListenerInterface])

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
  (let [o (JR/alloc 'ScreenEmptyListener)] (jinit_0 o) o))

    
(defn jm_onFullScreen_1 [this p_isFullScreen]
  (let [ l_isFullScreen (volatile! p_isFullScreen)]
        nil))
(JR/signature 'ScreenEmptyListener :jm_onFullScreen_1 "Z" 'jm_onFullScreen_1)

    
(defn jm_onFullScreenDisplay_0 [this]
  (let []
        nil))



