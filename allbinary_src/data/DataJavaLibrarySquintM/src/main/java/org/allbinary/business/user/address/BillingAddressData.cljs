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

(ns BillingAddressData (:require-macros [JR]))

(JR/register 'BillingAddressData nil '[])

(def jsv_MAX (atom 0))
(def jsv_MIN (atom 0))
(def jsv_MULTIPLE (atom nil))
(def jsv_STATES (atom nil))
(def jsv_SETTOSHIPPINGADDRESS (atom nil))
(def jsv_SELECT (atom nil))
(def jsv_SETTOSHIPPINGADDRESSNAME (atom nil))
(def jsv_BILLINGADDRESSES (atom nil))
(def jsv_BILLINGADDRESS (atom nil))
(def jsv_ID (atom nil))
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
(defn jstatic_MULTIPLE [] (JR/ensure-init jclinit-state jclinit) @jsv_MULTIPLE)
(defn jstatic_set_MULTIPLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MULTIPLE v))
(defn jstatic_STATES [] (JR/ensure-init jclinit-state jclinit) @jsv_STATES)
(defn jstatic_set_STATES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STATES v))
(defn jstatic_SETTOSHIPPINGADDRESS [] (JR/ensure-init jclinit-state jclinit) @jsv_SETTOSHIPPINGADDRESS)
(defn jstatic_set_SETTOSHIPPINGADDRESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SETTOSHIPPINGADDRESS v))
(defn jstatic_SELECT [] (JR/ensure-init jclinit-state jclinit) @jsv_SELECT)
(defn jstatic_set_SELECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SELECT v))
(defn jstatic_SETTOSHIPPINGADDRESSNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_SETTOSHIPPINGADDRESSNAME)
(defn jstatic_set_SETTOSHIPPINGADDRESSNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SETTOSHIPPINGADDRESSNAME v))
(defn jstatic_BILLINGADDRESSES [] (JR/ensure-init jclinit-state jclinit) @jsv_BILLINGADDRESSES)
(defn jstatic_set_BILLINGADDRESSES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BILLINGADDRESSES v))
(defn jstatic_BILLINGADDRESS [] (JR/ensure-init jclinit-state jclinit) @jsv_BILLINGADDRESS)
(defn jstatic_set_BILLINGADDRESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BILLINGADDRESS v))
(defn jstatic_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_ID)
(defn jstatic_set_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ID v))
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
    (reset! jsv_MULTIPLE "BILLINGADDRESSES")
    (reset! jsv_STATES "BILLINGADDRESS_STATES")
    (reset! jsv_SETTOSHIPPINGADDRESS "Set To Shipping Address")
    (reset! jsv_SELECT "Select Billing Address")
    (reset! jsv_SETTOSHIPPINGADDRESSNAME "SETTOSHIPPINGADDRESS")
    (reset! jsv_BILLINGADDRESSES "BILLINGADDRESSES")
    (reset! jsv_BILLINGADDRESS "BILLINGADDRESS")
    (reset! jsv_ID "BILLINGADDRESS_ID")
    (reset! jsv_ADDRESS "BILLINGADDRESS_ADDRESS")
    (reset! jsv_NAME "BILLINGADDRESS_NAME")
    (reset! jsv_STREET "BILLINGADDRESS_STREET")
    (reset! jsv_CITY "BILLINGADDRESS_CITY")
    (reset! jsv_STATE "BILLINGADDRESS_STATE")
    (reset! jsv_CODE "BILLINGADDRESS_CODE")
    (reset! jsv_COUNTRY "BILLINGADDRESS_COUNTRY")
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
  (let [o (JR/alloc 'BillingAddressData)] (jinit_0 o) o))



