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
;; package org.allbinary.business.advertisement.search.website

(ns BasicAdvertisementWebsite (:require-macros [JR]))

(JR/register 'BasicAdvertisementWebsite nil '[AdvertisementWebsiteInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :websiteId nil)
  this)

    
(defn jinit_1 [this p_websiteId]
  (let [ l_websiteId (volatile! p_websiteId)]
    nil (jinitfields this)
        (JR/fset this :websiteId @l_websiteId))
  this)

(defn jnew_1 [p_websiteId ]
  (let [o (JR/alloc 'BasicAdvertisementWebsite)] (jinit_1 o p_websiteId) o))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :websiteId)))



