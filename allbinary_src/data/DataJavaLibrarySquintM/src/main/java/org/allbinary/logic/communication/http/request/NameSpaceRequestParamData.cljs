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
;; package org.allbinary.logic.communication.http.request

(ns NameSpaceRequestParamData (:require-macros [JR]))

(JR/register 'NameSpaceRequestParamData nil '[])

(def jsv_NAME (atom nil))
(def jsv_VALUE (atom nil))
(def jsv_PROPERTIES (atom nil))
(def jsv_SEP (atom nil))
(def jsv_PROPERTIESSEPARATOR (atom nil))
(def jsv_DOCUMENT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_VALUE [] (JR/ensure-init jclinit-state jclinit) @jsv_VALUE)
(defn jstatic_set_VALUE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALUE v))
(defn jstatic_PROPERTIES [] (JR/ensure-init jclinit-state jclinit) @jsv_PROPERTIES)
(defn jstatic_set_PROPERTIES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROPERTIES v))
(defn jstatic_SEP [] (JR/ensure-init jclinit-state jclinit) @jsv_SEP)
(defn jstatic_set_SEP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SEP v))
(defn jstatic_PROPERTIESSEPARATOR [] (JR/ensure-init jclinit-state jclinit) @jsv_PROPERTIESSEPARATOR)
(defn jstatic_set_PROPERTIESSEPARATOR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROPERTIESSEPARATOR v))
(defn jstatic_DOCUMENT [] (JR/ensure-init jclinit-state jclinit) @jsv_DOCUMENT)
(defn jstatic_set_DOCUMENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DOCUMENT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "NAMESPACE_REQUESTDATA_NAME")
    (reset! jsv_VALUE "INPUT_VALUE")
    (reset! jsv_PROPERTIES "_PROPERTIES_")
    (reset! jsv_SEP "_DOT_")
    (reset! jsv_PROPERTIESSEPARATOR "_PROPDOT_")
    (reset! jsv_DOCUMENT "NAMESPACE_REQUESTDATA_DOCUMENT")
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
  (let [o (JR/alloc 'NameSpaceRequestParamData)] (jinit_0 o) o))



