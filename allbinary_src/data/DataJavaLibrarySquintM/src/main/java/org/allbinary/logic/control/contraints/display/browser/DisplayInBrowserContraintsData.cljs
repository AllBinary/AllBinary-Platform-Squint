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
;; package org.allbinary.logic.control.contraints.display.browser

(ns DisplayInBrowserContraintsData (:require-macros [JR]))

(JR/register 'DisplayInBrowserContraintsData nil '[])

(def jsv_NAME (atom nil))
(def jsv_FRAMEABLE (atom nil))
(def jsv_MOUNTABLE (atom nil))
(def jsv_QUICKFRAMEABLE (atom nil))
(def jsv_MOUNTABLELINK (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_FRAMEABLE [] (JR/ensure-init jclinit-state jclinit) @jsv_FRAMEABLE)
(defn jstatic_set_FRAMEABLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FRAMEABLE v))
(defn jstatic_MOUNTABLE [] (JR/ensure-init jclinit-state jclinit) @jsv_MOUNTABLE)
(defn jstatic_set_MOUNTABLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOUNTABLE v))
(defn jstatic_QUICKFRAMEABLE [] (JR/ensure-init jclinit-state jclinit) @jsv_QUICKFRAMEABLE)
(defn jstatic_set_QUICKFRAMEABLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_QUICKFRAMEABLE v))
(defn jstatic_MOUNTABLELINK [] (JR/ensure-init jclinit-state jclinit) @jsv_MOUNTABLELINK)
(defn jstatic_set_MOUNTABLELINK [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOUNTABLELINK v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "DISPLAYBROWSERCONSTRAINTS_NAME")
    (reset! jsv_FRAMEABLE "DISPLAYBROWSERCONSTRAINTS_FRAMEABLE")
    (reset! jsv_MOUNTABLE "DISPLAYBROWSERCONSTRAINTS_MOUNTABLE")
    (reset! jsv_QUICKFRAMEABLE "DISPLAYBROWSERCONSTRAINTS_QUICKFRAMEABLE")
    (reset! jsv_MOUNTABLELINK "DISPLAYBROWSERCONSTRAINTS_MOUNTABLELINK")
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
  (let [o (JR/alloc 'DisplayInBrowserContraintsData)] (jinit_0 o) o))



