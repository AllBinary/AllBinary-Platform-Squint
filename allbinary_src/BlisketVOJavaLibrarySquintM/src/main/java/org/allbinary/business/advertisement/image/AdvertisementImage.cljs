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
;; package org.allbinary.business.advertisement.image

(ns AdvertisementImage (:require-macros [JR]))

(JR/register 'AdvertisementImage nil '[AdvertisementImageInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageFileName nil)
  (JR/fdefault this :imageUrl nil)
  (JR/fdefault this :constraint nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AdvertisementImage)] (jinit_0 o) o))

    
(defn jm_getFileName_0 [this]
  (let []
        (JR/fget this :imageFileName)))

    
(defn jm_getUrl_0 [this]
  (let []
        (JR/fget this :imageUrl)))

    
(defn jm_getTwoDimensionalConstraint_0 [this]
  (let []
        (JR/fget this :constraint)))



