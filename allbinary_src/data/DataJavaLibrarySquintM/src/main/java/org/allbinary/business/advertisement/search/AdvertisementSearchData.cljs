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
;; package org.allbinary.business.advertisement.search

(ns AdvertisementSearchData (:require-macros [JR]))

(JR/register 'AdvertisementSearchData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AdvertisementSearchData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :TITLE nil)
  (JR/fdefault this :PRICE nil)
  (JR/fdefault this :RELEVANCY nil)
  (JR/fdefault this :POPULARITY nil)
    (JR/fset this :TITLE "AFFILIATE_TITLE")
    (JR/fset this :PRICE "AFFILIATE_PRICE")
    (JR/fset this :RELEVANCY "AFFILIATE_RELEVANCY")
    (JR/fset this :POPULARITY "AFFILIATE_POPULARITY")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AdvertisementSearchData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AdvertisementSearchData)] (jinit_0 o) o))



