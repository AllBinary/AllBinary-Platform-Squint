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
;; package org.allbinary.globals

(ns UrlGlobalsData (:require-macros [JR]))

(JR/register 'UrlGlobalsData nil '[])

(def jsv_NAME (atom nil))
(def jsv_WEBAPPPATH (atom nil))
(def jsv_TESTINGMODE (atom nil))
(def jsv_TESTINGHTMLPATH (atom nil))
(def jsv_MAINPATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_WEBAPPPATH [] (JR/ensure-init jclinit-state jclinit) @jsv_WEBAPPPATH)
(defn jstatic_set_WEBAPPPATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WEBAPPPATH v))
(defn jstatic_TESTINGMODE [] (JR/ensure-init jclinit-state jclinit) @jsv_TESTINGMODE)
(defn jstatic_set_TESTINGMODE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TESTINGMODE v))
(defn jstatic_TESTINGHTMLPATH [] (JR/ensure-init jclinit-state jclinit) @jsv_TESTINGHTMLPATH)
(defn jstatic_set_TESTINGHTMLPATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TESTINGHTMLPATH v))
(defn jstatic_MAINPATH [] (JR/ensure-init jclinit-state jclinit) @jsv_MAINPATH)
(defn jstatic_set_MAINPATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAINPATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "URLGLOBALS_NAME")
    (reset! jsv_WEBAPPPATH "URLGLOBALS_WEBAPPPATH")
    (reset! jsv_TESTINGMODE "URLGLOBALS_TESTINGMODE")
    (reset! jsv_TESTINGHTMLPATH "URLGLOBALS_TESTINGHTMLPATH")
    (reset! jsv_MAINPATH "URLGLOBALS_MAINPATH")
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
  (let [o (JR/alloc 'UrlGlobalsData)] (jinit_0 o) o))



