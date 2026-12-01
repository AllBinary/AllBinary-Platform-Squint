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
;; package org.allbinary.business.user.address

(ns StreetAddressData (:require-macros [JR]))

(JR/register 'StreetAddressData nil '[])

(def jsv_MAX (atom 0))
(def jsv_MIN (atom 0))
(def jsv_FORM (atom nil))
(def jsv_STATES (atom nil))
(def jsv_NUMBEROFADDRESSES (atom nil))
(def jsv_ID (atom nil))
(def jsv_DEFAULT (atom nil))
(def jsv_ADDRESS (atom nil))
(def jsv_NAME (atom nil))
(def jsv_STREET (atom nil))
(def jsv_CITY (atom nil))
(def jsv_STATE (atom nil))
(def jsv_CODE (atom nil))
(def jsv_COUNTRY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAX [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX)
(defn jstatic_set_MAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX v))
(defn jstatic_MIN [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN)
(defn jstatic_set_MIN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN v))
(defn jstatic_FORM [] (JR/ensure-init jclinit-state jclinit) @jsv_FORM)
(defn jstatic_set_FORM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FORM v))
(defn jstatic_STATES [] (JR/ensure-init jclinit-state jclinit) @jsv_STATES)
(defn jstatic_set_STATES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STATES v))
(defn jstatic_NUMBEROFADDRESSES [] (JR/ensure-init jclinit-state jclinit) @jsv_NUMBEROFADDRESSES)
(defn jstatic_set_NUMBEROFADDRESSES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NUMBEROFADDRESSES v))
(defn jstatic_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_ID)
(defn jstatic_set_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ID v))
(defn jstatic_DEFAULT [] (JR/ensure-init jclinit-state jclinit) @jsv_DEFAULT)
(defn jstatic_set_DEFAULT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEFAULT v))
(defn jstatic_ADDRESS [] (JR/ensure-init jclinit-state jclinit) @jsv_ADDRESS)
(defn jstatic_set_ADDRESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADDRESS v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_STREET [] (JR/ensure-init jclinit-state jclinit) @jsv_STREET)
(defn jstatic_set_STREET [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STREET v))
(defn jstatic_CITY [] (JR/ensure-init jclinit-state jclinit) @jsv_CITY)
(defn jstatic_set_CITY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CITY v))
(defn jstatic_STATE [] (JR/ensure-init jclinit-state jclinit) @jsv_STATE)
(defn jstatic_set_STATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STATE v))
(defn jstatic_CODE [] (JR/ensure-init jclinit-state jclinit) @jsv_CODE)
(defn jstatic_set_CODE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CODE v))
(defn jstatic_COUNTRY [] (JR/ensure-init jclinit-state jclinit) @jsv_COUNTRY)
(defn jstatic_set_COUNTRY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COUNTRY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAX 255)
    (reset! jsv_MIN 0)
    (reset! jsv_FORM "FORM")
    (reset! jsv_STATES "STATES")
    (reset! jsv_NUMBEROFADDRESSES "STREETADDRESS_NUMBEROFADDRESSES")
    (reset! jsv_ID "STREETADDRESS_ID")
    (reset! jsv_DEFAULT "STREETADDRESS_DEFAULT_ADDRESS")
    (reset! jsv_ADDRESS "STREETADDRESS_ADDRESS")
    (reset! jsv_NAME "STREETADDRESS_NAME")
    (reset! jsv_STREET "STREETADDRESS_STREET")
    (reset! jsv_CITY "STREETADDRESS_CITY")
    (reset! jsv_STATE "STREETADDRESS_STATE")
    (reset! jsv_CODE "STREETADDRESS_CODE")
    (reset! jsv_COUNTRY "STREETADDRESS_COUNTRY")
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
  (let [o (JR/alloc 'StreetAddressData)] (jinit_0 o) o))



