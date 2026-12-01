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

(ns ShippingMethodData (:require-macros [JR]))

(JR/register 'ShippingMethodData nil '[])

(def jsv_DESCRIPTION (atom nil))
(def jsv_DEFAULT (atom nil))
(def jsv_NAME (atom nil))
(def jsv_GROUP (atom nil))
(def jsv_COST (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DESCRIPTION [] (JR/ensure-init jclinit-state jclinit) @jsv_DESCRIPTION)
(defn jstatic_set_DESCRIPTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DESCRIPTION v))
(defn jstatic_DEFAULT [] (JR/ensure-init jclinit-state jclinit) @jsv_DEFAULT)
(defn jstatic_set_DEFAULT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEFAULT v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_GROUP [] (JR/ensure-init jclinit-state jclinit) @jsv_GROUP)
(defn jstatic_set_GROUP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GROUP v))
(defn jstatic_COST [] (JR/ensure-init jclinit-state jclinit) @jsv_COST)
(defn jstatic_set_COST [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COST v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DESCRIPTION "SHIPPINGMETHOD_DESCRIPTION")
    (reset! jsv_DEFAULT "SHIPPINGMETHOD_DEFAULT")
    (reset! jsv_NAME "SHIPPINGMETHOD_NAME")
    (reset! jsv_GROUP "SHIPPINGMETHOD_GROUP")
    (reset! jsv_COST "SHIPPINGMETHOD_COST")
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
  (let [o (JR/alloc 'ShippingMethodData)] (jinit_0 o) o))



