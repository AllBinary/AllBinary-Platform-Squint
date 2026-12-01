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

(ns ShippingAddressData (:require-macros [JR]))

(JR/register 'ShippingAddressData nil '[])

(def jsv_SETTOBILLINGADDRESS (atom nil))
(def jsv_SELECT (atom nil))
(def jsv_SELECTNAME (atom nil))
(def jsv_MULTIPLE (atom nil))
(def jsv_SHIPPINGADDRESSES (atom nil))
(def jsv_SHIPPINGADDRESS (atom nil))
(def jsv_ID (atom nil))
(def jsv_ADDRESS (atom nil))
(def jsv_NAME (atom nil))
(def jsv_STREET (atom nil))
(def jsv_CITY (atom nil))
(def jsv_STATE (atom nil))
(def jsv_CODE (atom nil))
(def jsv_COUNTRY (atom nil))
(def jsv_TAX (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SETTOBILLINGADDRESS [] (JR/ensure-init jclinit-state jclinit) @jsv_SETTOBILLINGADDRESS)
(defn jstatic_set_SETTOBILLINGADDRESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SETTOBILLINGADDRESS v))
(defn jstatic_SELECT [] (JR/ensure-init jclinit-state jclinit) @jsv_SELECT)
(defn jstatic_set_SELECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SELECT v))
(defn jstatic_SELECTNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_SELECTNAME)
(defn jstatic_set_SELECTNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SELECTNAME v))
(defn jstatic_MULTIPLE [] (JR/ensure-init jclinit-state jclinit) @jsv_MULTIPLE)
(defn jstatic_set_MULTIPLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MULTIPLE v))
(defn jstatic_SHIPPINGADDRESSES [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGADDRESSES)
(defn jstatic_set_SHIPPINGADDRESSES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGADDRESSES v))
(defn jstatic_SHIPPINGADDRESS [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGADDRESS)
(defn jstatic_set_SHIPPINGADDRESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGADDRESS v))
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
(defn jstatic_TAX [] (JR/ensure-init jclinit-state jclinit) @jsv_TAX)
(defn jstatic_set_TAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TAX v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SETTOBILLINGADDRESS "Set To Billing Address")
    (reset! jsv_SELECT "Select Shipping Address")
    (reset! jsv_SELECTNAME "SELECTSHIPPINGADDRESS")
    (reset! jsv_MULTIPLE "SHIPPINGADDRESSES")
    (reset! jsv_SHIPPINGADDRESSES "SHIPPINGADDRESSES")
    (reset! jsv_SHIPPINGADDRESS "SHIPPINGADDRESS")
    (reset! jsv_ID "SHIPPINGADDRESS_ID")
    (reset! jsv_ADDRESS "SHIPPINGADDRESS_ADDRESS")
    (reset! jsv_NAME "SHIPPINGADDRESS_NAME")
    (reset! jsv_STREET "SHIPPINGADDRESS_STREET")
    (reset! jsv_CITY "SHIPPINGADDRESS_CITY")
    (reset! jsv_STATE "SHIPPINGADDRESS_STATE")
    (reset! jsv_CODE "SHIPPINGADDRESS_CODE")
    (reset! jsv_COUNTRY "SHIPPINGADDRESS_COUNTRY")
    (reset! jsv_TAX "SHIPPINGADDRESS_TAX")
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
  (let [o (JR/alloc 'ShippingAddressData)] (jinit_0 o) o))



