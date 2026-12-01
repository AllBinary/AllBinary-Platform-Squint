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
;; package org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.authorizenet.aim

(ns AuthorizeNetAimData (:require-macros [JR]))

(JR/register 'AuthorizeNetAimData nil '[])

(def jsv_X_DELIM_DATA (atom nil))
(def jsv_X_DELIM_CHAR (atom nil))
(def jsv_X_ENCAP_CHAR (atom nil))
(def jsv_X_AUTHENTICATION_INDICATOR (atom nil))
(def jsv_X_CARDHOLDER_AUTHENTICATION_VALUE (atom nil))
(def jsv_X_DRIVERS_LICENSE_NUM (atom nil))
(def jsv_X_DRIVERS_LICENSE_STATE (atom nil))
(def jsv_X_DRIVERS_LICENSE_DOB (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_X_DELIM_DATA [] (JR/ensure-init jclinit-state jclinit) @jsv_X_DELIM_DATA)
(defn jstatic_set_X_DELIM_DATA [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_DELIM_DATA v))
(defn jstatic_X_DELIM_CHAR [] (JR/ensure-init jclinit-state jclinit) @jsv_X_DELIM_CHAR)
(defn jstatic_set_X_DELIM_CHAR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_DELIM_CHAR v))
(defn jstatic_X_ENCAP_CHAR [] (JR/ensure-init jclinit-state jclinit) @jsv_X_ENCAP_CHAR)
(defn jstatic_set_X_ENCAP_CHAR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_ENCAP_CHAR v))
(defn jstatic_X_AUTHENTICATION_INDICATOR [] (JR/ensure-init jclinit-state jclinit) @jsv_X_AUTHENTICATION_INDICATOR)
(defn jstatic_set_X_AUTHENTICATION_INDICATOR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_AUTHENTICATION_INDICATOR v))
(defn jstatic_X_CARDHOLDER_AUTHENTICATION_VALUE [] (JR/ensure-init jclinit-state jclinit) @jsv_X_CARDHOLDER_AUTHENTICATION_VALUE)
(defn jstatic_set_X_CARDHOLDER_AUTHENTICATION_VALUE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_CARDHOLDER_AUTHENTICATION_VALUE v))
(defn jstatic_X_DRIVERS_LICENSE_NUM [] (JR/ensure-init jclinit-state jclinit) @jsv_X_DRIVERS_LICENSE_NUM)
(defn jstatic_set_X_DRIVERS_LICENSE_NUM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_DRIVERS_LICENSE_NUM v))
(defn jstatic_X_DRIVERS_LICENSE_STATE [] (JR/ensure-init jclinit-state jclinit) @jsv_X_DRIVERS_LICENSE_STATE)
(defn jstatic_set_X_DRIVERS_LICENSE_STATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_DRIVERS_LICENSE_STATE v))
(defn jstatic_X_DRIVERS_LICENSE_DOB [] (JR/ensure-init jclinit-state jclinit) @jsv_X_DRIVERS_LICENSE_DOB)
(defn jstatic_set_X_DRIVERS_LICENSE_DOB [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X_DRIVERS_LICENSE_DOB v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_X_DELIM_DATA "x_delim_data")
    (reset! jsv_X_DELIM_CHAR "x_delim_char")
    (reset! jsv_X_ENCAP_CHAR "x_encap_char")
    (reset! jsv_X_AUTHENTICATION_INDICATOR "x_authentication_indicator")
    (reset! jsv_X_CARDHOLDER_AUTHENTICATION_VALUE "x_cardholder_authentication_value")
    (reset! jsv_X_DRIVERS_LICENSE_NUM "x_drivers_license_num")
    (reset! jsv_X_DRIVERS_LICENSE_STATE "x_drivers_license_state")
    (reset! jsv_X_DRIVERS_LICENSE_DOB "x_drivers_license_dob")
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
  (let [o (JR/alloc 'AuthorizeNetAimData)] (jinit_0 o) o))



