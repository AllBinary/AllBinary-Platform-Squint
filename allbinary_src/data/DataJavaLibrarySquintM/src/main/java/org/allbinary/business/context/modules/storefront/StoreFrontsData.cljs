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
;; package org.allbinary.business.context.modules.storefront

(ns StoreFrontsData (:require-macros [JR]))

(JR/register 'StoreFrontsData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (StoreFrontsData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :TYPE nil)
  (JR/fdefault this :RETAIL nil)
  (JR/fdefault this :SUBSCRIPTION nil)
  (JR/fdefault this :AUCTION nil)
  (JR/fdefault this :NEWS nil)
  (JR/fdefault this :BLOG nil)
  (JR/fdefault this :FORUM nil)
    (JR/fset this :TYPE "STOREFRONTS_TYPE")
    (JR/fset this :RETAIL "STOREFRONTS_RETAIL")
    (JR/fset this :SUBSCRIPTION "STOREFRONTS_SUBSCRIPTION")
    (JR/fset this :AUCTION "STOREFRONTS_AUCTION")
    (JR/fset this :NEWS "STOREFRONTS_NEWS")
    (JR/fset this :BLOG "STOREFRONTS_BLOG")
    (JR/fset this :FORUM "STOREFRONTS_FORUM")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'StoreFrontsData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (StoreFrontsData/jstatic_instance)))



