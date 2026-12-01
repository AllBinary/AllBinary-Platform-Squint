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
;; package org.allbinary.business.user.commerce.shipping

(ns ShippingMethodsData (:require-macros [JR]))

(JR/register 'ShippingMethodsData nil '[])

(def jsv_SHIPPINGMETHODSORDERSUMMARIES (atom nil))
(def jsv_SHIPPINGMETHODORDERSUMMARY (atom nil))
(def jsv_SHIPPINGMETHODS (atom nil))
(def jsv_NAME (atom nil))
(def jsv_SHIPPINGCOST (atom nil))
(def jsv_TAXRATE (atom nil))
(def jsv_SUBTOTAL (atom nil))
(def jsv_TAX (atom nil))
(def jsv_TOTAL (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SHIPPINGMETHODSORDERSUMMARIES [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGMETHODSORDERSUMMARIES)
(defn jstatic_set_SHIPPINGMETHODSORDERSUMMARIES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGMETHODSORDERSUMMARIES v))
(defn jstatic_SHIPPINGMETHODORDERSUMMARY [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGMETHODORDERSUMMARY)
(defn jstatic_set_SHIPPINGMETHODORDERSUMMARY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGMETHODORDERSUMMARY v))
(defn jstatic_SHIPPINGMETHODS [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGMETHODS)
(defn jstatic_set_SHIPPINGMETHODS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGMETHODS v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_SHIPPINGCOST [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGCOST)
(defn jstatic_set_SHIPPINGCOST [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGCOST v))
(defn jstatic_TAXRATE [] (JR/ensure-init jclinit-state jclinit) @jsv_TAXRATE)
(defn jstatic_set_TAXRATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TAXRATE v))
(defn jstatic_SUBTOTAL [] (JR/ensure-init jclinit-state jclinit) @jsv_SUBTOTAL)
(defn jstatic_set_SUBTOTAL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SUBTOTAL v))
(defn jstatic_TAX [] (JR/ensure-init jclinit-state jclinit) @jsv_TAX)
(defn jstatic_set_TAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TAX v))
(defn jstatic_TOTAL [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTAL)
(defn jstatic_set_TOTAL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTAL v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SHIPPINGMETHODSORDERSUMMARIES "SHIPPINGMETHODS_ORDERSUMMARIES")
    (reset! jsv_SHIPPINGMETHODORDERSUMMARY "SHIPPINGMETHOD_ORDERSUMMARY")
    (reset! jsv_SHIPPINGMETHODS "SHIPPINGMETHODS")
    (reset! jsv_NAME "SHIPPINGMETHODS_NAME")
    (reset! jsv_SHIPPINGCOST "SHIPPINGMETHOD_SHIPPINGCOST")
    (reset! jsv_TAXRATE "SHIPPINGMETHOD_TAXRATE")
    (reset! jsv_SUBTOTAL "SHIPPINGMETHOD_SUBTOTAL")
    (reset! jsv_TAX "SHIPPINGMETHOD_TAX")
    (reset! jsv_TOTAL "SHIPPINGMETHOD_TOTAL")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ShippingMethodsData)] (jinit_0 o) o))



