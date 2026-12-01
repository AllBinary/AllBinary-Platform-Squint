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
;; package org.allbinary.graphics.displayable.screen

(ns ScreenRepaintUtil (:require-macros [JR]))

(JR/register 'ScreenRepaintUtil nil '[])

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
  (let [o (JR/alloc 'ScreenRepaintUtil)] (jinit_0 o) o))

    
(defn jm_repaint_1 [p_displayable]
  (let [this nil l_displayable (volatile! p_displayable) l_canvas (volatile! nil)]
        (vreset! l_canvas @l_displayable)
        (JR/invoke @l_canvas :jm_repaint_0)))



