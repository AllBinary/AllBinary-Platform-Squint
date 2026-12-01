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
;; package org.allbinary.business.user.commerce.inventory.basket

(ns BasketData (:require-macros [JR]))

(JR/register 'BasketData nil '[])

(def jsv_BASKET (atom nil))
(def jsv_NAME (atom nil))
(def jsv_BASKETREVIEW (atom nil))
(def jsv_TOTALWEIGHT (atom nil))
(def jsv_ITEMTOTAL (atom nil))
(def jsv_ITEMTOTALINBASKET (atom nil))
(def jsv_SUBTOTAL (atom nil))
(def jsv_ISEMPTY (atom nil))
(def jsv_INSERT (atom nil))
(def jsv_DELETE (atom nil))
(def jsv_ADJUST (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_BASKET [] (JR/ensure-init jclinit-state jclinit) @jsv_BASKET)
(defn jstatic_set_BASKET [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BASKET v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_BASKETREVIEW [] (JR/ensure-init jclinit-state jclinit) @jsv_BASKETREVIEW)
(defn jstatic_set_BASKETREVIEW [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BASKETREVIEW v))
(defn jstatic_TOTALWEIGHT [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTALWEIGHT)
(defn jstatic_set_TOTALWEIGHT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTALWEIGHT v))
(defn jstatic_ITEMTOTAL [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEMTOTAL)
(defn jstatic_set_ITEMTOTAL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEMTOTAL v))
(defn jstatic_ITEMTOTALINBASKET [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEMTOTALINBASKET)
(defn jstatic_set_ITEMTOTALINBASKET [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEMTOTALINBASKET v))
(defn jstatic_SUBTOTAL [] (JR/ensure-init jclinit-state jclinit) @jsv_SUBTOTAL)
(defn jstatic_set_SUBTOTAL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SUBTOTAL v))
(defn jstatic_ISEMPTY [] (JR/ensure-init jclinit-state jclinit) @jsv_ISEMPTY)
(defn jstatic_set_ISEMPTY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ISEMPTY v))
(defn jstatic_INSERT [] (JR/ensure-init jclinit-state jclinit) @jsv_INSERT)
(defn jstatic_set_INSERT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INSERT v))
(defn jstatic_DELETE [] (JR/ensure-init jclinit-state jclinit) @jsv_DELETE)
(defn jstatic_set_DELETE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DELETE v))
(defn jstatic_ADJUST [] (JR/ensure-init jclinit-state jclinit) @jsv_ADJUST)
(defn jstatic_set_ADJUST [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADJUST v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_BASKET "BASKET")
    (reset! jsv_NAME "NAME")
    (reset! jsv_BASKETREVIEW "BASKET_REVIEW")
    (reset! jsv_TOTALWEIGHT "BASKET_TOTALWEIGTH")
    (reset! jsv_ITEMTOTAL "BASKET_ITEMTOTAL")
    (reset! jsv_ITEMTOTALINBASKET "BASKET_ITEMTOTALINBASKET")
    (reset! jsv_SUBTOTAL "BASKET_SUBTOTAL")
    (reset! jsv_ISEMPTY "BASKET_ISEMPTY")
    (reset! jsv_INSERT "BASKET_INSERT")
    (reset! jsv_DELETE "BASKET_DELETE")
    (reset! jsv_ADJUST "BASKET_ADJUST")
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
  (let [o (JR/alloc 'BasketData)] (jinit_0 o) o))



