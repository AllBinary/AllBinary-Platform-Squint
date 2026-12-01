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
;; package org.allbinary.logic.communication.sql

(ns AbSqlData (:require-macros [JR]))

(JR/register 'AbSqlData nil '[])

(def jsv_ANYSINGLECHARACTERMATCH (atom nil))
(def jsv_ANYMULTICHARACTERMATCH (atom nil))
(def jsv_MAXNUM (atom 0))
(def jsv_MINSTRING (atom 0))
(def jsv_MAXSTRING (atom 0))
(def jsv_MAXBLOB (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ANYSINGLECHARACTERMATCH [] (JR/ensure-init jclinit-state jclinit) @jsv_ANYSINGLECHARACTERMATCH)
(defn jstatic_set_ANYSINGLECHARACTERMATCH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ANYSINGLECHARACTERMATCH v))
(defn jstatic_ANYMULTICHARACTERMATCH [] (JR/ensure-init jclinit-state jclinit) @jsv_ANYMULTICHARACTERMATCH)
(defn jstatic_set_ANYMULTICHARACTERMATCH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ANYMULTICHARACTERMATCH v))
(defn jstatic_MAXNUM [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXNUM)
(defn jstatic_set_MAXNUM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXNUM v))
(defn jstatic_MINSTRING [] (JR/ensure-init jclinit-state jclinit) @jsv_MINSTRING)
(defn jstatic_set_MINSTRING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MINSTRING v))
(defn jstatic_MAXSTRING [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXSTRING)
(defn jstatic_set_MAXSTRING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXSTRING v))
(defn jstatic_MAXBLOB [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXBLOB)
(defn jstatic_set_MAXBLOB [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXBLOB v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ANYSINGLECHARACTERMATCH "_")
    (reset! jsv_ANYMULTICHARACTERMATCH "%")
    (reset! jsv_MAXNUM 19)
    (reset! jsv_MINSTRING 1)
    (reset! jsv_MAXSTRING 255)
    (reset! jsv_MAXBLOB 32000)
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
  (let [o (JR/alloc 'AbSqlData)] (jinit_0 o) o))



