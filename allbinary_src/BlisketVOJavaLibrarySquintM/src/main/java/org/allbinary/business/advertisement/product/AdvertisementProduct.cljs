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
;; package org.allbinary.business.advertisement.product

(ns AdvertisementProduct (:require-macros [JR]))

(JR/register 'AdvertisementProduct nil '[AdvertisementProductInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :type nil)
  (JR/fdefault this :link nil)
  (JR/fdefault this :number 0)
  (JR/fdefault this :constraint nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AdvertisementProduct)] (jinit_0 o) o))

    
(defn jm_getType_0 [this]
  (let []
        (JR/fget this :type)))

    
(defn jm_getLink_0 [this]
  (let []
        (JR/fget this :link)))

    
(defn jm_getNumber_0 [this]
  (let []
        (JR/fget this :number)))

    
(defn jm_getTwoDimensionalConstraint_0 [this]
  (let []
        (JR/fget this :constraint)))



