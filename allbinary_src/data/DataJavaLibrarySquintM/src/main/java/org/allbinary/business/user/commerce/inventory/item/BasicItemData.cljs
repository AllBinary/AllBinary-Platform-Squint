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
;; package org.allbinary.business.user.commerce.inventory.item

(ns BasicItemData (:require-macros [JR]))

(JR/register 'BasicItemData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicItemData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ITEM nil)
  (JR/fdefault this :TOTAL nil)
  (JR/fdefault this :ID nil)
  (JR/fdefault this :NUMBER nil)
  (JR/fdefault this :INBASKETS nil)
  (JR/fdefault this :WEIGHT nil)
  (JR/fdefault this :NEWORUSED nil)
  (JR/fdefault this :SUMMARY nil)
  (JR/fdefault this :DISTRIBUTOR nil)
  (JR/fdefault this :IDUSEDBYDISTRIBUTOR nil)
  (JR/fdefault this :PRODUCEDBY nil)
  (JR/fdefault this :PRODUCTIONDATE nil)
  (JR/fdefault this :STARTPRODUCTIONDATE nil)
  (JR/fdefault this :DESCRIPTION nil)
  (JR/fdefault this :KEYWORDS nil)
  (JR/fdefault this :CATEGORY nil)
  (JR/fdefault this :TYPE nil)
  (JR/fdefault this :IMAGE nil)
  (JR/fdefault this :SMALLIMAGE nil)
  (JR/fdefault this :MEDIUMIMAGE nil)
  (JR/fdefault this :LARGEIMAGE nil)
  (JR/fdefault this :PRICE nil)
  (JR/fdefault this :COMMENT nil)
  (JR/fdefault this :CUSTOMS nil)
  (JR/fdefault this :DOWNLOADS nil)
  (JR/fdefault this :GROUPS nil)
  (JR/fdefault this :OPTIONS nil)
  (JR/fdefault this :PERMISSIONS nil)
  (JR/fdefault this :SPECIALS nil)
    (JR/fset this :ITEM "BASICITEM")
    (JR/fset this :TOTAL "BASICITEM_TOTAL")
    (JR/fset this :ID "BASICITEM_ID")
    (JR/fset this :NUMBER "BASICITEM_NUMBER")
    (JR/fset this :INBASKETS "BASICITEM_IN_BASKETS")
    (JR/fset this :WEIGHT "BASICITEM_WEIGHT")
    (JR/fset this :NEWORUSED "BASICITEM_NEW_OR_USED")
    (JR/fset this :SUMMARY "BASICITEM_SUMMARY")
    (JR/fset this :DISTRIBUTOR "BASICITEM_DISTRIBUTOR")
    (JR/fset this :IDUSEDBYDISTRIBUTOR "BASICITEM_IDUSEDBYDISTRIBUTOR")
    (JR/fset this :PRODUCEDBY "BASICITEM_PRODUCEDBY")
    (JR/fset this :PRODUCTIONDATE "BASICITEM_PRODUCTIONDATE")
    (JR/fset this :STARTPRODUCTIONDATE "BASICITEM_STARTPRODUCTIONDATE")
    (JR/fset this :DESCRIPTION "BASICITEM_DESCRIPTION")
    (JR/fset this :KEYWORDS "BASICITEM_KEYWORDS")
    (JR/fset this :CATEGORY "BASICITEM_CATEGORY")
    (JR/fset this :TYPE "BASICITEM_TYPE")
    (JR/fset this :IMAGE "BASICITEM_IMG")
    (JR/fset this :SMALLIMAGE "BASICITEM_SMALL_IMG")
    (JR/fset this :MEDIUMIMAGE "BASICITEM_MEDIUM_IMG")
    (JR/fset this :LARGEIMAGE "BASICITEM_LARGE_IMG")
    (JR/fset this :PRICE "BASICITEM_PRICE")
    (JR/fset this :COMMENT "BASICITEM_COMMENT")
    (JR/fset this :CUSTOMS "BASICITEM_CUSTOMS")
    (JR/fset this :DOWNLOADS "BASICITEM_DOWNLOADS")
    (JR/fset this :GROUPS "BASICITEM_GROUPS")
    (JR/fset this :OPTIONS "BASICITEM_OPTIONS")
    (JR/fset this :PERMISSIONS "BASICITEM_PERMISSIONS")
    (JR/fset this :SPECIALS "BASICITEM_SPECIALS")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BasicItemData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BasicItemData/jstatic_instance)))



